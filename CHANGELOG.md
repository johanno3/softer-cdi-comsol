# Changelog

## 2026-11: GitHub release

Changes relative to the original release on Mendeley Data (2023, doi:10.17632/twx7z52btv.1):

- **Fix: multi-ion FCDI Donnan balance.** In *Component 3 → Local Donnan/Micropore potential → Donnan 2 [enable with FCDI]*, a misplaced parenthesis put the Ca²⁺ macropore term outside the subtraction in the charge balance, so it was added instead of subtracted. Corrected to match *Donnan 1*. The error is present in the 2023 release and affects only 1D multi-ion simulations with FCDI enabled; results from that configuration made with the 2023 version should be re-checked.
- Saved in COMSOL 6.3 with compacted history and no stored solutions (smaller file).
- Added a Java export of the model (`model/SofTer.java`).
- Fixed label typos ("Continous" → "Continuous") and made the FCDI tags consistent.
- Added documentation: README, configuration guide, parameter table, citation file.
- Licensed under CC BY 4.0.
