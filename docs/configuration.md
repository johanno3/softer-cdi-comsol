# Configuration guide

SofTer covers many CDI variants in one model. You switch between them by enabling or disabling nodes in the Model Builder: right-click a node → **Enable**/**Disable**, or select it and press F3/F4. Nodes that belong to a variant carry a tag in their label, such as `[enable with membrane]` or `[disable with intercalation]`.

**Default configuration:** flow-by CDI, carbon (EDL) electrodes, continuous flow, constant-voltage charging, single salt (K⁺/Cl⁻), time-based switching.

The three components (2D, 1D, 1D multi-ion) have parallel interfaces, so the steps below apply in whichever component you run. Node names may differ slightly between components (e.g. `Reactions` vs `Reactions 2`); use the tag in brackets to find the right node. Model Builder search (Ctrl+F) on a tag such as `intercalation` finds all related nodes at once.

Variants can be combined, e.g. MCDI + CC, or intercalation in a multi-ion solution.

---

## Charging mode: constant current (CC)

Under **Charging Mode: Choose One**:
- Disable **Constant Voltage (CV)**.
- Enable **Constant Current (CC) [optional]**.

Parameters, group *Constant Current (CC)*: `iCC_0` (charging current), `isCCdisch` (1 = discharge at constant current, 0 = discharge at 0 V).

## Flow mode: batch flow

Under **Flow Mode: Choose One**:
- Disable **Continuous Flow** (named *Continuous* in the 1D components).
- Enable **Batch Flow [optional]**.

Parameters, group *Batch flow*: `batchVol` (reservoir volume).

## Switching by voltage thresholds (implicit events)

By default, desalination and regeneration switch at fixed times (`tSwitch`). To switch when the cell voltage reaches a limit (typical for CC operation), go to **Events Switching**:
- Enable **Indicator States [enable with implicit]**.
- Enable both **Implicit Event** threshold nodes: **Implicit Threshold Upper [enable with implicit]** and **Implicit Threshold Lower [enable with implicit]**.
- **Disable Explicit Event 1 and Explicit Event 2** (the time-based switching at `t = 0, tPer, …` and `tSwitch, tSwitch + tPer, …`). If they stay enabled, the time-based switch still fires at `tSwitch` and can cut a voltage-controlled half-cycle short.

The run length is then set by `tMax` (default `tPer − 2 s` = `2·tSwitch − 2 s`); set `tMax` directly to simulate longer or shorter.

Parameters, group *Constant Current (CC)*: `Vupper`, `Vlower`.

Multi-ion component: the separation factor `sep` is stored at the end of each charging step, by Explicit Event 2 with time switching and by **Implicit Threshold Upper** with voltage switching.

## Membrane CDI (MCDI)

Under **Tertiary Current Distribution, Nernst–Planck**:
- Enable **Membrane Anode [enable with membrane]**.
- Enable **Membrane Cathode [enable with membrane]**.
- Multi-ion component: also enable **Ca Transfer Membrane Cathode [enable with membrane]**. COMSOL's thin ion-exchange membrane carries a single species (K⁺ at the cathode), so without this node the cathode membrane blocks Ca²⁺. The node adds Ca²⁺ transfer across the membrane (Boltzmann-consistent with the membrane potential, including the charge it carries), so both cations pass and Cl⁻ stays blocked.

Parameters, group *Membrane*: `Lmem` (membrane thickness), `P_Ca_mem` (Ca permeance of the cathode membrane, default `D_Ca/Lmem`, i.e. not limiting).

## Intercalation electrodes

Under **Tertiary Current Distribution, Nernst–Planck**:
- Disable the reaction node tagged **[disable with intercalation]**.
- Enable the reaction node tagged **[enable with intercalation]**.
- Enable the **Particle Diffusion** and **Particle Boundary Condition** weak contributions. These solve diffusion into the particles on the *Intercalation Extra Dimension*.

Optionally, under *Definitions*, enable the **State of Charge [enable with intercalation]** probe(s). In the multi-ion component there are separate probes for K and Ca, plus **Indicator States [optional with intercalation]** under Events Switching.

Parameters, group *Intercalation*: `Dads`, `Lads`, `cads_max`, `cads_init`, `Eref`, `g`, `Rint`. For Ca in the multi-ion component, see the intercalation entries in the *Multi-ion* group.

## Flow-electrode CDI (FCDI), 1D components

Under **Adsorption**:
- Enable **Adsorption 2 [enable with FCDI]**.

Under **Local Donnan/Micropore potential**:
- Enable **Donnan 2 [enable with FCDI]**.

Then set `volFlow_fcdi` (group *FCDI*) to a non-zero electrode flow rate. The default `volFlow/100*0` evaluates to zero.

The FCDI adsorption nodes exist only in the 1D components. The 2D component has a mesh node, **Refine 1 [enable with FCDI]**, for extra refinement.

## Flow-through CDI (ft-CDI), 1D components

Under **Tertiary Current Distribution, Nernst–Planck**:
- Disable **Flow [disable with ft-CDI]**.
- Enable **Inflow [enable with ft-CDI]**.
- Enable **Outflow [enable with ft-CDI]**.

Under *Definitions*, switch the effluent probes:
- Disable **effluent_concentration [disable with ft-CDI]**.
- Enable the ft-CDI effluent probe(s): **effluent_ft-CDI** in 1D; **effluent_K_ft**, **effluent_Ca_ft** and **effluent_Cl_ft** in multi-ion.

Then set `isFlowThrough` = 1 (group *Flow through*). It switches on the through-plane velocity `volFlow/L/W` in the electrodes and spacer. The default is 0.

## Multi-ion solutions

Use **Component 3 [use with multi-ion]** and run **Study 3 [run with 1D multi-ion]**. The solution contains K⁺, Ca²⁺ and Cl⁻.

Parameters, group *Multi-ion*: `c0_Ca`, `D_Ca`, `zCa`, `mu_att_Ca` (micropore attraction of Ca, which controls selectivity).

## Pre-charged electrodes

There are no nodes to switch. Set `Vpre_cathode` and `Vpre_anode` (group *Pre-charge*).
