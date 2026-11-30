# Changelog

## 2026-11-30: Corrected model (replaces the first GitHub upload)

The first GitHub upload (2026-11-27) was made from a later working copy ("SofTer demo") that did not run in COMSOL 6.3: Study 2 (1D) and Study 3 (multi-ion) stopped with `Undefined variable ... per3.Vi0N` / `per2.Vi0N`. The model has been rebuilt from the original 2023 model, with the intended release changes re-applied and the issues below fixed. If you downloaded the model before 2026-11-30, please use this version.

**Physics and numerics**

- **Equilibrium potential of the double-layer reactions (1D and multi-ion).** The intended formulation is the user-defined potential balance `Eeq = pd + pm + Vpre (+ Vstab terms)`; the concentration dependence (ln c) is already contained in the Donnan potential. COMSOL 6.3 fails when the species computed from electroneutrality takes part in a reaction with a user-defined potential (its stoichiometric coefficient `Vi0N` is then never created). The reactions now use the *Nernst equation* option with `Eeq_ref` equal to the potential balance and the reference concentrations set to the species' own concentrations (`cK`, `cCl`, `cCa`), so the Nernst term ln(c/cref) is exactly zero and the potential equals the potential balance.
  - The original 1D component used the Nernst option with `cref = c0`, which added an extra ln(c/c0) term. This is removed. Together with the anode fix below, the effect on the default 1D case is small (salt adsorption 5.15 vs 5.12 mg/g, charge efficiency 0.640 vs 0.637, lowest effluent concentration 14.7 vs 15.1 mM).
  - Limitation: ln(c/cref) is undefined if a concentration becomes exactly zero.
- **1D: Double Layer Reaction Anode acts on the anode only** (it was also active in the cathode, which is wrong when `Vpre_anode ≠ Vpre_cathode`).
- **Multi-ion intercalation: stoichiometric coefficients −1/zK and −1/zCa.** With one participating electron and ν_Ca = −1, COMSOL's charge balance made the Ca intercalation reaction also consume one Cl⁻ (Cl⁻ is the species computed from electroneutrality). Each intercalation reaction now involves only its own cation; the Ca reaction gets the divalent Nernst term (V_T/2)·ln(c_Ca/cref).
- **Fix: multi-ion FCDI Donnan balance.** In *Component 3 → Local Donnan/Micropore potential → Donnan 2 [enable with FCDI]*, a misplaced parenthesis put the Ca²⁺ macropore term outside the subtraction in the charge balance, so it was added instead of subtracted. Corrected to match *Donnan 1*. The error is present in the 2023 release and affects only 1D multi-ion simulations with FCDI enabled; results from that configuration made with the 2023 version should be re-checked.

**Other changes relative to the 2023 release**

- Component 2 (1D) is saved with constant-voltage charging switched on, matching the documented default.
- Fixed label typos ("Continous" → "Continuous") and made the FCDI tags consistent.
- Saved in COMSOL 6.3 with compacted history and no stored solutions.
- Java export of the model (`model/SofTer.java`).
- Documentation: README, configuration guide, parameter table, citation file. Licensed under CC BY 4.0.

**Changes in the first upload that are not carried over:** the first upload also changed the constant-current equations (`1` → `step3(t[1/s])`), dropped the flow-through velocity in the spacer of the 1D component, and restricted the anode reaction as above without the Nernst workaround. The constant-current equations and the spacer velocity are as in the 2023 release.

Known leftovers, kept for now: Component 2 contains disabled test nodes (*Double Layer Anode/Cathode*, *Porous Matrix Double Layer Capacitance*) and a material `test_mat`; the parameter `cref` in the *Intercalation* group is not used.

## 2026-11-27: First GitHub upload (superseded)

Changes relative to the original release on Mendeley Data (2023, doi:10.17632/twx7z52btv.1): Donnan fix, label typos, compacted history, Java export, documentation, CC BY 4.0. This upload did not run in COMSOL 6.3; see above.
