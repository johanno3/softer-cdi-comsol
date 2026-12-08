# Parameters

Default values as stored in `model/SofTer.mph`, in the same groups as the *Parameters* nodes in COMSOL. Descriptions are taken from the model where available.

## Structure

| Name | Default | Description |
|---|---|---|
| `L` | `100 [mm]` | Electrode/cell length |
| `W` | `20[mm]` | Cell width |
| `te` | `0.65[mm]` | Electrode thickness |
| `ts` | `0.8[mm]` | Spacer thickness |
| `Lp` | `L/10` | Length of the inlet/outlet spacer sections (2D geometry) |
| `kappa_e` | `8.9e-12[m^2]` | electrode hydraulic permeability (2D flow) |
| `mu_w` | `1e-3[Pa*s]` | water viscosity (2D flow; no effect on the velocity in creeping flow) |

## Fitting

Fit these three to experimental data. They set the charge (`C`), charging rate (`Rc`) and charge efficiency (`mu_att_K`).

| Name | Default | Description |
|---|---|---|
| `C` | `20.01 [F/g]*mass` | Capacitance |
| `Rc` | `30[ohm]` | Circuit Resistance |
| `mu_att_K` | `1.5` | Note: mu_att_Cl=mu_att_K |

## Operation

| Name | Default | Description |
|---|---|---|
| `Vext_0` | `0.6[V]` |  |
| `c0` | `20 [mM]` |  |
| `volFlow` | `0.42e-3[L/min]` |  |
| `tMax` | `(tPer -2[s])` |  |
| `tSwitch` | `7500[s]` |  |
| `tPer` | `2*tSwitch` |  |

## Material and Solution

| Name | Default | Description |
|---|---|---|
| `sigma_ACC` | `106 [S/m]` | Rc is main resistance |
| `mass` | `1.42[g]` | Used in normalization only |
| `Mw` | `74.55 [g/mol]` | Used in normalization only |
| `ptot` | `0.7` |  |
| `pm` | `0.3` |  |
| `zK` | `1` |  |
| `zCl` | `-1` |  |
| `D_K` | `1.89e-9 [m^2/s]` |  |
| `D_Cl` | `1.98e-9[m^2/s]` |  |

## Constant Current (CC)

| Name | Default | Description |
|---|---|---|
| `iCC_0` | `C*Vext_0/tSwitch` | CC |
| `isCCdisch` | `1` | discharge CC instead of 0 V |
| `Vupper` | `Vext_0` | For implicit event |
| `Vlower` | `-0[V]` | For implicit event |

## Batch flow

| Name | Default | Description |
|---|---|---|
| `batchVol` | `20e-3[L]` | batch volume |

## Membrane

| Name | Default | Description |
|---|---|---|
| `Lmem` | `1 [um]` | membrane thickness |
| `P_Ca_mem` | `D_Ca/Lmem` | Ca permeance of the cathode membrane |

## Intercalation

| Name | Default | Description |
|---|---|---|
| `Dads` | `1e-15[cm^2/s]` | intercalation |
| `cads_init` | `cads_max*0.05` | intercalation |
| `cads_max` | `0.5*C*1[V]/F_const/vol/Lads*1[m]` | intercalation |
| `cref` | `cads_init` | intercalation |
| `Lads` | `100[nm]` | intercalation |
| `Eref` | `555 [mV]*0` | intercalation |
| `g` | `150[mV]` | intercalation |
| `Rint` | `0.2[ohm]` |  |

## FCDI

| Name | Default | Description |
|---|---|---|
| `volFlow_fcdi` | `volFlow/100*0` | fcdi, only in 1D |

## Flow through

| Name | Default | Description |
|---|---|---|
| `isFlowThrough` | `0` |  |

## Multi-ion

| Name | Default | Description |
|---|---|---|
| `mu_att_Ca` | `2` | multi-ion, only in 1D |
| `zCa` | `2` | multi-ion, only in 1D |
| `D_Ca` | `0.79e-9[m^2/s]` | multi-ion, only in 1D |
| `c0_Ca` | `c0` | multi-ion, only in 1D |
| `Dads_Ca` | `Dads` | intercalation |
| `E_Ca` | `0 [V]` | intercalation |
| `Eref_Ca` | `425[mV]-555[mV]` | intercalation |
| `g_Ca` | `90[mV]` | intercalation |
| `gavg` | `(g_Ca+g)/2` | intercalation |

## Pre-charge

| Name | Default | Description |
|---|---|---|
| `Vpre_cathode` | `0[V]` | precharge |
| `Vpre_anode` | `0[V]` | precharge |

## Numerical Control

Stabilization settings (K-controller for the adsorption balance, film resistance, intercalation stabilization). Change only if a simulation fails to converge. `Vstab` now only acts in the intercalation equations (bounds near a full or empty electrode); the double-layer reactions no longer contain a stabilization term.

| Name | Default | Description |
|---|---|---|
| `k_balance` | `0.5 [1/s]` |  |
| `R_k2` | `Rc/100` |  |
| `k_film` | `50` |  |
| `Vstab` | `Vext_0` |  |

## Internal

Derived quantities. Normally not edited.

| Name | Default | Description |
|---|---|---|
| `Cdl` | `2*C/vol` |  |
| `vol` | `te*W*L` |  |
| `tSmooth` | `2[s]` |  |
| `a` | `1e6[1/m]` | Dummy |
| `v0` | `volFlow/W/ts` |  |
| `pM` | `ptot-pm` |  |
| `V_T` | `25.69 [mV]` |  |
| `emK` | `exp(mu_att_K)*pm` |  |
| `emCl` | `emK` |  |
| `mu_att_Cl` | `log(emCl/pm)` |  |

