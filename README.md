# SofTer

**Software for Tertiary-current-distribution simulations of capacitive deionization (CDI)**, built in COMSOL Multiphysics.

SofTer is a single COMSOL model that simulates a wide range of CDI processes in one framework: flow-by and flow-through CDI, membrane CDI (MCDI), flow-electrode CDI (FCDI), intercalation electrodes, and multi-ion solutions, with constant-voltage (CV) or constant-current (CC) charging in continuous or batch flow. Every ionic species is resolved individually through a tertiary current distribution (Nernst–Planck transport with porous electrodes), and the model includes numerical stabilization where it is needed (near-full or near-empty intercalation electrodes, very dilute multi-ion feeds) so that these cases still run.

> **Update 2026-11-30:** the model file was replaced. The first upload (2026-11-27) did not run in COMSOL 6.3. If you downloaded it before 30 November 2026, please download it again. See [CHANGELOG.md](CHANGELOG.md).

The theory, benchmarks, and case studies are described in the accompanying paper:

> J. Nordstrand, *SofTer: Theory, software, and video tutorial for simulating capacitive deionization with tertiary current distributions*, Desalination 566 (2023) 116899. https://doi.org/10.1016/j.desal.2023.116899 (open access)

A video tutorial is deposited with the original release on Mendeley Data: https://doi.org/10.17632/twx7z52btv.1

## Repository contents

| Path | What it is |
|---|---|
| `model/SofTer.mph` | The COMSOL model (history compacted, no stored solutions). Open this to run simulations. |
| `model/SofTer.java` | The same model exported as COMSOL Java code. Readable without a COMSOL licence, and shows every geometry, physics, mesh and solver setting as text so changes can be tracked with git. |
| `docs/configuration.md` | **How to switch between CDI variants**: which nodes to enable/disable for CC, batch flow, MCDI, FCDI, flow-through, intercalation, multi-ion. |
| `docs/parameters.md` | All model parameters with default values, grouped as in the model. |
| `CHANGELOG.md` | Changes relative to the original 2023 release: COMSOL 6.3 compatibility of the electrode reactions, and bug fixes (multi-ion FCDI, intercalation, anode reaction). |

## Requirements

- **COMSOL Multiphysics 6.3** (the model was last saved in 6.3.0.420; older versions cannot open it).
- A module providing the **Tertiary Current Distribution, Nernst–Planck** interface (e.g. the Electrochemistry, Battery Design, Corrosion or Electrodeposition Module).
- No flow module is needed: the water flow of the 2D component uses the **Laminar Flow** interface of base COMSOL (with a Darcy drag term in the porous electrodes).

## Quick start

1. Open `model/SofTer.mph` in COMSOL.
2. Pick the component that fits your case and run its study:

   | Component | Study | Use for |
   |---|---|---|
   | Component 1 [use with 2D] | Study 1 [run with 2D] | Spatially resolved flow-by CDI including the water flow field (Laminar Flow with Darcy drag in the electrodes). |
   | Component 2 [use with 1D] | Study 2 [run with 1D] | Fast simulations of a single salt (K⁺/Cl⁻); also FCDI and flow-through CDI. |
   | Component 3 [use with multi-ion] | Study 3 [run with 1D multi-ion] | Mixtures (K⁺, Ca²⁺, Cl⁻), selectivity. |

   The paper shows that 1D and 2D give very similar effluent output for standard CV charging, so 1D is usually enough unless you need the internal 2D fields.
3. The default configuration is **flow-by CDI with carbon electrodes, continuous flow, CV charging** (0.6 V, 20 mM, two 7500 s half-cycles). Results appear under the *Results* node, grouped per study (outlet concentration, current, adsorption, Donnan potential, cumulative removal/charge, field plots).
4. To simulate your own device, edit the **Parameters** (see `docs/parameters.md`). Start with the three fitting parameters, which should be fitted to experimental data:
   - `C`: capacitance (storage capacity)
   - `Rc`: total circuit resistance (charging speed)
   - `mu_att_K`: micropore attraction (charge efficiency)

   Then set the structural, operational and material groups to match your device.
5. To switch to another CDI variant, follow `docs/configuration.md`.

## Run SofTer from a config file or a Claude chat

[softer-agent](https://github.com/johanno3/softer-agent) is a companion Python tool that runs this model from a short config file, or from a plain-language request in the Claude desktop app, instead of switching nodes by hand. It checks the settings before COMSOL starts, warns about operating conditions that cannot be sustained (e.g. constant current above the limiting current), and writes the key results and plots. It uses your local COMSOL installation and licence.

## How the model is organized

Each component contains the same set of interfaces:

- **Tertiary Current Distribution, Nernst–Planck**: ionic transport, currents, porous electrodes; sub-nodes for membranes and intercalation.
- **Laminar Flow (Darcy drag in electrodes)** (2D only): water flow through spacer and electrodes. Creeping (Stokes) flow with a volume force −μ/κ·u in the porous electrodes, which is equivalent to the Brinkman equations for these conditions (tested: flow field within 0.4 %, salt adsorption within 0.2 %).
- **Charging Mode: Choose One**: CV or CC operation (effective/external voltage).
- **Flow Mode: Choose One**: continuous or batch flow.
- **Events Switching**: switching between desalination and regeneration, by time or optionally by voltage thresholds.
- **(Local) Adsorption** and **Local Donnan/Micropore Potential**: charge and adsorption balance in the electrode micropores (modified Donnan model), with sub-nodes for FCDI.
- **Probe: Cumulative**: cumulative salt removal and charge.

Nodes that belong to a specific variant are labelled in the model tree, e.g. `[enable with membrane]`, `[disable with intercalation]`, `[optional]`. Disabled (greyed-out) nodes are features that are switched off in the default configuration.

## Citation

If you use SofTer, please cite the paper above. Citation metadata is provided in `CITATION.cff`, so GitHub shows a "Cite this repository" button.

## License

Copyright © 2023–2026 Johan Nordstrand. Released under the [Creative Commons Attribution 4.0 International License (CC BY 4.0)](LICENSE): you may use, share and adapt the model, including commercially, as long as you give appropriate credit by citing the paper above.

## Contact

Johan Nordstrand
