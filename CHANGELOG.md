# Changelog

## 2026-12-08: Model update (2D runs in COMSOL 6.3, no flow module needed, multi-ion membranes)

Applied with `tools/model_update_2026_12.py` in [softer-agent](https://github.com/johanno3/softer-agent); every change was checked against the expected old state and verified by solving.

**2D component**

- **Runs in COMSOL 6.3.** Its double-layer reactions now use the same *Nernst equation* option with the species' own concentrations as reference (cK, cCl) as the 1D components; before, Study 1 stopped with `Undefined variable ... Vi0N`.
- **Brinkman Equations replaced by Laminar Flow**, so the model needs only base COMSOL plus a module with the Tertiary Current Distribution, Nernst–Planck interface. Creeping (Stokes) flow, P2+P1 elements, consistent stabilization off, and a Darcy drag −μ_w/κ_e·u in the porous electrodes (new parameters `kappa_e` = 8.9e-12 m² and `mu_w`). Compared with Brinkman: velocity profiles within 0.4 %, flow share inside the electrodes 3.6e-4 vs 3.7e-4, salt adsorption over a charging half-cycle 5.131 vs 5.142 mg/g; with a less permeable (porous) spacer the same 12.9 % of the flow passes the electrodes.
- The unused *Reacting Flow* coupling node was removed.

**Stabilization**

- The term ±`Vstab`·step_int(0.05·c/c0) was removed from the double-layer reactions (1D and 2D). Tests at 0.2–20 mM, with constant voltage and constant current, showed no benefit (results within ~2.5 %, runs as fast or faster without it). `Vstab` remains in the intercalation equations.
- Multi-ion film resistance: each species is now measured relative to its own feed concentration, `Rfilm = (1/k_film)/min(cK/c0_K, cCl/c0_Cl, cCa/c0_Ca)·Rc·a·vol` (was `c0/min(cCl, cK, cCa)`). The old form made a trace species inflate the resistance of the whole electrode (5 mM K⁺ + 0.01 mM Ca²⁺ with membranes: 1.7 instead of 6.9 mg/g); switching it off entirely made very dilute feeds (0.2 mM K⁺ + 0.1 mM Ca²⁺) fail. Identical to the old form at feed concentration.

**Multi-ion membranes**

- New node **Ca Transfer Membrane Cathode [enable with membrane]**: COMSOL's thin ion-exchange membrane carries one species, so the cathode membrane (K⁺) blocked Ca²⁺ completely. The node adds Ca²⁺ transfer across the membrane point, J = P_Ca_mem·(c_up − c_down·exp(z_Ca·Δφ/V_T)), with the charge it carries. Checked: charge-conserving (K + 2·Ca = Cl, charge efficiency ≈ 1 in MCDI), independent of P_Ca_mem over 0.1–10×, and with trace Ca identical to the single-salt MCDI result.

**Smaller items**

- Multi-ion: the separation factor `sep` is also stored by Implicit Threshold Upper (voltage switching).
- `iCC_0` default `C*Vext_0/tSwitch` (was `2*C*Vext_0/tSwitch`, i.e. twice the current needed to pass C·V per half-cycle).
- Explicit Events 1/2 of the 1D and multi-ion components labelled `[disable with implicit]`.

The default 1D and multi-ion results are unchanged (1D: 5.149 mg/g, charge efficiency 0.640; multi-ion: 2.156 mg/g, 0.241, Ca/K 2.95).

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
