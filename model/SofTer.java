/*
 * SofTer.java
 */

import com.comsol.model.*;
import com.comsol.model.util.*;

/** Model exported on Nov 30 2026, 11:59 by COMSOL 6.3.0.420. */
public class SofTer {

  public static Model run() {
    Model model = ModelUtil.create("Model");

    model.modelPath("C:\\Users\\nords\\Documents\\SofTer");

    model.label("SofTer_fix.mph");

    model.param().group().create("par2");
    model.param("par2").set("C", "20.01 [F/g]*mass", "Capacitance");
    model.param("par2").set("Rc", "30[ohm]", "Circuit Resistance");
    model.param("par2").set("mu_att_K", "1.5", "Note: mu_att_Cl=mu_att_K");
    model.param().group().create("par4");
    model.param("par4").set("Vext_0", "0.6[V]");
    model.param("par4").set("c0", "20 [mM]");
    model.param("par4").set("volFlow", "0.42e-3[L/min]");
    model.param("par4").set("tMax", "(tPer -2[s])");
    model.param("par4").set("tSwitch", "7500[s]");
    model.param("par4").set("tPer", "2*tSwitch");
    model.param().set("L", "100 [mm]");
    model.param().set("W", "20[mm]");
    model.param().set("te", "0.65[mm]");
    model.param().set("ts", "0.8[mm]");
    model.param().set("Lp", "L/10");
    model.param().group().create("par5");
    model.param("par5").set("sigma_ACC", "106 [S/m]", "Rc is main resistance");
    model.param("par5").set("mass", "1.42[g]", "Used in normalization only");
    model.param("par5").set("Mw", "74.55 [g/mol]", "Used in normalization only");
    model.param("par5").set("ptot", "0.7");
    model.param("par5").set("pm", "0.3");
    model.param("par5").set("zK", "1");
    model.param("par5").set("zCl", "-1");
    model.param("par5").set("D_K", "1.89e-9 [m^2/s]");
    model.param("par5").set("D_Cl", "1.98e-9[m^2/s]");
    model.param().group().create("par3");
    model.param("par3").set("Cdl", "2*C/vol");
    model.param("par3").set("vol", "te*W*L");
    model.param("par3").set("tSmooth", "2[s]");
    model.param("par3").set("a", "1e6[1/m]", "Dummy");
    model.param("par3").set("v0", "volFlow/W/ts");
    model.param("par3").set("pM", "ptot-pm");
    model.param("par3").set("V_T", "25.69 [mV]");
    model.param("par3").set("emK", "exp(mu_att_K)*pm");
    model.param("par3").set("emCl", "emK");
    model.param("par3").set("mu_att_Cl", "log(emCl/pm)");
    model.param("par3")
         .set("tStart", "-10000[s]  *(abs(Vpre_anode-Vpre_cathode)>0)*0 -1000[s]*0", "The -1000[s] helps stabilize intercalation simulations");
    model.param().group().create("par8");
    model.param("par8").set("k_balance", "0.5 [1/s]");
    model.param("par8").set("R_k2", "Rc/100");
    model.param("par8").set("k_film", "50");
    model.param("par8").set("Vstab", "Vext_0");
    model.param().group().create("par9");
    model.param("par9").set("mu_att_Ca", "2", "multi-ion, only in 1D");
    model.param("par9").set("zCa", "2", "multi-ion, only in 1D");
    model.param("par9").set("D_Ca", "0.79e-9[m^2/s]", "multi-ion, only in 1D");
    model.param("par9").set("c0_Ca", "c0", "multi-ion, only in 1D");
    model.param("par9").set("Dads_Ca", "Dads", "intercalation");
    model.param("par9").set("E_Ca", "0 [V]", "intercalation");
    model.param("par9").set("Eref_Ca", "425[mV]-555[mV]", "intercalation");
    model.param("par9").set("g_Ca", "90[mV]", "intercalation");
    model.param("par9").set("gavg", "(g_Ca+g)/2", "intercalation");
    model.param().group().create("par10");
    model.param("par10").set("Vpre_cathode", "0[V]", "precharge");
    model.param("par10").set("Vpre_anode", "0[V]", "precharge");
    model.param().group().create("par11");
    model.param("par11").set("Dads", "1e-15[cm^2/s]", "intercalation");
    model.param("par11").set("cads_init", "cads_max*0.05", "intercalation");
    model.param("par11").set("cads_max", "0.5*C*1[V]/F_const/vol/Lads*1[m]", "intercalation");
    model.param("par11").set("cref", "cads_init", "intercalation");
    model.param("par11").set("Lads", "100[nm]", "intercalation");
    model.param("par11").set("Eref", "555 [mV]*0", "intercalation");
    model.param("par11").set("g", "150[mV]", "intercalation");
    model.param("par11").set("Rint", "0.2[ohm]");
    model.param().group().create("par12");
    model.param("par12").set("iCC_0", "2*C*Vext_0/tSwitch", "CC");
    model.param("par12").set("isCCdisch", "1", "discharge CC instead of 0 V");
    model.param("par12").set("Vupper", "Vext_0", "For implicit event");
    model.param("par12").set("Vlower", "-0[V]", "For implicit event");
    model.param().group().create("par13");
    model.param("par13").set("Lmem", "1 [um]", "membrane thickness");
    model.param().group().create("par14");
    model.param("par14").set("batchVol", "20e-3[L]", "batch volume");
    model.param().group().create("par15");
    model.param("par15").set("volFlow_fcdi", "volFlow/100*0", "fcdi, only in 1D");
    model.param().group().create("par16");
    model.param("par16").set("isFlowThrough", "0");
    model.param("par2").label("Fitting ");
    model.param("par4").label("Operation ");
    model.param().label("Structure ");
    model.param("par5").label("Material and Solution");
    model.param("par3").label("Internal ");
    model.param("par8").label("Numerical Control");
    model.param("par9").label("Multi-ion");
    model.param("par10").label("Pre-charge");
    model.param("par11").label("Intercalation");
    model.param("par12").label("Constant Current (CC)");
    model.param("par13").label("Membrane");
    model.param("par14").label("Batch flow");
    model.param("par15").label("FCDI");
    model.param("par16").label("Flow through");

    model.component().create("comp1", true);

    model.component("comp1").geom().create("geom1", 2);

    model.component().create("xdim1", "ExtraDim");

    model.component("comp1").geom().create("geom2", 1);

    model.component().create("comp2", true);

    model.component("comp2").geom().create("geom3", 1);

    model.component().create("comp3", true);

    model.component("comp3").geom().create("geom4", 1);

    model.component("comp1").label("Component 1 [use with 2D]");
    model.component("xdim1").label("Intercalation Extra Dimension [optional]");
    model.component("comp2").label("Component 2 [use with 1D]");
    model.component("comp3").label("Component 3 [use with multi-ion]");

    model.result().table().create("tbl1", "Table");

    model.component("comp1").func().create("step1", "Step");
    model.component("comp1").func().create("step2", "Step");
    model.component("comp1").func().create("step3", "Step");
    model.component("comp2").func().create("step4", "Step");
    model.component("comp2").func().create("step5", "Step");
    model.component("comp3").func().create("step6", "Step");
    model.component("comp3").func().create("step7", "Step");
    model.component("comp3").func().create("step8", "Step");
    model.component("comp2").func().create("step9", "Step");
    model.component("comp1").func().create("step10", "Step");
    model.component("comp1").func("step1").label("voltage_ramp");
    model.component("comp1").func("step1").set("location", "tSmooth/2");
    model.component("comp1").func("step1").set("to", "Vext_0");
    model.component("comp1").func("step1").set("smooth", "tSmooth");
    model.component("comp1").func("step2").label("voltage_ramp 1");
    model.component("comp1").func("step2").set("location", "tSwitch+tSmooth/2");
    model.component("comp1").func("step2").set("to", "-Vext_0");
    model.component("comp1").func("step2").set("smooth", "tSmooth");
    model.component("comp1").func("step3").label("step_generic");
    model.component("comp1").func("step3").set("location", "tSmooth/2");
    model.component("comp1").func("step3").set("smooth", "tSmooth");
    model.component("comp2").func("step4").label("voltage_ramp");
    model.component("comp2").func("step4").set("funcname", "step1");
    model.component("comp2").func("step4").set("location", "tSmooth/2");
    model.component("comp2").func("step4").set("to", "Vext_0");
    model.component("comp2").func("step4").set("smooth", "tSmooth");
    model.component("comp2").func("step5").label("step_generic");
    model.component("comp2").func("step5").set("funcname", "step3");
    model.component("comp2").func("step5").set("location", "tSmooth/2");
    model.component("comp2").func("step5").set("smooth", "tSmooth");
    model.component("comp3").func("step6").label("voltage_ramp");
    model.component("comp3").func("step6").set("funcname", "step1");
    model.component("comp3").func("step6").set("location", "tSmooth/2");
    model.component("comp3").func("step6").set("to", "Vext_0");
    model.component("comp3").func("step6").set("smooth", "tSmooth");
    model.component("comp3").func("step7").label("step_generic");
    model.component("comp3").func("step7").set("funcname", "step3");
    model.component("comp3").func("step7").set("location", "tSmooth/2");
    model.component("comp3").func("step7").set("smooth", "tSmooth");
    model.component("comp3").func("step8").label("step_intercalation");
    model.component("comp3").func("step8").set("funcname", "step_int");
    model.component("comp3").func("step8").set("location", 0.001);
    model.component("comp3").func("step8").set("from", 1);
    model.component("comp3").func("step8").set("to", 0);
    model.component("comp3").func("step8").set("smooth", 0.002);
    model.component("comp2").func("step9").label("step_intercalation");
    model.component("comp2").func("step9").set("funcname", "step_int");
    model.component("comp2").func("step9").set("location", 0.001);
    model.component("comp2").func("step9").set("from", 1);
    model.component("comp2").func("step9").set("to", 0);
    model.component("comp2").func("step9").set("smooth", 0.003);
    model.component("comp1").func("step10").label("step_intercalation");
    model.component("comp1").func("step10").set("funcname", "step_int");
    model.component("comp1").func("step10").set("location", 0.001);
    model.component("comp1").func("step10").set("from", 1);
    model.component("comp1").func("step10").set("to", 0);
    model.component("comp1").func("step10").set("smooth", 0.002);

    model.component("comp1").mesh().create("mesh1");

    model.component("comp1").geom("geom2").model("xdim1");

    model.mesh().create("mesh2", "geom2");
    model.component("comp2").mesh().create("mesh3");
    model.component("comp3").mesh().create("mesh4");

    model.component("comp1").geom("geom1").create("r1", "Rectangle");
    model.component("comp1").geom("geom1").feature("r1").label("electrode_bottom");
    model.component("comp1").geom("geom1").feature("r1").set("size", new String[]{"L", "te"});
    model.component("comp1").geom("geom1").create("r2", "Rectangle");
    model.component("comp1").geom("geom1").feature("r2").label("spacer");
    model.component("comp1").geom("geom1").feature("r2").set("size", new String[]{"L", "ts"});
    model.component("comp1").geom("geom1").feature("r2").set("pos", new String[]{"0", "te"});
    model.component("comp1").geom("geom1").create("r3", "Rectangle");
    model.component("comp1").geom("geom1").feature("r3").label("electrode_top 1");
    model.component("comp1").geom("geom1").feature("r3").set("size", new String[]{"L", "te"});
    model.component("comp1").geom("geom1").feature("r3").set("pos", new String[]{"0", "te+ts"});
    model.component("comp1").geom("geom1").create("r4", "Rectangle");
    model.component("comp1").geom("geom1").feature("r4").label("pipe_in");
    model.component("comp1").geom("geom1").feature("r4").set("size", new String[]{"Lp", "ts"});
    model.component("comp1").geom("geom1").feature("r4").set("pos", new String[]{"-Lp", "te"});
    model.component("comp1").geom("geom1").create("r5", "Rectangle");
    model.component("comp1").geom("geom1").feature("r5").label("pipe_out");
    model.component("comp1").geom("geom1").feature("r5").set("size", new String[]{"Lp", "ts"});
    model.component("comp1").geom("geom1").feature("r5").set("pos", new String[]{"L", "te"});
    model.component("comp1").geom("geom1").run();
    model.component("comp1").geom("geom1").run("fin");
    model.geom("geom2").create("i1", "Interval");
    model.geom("geom2").feature("i1").set("coord", new String[]{"0", "Lads"});
    model.geom("geom2").run();
    model.component("comp2").geom("geom3").create("i1", "Interval");
    model.component("comp2").geom("geom3").feature("i1").set("coord", new String[]{"0", "te", "te+ts", "te+ts+te"});
    model.component("comp2").geom("geom3").run();
    model.component("comp3").geom("geom4").label("Geometry 3");
    model.component("comp3").geom("geom4").create("i1", "Interval");
    model.component("comp3").geom("geom4").feature("i1").set("coord", new String[]{"0", "te", "te+ts", "te+ts+te"});
    model.component("comp3").geom("geom4").run();

    model.extraDim().create("pa1", "PointsToAttach");
    model.extraDim().create("xdintop2", "Integration");
    model.extraDim().create("xdintop1", "Integration");
    model.extraDim().create("ad1", "AttachDimensions");
    model.extraDim().create("ad2", "AttachDimensions");
    model.extraDim().create("ad3", "AttachDimensions");
    model.extraDim("xdintop2").selection().geom("geom2", 0);
    model.extraDim("xdintop2").selection().set(1);
    model.extraDim("xdintop1").selection().set(1);
    model.component("comp1").extraDim("ad2").selection().geom("geom3", 1);
    model.component("comp2").extraDim("ad2").selection().set(3);
    model.component("comp1").extraDim("ad3").selection().geom("geom4", 1);
    model.component("comp3").extraDim("ad3").selection().set(3);

    model.component("comp1").variable().create("var6");
    model.component("comp1").variable("var6").set("e_K", "-(cads_K-cK*emK*exp(-zK*pd/V_T))");
    model.component("comp1").variable("var6").set("e_Cl", "-(cads_Cl-cCl*emCl*exp(-zCl*pd/V_T))");
    model.component("comp1").variable("var6").set("R_eK", "-k_balance*e_K");
    model.component("comp1").variable("var6").set("R_eCl", "-k_balance*e_Cl");
    model.component("comp1").variable("var6").selection().geom("geom1", 2);
    model.component("comp1").variable("var6").selection().set(2, 4);
    model.component("comp1").variable().create("var7");
    model.component("comp1").variable("var7").set("cads_surf", "xdim1.xdsurfop(cads)[mol/m^3]");
    model.component("comp1").variable("var7")
         .set("cads_average", "xdim1.xdintopDomain(cads[mol/m^3])/xdim1.xdintopDomain(1)");
    model.component("comp1").variable("var7").set("soc_average", "cads_average/cads_max");
    model.component("comp1").variable("var7").set("theta_P", "cads[mol/m^3]/cads_max");
    model.component("comp1").variable("var7").set("particle_diffusive_flux", "-Dads*d(cads[mol/m^3],x1)");
    model.component("comp1").variable("var7").set("soc", "cads_surf/cads_max");
    model.component("comp2").variable().create("var8");
    model.component("comp2").variable("var8").set("R_eK", "-k_balance*e_K");
    model.component("comp2").variable("var8").set("R_eCl", "-k_balance*e_Cl");
    model.component("comp2").variable("var8").set("e_K", "-(cads_K-cK*emK*exp(-zK*pd/V_T))");
    model.component("comp2").variable("var8").set("e_Cl", "-(cads_Cl-cCl*emCl*exp(-zCl*pd/V_T))");
    model.component("comp3").variable().create("var9");
    model.component("comp3").variable("var9").set("emCa", "exp(mu_att_Ca)*(ptot-pM)");
    model.component("comp3").variable("var9").set("R_eK", "-k_balance*e_K");
    model.component("comp3").variable("var9").set("R_eCl", "-k_balance*e_Cl");
    model.component("comp3").variable("var9").set("e_K", "-(cads_K-cK*emK*exp(-zK*pd/V_T))");
    model.component("comp3").variable("var9").set("e_Cl", "-(cads_Cl-cCl*emCl*exp(-zCl*pd/V_T))");
    model.component("comp3").variable("var9").set("R_eCa", "-k_balance*e_Ca");
    model.component("comp3").variable("var9").set("e_Ca", "-(cads_Ca-cCa*emCa*exp(-zCa*pd/V_T))");
    model.component("comp3").variable("var9")
         .set("mu_att_Cl", "1/(zK*c0_K+zCa*c0_Ca)*(zK*c0_K*mu_att_K+zCa*c0_Ca*mu_att_Ca)", "(-1/zCl)*(zK*mu_att_K+zCa*mu_att_Ca)");
    model.component("comp3").variable("var9").set("emCl", "exp(mu_att_Cl)*(ptot-pM)");
    model.component("comp3").variable("var9").set("c0_K", "c0");
    model.component("comp3").variable("var9").set("c0_Cl", "(-zK*c0_K-zCa*c0_Ca)/zCl");
    model.component("comp3").variable("var9").set("c_in", "0");
    model.component("comp2").variable().create("var10");
    model.component("comp2").variable("var10").set("cads_surf", "xdim1.xdsurfop(cads)[mol/m^3]");
    model.component("comp2").variable("var10")
         .set("cads_average", "xdim1.xdintopDomain(cads[mol/m^3])/xdim1.xdintopDomain(1)");
    model.component("comp2").variable("var10").set("soc_average", "cads_average/cads_max");
    model.component("comp2").variable("var10").set("theta_P", "cads[mol/m^3]/cads_max");
    model.component("comp2").variable("var10").set("particle_diffusive_flux", "-Dads*d(cads[mol/m^3],x1)");
    model.component("comp2").variable("var10").set("soc", "cads_surf/cads_max");
    model.component("comp3").variable().create("var11");
    model.component("comp3").variable("var11").set("cads_surf_K", "xdim1.xdsurfop(cads_int_K)[mol/m^3]");
    model.component("comp3").variable("var11").set("cads_surf_Ca", "xdim1.xdsurfop(cads_int_Ca)[mol/m^3]");
    model.component("comp3").variable("var11").set("cads_surf", "cads_surf_Ca+cads_surf_K");
    model.component("comp3").variable("var11")
         .set("cads_average_K", "xdim1.xdintopDomain(cads_int_K[mol/m^3])/xdim1.xdintopDomain(1)");
    model.component("comp3").variable("var11")
         .set("cads_average_Ca", "xdim1.xdintopDomain(cads_int_Ca[mol/m^3])/xdim1.xdintopDomain(1)");
    model.component("comp3").variable("var11").set("cads_average", "cads_average_K+cads_average_Ca");
    model.component("comp3").variable("var11").set("soc", "soc_K+soc_Ca");
    model.component("comp3").variable("var11").set("soc_average_K", "zK*cads_int_K[mol/m^3]/cads_max");
    model.component("comp3").variable("var11").set("soc_average_Ca", "zCa*cads_int_Ca[mol/m^3]/cads_max");
    model.component("comp3").variable("var11").set("particle_diffusive_flux_K", "-Dads_K*d(cads_int_K[mol/m^3],x1)");
    model.component("comp3").variable("var11")
         .set("particle_diffusive_flux_Ca", "-Dads_Ca*d(cads_int_Ca[mol/m^3],x1)");
    model.component("comp3").variable("var11").set("Dads_K", "Dads");
    model.component("comp3").variable("var11").set("soc_init", "cads_init*(zK+zCa) /cads_max");
    model.component("comp3").variable("var11").set("soc_K", "cads_surf_K*zK/cads_max");
    model.component("comp3").variable("var11").set("soc_Ca", "cads_surf_Ca*zCa/cads_max");

    model.component("comp2").view("view3").tag("view31");
    model.view("view2").tag("view3");
    model.component("comp3").view("view4").tag("view41");
    model.component("comp2").view("view31").tag("view4");
    model.component("comp3").view("view41").tag("view5");
    model.component("comp1").view().create("view2", "geom1");

    model.component("comp1").material().create("mat1", "Common");
    model.component("comp1").material().create("mat2", "Common");
    model.component("comp1").material().create("mat3", "Common");
    model.component("comp2").material().create("mat4", "Common");
    model.component("comp2").material().create("mat5", "Common");
    model.component("comp2").material().create("mat6", "Common");
    model.component("comp3").material().create("mat7", "Common");
    model.component("comp3").material().create("mat8", "Common");
    model.component("comp3").material().create("mat9", "Common");
    model.component("comp2").material().create("mat10", "Common");
    model.component("comp1").material("mat1").propertyGroup()
         .create("ElectrolyteConductivity", "ElectrolyteConductivity", "Electrolyte conductivity");
    model.component("comp1").material("mat2").selection().set(1, 3, 5);
    model.component("comp1").material("mat2").info().create("Composition");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("k_liquid_2", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("alpha_liquid_2", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("C_liquid_2", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("HC_liquid_2", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("VP_liquid_2", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("rho_liquid_2", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("TD_liquid_2", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("eta_liquid_1", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("def").func().create("SurfF", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup()
         .create("ThermalExpansion", "ThermalExpansion", "Thermal expansion");
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion").func()
         .create("dL_liquid_2", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion").func()
         .create("CTE_liquid_2", "Piecewise");
    model.component("comp1").material("mat2").propertyGroup()
         .create("ElectrolyteConductivity", "ElectrolyteConductivity", "Electrolyte conductivity");
    model.component("comp1").material("mat3").selection().geom("geom1", 1);
    model.component("comp1").material("mat3").selection().set(7, 9);
    model.component("comp1").material("mat3").propertyGroup()
         .create("ElectrolyteConductivity", "ElectrolyteConductivity", "Electrolyte conductivity");
    model.component("comp2").material("mat5").selection().set(2);
    model.component("comp2").material("mat5").info().create("Composition");
    model.component("comp2").material("mat5").propertyGroup("def").func().create("k_liquid_2", "Piecewise");
    model.component("comp2").material("mat5").propertyGroup("def").func().create("alpha_liquid_2", "Piecewise");
    model.component("comp2").material("mat5").propertyGroup("def").func().create("C_liquid_2", "Piecewise");
    model.component("comp2").material("mat5").propertyGroup("def").func().create("HC_liquid_2", "Piecewise");
    model.component("comp2").material("mat5").propertyGroup("def").func().create("VP_liquid_2", "Piecewise");
    model.component("comp2").material("mat5").propertyGroup("def").func().create("rho_liquid_2", "Piecewise");
    model.component("comp2").material("mat5").propertyGroup("def").func().create("TD_liquid_2", "Piecewise");
    model.component("comp2").material("mat5").propertyGroup("def").func().create("eta_liquid_1", "Piecewise");
    model.component("comp2").material("mat5").propertyGroup("def").func().create("SurfF", "Piecewise");
    model.component("comp2").material("mat5").propertyGroup()
         .create("ThermalExpansion", "ThermalExpansion", "Thermal expansion");
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion").func()
         .create("dL_liquid_2", "Piecewise");
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion").func()
         .create("CTE_liquid_2", "Piecewise");
    model.component("comp2").material("mat6").selection().geom("geom3", 0);
    model.component("comp2").material("mat6").selection().set(2, 3);
    model.component("comp2").material("mat6").propertyGroup()
         .create("ElectrolyteConductivity", "ElectrolyteConductivity", "Electrolyte conductivity");
    model.component("comp3").material("mat8").selection().set(2);
    model.component("comp3").material("mat8").info().create("Composition");
    model.component("comp3").material("mat8").propertyGroup("def").func().create("k_liquid_2", "Piecewise");
    model.component("comp3").material("mat8").propertyGroup("def").func().create("alpha_liquid_2", "Piecewise");
    model.component("comp3").material("mat8").propertyGroup("def").func().create("C_liquid_2", "Piecewise");
    model.component("comp3").material("mat8").propertyGroup("def").func().create("HC_liquid_2", "Piecewise");
    model.component("comp3").material("mat8").propertyGroup("def").func().create("VP_liquid_2", "Piecewise");
    model.component("comp3").material("mat8").propertyGroup("def").func().create("rho_liquid_2", "Piecewise");
    model.component("comp3").material("mat8").propertyGroup("def").func().create("TD_liquid_2", "Piecewise");
    model.component("comp3").material("mat8").propertyGroup("def").func().create("eta_liquid_1", "Piecewise");
    model.component("comp3").material("mat8").propertyGroup("def").func().create("SurfF", "Piecewise");
    model.component("comp3").material("mat8").propertyGroup()
         .create("ThermalExpansion", "ThermalExpansion", "Thermal expansion");
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion").func()
         .create("dL_liquid_2", "Piecewise");
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion").func()
         .create("CTE_liquid_2", "Piecewise");
    model.component("comp3").material("mat9").selection().geom("geom4", 0);
    model.component("comp3").material("mat9").selection().set(2, 3);
    model.component("comp3").material("mat9").propertyGroup()
         .create("ElectrolyteConductivity", "ElectrolyteConductivity", "Electrolyte conductivity");
    model.component("comp2").material("mat10").propertyGroup()
         .create("ElectrodePotential", "ElectrodePotential", "Equilibrium potential");

    model.component("comp1").physics().create("br", "Brinkman", "geom1");
    model.component("comp1").physics("br").create("porous1", "PorousMedium", 2);
    model.component("comp1").physics("br").create("inl1", "InletBoundary", 1);
    model.component("comp1").physics("br").feature("inl1").selection().set(1, 6);
    model.component("comp1").physics("br").create("out1", "OutletBoundary", 1);
    model.component("comp1").physics("br").feature("out1").selection().set(12, 16);
    model.component("comp1").physics("br").create("fp1", "FluidProperties", 2);
    model.component("comp1").physics("br").feature("fp1").selection().set(1, 3, 5);
    model.component("comp1").physics().create("tcd", "TertiaryCurrentDistributionNernstPlanck", "geom1");
    model.component("comp1").physics("tcd").field("concentration").field("cK");
    model.component("comp1").physics("tcd").field("concentration").component(new String[]{"cK", "cCl"});
    model.component("comp1").physics("tcd").field("electricpotentialionicphase").field("phil2");
    model.component("comp1").physics("tcd").field("electricpotential").field("phis2");
    model.component("comp1").physics("tcd").create("pce1", "PorousElectrode", 2);
    model.component("comp1").physics("tcd").feature("pce1").selection().set(2, 4);
    model.component("comp1").physics("tcd").feature("pce1").create("per2", "PorousElectrodeReaction", 2);
    model.component("comp1").physics("tcd").feature("pce1").feature("per2").selection().set(1, 3, 4, 5);
    model.component("comp1").physics("tcd").feature("pce1").create("per3", "PorousElectrodeReaction", 2);
    model.component("comp1").physics("tcd").feature("pce1").feature("per3").selection().set(1, 2, 3, 5);
    model.component("comp1").physics("tcd").feature("pce1").create("per6", "PorousElectrodeReaction", 2);
    model.component("comp1").physics("tcd").feature("pce1").feature("per6").selection().set(1, 2, 3, 5);
    model.component("comp1").physics("tcd").create("pot1", "ElectricPotential", 1);
    model.component("comp1").physics("tcd").feature("pot1").selection().set(10);
    model.component("comp1").physics("tcd").create("pot2", "ElectricPotential", 1);
    model.component("comp1").physics("tcd").feature("pot2").selection().set(5);
    model.component("comp1").physics("tcd").create("in1", "Inflow", 1);
    model.component("comp1").physics("tcd").feature("in1").selection().set(1);
    model.component("comp1").physics("tcd").create("out1", "Outflow", 1);
    model.component("comp1").physics("tcd").feature("out1").selection().set(16);
    model.component("comp1").physics("tcd").create("reac1", "Reactions", 2);
    model.component("comp1").physics("tcd").feature("reac1").selection().set(2, 4);
    model.component("comp1").physics("tcd").create("reac2", "Reactions", 2);
    model.component("comp1").physics("tcd").feature("reac2").selection().set(4);
    model.component("comp1").physics("tcd").create("weak3", "WeakContribution", 2);
    model.component("comp1").physics("tcd").feature("weak3").selection().set(2);

    model.extraDim("pa1").selection("point").set(1);
    model.extraDim("xdintop2").label("Extra Dimension Surface Integral");
    model.extraDim("xdintop2").set("opname", "xdsurfop");
    model.extraDim("xdintop1").label("Extra Dimension Domain Integral");
    model.extraDim("xdintop1").set("opname", "xdintopDomain");
    model.component("comp1").extraDim("ad1").set("extradim", new String[]{"xdim1"});
    model.component("comp2").extraDim("ad2").set("extradim", new String[]{"xdim1"});
    model.component("comp3").extraDim("ad3").set("extradim", new String[]{"xdim1"});

    model.component("comp1").physics("tcd").feature("weak3").selection().extraDim("ad1");
    model.component("comp1").physics("tcd").feature("weak3").selection().extraDimSel("geom2").all();
    model.component("comp1").physics("tcd").feature("weak3").create("aux1", "AuxiliaryField", 2);
    model.component("comp1").physics("tcd").feature("weak3").feature("aux1").set("fieldVariableName", "cads");
    model.component("comp1").physics("tcd").create("weak4", "WeakContribution", 2);
    model.component("comp1").physics("tcd").feature("weak4").selection().set(2);
    model.component("comp1").physics("tcd").feature("weak4").selection().extraDim("ad1");
    model.component("comp1").physics("tcd").feature("weak4").selection().extraDimSel("geom2").geom("geom2", 0);
    model.component("comp1").physics("tcd").feature("weak4").selection().extraDimSel("geom2").set(1);
    model.component("comp1").physics("tcd").create("tel1", "ThinElectrolyteLayer", 1);
    model.component("comp1").physics("tcd").feature("tel1").selection().set(9);
    model.component("comp1").physics("tcd").create("tel2", "ThinElectrolyteLayer", 1);
    model.component("comp1").physics("tcd").feature("tel2").selection().set(7);
    model.component("comp1").physics().create("Veff", "GlobalEquations", "geom1");
    model.component("comp1").physics("Veff").identifier("Veff");
    model.component("comp1").physics("Veff").feature("ge1").set("DependentVariableQuantity", "none");
    model.component("comp1").physics("Veff").feature("ge1").set("CustomDependentVariableUnit", "V");
    model.component("comp1").physics("Veff").create("ge2", "GlobalEquations", -1);
    model.component("comp1").physics("Veff").feature("ge2").set("DependentVariableQuantity", "none");
    model.component("comp1").physics("Veff").feature("ge2").set("CustomDependentVariableUnit", "V");
    model.component("comp1").physics().create("ge", "GlobalEquations", "geom1");
    model.component("comp1").physics("ge").feature("ge1").set("DependentVariableQuantity", "none");
    model.component("comp1").physics("ge").feature("ge1").set("CustomDependentVariableUnit", "mM");
    model.component("comp1").physics("ge").create("ge2", "GlobalEquations", -1);
    model.component("comp1").physics("ge").feature("ge2").set("DependentVariableQuantity", "none");
    model.component("comp1").physics("ge").feature("ge2").set("CustomDependentVariableUnit", "mM");
    model.component("comp1").physics().create("ev", "Events", "geom1");
    model.component("comp1").physics("ev").create("ds1", "DiscreteStates", -1);
    model.component("comp1").physics("ev").create("expl1", "ExplicitEvent", -1);
    model.component("comp1").physics("ev").create("expl2", "ExplicitEvent", -1);
    model.component("comp1").physics("ev").create("impl1", "ImplicitEvent", -1);
    model.component("comp1").physics("ev").create("impl2", "ImplicitEvent", -1);

    return model;
  }

  public static Model run2(Model model) {
    model.component("comp1").physics("ev").create("is1", "IndicatorStates", -1);
    model.component("comp1").physics().create("dode", "DomainODE", "geom1");
    model.component("comp1").physics("dode").field("dimensionless").component(new String[]{"cads_K", "cads_Cl"});
    model.component("comp1").physics("dode").prop("Units").set("DependentVariableQuantity", "none");
    model.component("comp1").physics("dode").prop("Units").set("CustomDependentVariableUnit", "mM");
    model.component("comp1").physics("dode").selection().set(2, 4);
    model.component("comp1").physics().create("dode3", "DomainODE", "geom1");
    model.component("comp1").physics("dode3").identifier("dode3");
    model.component("comp1").physics("dode3").field("dimensionless").field("u4");
    model.component("comp1").physics("dode3").field("dimensionless").component(new String[]{"pd", "pm"});
    model.component("comp1").physics("dode3").prop("Units").set("DependentVariableQuantity", "none");
    model.component("comp1").physics("dode3").prop("Units").set("CustomDependentVariableUnit", "V");
    model.component("comp1").physics("dode3").selection().set(2, 4);
    model.component("comp1").physics().create("ge2", "GlobalEquations", "geom1");
    model.component("comp1").physics("ge2").feature("ge1").set("DependentVariableQuantity", "none");
    model.component("comp1").physics("ge2").feature("ge1").set("CustomDependentVariableUnit", "mg/g");
    model.component("comp1").physics("ge2").create("ge2", "GlobalEquations", -1);
    model.component("comp1").physics("ge2").feature("ge2").set("DependentVariableQuantity", "none");
    model.component("comp1").physics("ge2").feature("ge2").set("CustomDependentVariableUnit", "C/g");
    model.component("comp2").physics().create("tcd2", "TertiaryCurrentDistributionNernstPlanck", "geom3");
    model.component("comp2").physics("tcd2").field("concentration").field("cK");
    model.component("comp2").physics("tcd2").field("concentration").component(new String[]{"cK", "cCl"});
    model.component("comp2").physics("tcd2").create("pce1", "PorousElectrode", 1);
    model.component("comp2").physics("tcd2").feature("pce1").selection().set(1, 3);
    model.component("comp2").physics("tcd2").feature("pce1").create("per2", "PorousElectrodeReaction", 1);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per2").selection().set(1, 2);
    model.component("comp2").physics("tcd2").feature("pce1").create("per3", "PorousElectrodeReaction", 1);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per3").selection().set(2, 3);
    model.component("comp2").physics("tcd2").feature("pce1").create("per4", "PorousElectrodeReaction", 1);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per4").selection().set(3);
    model.component("comp2").physics("tcd2").feature("pce1").create("pdl1", "PorousMatrixDoubleLayerCapacitance", 1);
    model.component("comp2").physics("tcd2").feature("pce1").create("per5", "PorousElectrodeReaction", 1);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per5").selection().set(1, 2);
    model.component("comp2").physics("tcd2").feature("pce1").create("per6", "PorousElectrodeReaction", 1);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per6").selection().set(2, 3);
    model.component("comp2").physics("tcd2").create("pot1", "ElectricPotential", 0);
    model.component("comp2").physics("tcd2").feature("pot1").selection().set(1);
    model.component("comp2").physics("tcd2").create("pot2", "ElectricPotential", 0);
    model.component("comp2").physics("tcd2").feature("pot2").selection().set(4);
    model.component("comp2").physics("tcd2").create("tel1", "ThinElectrolyteLayer", 0);
    model.component("comp2").physics("tcd2").feature("tel1").selection().set(2);
    model.component("comp2").physics("tcd2").create("tel2", "ThinElectrolyteLayer", 0);
    model.component("comp2").physics("tcd2").feature("tel2").selection().set(3);
    model.component("comp2").physics("tcd2").create("reac2", "Reactions", 1);
    model.component("comp2").physics("tcd2").feature("reac2").selection().set(1, 3);
    model.component("comp2").physics("tcd2").create("reac3", "Reactions", 1);
    model.component("comp2").physics("tcd2").feature("reac3").selection().set(1);
    model.component("comp2").physics("tcd2").create("weak2", "WeakContribution", 1);
    model.component("comp2").physics("tcd2").feature("weak2").selection().set(3);
    model.component("comp2").physics("tcd2").feature("weak2").selection().extraDim("ad2");
    model.component("comp2").physics("tcd2").feature("weak2").selection().extraDimSel("geom2").all();
    model.component("comp2").physics("tcd2").feature("weak2").create("aux1", "AuxiliaryField", 1);
    model.component("comp2").physics("tcd2").feature("weak2").feature("aux1").set("fieldVariableName", "cads");
    model.component("comp2").physics("tcd2").create("weak1", "WeakContribution", 1);
    model.component("comp2").physics("tcd2").feature("weak1").selection().set(3);
    model.component("comp2").physics("tcd2").feature("weak1").selection().extraDim("ad2");
    model.component("comp2").physics("tcd2").feature("weak1").selection().extraDimSel("geom2").geom("geom2", 0);
    model.component("comp2").physics("tcd2").feature("weak1").selection().extraDimSel("geom2").set(2);
    model.component("comp2").physics("tcd2").create("reac1", "Reactions", 1);
    model.component("comp2").physics("tcd2").feature("reac1").selection().set(2);
    model.component("comp2").physics("tcd2").create("in1", "Inflow", 0);
    model.component("comp2").physics("tcd2").feature("in1").selection().set(1);
    model.component("comp2").physics("tcd2").create("out1", "Outflow", 0);
    model.component("comp2").physics("tcd2").feature("out1").selection().set(4);
    model.component("comp2").physics().create("dode2", "DomainODE", "geom3");
    model.component("comp2").physics("dode2").field("dimensionless").field("u5");
    model.component("comp2").physics("dode2").field("dimensionless").component(new String[]{"cads_K", "cads_Cl"});
    model.component("comp2").physics("dode2").prop("Units").set("DependentVariableQuantity", "none");
    model.component("comp2").physics("dode2").prop("Units").set("CustomDependentVariableUnit", "mM");
    model.component("comp2").physics("dode2").selection().set(1, 3);
    model.component("comp2").physics("dode2").create("dode2", "DistributedODE", 1);
    model.component("comp2").physics("dode2").feature("dode2").selection().all();
    model.component("comp2").physics().create("dode4", "DomainODE", "geom3");
    model.component("comp2").physics("dode4").field("dimensionless").field("u6");
    model.component("comp2").physics("dode4").field("dimensionless").component(new String[]{"pd", "pm"});
    model.component("comp2").physics("dode4").prop("Units").set("DependentVariableQuantity", "none");
    model.component("comp2").physics("dode4").prop("Units").set("CustomDependentVariableUnit", "V");
    model.component("comp2").physics("dode4").selection().set(1, 3);
    model.component("comp2").physics("dode4").create("dode2", "DistributedODE", 1);
    model.component("comp2").physics("dode4").feature("dode2").selection().all();
    model.component("comp2").physics().create("ge3", "GlobalEquations", "geom3");
    model.component("comp2").physics("ge3").feature("ge1").set("DependentVariableQuantity", "none");
    model.component("comp2").physics("ge3").feature("ge1").set("CustomDependentVariableUnit", "V");
    model.component("comp2").physics("ge3").feature("ge1").set("fieldName", "ODE7");
    model.component("comp2").physics("ge3").create("ge2", "GlobalEquations", -1);
    model.component("comp2").physics("ge3").feature("ge2").set("DependentVariableQuantity", "none");
    model.component("comp2").physics("ge3").feature("ge2").set("CustomDependentVariableUnit", "V");
    model.component("comp2").physics("ge3").feature("ge2").set("fieldName", "ODE8");
    model.component("comp2").physics().create("ge4", "GlobalEquations", "geom3");
    model.component("comp2").physics("ge4").feature("ge1").set("DependentVariableQuantity", "none");
    model.component("comp2").physics("ge4").feature("ge1").set("CustomDependentVariableUnit", "mM");
    model.component("comp2").physics("ge4").feature("ge1").set("fieldName", "ODE9");
    model.component("comp2").physics("ge4").create("ge2", "GlobalEquations", -1);
    model.component("comp2").physics("ge4").feature("ge2").set("DependentVariableQuantity", "none");
    model.component("comp2").physics("ge4").feature("ge2").set("CustomDependentVariableUnit", "mM");
    model.component("comp2").physics("ge4").feature("ge2").set("fieldName", "ODE10");
    model.component("comp2").physics().create("ev2", "Events", "geom3");
    model.component("comp2").physics("ev2").create("ds1", "DiscreteStates", -1);
    model.component("comp2").physics("ev2").create("expl1", "ExplicitEvent", -1);
    model.component("comp2").physics("ev2").create("expl2", "ExplicitEvent", -1);
    model.component("comp2").physics("ev2").create("impl1", "ImplicitEvent", -1);
    model.component("comp2").physics("ev2").create("impl2", "ImplicitEvent", -1);
    model.component("comp2").physics("ev2").create("is1", "IndicatorStates", -1);
    model.component("comp2").physics().create("ge5", "GlobalEquations", "geom3");
    model.component("comp2").physics("ge5").feature("ge1").set("DependentVariableQuantity", "none");
    model.component("comp2").physics("ge5").feature("ge1").set("CustomDependentVariableUnit", "mg/g");
    model.component("comp2").physics("ge5").feature("ge1").set("fieldName", "ODE11");
    model.component("comp2").physics("ge5").create("ge2", "GlobalEquations", -1);
    model.component("comp2").physics("ge5").feature("ge2").set("DependentVariableQuantity", "none");
    model.component("comp2").physics("ge5").feature("ge2").set("CustomDependentVariableUnit", "C/g");
    model.component("comp2").physics("ge5").feature("ge2").set("fieldName", "ODE12");
    model.component("comp3").physics().create("tcd3", "TertiaryCurrentDistributionNernstPlanck", "geom4");
    model.component("comp3").physics("tcd3").field("concentration").field("cK");
    model.component("comp3").physics("tcd3").field("concentration").component(new String[]{"cK", "cCl", "cCa"});
    model.component("comp3").physics("tcd3").field("electricpotentialionicphase").field("phil");
    model.component("comp3").physics("tcd3").field("electricpotential").field("phis");
    model.component("comp3").physics("tcd3").create("pce1", "PorousElectrode", 1);
    model.component("comp3").physics("tcd3").feature("pce1").selection().set(1, 3);
    model.component("comp3").physics("tcd3").feature("pce1").create("per2", "PorousElectrodeReaction", 1);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2").selection().set(1, 2);
    model.component("comp3").physics("tcd3").feature("pce1").create("per3", "PorousElectrodeReaction", 1);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3").selection().set(2, 3);
    model.component("comp3").physics("tcd3").feature("pce1").create("per4", "PorousElectrodeReaction", 1);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per4").selection().set(2, 3);
    model.component("comp3").physics("tcd3").feature("pce1").create("per5", "PorousElectrodeReaction", 1);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per5").selection().set(2, 3);
    model.component("comp3").physics("tcd3").create("pot1", "ElectricPotential", 0);
    model.component("comp3").physics("tcd3").feature("pot1").selection().set(1);
    model.component("comp3").physics("tcd3").create("pot2", "ElectricPotential", 0);
    model.component("comp3").physics("tcd3").feature("pot2").selection().set(4);
    model.component("comp3").physics("tcd3").create("reac1", "Reactions", 1);
    model.component("comp3").physics("tcd3").feature("reac1").selection().set(2);
    model.component("comp3").physics("tcd3").create("tel1", "ThinElectrolyteLayer", 0);
    model.component("comp3").physics("tcd3").feature("tel1").selection().set(2);
    model.component("comp3").physics("tcd3").create("tel2", "ThinElectrolyteLayer", 0);
    model.component("comp3").physics("tcd3").feature("tel2").selection().set(3);
    model.component("comp3").physics("tcd3").create("reac2", "Reactions", 1);
    model.component("comp3").physics("tcd3").feature("reac2").selection().set(1, 3);
    model.component("comp3").physics("tcd3").create("reac3", "Reactions", 1);
    model.component("comp3").physics("tcd3").feature("reac3").selection().set(1);
    model.component("comp3").physics("tcd3").create("weak3", "WeakContribution", 1);
    model.component("comp3").physics("tcd3").feature("weak3").selection().set(3);
    model.component("comp3").physics("tcd3").feature("weak3").selection().extraDim("ad3");
    model.component("comp3").physics("tcd3").feature("weak3").selection().extraDimSel("geom2").all();
    model.component("comp3").physics("tcd3").feature("weak3").create("aux1", "AuxiliaryField", 1);
    model.component("comp3").physics("tcd3").feature("weak3").feature("aux1").set("fieldVariableName", "cads_int_K");
    model.component("comp3").physics("tcd3").create("weak4", "WeakContribution", 1);
    model.component("comp3").physics("tcd3").feature("weak4").selection().set(3);
    model.component("comp3").physics("tcd3").feature("weak4").selection().extraDim("ad3");
    model.component("comp3").physics("tcd3").feature("weak4").selection().extraDimSel("geom2").all();
    model.component("comp3").physics("tcd3").feature("weak4").create("aux1", "AuxiliaryField", 1);
    model.component("comp3").physics("tcd3").feature("weak4").feature("aux1")
         .set("fieldVariableName", "cads_int_Ca");
    model.component("comp3").physics("tcd3").create("weak1", "WeakContribution", 1);
    model.component("comp3").physics("tcd3").feature("weak1").selection().set(3);
    model.component("comp3").physics("tcd3").feature("weak1").selection().extraDim("ad3");
    model.component("comp3").physics("tcd3").feature("weak1").selection().extraDimSel("geom2").geom("geom2", 0);
    model.component("comp3").physics("tcd3").feature("weak1").selection().extraDimSel("geom2").set(1);
    model.component("comp3").physics("tcd3").create("weak2", "WeakContribution", 1);
    model.component("comp3").physics("tcd3").feature("weak2").selection().set(3);
    model.component("comp3").physics("tcd3").feature("weak2").selection().extraDim("ad3");
    model.component("comp3").physics("tcd3").feature("weak2").selection().extraDimSel("geom2").geom("geom2", 0);
    model.component("comp3").physics("tcd3").feature("weak2").selection().extraDimSel("geom2").set(1);
    model.component("comp3").physics("tcd3").create("in1", "Inflow", 0);
    model.component("comp3").physics("tcd3").feature("in1").selection().set(1);
    model.component("comp3").physics("tcd3").create("out1", "Outflow", 0);
    model.component("comp3").physics("tcd3").feature("out1").selection().set(4);
    model.component("comp3").physics().create("dode5", "DomainODE", "geom4");
    model.component("comp3").physics("dode5").field("dimensionless").field("u5");
    model.component("comp3").physics("dode5").field("dimensionless")
         .component(new String[]{"cads_K", "cads_Cl", "cads_Ca"});
    model.component("comp3").physics("dode5").prop("Units").set("DependentVariableQuantity", "none");
    model.component("comp3").physics("dode5").prop("Units").set("CustomDependentVariableUnit", "mM");
    model.component("comp3").physics("dode5").selection().set(1, 3);
    model.component("comp3").physics("dode5").create("dode2", "DistributedODE", 1);
    model.component("comp3").physics("dode5").feature("dode2").selection().all();
    model.component("comp3").physics().create("dode6", "DomainODE", "geom4");
    model.component("comp3").physics("dode6").field("dimensionless").field("u6");
    model.component("comp3").physics("dode6").field("dimensionless").component(new String[]{"pd", "pm"});
    model.component("comp3").physics("dode6").prop("Units").set("DependentVariableQuantity", "none");
    model.component("comp3").physics("dode6").prop("Units").set("CustomDependentVariableUnit", "V");
    model.component("comp3").physics("dode6").selection().set(1, 3);
    model.component("comp3").physics("dode6").create("dode2", "DistributedODE", 1);
    model.component("comp3").physics("dode6").feature("dode2").selection().all();
    model.component("comp3").physics().create("ge6", "GlobalEquations", "geom4");
    model.component("comp3").physics("ge6").feature("ge1").set("DependentVariableQuantity", "none");
    model.component("comp3").physics("ge6").feature("ge1").set("CustomDependentVariableUnit", "V");
    model.component("comp3").physics("ge6").feature("ge1").set("fieldName", "ODE13");
    model.component("comp3").physics("ge6").create("ge2", "GlobalEquations", -1);
    model.component("comp3").physics("ge6").feature("ge2").set("DependentVariableQuantity", "none");
    model.component("comp3").physics("ge6").feature("ge2").set("CustomDependentVariableUnit", "V");
    model.component("comp3").physics("ge6").feature("ge2").set("fieldName", "ODE14");
    model.component("comp3").physics().create("ge7", "GlobalEquations", "geom4");
    model.component("comp3").physics("ge7").feature("ge1").set("DependentVariableQuantity", "none");
    model.component("comp3").physics("ge7").feature("ge1").set("CustomDependentVariableUnit", "mM");
    model.component("comp3").physics("ge7").feature("ge1").set("fieldName", "ODE15");
    model.component("comp3").physics("ge7").create("ge2", "GlobalEquations", -1);
    model.component("comp3").physics("ge7").feature("ge2").set("DependentVariableQuantity", "none");
    model.component("comp3").physics("ge7").feature("ge2").set("CustomDependentVariableUnit", "mM");
    model.component("comp3").physics("ge7").feature("ge2").set("fieldName", "ODE16");
    model.component("comp3").physics().create("ev3", "Events", "geom4");
    model.component("comp3").physics("ev3").create("ds1", "DiscreteStates", -1);
    model.component("comp3").physics("ev3").create("expl1", "ExplicitEvent", -1);
    model.component("comp3").physics("ev3").create("expl2", "ExplicitEvent", -1);
    model.component("comp3").physics("ev3").create("impl1", "ImplicitEvent", -1);
    model.component("comp3").physics("ev3").create("impl2", "ImplicitEvent", -1);
    model.component("comp3").physics("ev3").create("is1", "IndicatorStates", -1);
    model.component("comp3").physics().create("ge8", "GlobalEquations", "geom4");
    model.component("comp3").physics("ge8").feature("ge1").set("DependentVariableQuantity", "none");
    model.component("comp3").physics("ge8").feature("ge1").set("CustomDependentVariableUnit", "mg/g");
    model.component("comp3").physics("ge8").feature("ge1").set("fieldName", "ODE17");
    model.component("comp3").physics("ge8").create("ge2", "GlobalEquations", -1);
    model.component("comp3").physics("ge8").feature("ge2").set("DependentVariableQuantity", "none");
    model.component("comp3").physics("ge8").feature("ge2").set("CustomDependentVariableUnit", "C/g");
    model.component("comp3").physics("ge8").feature("ge2").set("fieldName", "ODE18");
    model.component("comp3").physics("ge8").create("ge3", "GlobalEquations", -1);
    model.component("comp3").physics("ge8").feature("ge3").set("DependentVariableQuantity", "none");
    model.component("comp3").physics("ge8").feature("ge3").set("CustomDependentVariableUnit", "mg/g");
    model.component("comp3").physics("ge8").feature("ge3").set("fieldName", "ODE19");

    model.component("comp1").multiphysics().create("rfd1", "ReactingFlowDS", 2);

    model.component("comp1").mesh("mesh1").create("size1", "Size");
    model.component("comp1").mesh("mesh1").create("cr1", "CornerRefinement");
    model.component("comp1").mesh("mesh1").create("ftri2", "FreeTri");
    model.component("comp1").mesh("mesh1").create("ftri1", "FreeTri");
    model.component("comp1").mesh("mesh1").create("bl1", "BndLayer");
    model.component("comp1").mesh("mesh1").create("ref1", "Refine");
    model.component("comp1").mesh("mesh1").feature("size1").selection().geom("geom1", 1);
    model.component("comp1").mesh("mesh1").feature("size1").selection().set(2, 3, 5, 7, 9, 10, 13, 15);
    model.component("comp1").mesh("mesh1").feature("ftri2").selection().geom("geom1", 2);
    model.component("comp1").mesh("mesh1").feature("ftri2").create("size1", "Size");
    model.component("comp1").mesh("mesh1").feature("ftri2").feature("size1").selection().geom("geom1", 2);
    model.component("comp1").mesh("mesh1").feature("ftri1").create("size1", "Size");
    model.component("comp1").mesh("mesh1").feature("bl1").selection().geom("geom1", 2);
    model.component("comp1").mesh("mesh1").feature("bl1").selection().set(1, 2, 3, 4, 5);
    model.component("comp1").mesh("mesh1").feature("bl1").create("blp1", "BndLayerProp");
    model.component("comp1").mesh("mesh1").feature("bl1").feature("blp1").selection().set(2, 3, 5, 7, 9, 10, 13, 15);
    model.component("comp1").mesh("mesh1").feature("ref1").selection().geom("geom1", 1);
    model.component("comp1").mesh("mesh1").feature("ref1").selection().set(4, 8);
    model.component("comp2").mesh("mesh3").create("size1", "Size");
    model.component("comp2").mesh("mesh3").create("edg1", "Edge");
    model.component("comp2").mesh("mesh3").feature("size1").selection().geom("geom3", 1);
    model.component("comp2").mesh("mesh3").feature("size1").selection().set(1, 3);
    model.component("comp3").mesh("mesh4").create("size1", "Size");
    model.component("comp3").mesh("mesh4").create("edg1", "Edge");
    model.component("comp3").mesh("mesh4").feature("size1").selection().geom("geom4", 1);
    model.component("comp3").mesh("mesh4").feature("size1").selection().set(1, 3);

    model.component("comp2").probe().create("dom3", "Domain");
    model.component("comp2").probe().create("dom4", "Domain");
    model.component("comp2").probe().create("var2", "GlobalVariable");
    model.component("comp2").probe().create("dom12", "Domain");
    model.component("comp2").probe().create("point4", "Point");
    model.component("comp1").probe().create("bnd1", "Boundary");
    model.component("comp1").probe().create("dom1", "Domain");
    model.component("comp1").probe().create("var1", "GlobalVariable");
    model.component("comp1").probe().create("dom2", "Domain");
    model.component("comp3").probe().create("dom6", "Domain");
    model.component("comp3").probe().create("var3", "GlobalVariable");
    model.component("comp3").probe().create("dom5", "Domain");
    model.component("comp3").probe().create("dom7", "Domain");
    model.component("comp3").probe().create("dom8", "Domain");
    model.component("comp3").probe().create("dom13", "Domain");
    model.component("comp3").probe().create("dom14", "Domain");
    model.component("comp3").probe().create("dom15", "Domain");
    model.component("comp3").probe().create("point1", "Point");
    model.component("comp3").probe().create("point2", "Point");
    model.component("comp3").probe().create("point3", "Point");
    model.component("comp2").probe("dom3").selection().set(2);
    model.component("comp2").probe("dom4").selection().set(1);
    model.component("comp2").probe("dom12").selection().set(3);
    model.component("comp2").probe("point4").selection().set(4);
    model.component("comp1").probe("bnd1").selection().set(16);
    model.component("comp1").probe("dom1").selection().set(4);
    model.component("comp1").probe("dom2").selection().set(2);
    model.component("comp3").probe("dom6").selection().set(1);
    model.component("comp3").probe("dom5").selection().set(2);
    model.component("comp3").probe("dom7").selection().set(2);
    model.component("comp3").probe("dom8").selection().set(2);
    model.component("comp3").probe("dom13").selection().set(3);
    model.component("comp3").probe("dom14").selection().set(3);
    model.component("comp3").probe("dom15").selection().set(3);
    model.component("comp3").probe("point1").selection().set(4);
    model.component("comp3").probe("point2").selection().set(4);
    model.component("comp3").probe("point3").selection().set(4);

    model.result().table("tbl1").label("Probe Table 1");

    model.component("comp1").variable("var6").label("Variables 1");
    model.component("comp1").variable("var7").active(false);
    model.component("comp1").variable("var7").label("Intercalation Variables [enable with intercalation]");
    model.component("comp3").variable("var9").label("Variables 8");
    model.component("comp2").variable("var10").active(false);
    model.component("comp2").variable("var10").label("Variables intercalation [enable with intercalation]");
    model.component("comp3").variable("var11").label("Variables intercalation [enable with intercalation]");

    model.component("comp1").view("view1").axis().set("xmin", -7.601901888847351E-4);
    model.component("comp1").view("view1").axis().set("xmax", 0.001810021698474884);
    model.component("comp1").view("view1").axis().set("ymin", -3.55976982973516E-4);
    model.component("comp1").view("view1").axis().set("ymax", 9.956369176506996E-4);
    model.component("comp1").view("view2").label("View 2");
    model.component("comp1").view("view2").set("showmaterial", true);
    model.component("comp1").view("view2").axis().set("xmin", -0.012726846151053905);
    model.component("comp1").view("view2").axis().set("xmax", 0.11327313631772995);
    model.component("comp1").view("view2").axis().set("ymin", -6.765648722648621E-4);
    model.component("comp1").view("view2").axis().set("ymax", 0.003025685204192996);
    model.component("comp1").view("view2").axis().set("viewscaletype", "automatic");
    model.view("view3").label("View 3");
    model.view("view3").axis().set("xmin", -1.5091927707544528E-7);
    model.view("view3").axis().set("xmax", 1.5515847735514399E-6);
    model.component("comp2").view("view4").label("View 4");
    model.component("comp2").view("view4").axis().set("xmin", -1.050001010298729E-4);
    model.component("comp2").view("view4").axis().set("xmax", 0.002205000026151538);
    model.component("comp3").view("view5").axis().set("xmin", -1.050001010298729E-4);
    model.component("comp3").view("view5").axis().set("xmax", 0.002205000026151538);

    model.component("comp1").material("mat1").label("ACC electrode");
    model.component("comp1").material("mat1").set("family", "carbonforged");
    model.component("comp1").material("mat1").propertyGroup("def").set("porosity", "pM");
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("hydraulicpermeability", new String[]{"8.9e-12", "0", "0", "0", "8.9e-12", "0", "0", "0", "8.9e-12"});
    model.component("comp1").material("mat1").propertyGroup("def")
         .set("electricconductivity", new String[]{"sigma_ACC", "0", "0", "0", "sigma_ACC", "0", "0", "0", "sigma_ACC"});
    model.component("comp1").material("mat1").propertyGroup("ElectrolyteConductivity")
         .set("sigmal", new String[]{"cond", "0", "0", "0", "cond", "0", "0", "0", "cond"});
    model.component("comp1").material("mat2").label("H2O (water) [liquid]");
    model.component("comp1").material("mat2").set("family", "water");
    model.component("comp1").material("mat2")
         .set("info", new String[][]{{"Composition", "", "11.2 H, 88.8 O (wt%) or 66.7 H, 33.3 O (at%), MW = 18.02 g/mol"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("k_liquid_2").label("Piecewise 3");
    model.component("comp1").material("mat2").propertyGroup("def").func("k_liquid_2").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("k_liquid_2")
         .set("pieces", new String[][]{{"275.0", "370.0", "-0.9003748+0.008387698*T^1-1.118205E-5*T^2"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("alpha_liquid_2").label("Piecewise 1.1");
    model.component("comp1").material("mat2").propertyGroup("def").func("alpha_liquid_2").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("alpha_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "0.01032507-7.62815E-5*T^1+1.412474E-7*T^2"}, {"283.0", "373.0", "-0.002464185+1.947611E-5*T^1-5.049672E-8*T^2+4.616995E-11*T^3"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("C_liquid_2").label("Piecewise 2");
    model.component("comp1").material("mat2").propertyGroup("def").func("C_liquid_2").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("C_liquid_2")
         .set("pieces", new String[][]{{"293.0", "373.0", "4035.84079+0.492312034*T^1"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("HC_liquid_2").label("Piecewise 3.1");
    model.component("comp1").material("mat2").propertyGroup("def").func("HC_liquid_2").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("HC_liquid_2")
         .set("pieces", new String[][]{{"293.0", "373.0", "72.6451184+0.00886161577*T^1"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("VP_liquid_2").label("Piecewise 4");
    model.component("comp1").material("mat2").propertyGroup("def").func("VP_liquid_2").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("VP_liquid_2")
         .set("pieces", new String[][]{{"280.0", "600.0", "(exp((-2.00512183e+03/T-5.56570000e-01*log10(T)+9.89879000e+00-1.11169009e+07/T^3)*log(10.0)))*1.33320000e+02"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("rho_liquid_2").label("Piecewise 5");
    model.component("comp1").material("mat2").propertyGroup("def").func("rho_liquid_2").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("rho_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "972.7584+0.2084*T^1-4.0E-4*T^2"}, {"283.0", "373.0", "345.28+5.749816*T^1-0.0157244*T^2+1.264375E-5*T^3"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("TD_liquid_2").label("Piecewise 6");
    model.component("comp1").material("mat2").propertyGroup("def").func("TD_liquid_2").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("TD_liquid_2")
         .set("pieces", new String[][]{{"273.0", "333.0", "8.04E-8+2.0E-10*T^1"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("eta_liquid_1").label("Piecewise 7");
    model.component("comp1").material("mat2").propertyGroup("def").func("eta_liquid_1").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("eta_liquid_1")
         .set("pieces", new String[][]{{"265.0", "293.0", "5.948859-0.08236196*T^1+4.287142E-4*T^2-9.938045E-7*T^3+8.65316E-10*T^4"}, {"293.0", "353.0", "0.410191-0.004753985*T^1+2.079795E-5*T^2-4.061698E-8*T^3+2.983925E-11*T^4"}, {"353.0", "423.0", "0.03625638-3.265463E-4*T^1+1.127139E-6*T^2-1.75363E-9*T^3+1.033976E-12*T^4"}});
    model.component("comp1").material("mat2").propertyGroup("def").func("SurfF").label("Piecewise 8");
    model.component("comp1").material("mat2").propertyGroup("def").func("SurfF").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("def").func("SurfF")
         .set("pieces", new String[][]{{"274.0", "568.0", "0.07739832+2.071003E-4*T^1-1.23147E-6*T^2+2.344068E-9*T^3-3.033107E-12*T^4+1.758716E-15*T^5"}, {"568.0", "647.0", "-109.3735+0.9291756*T^1-0.003154159*T^2+5.351438E-6*T^3-4.539449E-9*T^4+1.540327E-12*T^5"}});
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("thermalconductivity", new String[]{"k_liquid_2(T[1/K])[W/(m*K)]", "0", "0", "0", "k_liquid_2(T[1/K])[W/(m*K)]", "0", "0", "0", "k_liquid_2(T[1/K])[W/(m*K)]"});

    return model;
  }

  public static Model run3(Model model) {
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"(alpha_liquid_2(T[1/K])[1/K]+(Tempref-293[K])*if(abs(T-Tempref)>1e-3,(alpha_liquid_2(T[1/K])[1/K]-alpha_liquid_2(Tempref[1/K])[1/K])/(T-Tempref),d(alpha_liquid_2(T[1/K])[1/K],T)))/(1+alpha_liquid_2(Tempref[1/K])[1/K]*(Tempref-293[K]))", "0", "0", "0", "(alpha_liquid_2(T[1/K])[1/K]+(Tempref-293[K])*if(abs(T-Tempref)>1e-3,(alpha_liquid_2(T[1/K])[1/K]-alpha_liquid_2(Tempref[1/K])[1/K])/(T-Tempref),d(alpha_liquid_2(T[1/K])[1/K],T)))/(1+alpha_liquid_2(Tempref[1/K])[1/K]*(Tempref-293[K]))", "0", "0", "0", "(alpha_liquid_2(T[1/K])[1/K]+(Tempref-293[K])*if(abs(T-Tempref)>1e-3,(alpha_liquid_2(T[1/K])[1/K]-alpha_liquid_2(Tempref[1/K])[1/K])/(T-Tempref),d(alpha_liquid_2(T[1/K])[1/K],T)))/(1+alpha_liquid_2(Tempref[1/K])[1/K]*(Tempref-293[K]))"});
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("heatcapacity", "C_liquid_2(T[1/K])[J/(kg*K)]");
    model.component("comp1").material("mat2").propertyGroup("def").set("HC", "HC_liquid_2(T[1/K])[J/(mol*K)]");
    model.component("comp1").material("mat2").propertyGroup("def").set("VP", "VP_liquid_2(T[1/K])[Pa]");
    model.component("comp1").material("mat2").propertyGroup("def").set("density", "rho_liquid_2(T[1/K])[kg/m^3]");
    model.component("comp1").material("mat2").propertyGroup("def").set("TD", "TD_liquid_2(T[1/K])[m^2/s]");
    model.component("comp1").material("mat2").propertyGroup("def")
         .set("dynamicviscosity", "eta_liquid_1(T[1/K])[Pa*s]");
    model.component("comp1").material("mat2").propertyGroup("def").set("SurfF", "SurfF(T[1/K])[N/m]");
    model.component("comp1").material("mat2").propertyGroup("def").addInput("temperature");
    model.component("comp1").material("mat2").propertyGroup("def").addInput("strainreferencetemperature");
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion").info("category")
         .body("Solid_mechanics/");
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion").func("dL_liquid_2")
         .label("Piecewise");
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion").func("dL_liquid_2").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion").func("dL_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "0.008486158-6.947021E-5*T^1+1.333373E-7*T^2"}, {"283.0", "373.0", "0.232446637-0.002030447*T^1+5.510259E-6*T^2-4.395999E-9*T^3"}});
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion").func("CTE_liquid_2")
         .label("Piecewise 1");
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion").func("CTE_liquid_2").set("arg", "T");
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion").func("CTE_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "-6.947321E-5+2.666746E-7*T^1"}, {"283.0", "293.0", "-0.01363715+8.893977E-5*T^1-1.43925E-7*T^2"}, {"293.0", "373.0", "-0.00203045+1.102052E-5*T^1-1.3188E-8*T^2"}});
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion")
         .set("alphatan", new String[]{"CTE_liquid_2(T[1/K])[1/K]", "0", "0", "0", "CTE_liquid_2(T[1/K])[1/K]", "0", "0", "0", "CTE_liquid_2(T[1/K])[1/K]"});
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion")
         .set("dL", new String[]{"(dL_liquid_2(T[1/K])-dL_liquid_2(Tempref[1/K]))/(1+dL_liquid_2(Tempref[1/K]))", "0", "0", "0", "(dL_liquid_2(T[1/K])-dL_liquid_2(Tempref[1/K]))/(1+dL_liquid_2(Tempref[1/K]))", "0", "0", "0", "(dL_liquid_2(T[1/K])-dL_liquid_2(Tempref[1/K]))/(1+dL_liquid_2(Tempref[1/K]))"});
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion").addInput("temperature");
    model.component("comp1").material("mat2").propertyGroup("ThermalExpansion")
         .addInput("strainreferencetemperature");
    model.component("comp1").material("mat2").propertyGroup("ElectrolyteConductivity")
         .set("sigmal", new String[]{"cond", "0", "0", "0", "cond", "0", "0", "0", "cond"});
    model.component("comp1").material("mat3").label("Membrane");
    model.component("comp1").material("mat3").propertyGroup("ElectrolyteConductivity")
         .set("sigmal", new String[]{"2/R_const/295[K]*F_const^2*max(D_K*cK,D_Cl*cCl)", "0", "0", "0", "2/R_const/295[K]*F_const^2*max(D_K*cK,D_Cl*cCl)", "0", "0", "0", "2/R_const/295[K]*F_const^2*max(D_K*cK,D_Cl*cCl)"});
    model.component("comp2").material("mat4").label("ACC Electrode");
    model.component("comp2").material("mat4").propertyGroup("def")
         .set("electricconductivity", new String[]{"sigma_ACC", "0", "0", "0", "sigma_ACC", "0", "0", "0", "sigma_ACC"});
    model.component("comp2").material("mat5").label("H2O (water) [liquid]");
    model.component("comp2").material("mat5")
         .set("info", new String[][]{{"Composition", "", "11.19 H, 88.81 O (wt%) or 66.67 H, 33.33 O (at%), MW = 18.02 g/mol"}});
    model.component("comp2").material("mat5").propertyGroup("def").func("k_liquid_2").label("Piecewise 3");
    model.component("comp2").material("mat5").propertyGroup("def").func("k_liquid_2").set("arg", "T");
    model.component("comp2").material("mat5").propertyGroup("def").func("k_liquid_2")
         .set("pieces", new String[][]{{"275.0", "370.0", "-0.9003748+0.008387698*T^1-1.118205E-5*T^2"}});
    model.component("comp2").material("mat5").propertyGroup("def").func("alpha_liquid_2").label("Piecewise 1.1");
    model.component("comp2").material("mat5").propertyGroup("def").func("alpha_liquid_2").set("arg", "T");
    model.component("comp2").material("mat5").propertyGroup("def").func("alpha_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "0.01032507-7.62815E-5*T^1+1.412474E-7*T^2"}, {"283.0", "373.0", "-0.002464185+1.947611E-5*T^1-5.049672E-8*T^2+4.616995E-11*T^3"}});
    model.component("comp2").material("mat5").propertyGroup("def").func("C_liquid_2").label("Piecewise 2");
    model.component("comp2").material("mat5").propertyGroup("def").func("C_liquid_2").set("arg", "T");
    model.component("comp2").material("mat5").propertyGroup("def").func("C_liquid_2")
         .set("pieces", new String[][]{{"293.0", "373.0", "4035.84079+0.492312034*T^1"}});
    model.component("comp2").material("mat5").propertyGroup("def").func("HC_liquid_2").label("Piecewise 3.1");
    model.component("comp2").material("mat5").propertyGroup("def").func("HC_liquid_2").set("arg", "T");
    model.component("comp2").material("mat5").propertyGroup("def").func("HC_liquid_2")
         .set("pieces", new String[][]{{"293.0", "373.0", "72.6451184+0.00886161577*T^1"}});
    model.component("comp2").material("mat5").propertyGroup("def").func("VP_liquid_2").label("Piecewise 4");
    model.component("comp2").material("mat5").propertyGroup("def").func("VP_liquid_2").set("arg", "T");
    model.component("comp2").material("mat5").propertyGroup("def").func("VP_liquid_2")
         .set("pieces", new String[][]{{"280.0", "600.0", "(exp((-2.00512183e+03/T-5.56570000e-01*log10(T)+9.89879000e+00-1.11169009e+07/T^3)*log(10.0)))*1.33320000e+02"}});
    model.component("comp2").material("mat5").propertyGroup("def").func("rho_liquid_2").label("Piecewise 5");
    model.component("comp2").material("mat5").propertyGroup("def").func("rho_liquid_2").set("arg", "T");
    model.component("comp2").material("mat5").propertyGroup("def").func("rho_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "972.7584+0.2084*T^1-4.0E-4*T^2"}, {"283.0", "373.0", "345.28+5.749816*T^1-0.0157244*T^2+1.264375E-5*T^3"}});
    model.component("comp2").material("mat5").propertyGroup("def").func("TD_liquid_2").label("Piecewise 6");
    model.component("comp2").material("mat5").propertyGroup("def").func("TD_liquid_2").set("arg", "T");
    model.component("comp2").material("mat5").propertyGroup("def").func("TD_liquid_2")
         .set("pieces", new String[][]{{"273.0", "333.0", "8.04E-8+2.0E-10*T^1"}});
    model.component("comp2").material("mat5").propertyGroup("def").func("eta_liquid_1").label("Piecewise 7");
    model.component("comp2").material("mat5").propertyGroup("def").func("eta_liquid_1").set("arg", "T");
    model.component("comp2").material("mat5").propertyGroup("def").func("eta_liquid_1")
         .set("pieces", new String[][]{{"265.0", "293.0", "5.948859-0.08236196*T^1+4.287142E-4*T^2-9.938045E-7*T^3+8.65316E-10*T^4"}, {"293.0", "353.0", "0.410191-0.004753985*T^1+2.079795E-5*T^2-4.061698E-8*T^3+2.983925E-11*T^4"}, {"353.0", "423.0", "0.03625638-3.265463E-4*T^1+1.127139E-6*T^2-1.75363E-9*T^3+1.033976E-12*T^4"}});
    model.component("comp2").material("mat5").propertyGroup("def").func("SurfF").label("Piecewise 8");
    model.component("comp2").material("mat5").propertyGroup("def").func("SurfF").set("arg", "T");
    model.component("comp2").material("mat5").propertyGroup("def").func("SurfF")
         .set("pieces", new String[][]{{"274.0", "568.0", "0.07739832+2.071003E-4*T^1-1.23147E-6*T^2+2.344068E-9*T^3-3.033107E-12*T^4+1.758716E-15*T^5"}, {"568.0", "647.0", "-109.3735+0.9291756*T^1-0.003154159*T^2+5.351438E-6*T^3-4.539449E-9*T^4+1.540327E-12*T^5"}});
    model.component("comp2").material("mat5").propertyGroup("def")
         .set("thermalconductivity", new String[]{"k_liquid_2(T[1/K])[W/(m*K)]", "0", "0", "0", "k_liquid_2(T[1/K])[W/(m*K)]", "0", "0", "0", "k_liquid_2(T[1/K])[W/(m*K)]"});
    model.component("comp2").material("mat5").propertyGroup("def")
         .setPropertyInfo("thermalconductivity", "Reference: M.L.V. Ramires, C.A. Nieto de Castro, Y. Nagasaka, A. Nagashima, M.J. Assaei and W.A. Wakeham, Journal of Physical and Chemical Reference Data, v24, No. 3, p1377 (1995) available online at https://srd.nist.gov/jpcrdreprint/1.555963.pdf\nNote: 1% error");
    model.component("comp2").material("mat5").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"(alpha_liquid_2(T[1/K])[1/K]+(Tempref-293[K])*if(abs(T-Tempref)>1e-3,(alpha_liquid_2(T[1/K])[1/K]-alpha_liquid_2(Tempref[1/K])[1/K])/(T-Tempref),d(alpha_liquid_2(T[1/K])[1/K],T)))/(1+alpha_liquid_2(Tempref[1/K])[1/K]*(Tempref-293[K]))", "0", "0", "0", "(alpha_liquid_2(T[1/K])[1/K]+(Tempref-293[K])*if(abs(T-Tempref)>1e-3,(alpha_liquid_2(T[1/K])[1/K]-alpha_liquid_2(Tempref[1/K])[1/K])/(T-Tempref),d(alpha_liquid_2(T[1/K])[1/K],T)))/(1+alpha_liquid_2(Tempref[1/K])[1/K]*(Tempref-293[K]))", "0", "0", "0", "(alpha_liquid_2(T[1/K])[1/K]+(Tempref-293[K])*if(abs(T-Tempref)>1e-3,(alpha_liquid_2(T[1/K])[1/K]-alpha_liquid_2(Tempref[1/K])[1/K])/(T-Tempref),d(alpha_liquid_2(T[1/K])[1/K],T)))/(1+alpha_liquid_2(Tempref[1/K])[1/K]*(Tempref-293[K]))"});
    model.component("comp2").material("mat5").propertyGroup("def")
         .setPropertyInfo("thermalexpansioncoefficient", "Reference: CRC Handbook of Chemistry and Physics, 79th edition, Editor D.R. Lide p6-3 (1998)\nNote: the reference temperature is 20C (293K), calculated from the density\nReference temperature: 293.00[K]");
    model.component("comp2").material("mat5").propertyGroup("def")
         .set("heatcapacity", "C_liquid_2(T[1/K])[J/(kg*K)]");
    model.component("comp2").material("mat5").propertyGroup("def")
         .setPropertyInfo("heatcapacity", "Reference: L.B. Pankratz, US Bureau of Mines Bulletin 672 (1982)");
    model.component("comp2").material("mat5").propertyGroup("def").set("HC", "HC_liquid_2(T[1/K])[J/(mol*K)]");
    model.component("comp2").material("mat5").propertyGroup("def")
         .setPropertyInfo("HC", "Reference: L.B. Pankratz, US Bureau of Mines Bulletin 672 (1982)");
    model.component("comp2").material("mat5").propertyGroup("def").set("VP", "VP_liquid_2(T[1/K])[Pa]");
    model.component("comp2").material("mat5").propertyGroup("def")
         .setPropertyInfo("VP", "Reference: K.N. Marsh, Recommended Reference Materials for the Realization of Physicochemical Properties, Blackwell Publications, Oxford (1987)");
    model.component("comp2").material("mat5").propertyGroup("def").set("density", "rho_liquid_2(T[1/K])[kg/m^3]");
    model.component("comp2").material("mat5").propertyGroup("def")
         .setPropertyInfo("density", "Reference: CRC Handbook of Chemistry and Physics, 79th edition, Editor D.R. Lide p6-3 (1998)");
    model.component("comp2").material("mat5").propertyGroup("def").set("TD", "TD_liquid_2(T[1/K])[m^2/s]");
    model.component("comp2").material("mat5").propertyGroup("def")
         .setPropertyInfo("TD", "Reference: D.W. James, Journal of Materials Science, v3, p540 (1968)\nNote: triple distilled, de-ionized water, 5.3% error");
    model.component("comp2").material("mat5").propertyGroup("def")
         .set("dynamicviscosity", "eta_liquid_1(T[1/K])[Pa*s]");
    model.component("comp2").material("mat5").propertyGroup("def")
         .setPropertyInfo("dynamicviscosity", "Reference: J. Kestin, M. Sokolov and W.A. Wakeham, Journal of Physical and Chemical Reference Data, v7, No. 3, p941 (1978) available online at https://srd.nist.gov/jpcrdreprint/1.555581.pdf");
    model.component("comp2").material("mat5").propertyGroup("def").set("SurfF", "SurfF(T[1/K])[N/m]");
    model.component("comp2").material("mat5").propertyGroup("def")
         .setPropertyInfo("SurfF", "Reference: N.B. Vargaftik, B.N. Volkov, L.D. Voljak, Journal of Physical and Chemical Reference Data, v12, No. 3, p817 (1983) available online at https://srd.nist.gov/jpcrdreprint/1.555688.pdf\nNote: in H2O vapor");
    model.component("comp2").material("mat5").propertyGroup("def").addInput("temperature");
    model.component("comp2").material("mat5").propertyGroup("def").addInput("strainreferencetemperature");
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion").info("category")
         .body("Solid_mechanics/");
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion").func("dL_liquid_2")
         .label("Piecewise");
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion").func("dL_liquid_2").set("arg", "T");
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion").func("dL_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "0.008486158-6.947021E-5*T^1+1.333373E-7*T^2"}, {"283.0", "373.0", "0.232446637-0.002030447*T^1+5.510259E-6*T^2-4.395999E-9*T^3"}});
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion").func("CTE_liquid_2")
         .label("Piecewise 1");
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion").func("CTE_liquid_2").set("arg", "T");
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion").func("CTE_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "-6.947321E-5+2.666746E-7*T^1"}, {"283.0", "293.0", "-0.01363715+8.893977E-5*T^1-1.43925E-7*T^2"}, {"293.0", "373.0", "-0.00203045+1.102052E-5*T^1-1.3188E-8*T^2"}});
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion")
         .set("alphatan", new String[]{"CTE_liquid_2(T[1/K])[1/K]", "0", "0", "0", "CTE_liquid_2(T[1/K])[1/K]", "0", "0", "0", "CTE_liquid_2(T[1/K])[1/K]"});
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion")
         .setPropertyInfo("alphatan", "Reference: CRC Handbook of Chemistry and Physics, 79th edition, Editor D.R. Lide p6-3 (1998)\nNote: calculated from the density");
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion")
         .set("dL", new String[]{"(dL_liquid_2(T[1/K])-dL_liquid_2(Tempref[1/K]))/(1+dL_liquid_2(Tempref[1/K]))", "0", "0", "0", "(dL_liquid_2(T[1/K])-dL_liquid_2(Tempref[1/K]))/(1+dL_liquid_2(Tempref[1/K]))", "0", "0", "0", "(dL_liquid_2(T[1/K])-dL_liquid_2(Tempref[1/K]))/(1+dL_liquid_2(Tempref[1/K]))"});
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion")
         .setPropertyInfo("dL", "Reference: CRC Handbook of Chemistry and Physics, 79th edition, Editor D.R. Lide p6-3 (1998)\nNote: the reference temperature is 20C (293K), calculated from the density\nReference temperature: 293.00[K]");
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion").addInput("temperature");
    model.component("comp2").material("mat5").propertyGroup("ThermalExpansion")
         .addInput("strainreferencetemperature");
    model.component("comp2").material("mat6").label("Membrane");
    model.component("comp2").material("mat6").propertyGroup("ElectrolyteConductivity")
         .set("sigmal", new String[]{"2/R_const/295[K]*F_const^2*max(D_K*cK,D_Cl*cCl)", "0", "0", "0", "2/R_const/295[K]*F_const^2*max(D_K*cK,D_Cl*cCl)", "0", "0", "0", "2/R_const/295[K]*F_const^2*max(D_K*cK,D_Cl*cCl)"});
    model.component("comp3").material("mat7").label("ACC Electrode");
    model.component("comp3").material("mat7").propertyGroup("def")
         .set("electricconductivity", new String[]{"sigma_ACC", "0", "0", "0", "sigma_ACC", "0", "0", "0", "sigma_ACC"});
    model.component("comp3").material("mat8").label("H2O (water) [liquid]");
    model.component("comp3").material("mat8")
         .set("info", new String[][]{{"Composition", "", "11.19 H, 88.81 O (wt%) or 66.67 H, 33.33 O (at%), MW = 18.02 g/mol"}});
    model.component("comp3").material("mat8").propertyGroup("def").func("k_liquid_2").label("Piecewise 3");
    model.component("comp3").material("mat8").propertyGroup("def").func("k_liquid_2").set("arg", "T");
    model.component("comp3").material("mat8").propertyGroup("def").func("k_liquid_2")
         .set("pieces", new String[][]{{"275.0", "370.0", "-0.9003748+0.008387698*T^1-1.118205E-5*T^2"}});
    model.component("comp3").material("mat8").propertyGroup("def").func("alpha_liquid_2").label("Piecewise 1.1");
    model.component("comp3").material("mat8").propertyGroup("def").func("alpha_liquid_2").set("arg", "T");
    model.component("comp3").material("mat8").propertyGroup("def").func("alpha_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "0.01032507-7.62815E-5*T^1+1.412474E-7*T^2"}, {"283.0", "373.0", "-0.002464185+1.947611E-5*T^1-5.049672E-8*T^2+4.616995E-11*T^3"}});
    model.component("comp3").material("mat8").propertyGroup("def").func("C_liquid_2").label("Piecewise 2");
    model.component("comp3").material("mat8").propertyGroup("def").func("C_liquid_2").set("arg", "T");
    model.component("comp3").material("mat8").propertyGroup("def").func("C_liquid_2")
         .set("pieces", new String[][]{{"293.0", "373.0", "4035.84079+0.492312034*T^1"}});
    model.component("comp3").material("mat8").propertyGroup("def").func("HC_liquid_2").label("Piecewise 3.1");
    model.component("comp3").material("mat8").propertyGroup("def").func("HC_liquid_2").set("arg", "T");
    model.component("comp3").material("mat8").propertyGroup("def").func("HC_liquid_2")
         .set("pieces", new String[][]{{"293.0", "373.0", "72.6451184+0.00886161577*T^1"}});
    model.component("comp3").material("mat8").propertyGroup("def").func("VP_liquid_2").label("Piecewise 4");
    model.component("comp3").material("mat8").propertyGroup("def").func("VP_liquid_2").set("arg", "T");
    model.component("comp3").material("mat8").propertyGroup("def").func("VP_liquid_2")
         .set("pieces", new String[][]{{"280.0", "600.0", "(exp((-2.00512183e+03/T-5.56570000e-01*log10(T)+9.89879000e+00-1.11169009e+07/T^3)*log(10.0)))*1.33320000e+02"}});
    model.component("comp3").material("mat8").propertyGroup("def").func("rho_liquid_2").label("Piecewise 5");
    model.component("comp3").material("mat8").propertyGroup("def").func("rho_liquid_2").set("arg", "T");
    model.component("comp3").material("mat8").propertyGroup("def").func("rho_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "972.7584+0.2084*T^1-4.0E-4*T^2"}, {"283.0", "373.0", "345.28+5.749816*T^1-0.0157244*T^2+1.264375E-5*T^3"}});
    model.component("comp3").material("mat8").propertyGroup("def").func("TD_liquid_2").label("Piecewise 6");
    model.component("comp3").material("mat8").propertyGroup("def").func("TD_liquid_2").set("arg", "T");
    model.component("comp3").material("mat8").propertyGroup("def").func("TD_liquid_2")
         .set("pieces", new String[][]{{"273.0", "333.0", "8.04E-8+2.0E-10*T^1"}});
    model.component("comp3").material("mat8").propertyGroup("def").func("eta_liquid_1").label("Piecewise 7");
    model.component("comp3").material("mat8").propertyGroup("def").func("eta_liquid_1").set("arg", "T");
    model.component("comp3").material("mat8").propertyGroup("def").func("eta_liquid_1")
         .set("pieces", new String[][]{{"265.0", "293.0", "5.948859-0.08236196*T^1+4.287142E-4*T^2-9.938045E-7*T^3+8.65316E-10*T^4"}, {"293.0", "353.0", "0.410191-0.004753985*T^1+2.079795E-5*T^2-4.061698E-8*T^3+2.983925E-11*T^4"}, {"353.0", "423.0", "0.03625638-3.265463E-4*T^1+1.127139E-6*T^2-1.75363E-9*T^3+1.033976E-12*T^4"}});
    model.component("comp3").material("mat8").propertyGroup("def").func("SurfF").label("Piecewise 8");
    model.component("comp3").material("mat8").propertyGroup("def").func("SurfF").set("arg", "T");
    model.component("comp3").material("mat8").propertyGroup("def").func("SurfF")
         .set("pieces", new String[][]{{"274.0", "568.0", "0.07739832+2.071003E-4*T^1-1.23147E-6*T^2+2.344068E-9*T^3-3.033107E-12*T^4+1.758716E-15*T^5"}, {"568.0", "647.0", "-109.3735+0.9291756*T^1-0.003154159*T^2+5.351438E-6*T^3-4.539449E-9*T^4+1.540327E-12*T^5"}});
    model.component("comp3").material("mat8").propertyGroup("def")
         .set("thermalconductivity", new String[]{"k_liquid_2(T[1/K])[W/(m*K)]", "0", "0", "0", "k_liquid_2(T[1/K])[W/(m*K)]", "0", "0", "0", "k_liquid_2(T[1/K])[W/(m*K)]"});
    model.component("comp3").material("mat8").propertyGroup("def")
         .setPropertyInfo("thermalconductivity", "Reference: M.L.V. Ramires, C.A. Nieto de Castro, Y. Nagasaka, A. Nagashima, M.J. Assaei and W.A. Wakeham, Journal of Physical and Chemical Reference Data, v24, No. 3, p1377 (1995) available online at https://srd.nist.gov/jpcrdreprint/1.555963.pdf\nNote: 1% error");
    model.component("comp3").material("mat8").propertyGroup("def")
         .set("thermalexpansioncoefficient", new String[]{"(alpha_liquid_2(T[1/K])[1/K]+(Tempref-293[K])*if(abs(T-Tempref)>1e-3,(alpha_liquid_2(T[1/K])[1/K]-alpha_liquid_2(Tempref[1/K])[1/K])/(T-Tempref),d(alpha_liquid_2(T[1/K])[1/K],T)))/(1+alpha_liquid_2(Tempref[1/K])[1/K]*(Tempref-293[K]))", "0", "0", "0", "(alpha_liquid_2(T[1/K])[1/K]+(Tempref-293[K])*if(abs(T-Tempref)>1e-3,(alpha_liquid_2(T[1/K])[1/K]-alpha_liquid_2(Tempref[1/K])[1/K])/(T-Tempref),d(alpha_liquid_2(T[1/K])[1/K],T)))/(1+alpha_liquid_2(Tempref[1/K])[1/K]*(Tempref-293[K]))", "0", "0", "0", "(alpha_liquid_2(T[1/K])[1/K]+(Tempref-293[K])*if(abs(T-Tempref)>1e-3,(alpha_liquid_2(T[1/K])[1/K]-alpha_liquid_2(Tempref[1/K])[1/K])/(T-Tempref),d(alpha_liquid_2(T[1/K])[1/K],T)))/(1+alpha_liquid_2(Tempref[1/K])[1/K]*(Tempref-293[K]))"});
    model.component("comp3").material("mat8").propertyGroup("def")
         .setPropertyInfo("thermalexpansioncoefficient", "Reference: CRC Handbook of Chemistry and Physics, 79th edition, Editor D.R. Lide p6-3 (1998)\nNote: the reference temperature is 20C (293K), calculated from the density\nReference temperature: 293.00[K]");
    model.component("comp3").material("mat8").propertyGroup("def")
         .set("heatcapacity", "C_liquid_2(T[1/K])[J/(kg*K)]");
    model.component("comp3").material("mat8").propertyGroup("def")
         .setPropertyInfo("heatcapacity", "Reference: L.B. Pankratz, US Bureau of Mines Bulletin 672 (1982)");
    model.component("comp3").material("mat8").propertyGroup("def").set("HC", "HC_liquid_2(T[1/K])[J/(mol*K)]");
    model.component("comp3").material("mat8").propertyGroup("def")
         .setPropertyInfo("HC", "Reference: L.B. Pankratz, US Bureau of Mines Bulletin 672 (1982)");
    model.component("comp3").material("mat8").propertyGroup("def").set("VP", "VP_liquid_2(T[1/K])[Pa]");
    model.component("comp3").material("mat8").propertyGroup("def")
         .setPropertyInfo("VP", "Reference: K.N. Marsh, Recommended Reference Materials for the Realization of Physicochemical Properties, Blackwell Publications, Oxford (1987)");
    model.component("comp3").material("mat8").propertyGroup("def").set("density", "rho_liquid_2(T[1/K])[kg/m^3]");
    model.component("comp3").material("mat8").propertyGroup("def")
         .setPropertyInfo("density", "Reference: CRC Handbook of Chemistry and Physics, 79th edition, Editor D.R. Lide p6-3 (1998)");
    model.component("comp3").material("mat8").propertyGroup("def").set("TD", "TD_liquid_2(T[1/K])[m^2/s]");
    model.component("comp3").material("mat8").propertyGroup("def")
         .setPropertyInfo("TD", "Reference: D.W. James, Journal of Materials Science, v3, p540 (1968)\nNote: triple distilled, de-ionized water, 5.3% error");
    model.component("comp3").material("mat8").propertyGroup("def")
         .set("dynamicviscosity", "eta_liquid_1(T[1/K])[Pa*s]");
    model.component("comp3").material("mat8").propertyGroup("def")
         .setPropertyInfo("dynamicviscosity", "Reference: J. Kestin, M. Sokolov and W.A. Wakeham, Journal of Physical and Chemical Reference Data, v7, No. 3, p941 (1978) available online at https://srd.nist.gov/jpcrdreprint/1.555581.pdf");
    model.component("comp3").material("mat8").propertyGroup("def").set("SurfF", "SurfF(T[1/K])[N/m]");
    model.component("comp3").material("mat8").propertyGroup("def")
         .setPropertyInfo("SurfF", "Reference: N.B. Vargaftik, B.N. Volkov, L.D. Voljak, Journal of Physical and Chemical Reference Data, v12, No. 3, p817 (1983) available online at https://srd.nist.gov/jpcrdreprint/1.555688.pdf\nNote: in H2O vapor");
    model.component("comp3").material("mat8").propertyGroup("def").addInput("temperature");
    model.component("comp3").material("mat8").propertyGroup("def").addInput("strainreferencetemperature");
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion").info("category")
         .body("Solid_mechanics/");
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion").func("dL_liquid_2")
         .label("Piecewise");
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion").func("dL_liquid_2").set("arg", "T");
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion").func("dL_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "0.008486158-6.947021E-5*T^1+1.333373E-7*T^2"}, {"283.0", "373.0", "0.232446637-0.002030447*T^1+5.510259E-6*T^2-4.395999E-9*T^3"}});
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion").func("CTE_liquid_2")
         .label("Piecewise 1");
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion").func("CTE_liquid_2").set("arg", "T");
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion").func("CTE_liquid_2")
         .set("pieces", new String[][]{{"273.0", "283.0", "-6.947321E-5+2.666746E-7*T^1"}, {"283.0", "293.0", "-0.01363715+8.893977E-5*T^1-1.43925E-7*T^2"}, {"293.0", "373.0", "-0.00203045+1.102052E-5*T^1-1.3188E-8*T^2"}});
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion")
         .set("alphatan", new String[]{"CTE_liquid_2(T[1/K])[1/K]", "0", "0", "0", "CTE_liquid_2(T[1/K])[1/K]", "0", "0", "0", "CTE_liquid_2(T[1/K])[1/K]"});
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion")
         .setPropertyInfo("alphatan", "Reference: CRC Handbook of Chemistry and Physics, 79th edition, Editor D.R. Lide p6-3 (1998)\nNote: calculated from the density");
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion")
         .set("dL", new String[]{"(dL_liquid_2(T[1/K])-dL_liquid_2(Tempref[1/K]))/(1+dL_liquid_2(Tempref[1/K]))", "0", "0", "0", "(dL_liquid_2(T[1/K])-dL_liquid_2(Tempref[1/K]))/(1+dL_liquid_2(Tempref[1/K]))", "0", "0", "0", "(dL_liquid_2(T[1/K])-dL_liquid_2(Tempref[1/K]))/(1+dL_liquid_2(Tempref[1/K]))"});
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion")
         .setPropertyInfo("dL", "Reference: CRC Handbook of Chemistry and Physics, 79th edition, Editor D.R. Lide p6-3 (1998)\nNote: the reference temperature is 20C (293K), calculated from the density\nReference temperature: 293.00[K]");
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion").addInput("temperature");
    model.component("comp3").material("mat8").propertyGroup("ThermalExpansion")
         .addInput("strainreferencetemperature");
    model.component("comp3").material("mat9").label("Membrane");
    model.component("comp3").material("mat9").propertyGroup("ElectrolyteConductivity")
         .set("sigmal", new String[]{"2/R_const/295[K]*F_const^2*max(D_K*cK,D_Cl*cCl)", "0", "0", "0", "2/R_const/295[K]*F_const^2*max(D_K*cK,D_Cl*cCl)", "0", "0", "0", "2/R_const/295[K]*F_const^2*max(D_K*cK,D_Cl*cCl)"});
    model.component("comp2").material("mat10").label("test_mat");
    model.component("comp2").material("mat10").propertyGroup("ElectrodePotential").set("Eeq", "0");
    model.component("comp2").material("mat10").propertyGroup("ElectrodePotential").addInput("concentration");

    model.component("comp1").physics("br").prop("PhysicalModelProperty")
         .set("PorousWallTreatment", "PorousResolvedWall");
    model.component("comp1").physics("br").prop("TurbulenceModelProperty").set("Cs", 0.01);
    model.component("comp1").physics("br").feature("fmp1").set("FluidMaterial", "mat2");
    model.component("comp1").physics("br").feature("fmp1").set("epsilon_p", 0);
    model.component("comp1").physics("br").feature("dcont1").set("pairDisconnect", true);
    model.component("comp1").physics("br").feature("dcont1").set("continuityConditions", "velocityAndStress");
    model.component("comp1").physics("br").feature("dcont1").label("Continuity");
    model.component("comp1").physics("br").feature("inl1").set("U0in", "v0");
    model.component("comp1").physics("br").feature("inl1").set("constraintType", "symmetricConstraint");
    model.component("comp1").physics("br").feature("inl1").set("multipleInlets", false);
    model.component("comp1").physics("br").feature("out1").set("constraintType", "symmetricConstraint");
    model.component("comp1").physics("br").feature("out1").set("multipleInlets", false);
    model.component("comp1").physics("br").feature("fp1").set("m_pow", 1);
    model.component("comp1").physics("br").feature("fp1").set("mu_inf", 0);
    model.component("comp1").physics("br").feature("fp1").set("n_car", 0);
    model.component("comp1").physics("br").feature("fp1").set("lam_car", 0);
    model.component("comp1").physics("br").feature("fp1").set("m_p", 0);
    model.component("comp1").physics("br").feature("fp1").set("tau_y", 0);
    model.component("comp1").physics("br").feature("fp1").set("mu_p", 0);
    model.component("comp1").physics("br").feature("fp1").set("mu_init_app", "br.mu0");
    model.component("comp1").physics("br").feature("fp1").set("m_pow_mat", "from_mat");
    model.component("comp1").physics("br").feature("fp1").set("mu_inf_mat", "from_mat");
    model.component("comp1").physics("br").feature("fp1").set("lam_car_mat", "from_mat");
    model.component("comp1").physics("br").feature("fp1").set("n_car_mat", "from_mat");
    model.component("comp1").physics("br").feature("fp1").set("tau_y_mat", "from_mat");
    model.component("comp1").physics("br").feature("fp1").set("mu_p_mat", "from_mat");
    model.component("comp1").physics("tcd").prop("dz").set("dz", "W");
    model.component("comp1").physics("tcd").prop("SpeciesProperties").set("FromElectroneutrality", 2);
    model.component("comp1").physics("tcd").feature("sp1").set("z", new String[][]{{"zK"}, {"zCl"}});
    model.component("comp1").physics("tcd").feature("sp1").label("Species Charges");
    model.component("comp1").physics("tcd").feature("ice1").set("u_src", "root.comp1.u");
    model.component("comp1").physics("tcd").feature("ice1").set("epsilonr_mat", "from_mat");
    model.component("comp1").physics("tcd").feature("ice1")
         .set("epsilonr", new int[][]{{1}, {0}, {0}, {0}, {1}, {0}, {0}, {0}, {1}});
    model.component("comp1").physics("tcd").feature("ice1")
         .set("D_cK", new String[][]{{"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}});
    model.component("comp1").physics("tcd").feature("ice1")
         .set("D_cCl", new String[][]{{"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}});
    model.component("comp1").physics("tcd").feature("init1").set("initc", new String[][]{{"c0"}, {"c0"}});

    return model;
  }

  public static Model run4(Model model) {
    model.component("comp1").physics("tcd").feature("dcont1").set("pairDisconnect", true);
    model.component("comp1").physics("tcd").feature("dcont1").label("Continuity");
    model.component("comp1").physics("tcd").feature("pce1").set("u_src", "root.comp1.u");
    model.component("comp1").physics("tcd").feature("pce1").set("DiffusionMaterialList", "mat1");
    model.component("comp1").physics("tcd").feature("pce1")
         .set("D_cK", new String[][]{{"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}});
    model.component("comp1").physics("tcd").feature("pce1")
         .set("D_cCl", new String[][]{{"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}});
    model.component("comp1").physics("tcd").feature("pce1").set("epsilonr_mat", "from_mat");
    model.component("comp1").physics("tcd").feature("pce1")
         .set("epsilonr", new int[][]{{1}, {0}, {0}, {0}, {1}, {0}, {0}, {0}, {1}});
    model.component("comp1").physics("tcd").feature("pce1").set("epsl", "pM");
    model.component("comp1").physics("tcd").feature("pce1").set("taul", 2);
    model.component("comp1").physics("tcd").feature("pce1").set("epss", "1-ptot");
    model.component("comp1").physics("tcd").feature("pce1").set("DiffusionCorrModel", "Tortuosity");
    model.component("comp1").physics("tcd").feature("pce1").set("FilmResistanceType", "SurfaceResistance");
    model.component("comp1").physics("tcd").feature("pce1").set("Rfilm", "(1/k_film)*c0/((cK+cCl)/2) *Rc*a*vol");
    model.component("comp1").physics("tcd").feature("pce1").feature("per1").set("Vi0", new int[][]{{0}, {1}});
    model.component("comp1").physics("tcd").feature("pce1").feature("per1").set("Eeq_mat", "userdef");
    model.component("comp1").physics("tcd").feature("pce1").feature("per1").set("Eeq", "pd + pm");
    model.component("comp1").physics("tcd").feature("pce1").feature("per1")
         .set("i0", "1/R_L*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp1").physics("tcd").feature("pce1").feature("per1")
         .set("ElectrodeKinetics", "LinButlerVolmer");
    model.component("comp1").physics("tcd").feature("pce1").feature("per1").set("Av", "a");
    model.component("comp1").physics("tcd").feature("pce1").feature("per1").set("Viad", 0);
    model.component("comp1").physics("tcd").feature("pce1").feature("per1").active(false);
    model.component("comp1").physics("tcd").feature("pce1").feature("per1").label("Dummy Reaction");
    model.component("comp1").physics("tcd").feature("pce1").feature("per2").set("Vi0", new int[][]{{0}, {1}});
    model.component("comp1").physics("tcd").feature("pce1").feature("per2").set("Eeq_mat", "userdef");
    model.component("comp1").physics("tcd").feature("pce1").feature("per2")
         .set("Eeq", "pd + pm + Vpre_anode + Vstab*step_int(0.1/2*cCl/c0)");
    model.component("comp1").physics("tcd").feature("pce1").feature("per2")
         .set("i0", "1/R_k2*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp1").physics("tcd").feature("pce1").feature("per2")
         .set("ElectrodeKinetics", "LinButlerVolmer");
    model.component("comp1").physics("tcd").feature("pce1").feature("per2").set("Av", "a");
    model.component("comp1").physics("tcd").feature("pce1").feature("per2").set("Viad", 0);
    model.component("comp1").physics("tcd").feature("pce1").feature("per2").label("Double Layer Reaction Anode");
    model.component("comp1").physics("tcd").feature("pce1").feature("per3").set("Vi0", new int[][]{{1}, {0}});
    model.component("comp1").physics("tcd").feature("pce1").feature("per3").set("nm", -1);
    model.component("comp1").physics("tcd").feature("pce1").feature("per3").set("Eeq_mat", "userdef");
    model.component("comp1").physics("tcd").feature("pce1").feature("per3")
         .set("Eeq", "pd + pm + Vpre_cathode - Vstab*step_int(0.1/2*cK/c0)");
    model.component("comp1").physics("tcd").feature("pce1").feature("per3")
         .set("i0", "1/R_k2*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp1").physics("tcd").feature("pce1").feature("per3")
         .set("ElectrodeKinetics", "LinButlerVolmer");
    model.component("comp1").physics("tcd").feature("pce1").feature("per3").set("Av", "a");
    model.component("comp1").physics("tcd").feature("pce1").feature("per3").set("Viad", 0);
    model.component("comp1").physics("tcd").feature("pce1").feature("per3").label("Double Layer Reaction Cathode");
    model.component("comp1").physics("tcd").feature("pce1").feature("per6").set("Vi0", new int[][]{{-1}, {0}});
    model.component("comp1").physics("tcd").feature("pce1").feature("per6")
         .set("Eeq_ref", "Eref -g*(soc-0.5) -log(soc/(1-soc))*V_T + Vstab*(step_int(soc)-step_int(1-soc))");
    model.component("comp1").physics("tcd").feature("pce1").feature("per6").set("Eeq", "pd + pm + Vpre_cathode");
    model.component("comp1").physics("tcd").feature("pce1").feature("per6").set("i0Type", "userdef");
    model.component("comp1").physics("tcd").feature("pce1").feature("per6")
         .set("i0", "1/Rint*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp1").physics("tcd").feature("pce1").feature("per6")
         .set("ElectrodeKinetics", "LinButlerVolmer");
    model.component("comp1").physics("tcd").feature("pce1").feature("per6").set("Av", "a");
    model.component("comp1").physics("tcd").feature("pce1").feature("per6").set("Viad", 0);
    model.component("comp1").physics("tcd").feature("pce1").feature("per6").active(false);
    model.component("comp1").physics("tcd").feature("pce1").feature("per6")
         .label("Intercalation Cathode [enable with intercalation]");
    model.component("comp1").physics("tcd").feature("pot1").set("phisbnd", "V/2");
    model.component("comp1").physics("tcd").feature("pot2").set("phisbnd", "-V/2");
    model.component("comp1").physics("tcd").feature("in1").set("c0", new String[][]{{"c_in"}, {"0"}});
    model.component("comp1").physics("tcd").feature("in1").label("Inflow ");
    model.component("comp1").physics("tcd").feature("out1").label("Outflow ");
    model.component("comp1").physics("tcd").feature("reac1").set("R_cK", "R_eK");
    model.component("comp1").physics("tcd").feature("reac1").set("R_cCl", "R_eCl");
    model.component("comp1").physics("tcd").feature("reac1").label("Reactions [disable with intercalation]");
    model.component("comp1").physics("tcd").feature("reac2").set("R_cK", "R_eK");
    model.component("comp1").physics("tcd").feature("reac2").set("R_cCl", "R_eCl");
    model.component("comp1").physics("tcd").feature("reac2").active(false);
    model.component("comp1").physics("tcd").feature("reac2").label("Reactions [enable with intercalation]");
    model.component("comp1").physics("tcd").feature("weak3")
         .set("weakExpression", "(-test(cads)*d(cads,t)-d(cads,x1)*Dads*test(d(cads,x1)))");
    model.component("comp1").physics("tcd").feature("weak3").active(false);
    model.component("comp1").physics("tcd").feature("weak3").label("Particle Diffusion");
    model.component("comp1").physics("tcd").feature("weak3").feature("aux1").set("initialValue", "cads_init");
    model.component("comp1").physics("tcd").feature("weak4")
         .set("weakExpression", "-(-current/vol/F_const)*test(cads)");
    model.component("comp1").physics("tcd").feature("weak4").active(false);
    model.component("comp1").physics("tcd").feature("weak4").label("Particle Boundary Condition");
    model.component("comp1").physics("tcd").feature("tel1").set("ThinLayerType", "IonExchangeMembrane");
    model.component("comp1").physics("tcd").feature("tel1").set("dl", "Lmem");
    model.component("comp1").physics("tcd").feature("tel1").set("ChargeCarryingSpeciesConcentration", 2);
    model.component("comp1").physics("tcd").feature("tel1").active(false);
    model.component("comp1").physics("tcd").feature("tel1").label("Membrane Anode [enable with membrane]");
    model.component("comp1").physics("tcd").feature("tel2").set("ThinLayerType", "IonExchangeMembrane");
    model.component("comp1").physics("tcd").feature("tel2").set("dl", "Lmem");
    model.component("comp1").physics("tcd").feature("tel2").active(false);
    model.component("comp1").physics("tcd").feature("tel2").label("Membrane Cathode [enable with membrane] ");
    model.component("comp1").physics("Veff").label("Charging Mode: Choose One");
    model.component("comp1").physics("Veff").feature("ge1").set("name", new String[][]{{"V"}, {"Vext"}});
    model.component("comp1").physics("Veff").feature("ge1")
         .set("equation", new String[][]{{"V-(Vext*ON-Rc*current)"}, {"Vext-(step1(t[1/s]-10))"}});
    model.component("comp1").physics("Veff").feature("ge1").set("initialValueU", new int[][]{{0}, {0}});
    model.component("comp1").physics("Veff").feature("ge1").set("initialValueUt", new int[][]{{0}, {0}});
    model.component("comp1").physics("Veff").feature("ge1").set("description", new String[][]{{""}, {""}});
    model.component("comp1").physics("Veff").feature("ge1").set("SourceTermQuantity", "none");
    model.component("comp1").physics("Veff").feature("ge1").set("CustomSourceTermUnit", "V");
    model.component("comp1").physics("Veff").feature("ge1").label("Constant Voltage (CV)");
    model.component("comp1").physics("Veff").feature("ge2").set("name", new String[][]{{"V"}, {"Vext"}});
    model.component("comp1").physics("Veff").feature("ge2")
         .set("equation", new String[][]{{"(isCCdisch==1)*((step3(t[1/s])*0+1-current/(iCC_0*(-1+2*ON))))+(isCCdisch!=1)*((step3(t[1/s])-current/iCC_0)*(ON>0)+(V+Rc*current)*(ON<=0))"}, {"Vext-(V+Rc*current)"}});
    model.component("comp1").physics("Veff").feature("ge2").set("initialValueU", new int[][]{{0}, {0}});
    model.component("comp1").physics("Veff").feature("ge2").set("initialValueUt", new int[][]{{0}, {0}});
    model.component("comp1").physics("Veff").feature("ge2").set("description", new String[][]{{""}, {""}});
    model.component("comp1").physics("Veff").feature("ge2").set("SourceTermQuantity", "none");
    model.component("comp1").physics("Veff").feature("ge2").set("CustomSourceTermUnit", "V");
    model.component("comp1").physics("Veff").feature("ge2").active(false);
    model.component("comp1").physics("Veff").feature("ge2").label("Constant Current (CC) [optional]");
    model.component("comp1").physics("ge").label("Flow Mode: Choose One");
    model.component("comp1").physics("ge").feature("ge1").set("name", "c_in");
    model.component("comp1").physics("ge").feature("ge1").set("equation", "c_in-c0");
    model.component("comp1").physics("ge").feature("ge1").set("initialValueU", "c0");
    model.component("comp1").physics("ge").feature("ge1").set("SourceTermQuantity", "none");
    model.component("comp1").physics("ge").feature("ge1").set("CustomSourceTermUnit", "mM");
    model.component("comp1").physics("ge").feature("ge1").label("Continuous Flow");
    model.component("comp1").physics("ge").feature("ge2").set("name", "c_in");
    model.component("comp1").physics("ge").feature("ge2")
         .set("equation", "c_int-volFlow/batchVol*(comp1.c_out-c_in)");
    model.component("comp1").physics("ge").feature("ge2").set("initialValueU", "c0");
    model.component("comp1").physics("ge").feature("ge2")
         .set("description", "[optional] For batch flow: Enable this and disable \"Continuous Flow\"");
    model.component("comp1").physics("ge").feature("ge2").set("SourceTermQuantity", "none");
    model.component("comp1").physics("ge").feature("ge2").set("CustomSourceTermUnit", "mM/s");
    model.component("comp1").physics("ge").feature("ge2").active(false);
    model.component("comp1").physics("ge").feature("ge2").label("Batch Flow [optional]");
    model.component("comp1").physics("ev").label("Events Switching");
    model.component("comp1").physics("ev").feature("ds1").set("dim", "ON");
    model.component("comp1").physics("ev").feature("ds1").set("dimInit", 1);
    model.component("comp1").physics("ev").feature("expl1").set("period", "tPer");
    model.component("comp1").physics("ev").feature("expl1").set("reInitName", "ON");
    model.component("comp1").physics("ev").feature("expl1").set("reInitValue", 1);
    model.component("comp1").physics("ev").feature("expl2").set("start", "tSwitch");
    model.component("comp1").physics("ev").feature("expl2").set("period", "tPer");
    model.component("comp1").physics("ev").feature("expl2").set("reInitName", "ON");
    model.component("comp1").physics("ev").feature("expl2").set("reInitValue", 0);
    model.component("comp1").physics("ev").feature("impl1").set("condition", "tooHigh>0");
    model.component("comp1").physics("ev").feature("impl1").set("reInitName", "ON");
    model.component("comp1").physics("ev").feature("impl1").set("reInitValue", 0);
    model.component("comp1").physics("ev").feature("impl1").active(false);
    model.component("comp1").physics("ev").feature("impl1")
         .label("Implicit Threshold Upper [enable with implicit] ");
    model.component("comp1").physics("ev").feature("impl2").set("condition", "tooLow<0");
    model.component("comp1").physics("ev").feature("impl2").set("reInitName", "ON");
    model.component("comp1").physics("ev").feature("impl2").set("reInitValue", 1);
    model.component("comp1").physics("ev").feature("impl2").active(false);
    model.component("comp1").physics("ev").feature("impl2").label("Implicit Threshold Lower [enable with implicit]");
    model.component("comp1").physics("ev").feature("is1").set("indDim", new String[][]{{"tooHigh"}, {"tooLow"}});
    model.component("comp1").physics("ev").feature("is1").set("g", new String[][]{{"Vext-Vupper"}, {"Vext-Vlower"}});
    model.component("comp1").physics("ev").feature("is1").set("dimInit", new int[][]{{0}, {0}});
    model.component("comp1").physics("ev").feature("is1").set("dimDescr", new String[][]{{""}, {""}});
    model.component("comp1").physics("ev").feature("is1").active(false);
    model.component("comp1").physics("ev").feature("is1").label("Indicator States [enable with implicit]");
    model.component("comp1").physics("dode").label("Local Adsorption");
    model.component("comp1").physics("dode").prop("Units").set("CustomSourceTermUnit", "mM/s");
    model.component("comp1").physics("dode").feature("dode1")
         .set("f", new String[][]{{"-tcd.R_cK"}, {"-tcd.R_cCl"}});
    model.component("comp1").physics("dode").feature("init1").set("cads_K", "c0*emK");
    model.component("comp1").physics("dode").feature("init1").set("cads_Cl", "c0*emCl");
    model.component("comp1").physics("dode3").label("Local Donnan/Micropore Potential");
    model.component("comp1").physics("dode3").prop("Units").set("CustomSourceTermUnit", "V/s");
    model.component("comp1").physics("dode3").feature("dode1")
         .set("f", new String[][]{{"((zK*cads_K+zCl*cads_Cl) - (zK*cK*emK*exp(-zK*pd/V_T)+zCl*cCl*emCl*exp(-zCl*pd/V_T))) *1[V/s/mM]"}, {"tcd.ivtot/Cdl+(volFlow_fcdi/W/te)*(zK*cads_Kx+zCl*cads_Clx)*F_const/Cdl"}});
    model.component("comp1").physics("dode3").feature("dode1").set("da", new int[][]{{0}, {0}, {0}, {1}});
    model.component("comp1").physics("ge2").label("Probe: Cumulative");
    model.component("comp1").physics("ge2").feature("ge1").set("name", "cumRem");
    model.component("comp1").physics("ge2").feature("ge1")
         .set("equation", "cumRemt+Mw/mass*volFlow*(comp1.c_out-c_in)");
    model.component("comp1").physics("ge2").feature("ge1").set("SourceTermQuantity", "none");
    model.component("comp1").physics("ge2").feature("ge1").set("CustomSourceTermUnit", "mg/g/s");
    model.component("comp1").physics("ge2").feature("ge1").label("Cumulative Removal");
    model.component("comp1").physics("ge2").feature("ge2").set("name", "cumCh");
    model.component("comp1").physics("ge2").feature("ge2").set("equation", "cumCht - comp1.current/mass");
    model.component("comp1").physics("ge2").feature("ge2").set("SourceTermQuantity", "none");
    model.component("comp1").physics("ge2").feature("ge2").set("CustomSourceTermUnit", "C/g/s");
    model.component("comp1").physics("ge2").feature("ge2").label("Cumulative Charge");
    model.component("comp2").physics("tcd2").prop("Ac").set("Ac", "W*L");
    model.component("comp2").physics("tcd2").feature("sp1").set("z", new String[][]{{"zK"}, {"zCl"}});
    model.component("comp2").physics("tcd2").feature("sp1").label("Species Charges");
    model.component("comp2").physics("tcd2").feature("ice1")
         .set("u", new String[][]{{"volFlow/L/W*isFlowThrough"}, {"0"}, {"0"}});
    model.component("comp2").physics("tcd2").feature("ice1").set("epsilonr_mat", "from_mat");
    model.component("comp2").physics("tcd2").feature("ice1")
         .set("epsilonr", new int[][]{{1}, {0}, {0}, {0}, {1}, {0}, {0}, {0}, {1}});
    model.component("comp2").physics("tcd2").feature("ice1")
         .set("D_cK", new String[][]{{"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}});
    model.component("comp2").physics("tcd2").feature("ice1")
         .set("D_cCl", new String[][]{{"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}});
    model.component("comp2").physics("tcd2").feature("init1").set("initc", new String[][]{{"0"}, {"c0"}});
    model.component("comp2").physics("tcd2").feature("dcont1").set("pairDisconnect", true);
    model.component("comp2").physics("tcd2").feature("dcont1").label("Continuity");
    model.component("comp2").physics("tcd2").feature("pce1")
         .set("u", new String[][]{{"volFlow/L/W*isFlowThrough"}, {"0"}, {"0"}});
    model.component("comp2").physics("tcd2").feature("pce1").set("DiffusionMaterialList", "mat5");
    model.component("comp2").physics("tcd2").feature("pce1")
         .set("D_cK", new String[][]{{"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}});
    model.component("comp2").physics("tcd2").feature("pce1")
         .set("D_cCl", new String[][]{{"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}});
    model.component("comp2").physics("tcd2").feature("pce1").set("epsilonr_mat", "from_mat");
    model.component("comp2").physics("tcd2").feature("pce1")
         .set("epsilonr", new int[][]{{1}, {0}, {0}, {0}, {1}, {0}, {0}, {0}, {1}});
    model.component("comp2").physics("tcd2").feature("pce1").set("epsl", "pM");
    model.component("comp2").physics("tcd2").feature("pce1").set("epss", "1-ptot");
    model.component("comp2").physics("tcd2").feature("pce1").set("Rfilm", "(1/k_film)*c0/((cK+cCl)/2) *Rc*a*vol*0");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per1").set("Viad", 0);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per1").active(false);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per1").label("Dummy");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per2").set("Vi0", new int[][]{{0}, {1}});
    model.component("comp2").physics("tcd2").feature("pce1").feature("per2")
         .set("Eeq_ref", "pd + pm + Vpre_anode + Vstab*step_int(0.1/2*cCl/c0)");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per2").set("MaterialOption", "mat10");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per2")
         .set("Eeq", "pd + pm + Vpre_anode + Vstab*step_int(0.1/2*cCl/c0)");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per2")
         .set("cref", new String[][]{{"cK"}, {"cCl"}});
    model.component("comp2").physics("tcd2").feature("pce1").feature("per2").set("i0Type", "userdef");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per2")
         .set("i0", "1/R_k2*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per2").set("Viad", 0);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per2").label("Double Layer Reaction Anode");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per3").set("Vi0", new int[][]{{-1}, {0}});
    model.component("comp2").physics("tcd2").feature("pce1").feature("per3")
         .set("Eeq_ref", "pd + pm + Vpre_cathode - Vstab*step_int(0.1/2*cK/c0)");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per3")
         .set("Eeq", "pd + pm + Vpre_cathode - Vstab*step_int(0.1/2*cK/c0)");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per3")
         .set("cref", new String[][]{{"cK"}, {"cCl"}});
    model.component("comp2").physics("tcd2").feature("pce1").feature("per3").set("i0Type", "userdef");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per3")
         .set("i0", "1/R_k2*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per3").set("Viad", 0);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per3").label("Double Layer Reaction Cathode");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per4").set("Vi0", new int[][]{{-1}, {0}});
    model.component("comp2").physics("tcd2").feature("pce1").feature("per4")
         .set("Eeq_ref", "Eref -g*(soc-0.5) -log(soc/(1-soc))*V_T + Vstab*(step_int(soc)-step_int(1-soc))");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per4")
         .set("i0_ref", "1/Rint*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per4")
         .set("ElectrodeKinetics", "LinButlerVolmer");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per4").set("Av", "a");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per4").set("Viad", 0);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per4").active(false);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per4")
         .label("Intercalation Cathode [enable with intercalation]");
    model.component("comp2").physics("tcd2").feature("pce1").feature("pdl1").active(false);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per5").set("Vi0", new int[][]{{0}, {1}});
    model.component("comp2").physics("tcd2").feature("pce1").feature("per5")
         .set("Eeq_ref", "pd + pm + Vpre_anode + Vstab*step_int(0.1/2*cCl/c0)");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per5").set("Eeq_mat", "userdef");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per5")
         .set("Eeq", "pd + pm + Vpre_anode + Vstab*step_int(0.1/2*cCl/c0)");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per5")
         .set("i0_ref", "1/R_k2*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per5")
         .set("i0", "1/R_k2*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per5").set("Av", "a");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per5").active(false);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per5").label("Double Layer Anode");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per6")
         .set("Eeq_ref", "pd + pm + Vpre_cathode - Vstab*step_int(0.1/2*cK/c0)");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per6").set("Eeq_mat", "userdef");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per6")
         .set("Eeq", "pd + pm + Vpre_cathode - Vstab*step_int(0.1/2*cK/c0)");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per6")
         .set("i0_ref", "1/R_k2*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per6")
         .set("i0", "1/R_k2*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per6").set("Av", "a");
    model.component("comp2").physics("tcd2").feature("pce1").feature("per6").active(false);
    model.component("comp2").physics("tcd2").feature("pce1").feature("per6").label("Double Layer Cathode ");
    model.component("comp2").physics("tcd2").feature("pot1").set("phisbnd", "V/2");
    model.component("comp2").physics("tcd2").feature("pot2").set("phisbnd", "-V/2");
    model.component("comp2").physics("tcd2").feature("tel1").set("ThinLayerType", "IonExchangeMembrane");
    model.component("comp2").physics("tcd2").feature("tel1").set("dl", "Lmem");
    model.component("comp2").physics("tcd2").feature("tel1").set("ChargeCarryingSpeciesConcentration", 2);
    model.component("comp2").physics("tcd2").feature("tel1").active(false);
    model.component("comp2").physics("tcd2").feature("tel1").label("Membrane Anode [enable with membrane]");
    model.component("comp2").physics("tcd2").feature("tel2").set("ThinLayerType", "IonExchangeMembrane");
    model.component("comp2").physics("tcd2").feature("tel2").set("dl", "Lmem");
    model.component("comp2").physics("tcd2").feature("tel2").active(false);
    model.component("comp2").physics("tcd2").feature("tel2").label("Membrane Cathode [enable with membrane] ");
    model.component("comp2").physics("tcd2").feature("reac2").set("R_cK", "R_eK");
    model.component("comp2").physics("tcd2").feature("reac2").set("R_cCl", "R_eCl");
    model.component("comp2").physics("tcd2").feature("reac2").label("Reactions 2 [disable with intercalation]");
    model.component("comp2").physics("tcd2").feature("reac3").set("R_cK", "R_eK");
    model.component("comp2").physics("tcd2").feature("reac3").set("R_cCl", "R_eCl");
    model.component("comp2").physics("tcd2").feature("reac3").active(false);
    model.component("comp2").physics("tcd2").feature("reac3").label("Reactions 3 [enable with intercalation]");
    model.component("comp2").physics("tcd2").feature("weak2")
         .set("weakExpression", "(-test(cads)*d(cads,t)-d(cads,x1)*Dads*test(d(cads,x1)))");
    model.component("comp2").physics("tcd2").feature("weak2").active(false);
    model.component("comp2").physics("tcd2").feature("weak2").label("Particle Diffusion");
    model.component("comp2").physics("tcd2").feature("weak2").feature("aux1").set("initialValue", "cads_init");
    model.component("comp2").physics("tcd2").feature("weak1")
         .set("weakExpression", "-(tcd2.ivtot/F_const)*test(cads)");
    model.component("comp2").physics("tcd2").feature("weak1").active(false);
    model.component("comp2").physics("tcd2").feature("weak1").label("Particle Boundary Condition");
    model.component("comp2").physics("tcd2").feature("reac1").set("R_cK", "(c_in-cK)*volFlow/ts/W/L");
    model.component("comp2").physics("tcd2").feature("reac1").set("R_cCl", "(c_in-cCl)*volFlow/ts/W/L");
    model.component("comp2").physics("tcd2").feature("reac1").label("Flow [disable with ft-CDI]");
    model.component("comp2").physics("tcd2").feature("in1").set("c0", new String[][]{{"0"}, {"c0"}});
    model.component("comp2").physics("tcd2").feature("in1").active(false);
    model.component("comp2").physics("tcd2").feature("in1").label("Inflow [enable with ft-CDI]");
    model.component("comp2").physics("tcd2").feature("out1").active(false);
    model.component("comp2").physics("tcd2").feature("out1").label("Outflow [enable with ft-CDI]");
    model.component("comp2").physics("dode2").label("Adsorption");
    model.component("comp2").physics("dode2").prop("Units").set("CustomSourceTermUnit", "mM/s");
    model.component("comp2").physics("dode2").feature("dode1")
         .set("f", new String[][]{{"-tcd2.R_cK"}, {"-tcd2.R_cCl"}});
    model.component("comp2").physics("dode2").feature("dode1").label("Adsorption 1");
    model.component("comp2").physics("dode2").feature("init1").set("cads_K", "c0*emK");
    model.component("comp2").physics("dode2").feature("init1").set("cads_Cl", "c0*emCl");
    model.component("comp2").physics("dode2").feature("dode2")
         .set("f", new String[][]{{"-tcd2.R_cK -volFlow_fcdi/vol*(cads_K-c0*emK)"}, {"-tcd2.R_cCl -volFlow_fcdi/vol*(cads_Cl-c0*emCl)"}});
    model.component("comp2").physics("dode2").feature("dode2").active(false);
    model.component("comp2").physics("dode2").feature("dode2").label("Adsorption 2 [enable with FCDI]");
    model.component("comp2").physics("dode4").label("Local Donnan/Micropore potential");
    model.component("comp2").physics("dode4").prop("Units").set("CustomSourceTermUnit", "V/s");
    model.component("comp2").physics("dode4").feature("dode1")
         .set("f", new String[][]{{"((zK*cads_K+zCl*cads_Cl) - (zK*cK*emK*exp(-zK*pd/V_T)+zCl*cCl*emCl*exp(-zCl*pd/V_T))) *1[V/s/mM]"}, {"tcd2.ivtot/Cdl"}});
    model.component("comp2").physics("dode4").feature("dode1").set("da", new int[][]{{0}, {0}, {0}, {1}});
    model.component("comp2").physics("dode4").feature("dode1").label("Donnan 1");
    model.component("comp2").physics("dode4").feature("dode2")
         .set("f", new String[][]{{"((zK*cads_K+zCl*cads_Cl) - (zK*cK*emK*exp(-zK*pd/V_T)+zCl*cCl*emCl*exp(-zCl*pd/V_T))) *1[V/s/mM]"}, {"tcd2.ivtot/Cdl +volFlow_fcdi/vol*((cads_K-c0*emK)*zK +(cads_Cl-c0*emCl)*zCl)*F_const/Cdl"}});
    model.component("comp2").physics("dode4").feature("dode2").set("da", new int[][]{{0}, {0}, {0}, {1}});
    model.component("comp2").physics("dode4").feature("dode2").active(false);
    model.component("comp2").physics("dode4").feature("dode2").label("Donnan 2 [enable with FCDI]");
    model.component("comp2").physics("ge3").label("Charging Mode: Choose One");
    model.component("comp2").physics("ge3").feature("ge1").set("name", new String[][]{{"V"}, {"Vext"}});
    model.component("comp2").physics("ge3").feature("ge1")
         .set("equation", new String[][]{{"V-(Vext*ON-Rc*current)"}, {"Vext-(step1(t[1/s]-10))"}});
    model.component("comp2").physics("ge3").feature("ge1").set("initialValueU", new int[][]{{0}, {0}});
    model.component("comp2").physics("ge3").feature("ge1").set("initialValueUt", new int[][]{{0}, {0}});
    model.component("comp2").physics("ge3").feature("ge1").set("description", new String[][]{{""}, {""}});
    model.component("comp2").physics("ge3").feature("ge1").set("SourceTermQuantity", "none");
    model.component("comp2").physics("ge3").feature("ge1").set("CustomSourceTermUnit", "V");
    model.component("comp2").physics("ge3").feature("ge1").label("Constant Voltage (CV)");
    model.component("comp2").physics("ge3").feature("ge2").set("name", new String[][]{{"V"}, {"Vext"}});
    model.component("comp2").physics("ge3").feature("ge2")
         .set("equation", new String[][]{{"(isCCdisch==1)*((1-current/(iCC_0*(-1+2*ON))))+(isCCdisch!=1)*((step3(t[1/s])-current/iCC_0)*(ON>0)+(V+Rc*current)*(ON<=0))"}, {"Vext-(V+Rc*current)"}});
    model.component("comp2").physics("ge3").feature("ge2").set("initialValueU", new int[][]{{0}, {0}});
    model.component("comp2").physics("ge3").feature("ge2").set("initialValueUt", new int[][]{{0}, {0}});
    model.component("comp2").physics("ge3").feature("ge2").set("description", new String[][]{{""}, {""}});
    model.component("comp2").physics("ge3").feature("ge2").set("SourceTermQuantity", "none");
    model.component("comp2").physics("ge3").feature("ge2").set("CustomSourceTermUnit", "V");
    model.component("comp2").physics("ge3").feature("ge2").active(false);
    model.component("comp2").physics("ge3").feature("ge2").label("Constant Current (CC) [optional]");
    model.component("comp2").physics("ge4").label("Flow Mode: Choose One ");
    model.component("comp2").physics("ge4").feature("ge1").set("name", "c_in");
    model.component("comp2").physics("ge4").feature("ge1").set("equation", "c_in-c0");
    model.component("comp2").physics("ge4").feature("ge1").set("SourceTermQuantity", "none");
    model.component("comp2").physics("ge4").feature("ge1").set("CustomSourceTermUnit", "mM");
    model.component("comp2").physics("ge4").feature("ge1").label("Continuous");
    model.component("comp2").physics("ge4").feature("ge2").set("name", "c_in");
    model.component("comp2").physics("ge4").feature("ge2")
         .set("equation", "c_int-volFlow/batchVol*(comp2.c_out-c_in)");
    model.component("comp2").physics("ge4").feature("ge2").set("initialValueU", "c0");
    model.component("comp2").physics("ge4").feature("ge2").set("SourceTermQuantity", "none");
    model.component("comp2").physics("ge4").feature("ge2").set("CustomSourceTermUnit", "mM/s");

    return model;
  }

  public static Model run5(Model model) {
    model.component("comp2").physics("ge4").feature("ge2").active(false);
    model.component("comp2").physics("ge4").feature("ge2").label("Batch Flow [optional]");
    model.component("comp2").physics("ev2").label("Events Switching");
    model.component("comp2").physics("ev2").feature("ds1").set("dim", "ON");
    model.component("comp2").physics("ev2").feature("ds1").set("dimInit", 1);
    model.component("comp2").physics("ev2").feature("expl1").set("period", "tPer");
    model.component("comp2").physics("ev2").feature("expl1").set("reInitName", "ON");
    model.component("comp2").physics("ev2").feature("expl1").set("reInitValue", 1);
    model.component("comp2").physics("ev2").feature("expl2").set("start", "tSwitch");
    model.component("comp2").physics("ev2").feature("expl2").set("period", "tPer");
    model.component("comp2").physics("ev2").feature("expl2").set("reInitName", "ON");
    model.component("comp2").physics("ev2").feature("expl2").set("reInitValue", 0);
    model.component("comp2").physics("ev2").feature("impl1").set("condition", "tooHigh>0");
    model.component("comp2").physics("ev2").feature("impl1").set("reInitName", "ON");
    model.component("comp2").physics("ev2").feature("impl1").set("reInitValue", 0);
    model.component("comp2").physics("ev2").feature("impl1").active(false);
    model.component("comp2").physics("ev2").feature("impl1")
         .label("Implicit Threshold Upper [enable with implicit] ");
    model.component("comp2").physics("ev2").feature("impl2").set("condition", "tooLow<0");
    model.component("comp2").physics("ev2").feature("impl2").set("reInitName", "ON");
    model.component("comp2").physics("ev2").feature("impl2").set("reInitValue", 1);
    model.component("comp2").physics("ev2").feature("impl2").active(false);
    model.component("comp2").physics("ev2").feature("impl2")
         .label("Implicit Threshold Lower [enable with implicit] ");
    model.component("comp2").physics("ev2").feature("is1").set("indDim", new String[][]{{"tooHigh"}, {"tooLow"}});
    model.component("comp2").physics("ev2").feature("is1")
         .set("g", new String[][]{{"Vext-Vupper"}, {"Vext-Vlower"}});
    model.component("comp2").physics("ev2").feature("is1").set("dimInit", new int[][]{{0}, {0}});
    model.component("comp2").physics("ev2").feature("is1").set("dimDescr", new String[][]{{""}, {""}});
    model.component("comp2").physics("ev2").feature("is1").active(false);
    model.component("comp2").physics("ev2").feature("is1").label("Indicator States [enable with implicit]");
    model.component("comp2").physics("ge5").label("Probe Cumulative");
    model.component("comp2").physics("ge5").feature("ge1").set("name", "cumRem");
    model.component("comp2").physics("ge5").feature("ge1")
         .set("equation", "cumRemt+Mw/mass*volFlow*(comp2.c_out-c_in)");
    model.component("comp2").physics("ge5").feature("ge1").set("SourceTermQuantity", "none");
    model.component("comp2").physics("ge5").feature("ge1").set("CustomSourceTermUnit", "mg/g/s");
    model.component("comp2").physics("ge5").feature("ge1").label("Cumulative Removal");
    model.component("comp2").physics("ge5").feature("ge2").set("name", "cumCh");
    model.component("comp2").physics("ge5").feature("ge2").set("equation", "cumCht - comp2.current/mass");
    model.component("comp2").physics("ge5").feature("ge2").set("SourceTermQuantity", "none");
    model.component("comp2").physics("ge5").feature("ge2").set("CustomSourceTermUnit", "C/g/s");
    model.component("comp2").physics("ge5").feature("ge2").label("Cumulative Charge");
    model.component("comp3").physics("tcd3").label("Tertiary Current Distribution, Nernst-Planck 2");
    model.component("comp3").physics("tcd3").prop("Ac").set("Ac", "W*L");
    model.component("comp3").physics("tcd3").prop("SpeciesProperties").set("FromElectroneutrality", 2);
    model.component("comp3").physics("tcd3").feature("sp1").set("z", new String[][]{{"zK"}, {"zCl"}, {"zCa"}});
    model.component("comp3").physics("tcd3").feature("sp1").label("Species Charges");
    model.component("comp3").physics("tcd3").feature("ice1")
         .set("u", new String[][]{{"volFlow/L/W*isFlowThrough"}, {"0"}, {"0"}});
    model.component("comp3").physics("tcd3").feature("ice1").set("epsilonr_mat", "from_mat");
    model.component("comp3").physics("tcd3").feature("ice1")
         .set("epsilonr", new int[][]{{1}, {0}, {0}, {0}, {1}, {0}, {0}, {0}, {1}});
    model.component("comp3").physics("tcd3").feature("ice1")
         .set("D_cK", new String[][]{{"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}});
    model.component("comp3").physics("tcd3").feature("ice1")
         .set("D_cCl", new String[][]{{"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}});
    model.component("comp3").physics("tcd3").feature("ice1")
         .set("D_cCa", new String[][]{{"D_Ca"}, {"0"}, {"0"}, {"0"}, {"D_Ca"}, {"0"}, {"0"}, {"0"}, {"D_Ca"}});
    model.component("comp3").physics("tcd3").feature("init1")
         .set("initc", new String[][]{{"c0_K"}, {"c0"}, {"c0_Ca"}});
    model.component("comp3").physics("tcd3").feature("dcont1").set("pairDisconnect", true);
    model.component("comp3").physics("tcd3").feature("dcont1").label("Continuity");
    model.component("comp3").physics("tcd3").feature("pce1")
         .set("u", new String[][]{{"volFlow/L/W*isFlowThrough"}, {"0"}, {"0"}});
    model.component("comp3").physics("tcd3").feature("pce1").set("DiffusionMaterialList", "mat8");
    model.component("comp3").physics("tcd3").feature("pce1")
         .set("D_cK", new String[][]{{"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}, {"0"}, {"0"}, {"0"}, {"D_K"}});
    model.component("comp3").physics("tcd3").feature("pce1")
         .set("D_cCl", new String[][]{{"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}, {"0"}, {"0"}, {"0"}, {"D_Cl"}});
    model.component("comp3").physics("tcd3").feature("pce1").set("epsilonr_mat", "from_mat");
    model.component("comp3").physics("tcd3").feature("pce1")
         .set("epsilonr", new int[][]{{1}, {0}, {0}, {0}, {1}, {0}, {0}, {0}, {1}});
    model.component("comp3").physics("tcd3").feature("pce1").set("epsl", "pM");
    model.component("comp3").physics("tcd3").feature("pce1").set("epss", "1-ptot");
    model.component("comp3").physics("tcd3").feature("pce1").set("FilmResistanceType", "SurfaceResistance");
    model.component("comp3").physics("tcd3").feature("pce1")
         .set("Rfilm", "(1/k_film)*c0/min(min(cCl,cK),cCa) *Rc*a*vol");
    model.component("comp3").physics("tcd3").feature("pce1")
         .set("D_cCa", new String[][]{{"D_Ca"}, {"0"}, {"0"}, {"0"}, {"D_Ca"}, {"0"}, {"0"}, {"0"}, {"D_Ca"}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per1")
         .set("ElectrolyteSpecies", new String[][]{{"cK"}, {"cCl"}, {"cK3"}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per1")
         .set("ElectrolyteSpeciesForConcDependence", new String[][]{{"cK"}, {"cCl"}, {"cK3"}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per1").set("Viad", 0);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per1").active(false);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per1").label("Dummy");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2").set("Vi0", new int[][]{{0}, {1}, {0}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2").set("Eeq_ref", "pd + pm + Vpre_anode");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2").set("Eeq", "pd + pm + Vpre_anode");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2")
         .set("ElectrolyteSpecies", new String[][]{{"cK"}, {"cCl"}, {"cK3"}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2")
         .set("cref", new String[][]{{"cK"}, {"cCl"}, {"cCa"}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2").set("i0Type", "userdef");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2")
         .set("i0", "1/R_k2*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2")
         .set("ElectrolyteSpeciesForConcDependence", new String[][]{{"cK"}, {"cCl"}, {"cK3"}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2").set("Av", "a");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2").set("Viad", 0);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per2").label("Double Layer Reaction Anode");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3").set("Vi0", new int[][]{{-1}, {0}, {0}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3")
         .set("Eeq_ref", "pd + pm + Vpre_cathode");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3").set("Eeq", "pd + pm + Vpre_cathode");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3")
         .set("ElectrolyteSpecies", new String[][]{{"cK"}, {"cCl"}, {"cK3"}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3")
         .set("cref", new String[][]{{"cK"}, {"cCl"}, {"cCa"}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3").set("i0Type", "userdef");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3")
         .set("i0", "1/R_k2*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3")
         .set("ElectrolyteSpeciesForConcDependence", new String[][]{{"cK"}, {"cCl"}, {"cK3"}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3").set("Av", "a");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3").set("Viad", 0);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per3").label("Double Layer Reaction Cathode");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per4")
         .set("Vi0", new String[][]{{"-1/zK"}, {"0"}, {"0"}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per4")
         .set("Eeq_ref", "Eref -g*(soc_K-0.5) - gavg*soc_Ca -log(soc_K/(1-soc))*V_T + Vstab*(step_int(soc_K)-step_int(1-soc)-step_int(cK/0.1[M]))");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per4")
         .set("i0_ref", "1/Rint*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per4")
         .set("ElectrodeKinetics", "LinButlerVolmer");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per4").set("Av", "a");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per4").set("Viad", 0);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per4").active(false);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per4")
         .label("Intercalation Cathode 1 [enable with intercalation]");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per5")
         .set("Vi0", new String[][]{{"0"}, {"0"}, {"-1/zCa"}});
    model.component("comp3").physics("tcd3").feature("pce1").feature("per5")
         .set("Eeq_ref", "Eref_Ca -g_Ca*(soc_Ca-0.5) -gavg*soc_K -log(soc_Ca/(1-soc))*V_T + Vstab*(step_int(soc_Ca)-step_int(1-soc)-step_int(cCa/0.1[M]))");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per5")
         .set("i0_ref", "1/Rint*1/a*1/(F_const/(R_const*295[K]))/vol");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per5")
         .set("ElectrodeKinetics", "LinButlerVolmer");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per5").set("Av", "a");
    model.component("comp3").physics("tcd3").feature("pce1").feature("per5").set("Viad", 0);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per5").active(false);
    model.component("comp3").physics("tcd3").feature("pce1").feature("per5")
         .label("Intercalation Cathode 2 [enable with intercalation] ");
    model.component("comp3").physics("tcd3").feature("pot1").set("phisbnd", "V/2");
    model.component("comp3").physics("tcd3").feature("pot2").set("phisbnd", "-V/2");
    model.component("comp3").physics("tcd3").feature("reac1").set("R_cK", "(c_in_K-cK)*volFlow/ts/W/L");
    model.component("comp3").physics("tcd3").feature("reac1").set("R_cCl", "(c_in_Cl-cCl)*volFlow/ts/W/L");
    model.component("comp3").physics("tcd3").feature("reac1").set("R_cCa", "(c_in_Ca-cCa)*volFlow/ts/W/L");
    model.component("comp3").physics("tcd3").feature("reac1").label("Flow");
    model.component("comp3").physics("tcd3").feature("tel1").set("ThinLayerType", "IonExchangeMembrane");
    model.component("comp3").physics("tcd3").feature("tel1").set("dl", "Lmem");
    model.component("comp3").physics("tcd3").feature("tel1").set("ChargeCarryingSpeciesConcentration", 2);
    model.component("comp3").physics("tcd3").feature("tel1").active(false);
    model.component("comp3").physics("tcd3").feature("tel1").label("Membrane Anode [enable with membrane]");
    model.component("comp3").physics("tcd3").feature("tel2").set("ThinLayerType", "IonExchangeMembrane");
    model.component("comp3").physics("tcd3").feature("tel2").set("dl", "Lmem");
    model.component("comp3").physics("tcd3").feature("tel2").active(false);
    model.component("comp3").physics("tcd3").feature("tel2").label("Membrane Cathode [enable with membrane] ");
    model.component("comp3").physics("tcd3").feature("reac2").set("R_cK", "R_eK");
    model.component("comp3").physics("tcd3").feature("reac2").set("R_cCl", "R_eCl");
    model.component("comp3").physics("tcd3").feature("reac2").set("R_cCa", "R_eCa");
    model.component("comp3").physics("tcd3").feature("reac2").label("Reactions 2 [disable with intercalation]");
    model.component("comp3").physics("tcd3").feature("reac3").set("R_cK", "R_eK");
    model.component("comp3").physics("tcd3").feature("reac3").set("R_cCl", "R_eCl");
    model.component("comp3").physics("tcd3").feature("reac3").set("R_cCa", "R_eCa");
    model.component("comp3").physics("tcd3").feature("reac3").active(false);
    model.component("comp3").physics("tcd3").feature("reac3").label("Reactions 3 [enable with intercalation]");
    model.component("comp3").physics("tcd3").feature("weak3")
         .set("weakExpression", "(-test(cads_int_K)*d(cads_int_K,t)-d(cads_int_K,x1)*Dads_K*test(d(cads_int_K,x1)))");
    model.component("comp3").physics("tcd3").feature("weak3").active(false);
    model.component("comp3").physics("tcd3").feature("weak3").label("Particle Diffusion 1");
    model.component("comp3").physics("tcd3").feature("weak3").feature("aux1").set("initialValue", "cads_init");
    model.component("comp3").physics("tcd3").feature("weak4")
         .set("weakExpression", "(-test(cads_int_Ca)*d(cads_int_Ca,t)-d(cads_int_Ca,x1)*Dads_Ca*test(d(cads_int_Ca,x1)))");
    model.component("comp3").physics("tcd3").feature("weak4").active(false);
    model.component("comp3").physics("tcd3").feature("weak4").label("Particle Diffusion 2");
    model.component("comp3").physics("tcd3").feature("weak4").feature("aux1").set("initialValue", "cads_init/10");
    model.component("comp3").physics("tcd3").feature("weak1").set("weakExpression", "-(tcd3.R_cK)*test(cads_int_K)");
    model.component("comp3").physics("tcd3").feature("weak1").active(false);
    model.component("comp3").physics("tcd3").feature("weak1").label("Particle Boundary Condition 1");
    model.component("comp3").physics("tcd3").feature("weak2")
         .set("weakExpression", "-(tcd3.R_cCa)*test(cads_int_Ca)");
    model.component("comp3").physics("tcd3").feature("weak2").active(false);
    model.component("comp3").physics("tcd3").feature("weak2").label("Particle Boundary Condition 2");
    model.component("comp3").physics("tcd3").feature("in1")
         .set("c0", new String[][]{{"c_in_K"}, {"0"}, {"c_in_Ca"}});
    model.component("comp3").physics("tcd3").feature("in1").active(false);
    model.component("comp3").physics("tcd3").feature("in1").label("Inflow [enable with ft-CDI]");
    model.component("comp3").physics("tcd3").feature("out1").active(false);
    model.component("comp3").physics("tcd3").feature("out1").label("Outflow [enable with ft-CDI]");
    model.component("comp3").physics("dode5").label("Adsorption");
    model.component("comp3").physics("dode5").prop("Units").set("CustomSourceTermUnit", "mM/s");
    model.component("comp3").physics("dode5").feature("dode1")
         .set("f", new String[][]{{"-tcd3.R_cK"}, {"-tcd3.R_cCl"}, {"-tcd3.R_cCa"}});
    model.component("comp3").physics("dode5").feature("dode1").label("Adsorption 1");
    model.component("comp3").physics("dode5").feature("init1").set("cads_Cl", "c0_Cl*emCl");
    model.component("comp3").physics("dode5").feature("init1").set("cads_Ca", "c0_Ca*emCa");
    model.component("comp3").physics("dode5").feature("init1").set("cads_K", "c0_K*emK");
    model.component("comp3").physics("dode5").feature("dode2")
         .set("f", new String[][]{{"-tcd3.R_cK -volFlow_fcdi/vol*(cads_K-c0*emK)"}, {"-tcd3.R_cCl -volFlow_fcdi/vol*(cads_Cl-c0*emCl)"}, {"-tcd3.R_cCa -volFlow_fcdi/vol*(cads_Ca-c0*emCa)"}});
    model.component("comp3").physics("dode5").feature("dode2").active(false);
    model.component("comp3").physics("dode5").feature("dode2").label("Adsorption 2 [enable with FCDI]");
    model.component("comp3").physics("dode6").label("Local Donnan/Micropore potential");
    model.component("comp3").physics("dode6").prop("Units").set("CustomSourceTermUnit", "V/s");
    model.component("comp3").physics("dode6").feature("dode1")
         .set("f", new String[][]{{"((zK*cads_K+zCl*cads_Cl+zCa*cads_Ca) - (zK*cK*emK*exp(-zK*pd/V_T)+zCl*cCl*emCl*exp(-zCl*pd/V_T)+zCa*cCa*emCa*exp(-zCa*pd/V_T))) *1[V/s/mM]"}, {"tcd3.ivtot/Cdl"}});
    model.component("comp3").physics("dode6").feature("dode1").set("da", new int[][]{{0}, {0}, {0}, {1}});
    model.component("comp3").physics("dode6").feature("dode1").label("Donnan 1");
    model.component("comp3").physics("dode6").feature("dode2")
         .set("f", new String[][]{{"((zK*cads_K+zCl*cads_Cl+zCa*cads_Ca) - (zK*cK*emK*exp(-zK*pd/V_T)+zCl*cCl*emCl*exp(-zCl*pd/V_T)+zCa*cCa*emCa*exp(-zCa*pd/V_T))) *1[V/s/mM]"}, {"tcd3.ivtot/Cdl +volFlow_fcdi/vol*((cads_K-c0*emK)*zK +(cads_Cl-c0*emCl)*zCl  +(cads_Ca-c0*emCa)*zCa)*F_const/Cdl"}});
    model.component("comp3").physics("dode6").feature("dode2").set("da", new int[][]{{0}, {0}, {0}, {1}});
    model.component("comp3").physics("dode6").feature("dode2").active(false);
    model.component("comp3").physics("dode6").feature("dode2").label("Donnan 2 [enable with FCDI]");
    model.component("comp3").physics("ge6").label("Charging Mode: Choose One");
    model.component("comp3").physics("ge6").feature("ge1").set("name", new String[][]{{"V"}, {"Vext"}});
    model.component("comp3").physics("ge6").feature("ge1")
         .set("equation", new String[][]{{"V-(Vext*ON-Rc*current)"}, {"Vext-(step1(t[1/s]))"}});
    model.component("comp3").physics("ge6").feature("ge1").set("initialValueU", new int[][]{{0}, {0}});
    model.component("comp3").physics("ge6").feature("ge1").set("initialValueUt", new int[][]{{0}, {0}});
    model.component("comp3").physics("ge6").feature("ge1").set("description", new String[][]{{""}, {""}});
    model.component("comp3").physics("ge6").feature("ge1").set("SourceTermQuantity", "none");
    model.component("comp3").physics("ge6").feature("ge1").set("CustomSourceTermUnit", "V");
    model.component("comp3").physics("ge6").feature("ge1").label("Constant Voltage (CV)");
    model.component("comp3").physics("ge6").feature("ge2").set("name", new String[][]{{"V"}, {"Vext"}});
    model.component("comp3").physics("ge6").feature("ge2")
         .set("equation", new String[][]{{"(isCCdisch==1)*((1-current/(iCC_0*(-1+2*ON))))+(isCCdisch!=1)*((step3(t[1/s])-current/iCC_0)*(ON>0)+(V+Rc*current)*(ON<=0))"}, {"Vext-(V+Rc*current)"}});
    model.component("comp3").physics("ge6").feature("ge2").set("initialValueU", new int[][]{{0}, {0}});
    model.component("comp3").physics("ge6").feature("ge2").set("initialValueUt", new int[][]{{0}, {0}});
    model.component("comp3").physics("ge6").feature("ge2").set("description", new String[][]{{""}, {""}});
    model.component("comp3").physics("ge6").feature("ge2").set("SourceTermQuantity", "none");
    model.component("comp3").physics("ge6").feature("ge2").set("CustomSourceTermUnit", "V");
    model.component("comp3").physics("ge6").feature("ge2").active(false);
    model.component("comp3").physics("ge6").feature("ge2").label("Constant Current (CC) [optional]");
    model.component("comp3").physics("ge7").label("Flow Mode: Choose One ");
    model.component("comp3").physics("ge7").feature("ge1")
         .set("name", new String[][]{{"c_in_K"}, {"c_in_Ca"}, {"c_in_Cl"}});
    model.component("comp3").physics("ge7").feature("ge1")
         .set("equation", new String[][]{{"c_in_K-c0_K"}, {"c_in_Ca-c0_Ca"}, {"c_in_Cl-c0_Cl"}});
    model.component("comp3").physics("ge7").feature("ge1").set("initialValueU", new int[][]{{0}, {0}, {0}});
    model.component("comp3").physics("ge7").feature("ge1").set("initialValueUt", new int[][]{{0}, {0}, {0}});
    model.component("comp3").physics("ge7").feature("ge1").set("description", new String[][]{{""}, {""}, {""}});
    model.component("comp3").physics("ge7").feature("ge1").set("SourceTermQuantity", "none");
    model.component("comp3").physics("ge7").feature("ge1").set("CustomSourceTermUnit", "mM");
    model.component("comp3").physics("ge7").feature("ge1").label("Continuous");
    model.component("comp3").physics("ge7").feature("ge2")
         .set("name", new String[][]{{"c_in_K"}, {"c_in_Ca"}, {"c_in_Cl"}});
    model.component("comp3").physics("ge7").feature("ge2")
         .set("equation", new String[][]{{"c_in_Kt-volFlow/batchVol*(comp3.c_out_K-c_in_K)"}, {"c_in_Cat-volFlow/batchVol*(comp3.c_out_Ca-c_in_Ca)"}, {"c_in_Clt-volFlow/batchVol*(comp3.c_out_Cl-c_in_Cl)"}});
    model.component("comp3").physics("ge7").feature("ge2")
         .set("initialValueU", new String[][]{{"c0_K"}, {"c0_Ca"}, {"c0_Cl"}});
    model.component("comp3").physics("ge7").feature("ge2").set("initialValueUt", new int[][]{{0}, {0}, {0}});
    model.component("comp3").physics("ge7").feature("ge2").set("description", new String[][]{{""}, {""}, {""}});
    model.component("comp3").physics("ge7").feature("ge2").set("SourceTermQuantity", "none");
    model.component("comp3").physics("ge7").feature("ge2").set("CustomSourceTermUnit", "mM/s");
    model.component("comp3").physics("ge7").feature("ge2").active(false);
    model.component("comp3").physics("ge7").feature("ge2").label("Batch Flow [optional]");
    model.component("comp3").physics("ev3").label("Events Switching");
    model.component("comp3").physics("ev3").feature("ds1").set("dim", new String[][]{{"ON"}, {"sep"}});
    model.component("comp3").physics("ev3").feature("ds1").set("dimInit", new int[][]{{1}, {0}});
    model.component("comp3").physics("ev3").feature("ds1").set("dimDescr", new String[][]{{""}, {""}});
    model.component("comp3").physics("ev3").feature("expl1").set("period", "tPer");
    model.component("comp3").physics("ev3").feature("expl1").set("reInitName", "ON");
    model.component("comp3").physics("ev3").feature("expl1").set("reInitValue", 1);
    model.component("comp3").physics("ev3").feature("expl2").set("start", "tSwitch");
    model.component("comp3").physics("ev3").feature("expl2").set("period", "tPer");
    model.component("comp3").physics("ev3").feature("expl2").set("reInitName", new String[][]{{"ON"}, {"sep"}});
    model.component("comp3").physics("ev3").feature("expl2")
         .set("reInitValue", new String[][]{{"0"}, {"1/((cumRem_K_sep/c0_K)/((cumRem_Ca_sep+1e-5)/c0_Ca))"}});
    model.component("comp3").physics("ev3").feature("impl1").set("condition", "tooHigh>0");
    model.component("comp3").physics("ev3").feature("impl1").set("reInitName", "ON");
    model.component("comp3").physics("ev3").feature("impl1").set("reInitValue", 0);
    model.component("comp3").physics("ev3").feature("impl1").active(false);
    model.component("comp3").physics("ev3").feature("impl1")
         .label("Implicit Threshold Upper [enable with implicit] ");
    model.component("comp3").physics("ev3").feature("impl2").set("condition", "tooLow<0");
    model.component("comp3").physics("ev3").feature("impl2").set("reInitName", "ON");
    model.component("comp3").physics("ev3").feature("impl2").set("reInitValue", 1);
    model.component("comp3").physics("ev3").feature("impl2").active(false);
    model.component("comp3").physics("ev3").feature("impl2")
         .label("Implicit Threshold Lower [enable with implicit] ");
    model.component("comp3").physics("ev3").feature("is1").set("indDim", new String[][]{{"tooHigh"}, {"tooLow"}});
    model.component("comp3").physics("ev3").feature("is1")
         .set("g", new String[][]{{"Vext-Vupper"}, {"Vext-Vlower"}});
    model.component("comp3").physics("ev3").feature("is1").set("dimInit", new int[][]{{0}, {0}});
    model.component("comp3").physics("ev3").feature("is1").set("dimDescr", new String[][]{{""}, {""}});
    model.component("comp3").physics("ev3").feature("is1").active(false);
    model.component("comp3").physics("ev3").feature("is1").label("Indicator States [enable with implicit]");
    model.component("comp3").physics("ge8").label("Probe Cumulative");
    model.component("comp3").physics("ge8").feature("ge1")
         .set("name", new String[][]{{"cumRem_K"}, {"cumRem_Ca"}, {"cumRem_Cl"}});
    model.component("comp3").physics("ge8").feature("ge1")
         .set("equation", new String[][]{{"(cumRem_Kt+(volFlow*(comp3.c_out_K-c_in_K))*Mw/mass)"}, {"(cumRem_Cat+(volFlow*(comp3.c_out_Ca-c_in_Ca))*Mw/mass)"}, {"(cumRem_Clt+(volFlow*(comp3.c_out_Cl-c_in_Cl))*Mw/mass)"}});
    model.component("comp3").physics("ge8").feature("ge1").set("initialValueU", new int[][]{{0}, {0}, {0}});
    model.component("comp3").physics("ge8").feature("ge1").set("initialValueUt", new int[][]{{0}, {0}, {0}});
    model.component("comp3").physics("ge8").feature("ge1").set("description", new String[][]{{""}, {""}, {""}});
    model.component("comp3").physics("ge8").feature("ge1").set("SourceTermQuantity", "none");
    model.component("comp3").physics("ge8").feature("ge1").set("CustomSourceTermUnit", "mg/g/s");
    model.component("comp3").physics("ge8").feature("ge1").label("Cumulative Removal");
    model.component("comp3").physics("ge8").feature("ge2").set("name", "cumCh");
    model.component("comp3").physics("ge8").feature("ge2").set("equation", "comp3.cumCht-comp3.current/mass");
    model.component("comp3").physics("ge8").feature("ge2").set("SourceTermQuantity", "none");
    model.component("comp3").physics("ge8").feature("ge2").set("CustomSourceTermUnit", "C/g/s");
    model.component("comp3").physics("ge8").feature("ge2").label("Cumulative Charge");
    model.component("comp3").physics("ge8").feature("ge3")
         .set("name", new String[][]{{"cumRem_K_sep"}, {"cumRem_Ca_sep"}, {"cumRem_Cl_sep"}});
    model.component("comp3").physics("ge8").feature("ge3")
         .set("equation", new String[][]{{"(cumRem_K_sept+(volFlow*(comp3.c_out_K-c_in_K))*Mw/mass)*(ON>0)+(cumRem_K_sep*(ON<=0))[1/s]"}, {"(cumRem_Ca_sept+(volFlow*(comp3.c_out_Ca-c_in_Ca))*Mw/mass)*(ON>0)+(cumRem_Ca_sep*(ON<=0))[1/s]"}, {"(cumRem_Cl_sept+(volFlow*(comp3.c_out_Cl-c_in_Cl))*Mw/mass)*(ON>0)+(cumRem_Cl_sep*(ON<=0))[1/s]"}});
    model.component("comp3").physics("ge8").feature("ge3").set("initialValueU", new int[][]{{0}, {0}, {0}});
    model.component("comp3").physics("ge8").feature("ge3").set("initialValueUt", new int[][]{{0}, {0}, {0}});
    model.component("comp3").physics("ge8").feature("ge3").set("description", new String[][]{{""}, {""}, {""}});
    model.component("comp3").physics("ge8").feature("ge3").set("SourceTermQuantity", "none");
    model.component("comp3").physics("ge8").feature("ge3").set("CustomSourceTermUnit", "mg/g/s");
    model.component("comp3").physics("ge8").feature("ge3").label("Cumulative Removal (for separation)");

    model.component("comp1").multiphysics("rfd1").active(false);

    model.component("comp1").mesh("mesh1").feature("size").set("hauto", 3);
    model.component("comp1").mesh("mesh1").feature("size").set("table", "cfd");
    model.component("comp1").mesh("mesh1").feature("size1").set("table", "cfd");
    model.component("comp1").mesh("mesh1").feature("cr1").selection("boundary")
         .set(2, 3, 4, 5, 8, 10, 11, 13, 14, 15);
    model.component("comp1").mesh("mesh1").feature("ftri2").active(false);
    model.component("comp1").mesh("mesh1").feature("ftri2").set("xscale", 0.1);
    model.component("comp1").mesh("mesh1").feature("ftri2").set("yscale", 15);
    model.component("comp1").mesh("mesh1").feature("ftri2").set("smoothmaxiter", 8);
    model.component("comp1").mesh("mesh1").feature("ftri2").set("smoothmaxdepth", 8);
    model.component("comp1").mesh("mesh1").feature("ftri1").set("xscale", 0.1);
    model.component("comp1").mesh("mesh1").feature("ftri1").set("yscale", 15);
    model.component("comp1").mesh("mesh1").feature("ftri1").set("smoothmaxiter", 8);
    model.component("comp1").mesh("mesh1").feature("ftri1").set("smoothmaxdepth", 8);
    model.component("comp1").mesh("mesh1").feature("ftri1").feature("size1").set("hauto", 4);
    model.component("comp1").mesh("mesh1").feature("bl1").set("sharpcorners", "trim");
    model.component("comp1").mesh("mesh1").feature("bl1").set("smoothmaxiter", 8);
    model.component("comp1").mesh("mesh1").feature("bl1").set("smoothmaxdepth", 16);
    model.component("comp1").mesh("mesh1").feature("bl1").set("method", "legacy60");
    model.component("comp1").mesh("mesh1").feature("bl1").feature("blp1").set("blnlayers", 2);
    model.component("comp1").mesh("mesh1").feature("bl1").feature("blp1").set("blhminfact", 5);
    model.component("comp1").mesh("mesh1").feature("ref1").active(false);
    model.component("comp1").mesh("mesh1").feature("ref1").label("Refine 1 [enable with FCDI]");
    model.component("comp1").mesh("mesh1").run();
    model.component("comp2").mesh("mesh3").feature("size").set("hauto", 3);
    model.component("comp2").mesh("mesh3").feature("size1").set("hauto", 2);
    model.component("comp2").mesh("mesh3").run();
    model.component("comp3").mesh("mesh4").label("Mesh 3");
    model.component("comp3").mesh("mesh4").feature("size").set("hauto", 2);
    model.component("comp3").mesh("mesh4").feature("size1").set("hauto", 1);
    model.component("comp3").mesh("mesh4").run();

    model.component("comp2").probe("dom3").label("effluent_concentration [disable with ft-CDI]");
    model.component("comp2").probe("dom3").set("probename", "c_out");
    model.component("comp2").probe("dom3").set("expr", "(cK+cCl)/2");
    model.component("comp2").probe("dom3").set("unit", "mol/m^3");
    model.component("comp2").probe("dom3").set("descr", "(cK+cCl)/2");
    model.component("comp2").probe("dom3").set("table", "tbl1");
    model.component("comp2").probe("dom3").set("window", "window2");
    model.component("comp2").probe("dom4").label("total_current");
    model.component("comp2").probe("dom4").set("type", "integral");
    model.component("comp2").probe("dom4").set("probename", "current");
    model.component("comp2").probe("dom4").set("expr", "tcd2.ivtot*W*L");
    model.component("comp2").probe("dom4").set("unit", "A");
    model.component("comp2").probe("dom4").set("descr", "tcd2.ivtot*W*L");
    model.component("comp2").probe("dom4").set("table", "tbl1");
    model.component("comp2").probe("dom4").set("window", "window2");
    model.component("comp2").probe("var2").label("total_voltage");
    model.component("comp2").probe("var2").set("probename", "Vtot");
    model.component("comp2").probe("var2").set("expr", "Vext");
    model.component("comp2").probe("var2").set("descr", "State variable Vext");
    model.component("comp2").probe("var2").set("table", "tbl1");
    model.component("comp2").probe("var2").set("window", "window2");
    model.component("comp2").probe("var2").set("unit", "1");

    return model;
  }

  public static Model run6(Model model) {
    model.component("comp2").probe("dom12").active(false);
    model.component("comp2").probe("dom12").label("State of charge [enable with intercalation]");
    model.component("comp2").probe("dom12").set("probename", "soc_probe");
    model.component("comp2").probe("dom12").set("expr", "cads_surf/cads_max");
    model.component("comp2").probe("dom12").set("unit", "1");
    model.component("comp2").probe("dom12").set("descr", "cads_surf/cads_max");
    model.component("comp2").probe("dom12").set("table", "tbl1");
    model.component("comp2").probe("dom12").set("window", "window2");
    model.component("comp2").probe("point4").active(false);
    model.component("comp2").probe("point4").label("effluent_ft-CDI [enable with ft-CDI]");
    model.component("comp2").probe("point4").set("probename", "c_out");
    model.component("comp2").probe("point4").set("expr", "(cK+cCl)/2");
    model.component("comp2").probe("point4").set("unit", "mol/m^3");
    model.component("comp2").probe("point4").set("descr", "(cK+cCl)/2");
    model.component("comp2").probe("point4").set("table", "tbl1");
    model.component("comp2").probe("point4").set("window", "window2");
    model.component("comp1").probe("bnd1").label("effluent_concentration");
    model.component("comp1").probe("bnd1").set("probename", "c_out");
    model.component("comp1").probe("bnd1").set("expr", "(cK+cCl)/2");
    model.component("comp1").probe("bnd1").set("unit", "mol/m^3");
    model.component("comp1").probe("bnd1").set("descr", "(cK+cCl)/2");
    model.component("comp1").probe("bnd1").set("table", "tbl1");
    model.component("comp1").probe("bnd1").set("window", "window2");
    model.component("comp1").probe("dom1").label("total_current");
    model.component("comp1").probe("dom1").set("type", "integral");
    model.component("comp1").probe("dom1").set("probename", "current");
    model.component("comp1").probe("dom1").set("expr", "tcd.ivtot*W");
    model.component("comp1").probe("dom1").set("unit", "A");
    model.component("comp1").probe("dom1").set("descr", "tcd.ivtot*W");
    model.component("comp1").probe("dom1").set("table", "tbl1");
    model.component("comp1").probe("dom1").set("window", "window2");
    model.component("comp1").probe("var1").label("total_voltage");
    model.component("comp1").probe("var1").set("probename", "Vtot");
    model.component("comp1").probe("var1").set("expr", "Vext");
    model.component("comp1").probe("var1").set("unit", "V");
    model.component("comp1").probe("var1").set("descr", "State variable Vext");
    model.component("comp1").probe("var1").set("table", "tbl1");
    model.component("comp1").probe("var1").set("window", "window2");
    model.component("comp1").probe("dom2").active(false);
    model.component("comp1").probe("dom2").label("State of Charge [enable with intercalation]");
    model.component("comp1").probe("dom2").set("probename", "soc_probe");
    model.component("comp1").probe("dom2").set("expr", "cads_surf/cads_max");
    model.component("comp1").probe("dom2").set("unit", "");
    model.component("comp1").probe("dom2").set("descr", "cads_surf/cads_max");
    model.component("comp1").probe("dom2").set("table", "tbl1");
    model.component("comp1").probe("dom2").set("window", "window2");
    model.component("comp3").probe("dom6").label("total_current");
    model.component("comp3").probe("dom6").set("type", "integral");
    model.component("comp3").probe("dom6").set("probename", "current");
    model.component("comp3").probe("dom6").set("expr", "tcd3.ivtot*W*L");
    model.component("comp3").probe("dom6").set("unit", "A");
    model.component("comp3").probe("dom6").set("descr", "tcd3.ivtot*W*L");
    model.component("comp3").probe("dom6").set("table", "tbl1");
    model.component("comp3").probe("dom6").set("window", "window2");
    model.component("comp3").probe("var3").label("total_voltage");
    model.component("comp3").probe("var3").set("probename", "Vtot");
    model.component("comp3").probe("var3").set("expr", "Vext");
    model.component("comp3").probe("var3").set("descr", "State variable Vext");
    model.component("comp3").probe("var3").set("table", "tbl1");
    model.component("comp3").probe("var3").set("window", "window2");
    model.component("comp3").probe("var3").set("unit", "1");
    model.component("comp3").probe("dom5").label("effluent_Cl");
    model.component("comp3").probe("dom5").set("probename", "c_out_Cl");
    model.component("comp3").probe("dom5").set("expr", "cCl");
    model.component("comp3").probe("dom5").set("unit", "mol/m^3");
    model.component("comp3").probe("dom5").set("descr", "Concentration");
    model.component("comp3").probe("dom5").set("table", "tbl1");
    model.component("comp3").probe("dom5").set("window", "window2");
    model.component("comp3").probe("dom7").label("effluent_K");
    model.component("comp3").probe("dom7").set("probename", "c_out_K");
    model.component("comp3").probe("dom7").set("expr", "cK");
    model.component("comp3").probe("dom7").set("unit", "mol/m^3");
    model.component("comp3").probe("dom7").set("descr", "Concentration");
    model.component("comp3").probe("dom7").set("table", "tbl1");
    model.component("comp3").probe("dom7").set("window", "window2");
    model.component("comp3").probe("dom8").label("effluent_Ca");
    model.component("comp3").probe("dom8").set("probename", "c_out_Ca");
    model.component("comp3").probe("dom8").set("expr", "cCa");
    model.component("comp3").probe("dom8").set("unit", "mol/m^3");
    model.component("comp3").probe("dom8").set("descr", "Concentration");
    model.component("comp3").probe("dom8").set("table", "tbl1");
    model.component("comp3").probe("dom8").set("window", "window2");
    model.component("comp3").probe("dom13").active(false);
    model.component("comp3").probe("dom13").label("State of Charge [enable with intercalation] ");
    model.component("comp3").probe("dom13").set("probename", "soc_probe");
    model.component("comp3").probe("dom13").set("expr", "soc");
    model.component("comp3").probe("dom13").set("unit", "1");
    model.component("comp3").probe("dom13").set("descr", "");
    model.component("comp3").probe("dom13").set("table", "tbl1");
    model.component("comp3").probe("dom13").set("window", "window2");
    model.component("comp3").probe("dom14").active(false);
    model.component("comp3").probe("dom14").label("State of Charge K [enable with intercalation]  ");
    model.component("comp3").probe("dom14").set("probename", "soc_probe_K");
    model.component("comp3").probe("dom14").set("expr", "soc_average_K");
    model.component("comp3").probe("dom14").set("unit", "1");
    model.component("comp3").probe("dom14").set("descr", "");
    model.component("comp3").probe("dom14").set("table", "tbl1");
    model.component("comp3").probe("dom14").set("window", "window2");
    model.component("comp3").probe("dom15").active(false);
    model.component("comp3").probe("dom15").label("State of Charge Ca [enable with intercalation]   ");
    model.component("comp3").probe("dom15").set("probename", "soc_probe_Ca");
    model.component("comp3").probe("dom15").set("expr", "soc_average_Ca");
    model.component("comp3").probe("dom15").set("unit", "1");
    model.component("comp3").probe("dom15").set("descr", "");
    model.component("comp3").probe("dom15").set("table", "tbl1");
    model.component("comp3").probe("dom15").set("window", "window2");
    model.component("comp3").probe("point1").active(false);
    model.component("comp3").probe("point1").label("effluent_K_ft");
    model.component("comp3").probe("point1").set("probename", "c_out_K");
    model.component("comp3").probe("point1").set("expr", "cK");
    model.component("comp3").probe("point1").set("unit", "mol/m^3");
    model.component("comp3").probe("point1").set("descr", "Concentration");
    model.component("comp3").probe("point1").set("table", "tbl1");
    model.component("comp3").probe("point1").set("window", "window2");
    model.component("comp3").probe("point2").active(false);
    model.component("comp3").probe("point2").label("effluent_Ca_ft ");
    model.component("comp3").probe("point2").set("probename", "c_out_Ca");
    model.component("comp3").probe("point2").set("expr", "cCa");
    model.component("comp3").probe("point2").set("unit", "mol/m^3");
    model.component("comp3").probe("point2").set("descr", "Concentration");
    model.component("comp3").probe("point2").set("table", "tbl1");
    model.component("comp3").probe("point2").set("window", "window2");
    model.component("comp3").probe("point3").active(false);
    model.component("comp3").probe("point3").label("effluent_Cl_ft  ");
    model.component("comp3").probe("point3").set("probename", "c_out_Cl");
    model.component("comp3").probe("point3").set("expr", "cCl");
    model.component("comp3").probe("point3").set("unit", "mol/m^3");
    model.component("comp3").probe("point3").set("descr", "Concentration");
    model.component("comp3").probe("point3").set("table", "tbl1");
    model.component("comp3").probe("point3").set("window", "window2");

    model.component("comp1").physics("br").feature("fmp1").set("epsilon_p_mat", "from_mat");

    model.study().create("std1");
    model.study("std1").create("stat", "Stationary");
    model.study("std1").create("time", "Transient");
    model.study("std1").feature("stat")
         .set("activate", new String[]{"br", "on", "tcd", "off", "Veff", "off", "ge", "off", "ev", "off", 
         "dode", "off", "dode3", "off", "ge2", "off", "tcd2", "off", "dode2", "off", 
         "dode4", "off", "ge3", "off", "ge4", "off", "ev2", "off", "ge5", "off", 
         "tcd3", "off", "dode5", "off", "dode6", "off", "ge6", "off", "ge7", "off", 
         "ev3", "off", "ge8", "off", "frame:spatial1", "on", "frame:spatial2", "on", "frame:spatial3", "on", 
         "frame:material1", "on", "frame:material3", "on", "frame:material4", "on"});
    model.study("std1").feature("time")
         .set("activate", new String[]{"br", "off", "tcd", "on", "Veff", "on", "ge", "on", "ev", "on", 
         "dode", "on", "dode3", "on", "ge2", "on", "tcd2", "off", "dode2", "off", 
         "dode4", "off", "ge3", "off", "ge4", "off", "ev2", "off", "ge5", "off", 
         "tcd3", "off", "dode5", "off", "dode6", "off", "ge6", "off", "ge7", "off", 
         "ev3", "off", "ge8", "off", "frame:spatial1", "on", "frame:spatial2", "on", "frame:spatial3", "on", 
         "frame:material1", "on", "frame:material3", "on", "frame:material4", "on"});
    model.study("std1").feature("time").set("activateCoupling", new String[]{"rfd1", "on"});
    model.study().create("std2");
    model.study("std2").create("time", "Transient");
    model.study("std2").feature("time")
         .set("activate", new String[]{"br", "off", "tcd", "off", "Veff", "off", "ge", "off", "ev", "off", 
         "dode", "off", "dode3", "off", "ge2", "off", "tcd2", "on", "dode2", "on", 
         "dode4", "on", "ge3", "on", "ge4", "on", "ev2", "on", "ge5", "on", 
         "tcd3", "off", "dode5", "off", "dode6", "off", "ge6", "off", "ge7", "off", 
         "ev3", "off", "ge8", "off", "frame:spatial1", "on", "frame:spatial2", "on", "frame:spatial3", "on", 
         "frame:material1", "on", "frame:material3", "on", "frame:material4", "on"});
    model.study("std2").feature("time").set("activateCoupling", new String[]{"rfd1", "on"});
    model.study().create("std3");
    model.study("std3").create("time", "Transient");
    model.study("std3").feature("time")
         .set("activate", new String[]{"br", "off", "tcd", "off", "Veff", "off", "ge", "off", "ev", "off", 
         "dode", "off", "dode3", "off", "ge2", "off", "tcd2", "off", "dode2", "off", 
         "dode4", "off", "ge3", "off", "ge4", "off", "ev2", "off", "ge5", "off", 
         "tcd3", "on", "dode5", "on", "dode6", "on", "ge6", "on", "ge7", "on", 
         "ev3", "on", "ge8", "on", "frame:spatial1", "on", "frame:spatial2", "on", "frame:spatial3", "on", 
         "frame:material1", "on", "frame:material3", "on", "frame:material4", "on"});
    model.study("std3").feature("time").set("activateCoupling", new String[]{"rfd1", "on"});

    model.sol().create("sol3");
    model.sol("sol3").study("std1");
    model.sol("sol3").create("st1", "StudyStep");
    model.sol("sol3").create("v1", "Variables");
    model.sol("sol3").create("s1", "Stationary");
    model.sol("sol3").create("su1", "StoreSolution");
    model.sol("sol3").create("st2", "StudyStep");
    model.sol("sol3").create("v2", "Variables");
    model.sol("sol3").create("t1", "Time");
    model.sol("sol3").feature("s1").create("fc1", "FullyCoupled");
    model.sol("sol3").feature("s1").create("d1", "Direct");
    model.sol("sol3").feature("s1").create("i1", "Iterative");
    model.sol("sol3").feature("s1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("pr").create("va1", "Vanka");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("po").create("va1", "Vanka");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol3").feature("s1").feature().remove("fcDef");
    model.sol("sol3").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol3").feature("t1").create("d1", "Direct");
    model.sol("sol3").feature("t1").create("i1", "Iterative");
    model.sol("sol3").feature("t1").create("i2", "Iterative");
    model.sol("sol3").feature("t1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("pr").create("so1", "SOR");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("po").create("so1", "SOR");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol3").feature("t1").feature("i2").create("mg1", "Multigrid");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("pr").create("so1", "SOR");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("po").create("so1", "SOR");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol3").feature("t1").feature().remove("fcDef");
    model.sol().create("sol5");
    model.sol("sol5").study("std1");
    model.sol("sol5").label("Parametric Solutions 1");
    model.sol().create("sol9");

    model.result().dataset().remove("dset10");
    model.result().dataset("dset1").set("solution", "sol9");
    model.result().dataset().remove("dset11");
    model.result().dataset("dset2").set("solution", "sol9");
    model.result().dataset().remove("dset12");
    model.result().dataset("dset3").set("solution", "sol9");

    model.sol("sol9").attach("std1");
    model.sol("sol9").create("st1", "StudyStep");
    model.sol("sol9").create("v1", "Variables");
    model.sol("sol9").create("s1", "Stationary");
    model.sol("sol9").create("su1", "StoreSolution");
    model.sol("sol9").create("st2", "StudyStep");
    model.sol("sol9").create("v2", "Variables");
    model.sol("sol9").create("t1", "Time");
    model.sol("sol9").feature("s1").create("fc1", "FullyCoupled");
    model.sol("sol9").feature("s1").create("d1", "Direct");
    model.sol("sol9").feature("s1").create("i1", "Iterative");
    model.sol("sol9").feature("s1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("pr").create("va1", "Vanka");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("po").create("va1", "Vanka");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol9").feature("s1").feature().remove("fcDef");
    model.sol("sol9").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol9").feature("t1").create("d1", "Direct");
    model.sol("sol9").feature("t1").create("i1", "Iterative");
    model.sol("sol9").feature("t1").create("i2", "Iterative");
    model.sol("sol9").feature("t1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("pr").create("so1", "SOR");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("po").create("so1", "SOR");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol9").feature("t1").feature("i2").create("mg1", "Multigrid");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("pr").create("so1", "SOR");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("po").create("so1", "SOR");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol9").feature("t1").feature().remove("fcDef");
    model.sol().create("sol8");

    model.result().dataset().remove("dset13");
    model.result().dataset("dset7").set("solution", "sol8");
    model.result().dataset().remove("dset14");
    model.result().dataset("dset8").set("solution", "sol8");
    model.result().dataset().remove("dset15");
    model.result().dataset("dset9").set("solution", "sol8");

    model.sol("sol8").attach("std2");
    model.sol("sol8").create("st1", "StudyStep");
    model.sol("sol8").create("v1", "Variables");
    model.sol("sol8").create("t1", "Time");
    model.sol("sol8").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol8").feature("t1").create("d1", "Direct");
    model.sol("sol8").feature("t1").create("i1", "Iterative");
    model.sol("sol8").feature("t1").create("i2", "Iterative");
    model.sol("sol8").feature("t1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("pr").create("sl1", "SORLine");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("po").create("sl1", "SORLine");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol8").feature("t1").feature("i2").create("mg1", "Multigrid");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("pr").create("sl1", "SORLine");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("po").create("sl1", "SORLine");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol8").feature("t1").feature().remove("fcDef");
    model.sol().create("sol11");

    model.result().dataset().remove("dset13");
    model.result().dataset("dset4").set("solution", "sol11");
    model.result().dataset().remove("dset14");
    model.result().dataset("dset5").set("solution", "sol11");
    model.result().dataset().remove("dset15");
    model.result().dataset("dset6").set("solution", "sol11");

    model.sol("sol11").attach("std3");
    model.sol("sol11").create("st1", "StudyStep");
    model.sol("sol11").create("v1", "Variables");
    model.sol("sol11").create("t1", "Time");
    model.sol("sol11").feature("t1").create("fc1", "FullyCoupled");
    model.sol("sol11").feature("t1").create("d1", "Direct");
    model.sol("sol11").feature("t1").create("i1", "Iterative");
    model.sol("sol11").feature("t1").create("i2", "Iterative");
    model.sol("sol11").feature("t1").feature("i1").create("mg1", "Multigrid");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("pr").create("sl1", "SORLine");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("po").create("sl1", "SORLine");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol11").feature("t1").feature("i2").create("mg1", "Multigrid");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("pr").create("sl1", "SORLine");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("po").create("sl1", "SORLine");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("cs").create("d1", "Direct");
    model.sol("sol11").feature("t1").feature().remove("fcDef");

    model.result().dataset().create("mesh1", "Mesh");
    model.result().dataset().create("avh1", "Average");
    model.result().dataset().create("int1", "Integral");
    model.result().dataset().create("avh2", "Average");
    model.result().dataset().create("int2", "Integral");
    model.result().dataset().create("avh3", "Average");
    model.result().dataset().create("int3", "Integral");
    model.result().dataset().create("avh4", "Average");
    model.result().dataset().create("avh5", "Average");
    model.result().dataset().create("avh6", "Average");
    model.result().dataset().create("avh7", "Average");
    model.result().dataset().create("avh8", "Average");
    model.result().dataset().create("avh9", "Average");
    model.result().dataset().create("avh10", "Average");
    model.result().dataset().create("avh11", "Average");
    model.result().dataset().create("avh12", "Average");
    model.result().dataset().create("avh13", "Average");
    model.result().dataset().create("avh14", "Average");
    model.result().dataset("dset4").set("probetag", "var2");
    model.result().dataset("dset4").set("comp", "comp2");
    model.result().dataset("avh1").set("probetag", "dom3");
    model.result().dataset("avh1").set("data", "dset4");
    model.result().dataset("avh1").selection().geom("geom3", 1);
    model.result().dataset("avh1").selection().set(2);
    model.result().dataset("int1").set("probetag", "dom4");
    model.result().dataset("int1").set("data", "dset4");
    model.result().dataset("int1").selection().geom("geom3", 1);
    model.result().dataset("int1").selection().set(1);
    model.result().dataset("dset5").set("probetag", "var1");
    model.result().dataset("dset5").set("comp", "comp1");
    model.result().dataset("avh2").set("probetag", "bnd1");
    model.result().dataset("avh2").set("data", "dset5");
    model.result().dataset("avh2").selection().geom("geom1", 1);
    model.result().dataset("avh2").selection().set(16);
    model.result().dataset("int2").set("probetag", "dom1");
    model.result().dataset("int2").set("data", "dset5");
    model.result().dataset("int2").selection().geom("geom1", 2);
    model.result().dataset("int2").selection().set(4);
    model.result().dataset("avh3").set("probetag", "dom2");
    model.result().dataset("avh3").set("data", "dset5");
    model.result().dataset("dset6").set("probetag", "dom8");
    model.result().dataset("int3").set("probetag", "dom6");
    model.result().dataset("int3").set("data", "dset6");
    model.result().dataset("int3").selection().geom("geom4", 1);
    model.result().dataset("int3").selection().set(1);
    model.result().dataset("avh4").set("probetag", "dom5");
    model.result().dataset("avh4").set("data", "dset6");
    model.result().dataset("avh4").selection().geom("geom4", 1);
    model.result().dataset("avh4").selection().set(2);
    model.result().dataset("avh5").set("probetag", "dom7");
    model.result().dataset("avh5").set("data", "dset6");
    model.result().dataset("avh5").selection().geom("geom4", 1);
    model.result().dataset("avh5").selection().set(2);
    model.result().dataset("avh6").set("probetag", "dom8");
    model.result().dataset("avh6").set("data", "dset6");
    model.result().dataset("avh6").selection().geom("geom4", 1);
    model.result().dataset("avh6").selection().set(2);
    model.result().dataset("avh7").set("probetag", "dom13");
    model.result().dataset("avh7").set("data", "dset6");
    model.result().dataset("avh8").set("probetag", "dom14");
    model.result().dataset("avh8").set("data", "dset6");
    model.result().dataset("avh9").set("probetag", "dom15");
    model.result().dataset("avh9").set("data", "dset6");
    model.result().dataset("dset10").set("solution", "sol11");
    model.result().dataset("dset11").set("solution", "sol11");
    model.result().dataset("dset12").set("solution", "sol11");
    model.result().dataset("avh10").set("probetag", "point1");
    model.result().dataset("avh10").set("data", "dset6");
    model.result().dataset("avh11").set("probetag", "point2");
    model.result().dataset("avh11").set("data", "dset6");
    model.result().dataset("avh12").set("probetag", "point3");
    model.result().dataset("avh12").set("data", "dset6");
    model.result().dataset("avh13").set("probetag", "dom12");
    model.result().dataset("avh13").set("data", "dset4");
    model.result().dataset("avh14").set("probetag", "point4");
    model.result().dataset("avh14").set("data", "dset4");
    model.result().numerical().create("gev1", "EvalGlobal");
    model.result().numerical().create("gev2", "EvalGlobal");
    model.result().numerical().create("gev3", "EvalGlobal");
    model.result().numerical().create("pev1", "EvalPoint");
    model.result().numerical().create("pev2", "EvalPoint");
    model.result().numerical().create("gev4", "EvalGlobal");
    model.result().numerical().create("pev3", "EvalPoint");
    model.result().numerical().create("pev4", "EvalPoint");
    model.result().numerical().create("gev5", "EvalGlobal");
    model.result().numerical().create("pev5", "EvalPoint");
    model.result().numerical().create("pev6", "EvalPoint");
    model.result().numerical().create("gev6", "EvalGlobal");
    model.result().numerical().create("pev7", "EvalPoint");
    model.result().numerical().create("pev8", "EvalPoint");
    model.result().numerical().create("pev9", "EvalPoint");
    model.result().numerical().create("pev10", "EvalPoint");
    model.result().numerical().create("pev11", "EvalPoint");
    model.result().numerical().create("pev12", "EvalPoint");
    model.result().numerical().create("gev7", "EvalGlobal");
    model.result().numerical().create("gev8", "EvalGlobal");
    model.result().numerical().create("gev9", "EvalGlobal");
    model.result().numerical().create("gev10", "EvalGlobal");
    model.result().numerical().create("gev11", "EvalGlobal");
    model.result().numerical().create("gev12", "EvalGlobal");
    model.result().numerical().create("pev13", "EvalPoint");
    model.result().numerical().create("pev14", "EvalPoint");
    model.result().numerical().create("pev15", "EvalPoint");
    model.result().numerical().create("pev16", "EvalPoint");
    model.result().numerical().create("pev17", "EvalPoint");
    model.result().numerical("pev1").set("probetag", "dom3");
    model.result().numerical("pev2").set("probetag", "dom4");
    model.result().numerical("gev4").set("data", "dset4");
    model.result().numerical("gev4").set("probetag", "var2");
    model.result().numerical("pev3").set("probetag", "bnd1");
    model.result().numerical("pev4").set("probetag", "dom1");
    model.result().numerical("gev5").set("data", "dset5");
    model.result().numerical("gev5").set("probetag", "var1");
    model.result().numerical("pev5").set("probetag", "dom2");
    model.result().numerical("pev6").set("probetag", "dom6");
    model.result().numerical("gev6").set("data", "dset6");
    model.result().numerical("gev6").set("probetag", "var3");
    model.result().numerical("pev7").set("probetag", "dom5");
    model.result().numerical("pev8").set("probetag", "dom7");
    model.result().numerical("pev9").set("probetag", "dom8");
    model.result().numerical("pev10").set("probetag", "dom13");
    model.result().numerical("pev11").set("probetag", "dom14");
    model.result().numerical("pev12").set("probetag", "dom15");
    model.result().numerical("gev7").set("data", "dset8");
    model.result().numerical("gev8").set("data", "dset8");
    model.result().numerical("gev9").set("data", "dset8");
    model.result().numerical("gev10").set("data", "dset12");
    model.result().numerical("gev11").set("data", "dset12");
    model.result().numerical("gev12").set("data", "dset12");
    model.result().numerical("pev13").set("probetag", "point1");
    model.result().numerical("pev14").set("probetag", "point2");
    model.result().numerical("pev15").set("probetag", "point3");
    model.result().numerical("pev16").set("probetag", "dom12");
    model.result().numerical("pev17").set("probetag", "point4");
    model.result().create("pg6", "PlotGroup1D");
    model.result().create("pg44", "PlotGroup1D");
    model.result().create("pg7", "PlotGroup2D");
    model.result().create("pg8", "PlotGroup2D");
    model.result().create("pg9", "PlotGroup2D");
    model.result().create("pg10", "PlotGroup2D");
    model.result().create("pg11", "PlotGroup2D");
    model.result().create("pg12", "PlotGroup2D");
    model.result().create("pg13", "PlotGroup2D");
    model.result().create("pg14", "PlotGroup2D");
    model.result().create("pg15", "PlotGroup1D");
    model.result().create("pg16", "PlotGroup1D");
    model.result().create("pg17", "PlotGroup2D");
    model.result().create("pg18", "PlotGroup2D");
    model.result().create("pg19", "PlotGroup1D");
    model.result().create("pg45", "PlotGroup1D");
    model.result().create("pg43", "PlotGroup1D");
    model.result().create("pg20", "PlotGroup1D");
    model.result().create("pg21", "PlotGroup1D");
    model.result().create("pg22", "PlotGroup1D");
    model.result().create("pg23", "PlotGroup1D");
    model.result().create("pg24", "PlotGroup1D");
    model.result().create("pg26", "PlotGroup1D");
    model.result().create("pg25", "PlotGroup1D");
    model.result().create("pg27", "PlotGroup1D");
    model.result().create("pg28", "PlotGroup1D");
    model.result().create("pg29", "PlotGroup1D");
    model.result().create("pg47", "PlotGroup1D");
    model.result().create("pg42", "PlotGroup1D");
    model.result().create("pg46", "PlotGroup1D");
    model.result().create("pg30", "PlotGroup1D");
    model.result().create("pg31", "PlotGroup1D");
    model.result().create("pg32", "PlotGroup1D");
    model.result().create("pg33", "PlotGroup1D");
    model.result().create("pg34", "PlotGroup1D");
    model.result().create("pg35", "PlotGroup1D");
    model.result().create("pg36", "PlotGroup1D");
    model.result().create("pg37", "PlotGroup1D");
    model.result().create("pg38", "PlotGroup1D");
    model.result().create("pg39", "PlotGroup1D");
    model.result().create("pg40", "PlotGroup1D");
    model.result().create("pg41", "PlotGroup1D");
    model.result("pg6").set("probetag", "window2_default");
    model.result("pg6").create("tblp1", "Table");
    model.result("pg6").feature("tblp1")
         .set("probetag", "bnd1,dom1,dom2,var1,var2,dom3,dom4,dom5,dom6,var3,dom7,dom8,dom9,dom10,dom11,dom12,dom13,dom14,dom15,point1,point2,point3,point4");
    model.result("pg44").create("glob1", "Global");
    model.result("pg44").feature("glob1").set("expr", new String[]{"c_out"});
    model.result("pg7").create("surf1", "Surface");
    model.result("pg8").create("con1", "Contour");
    model.result("pg8").feature("con1").set("expr", "p");
    model.result("pg9").create("surf1", "Surface");
    model.result("pg9").create("arws1", "ArrowSurface");
    model.result("pg9").feature("surf1").set("expr", "phil2");
    model.result("pg9").feature("arws1").set("expr", new String[]{"tcd.Ilx", "tcd.Ily"});
    model.result("pg10").create("arws1", "ArrowSurface");
    model.result("pg10").feature("arws1").set("expr", new String[]{"tcd.Ilx", "tcd.Ily"});
    model.result("pg10").feature("arws1").create("col1", "Color");
    model.result("pg10").feature("arws1").feature("col1").set("expr", "root.comp1.tcd.IlMag");
    model.result("pg11").create("surf1", "Surface");
    model.result("pg11").create("arws1", "ArrowSurface");
    model.result("pg11").feature("surf1").set("expr", "phis2");

    return model;
  }

  public static Model run7(Model model) {
    model.result("pg11").feature("arws1").set("expr", new String[]{"tcd.Isx", "tcd.Isy"});
    model.result("pg12").create("arws1", "ArrowSurface");
    model.result("pg12").feature("arws1").set("expr", new String[]{"tcd.Isx", "tcd.Isy"});
    model.result("pg12").feature("arws1").create("col1", "Color");
    model.result("pg12").feature("arws1").feature("col1").set("expr", "root.comp1.tcd.IsMag");
    model.result("pg13").create("surf1", "Surface");
    model.result("pg13").create("str1", "Streamline");
    model.result("pg13").feature("surf1").set("expr", "cK");
    model.result("pg13").feature("str1").set("expr", new String[]{"tcd.tflux_cKx", "tcd.tflux_cKy"});
    model.result("pg14").create("surf1", "Surface");
    model.result("pg14").create("str1", "Streamline");
    model.result("pg14").feature("surf1").set("expr", "cCl");
    model.result("pg14").feature("str1").set("expr", new String[]{"tcd.tflux_cClx", "tcd.tflux_cCly"});
    model.result("pg15").create("glob1", "Global");
    model.result("pg15").feature("glob1").set("expr", new String[]{"V", "Vext"});
    model.result("pg16").create("glob1", "Global");
    model.result("pg16").feature("glob1").set("expr", new String[]{"c_in"});
    model.result("pg17").create("surf1", "Surface");
    model.result("pg17").feature("surf1").set("expr", "cads_K");
    model.result("pg18").create("surf1", "Surface");
    model.result("pg18").feature("surf1").set("expr", "pd");
    model.result("pg19").create("glob1", "Global");
    model.result("pg19").feature("glob1").set("expr", new String[]{"cumRem", "cumCh"});
    model.result("pg45").create("glob1", "Global");
    model.result("pg45").feature("glob1").set("expr", new String[]{"comp1.current"});
    model.result("pg43").set("data", "dset8");
    model.result("pg43").create("glob1", "Global");
    model.result("pg43").feature("glob1").set("expr", new String[]{"c_out"});
    model.result("pg20").set("data", "dset8");
    model.result("pg20").create("lngr1", "LineGraph");
    model.result("pg20").feature("lngr1").set("xdata", "expr");
    model.result("pg20").feature("lngr1").selection().all();
    model.result("pg21").set("data", "dset8");
    model.result("pg21").create("lngr1", "LineGraph");
    model.result("pg21").feature("lngr1").set("xdata", "expr");
    model.result("pg21").feature("lngr1").selection().all();
    model.result("pg21").feature("lngr1").set("expr", "phis");
    model.result("pg22").set("data", "dset8");
    model.result("pg22").create("lngr1", "LineGraph");
    model.result("pg22").create("lngr2", "LineGraph");
    model.result("pg22").feature("lngr1").set("xdata", "expr");
    model.result("pg22").feature("lngr1").selection().all();
    model.result("pg22").feature("lngr1").set("expr", "cK");
    model.result("pg22").feature("lngr2").set("xdata", "expr");
    model.result("pg22").feature("lngr2").selection().all();
    model.result("pg22").feature("lngr2").set("expr", "cCl");
    model.result("pg23").set("data", "dset8");
    model.result("pg23").create("lngr1", "LineGraph");
    model.result("pg23").feature("lngr1").set("xdata", "expr");
    model.result("pg23").feature("lngr1").selection().all();
    model.result("pg23").feature("lngr1").set("expr", "cK");
    model.result("pg24").set("data", "dset8");
    model.result("pg24").create("lngr1", "LineGraph");
    model.result("pg24").feature("lngr1").set("xdata", "expr");
    model.result("pg24").feature("lngr1").selection().all();
    model.result("pg24").feature("lngr1").set("expr", "cCl");
    model.result("pg26").set("data", "dset8");
    model.result("pg26").create("lngr1", "LineGraph");
    model.result("pg26").feature("lngr1").set("xdata", "expr");
    model.result("pg26").feature("lngr1").selection().all();
    model.result("pg26").feature("lngr1").set("expr", "pd");
    model.result("pg25").set("data", "dset8");
    model.result("pg25").create("lngr1", "LineGraph");
    model.result("pg25").feature("lngr1").set("xdata", "expr");
    model.result("pg25").feature("lngr1").selection().all();
    model.result("pg25").feature("lngr1").set("expr", "cads_K");
    model.result("pg27").set("data", "dset8");
    model.result("pg27").create("glob1", "Global");
    model.result("pg27").feature("glob1").set("expr", new String[]{"V", "Vext"});
    model.result("pg28").set("data", "dset8");
    model.result("pg28").create("glob1", "Global");
    model.result("pg28").feature("glob1").set("expr", new String[]{"c_in"});
    model.result("pg29").set("data", "dset8");
    model.result("pg29").create("glob1", "Global");
    model.result("pg29").feature("glob1").set("expr", new String[]{"cumRem", "cumCh"});
    model.result("pg47").set("data", "dset8");
    model.result("pg47").create("glob1", "Global");
    model.result("pg47").feature("glob1").set("expr", new String[]{"soc_probe"});
    model.result("pg42").set("data", "dset12");
    model.result("pg42").create("glob1", "Global");
    model.result("pg42").feature("glob1").set("expr", new String[]{"c_out_K", "c_out_Ca", "c_out_Cl"});
    model.result("pg46").set("data", "dset12");
    model.result("pg46").create("glob1", "Global");
    model.result("pg46").feature("glob1").set("expr", new String[]{"c_out_K", "c_out_Ca", "c_out_Cl*0"});
    model.result("pg30").set("data", "dset12");
    model.result("pg30").create("lngr1", "LineGraph");
    model.result("pg30").feature("lngr1").set("xdata", "expr");
    model.result("pg30").feature("lngr1").selection().all();
    model.result("pg31").set("data", "dset12");
    model.result("pg31").create("lngr1", "LineGraph");
    model.result("pg31").feature("lngr1").set("xdata", "expr");
    model.result("pg31").feature("lngr1").selection().all();
    model.result("pg31").feature("lngr1").set("expr", "phis");
    model.result("pg32").set("data", "dset12");
    model.result("pg32").create("lngr1", "LineGraph");
    model.result("pg32").create("lngr2", "LineGraph");
    model.result("pg32").create("lngr3", "LineGraph");
    model.result("pg32").feature("lngr1").set("xdata", "expr");
    model.result("pg32").feature("lngr1").selection().all();
    model.result("pg32").feature("lngr1").set("expr", "cK");
    model.result("pg32").feature("lngr2").set("xdata", "expr");
    model.result("pg32").feature("lngr2").selection().all();
    model.result("pg32").feature("lngr2").set("expr", "cCl");
    model.result("pg32").feature("lngr3").set("xdata", "expr");
    model.result("pg32").feature("lngr3").selection().all();
    model.result("pg32").feature("lngr3").set("expr", "cCa");
    model.result("pg33").set("data", "dset12");
    model.result("pg33").create("lngr1", "LineGraph");
    model.result("pg33").feature("lngr1").set("xdata", "expr");
    model.result("pg33").feature("lngr1").selection().all();
    model.result("pg33").feature("lngr1").set("expr", "cK");
    model.result("pg34").set("data", "dset12");
    model.result("pg34").create("lngr1", "LineGraph");
    model.result("pg34").feature("lngr1").set("xdata", "expr");
    model.result("pg34").feature("lngr1").selection().all();
    model.result("pg34").feature("lngr1").set("expr", "cCl");
    model.result("pg35").set("data", "dset12");
    model.result("pg35").create("lngr1", "LineGraph");
    model.result("pg35").feature("lngr1").set("xdata", "expr");
    model.result("pg35").feature("lngr1").selection().all();
    model.result("pg35").feature("lngr1").set("expr", "cCa");
    model.result("pg36").set("data", "dset12");
    model.result("pg36").create("lngr1", "LineGraph");
    model.result("pg36").feature("lngr1").set("xdata", "expr");
    model.result("pg36").feature("lngr1").selection().all();
    model.result("pg36").feature("lngr1").set("expr", "cads_K");
    model.result("pg37").set("data", "dset12");
    model.result("pg37").create("lngr1", "LineGraph");
    model.result("pg37").feature("lngr1").set("xdata", "expr");
    model.result("pg37").feature("lngr1").selection().all();
    model.result("pg37").feature("lngr1").set("expr", "pd");
    model.result("pg38").set("data", "dset12");
    model.result("pg38").create("glob1", "Global");
    model.result("pg38").feature("glob1").set("expr", new String[]{"V", "Vext"});
    model.result("pg39").set("data", "dset12");
    model.result("pg39").create("glob1", "Global");
    model.result("pg39").feature("glob1").set("expr", new String[]{"c_in_K", "c_in_Ca", "c_in_Cl"});
    model.result("pg40").set("data", "dset12");
    model.result("pg40").create("glob1", "Global");
    model.result("pg40").feature("glob1").set("expr", new String[]{"cumRem_K", "cumRem_Ca"});
    model.result("pg41").set("data", "dset12");
    model.result("pg41").create("glob1", "Global");
    model.result("pg41").feature("glob1").set("expr", new String[]{"sep"});
    model.result().export().create("data1", "Data");
    model.result().export().create("data2", "Data");
    model.result().export().create("data3", "Data");
    model.result().export().create("data4", "Data");
    model.result().export().create("data5", "Data");

    model.component("comp2").probe("dom3").genResult(null);
    model.component("comp2").probe("dom4").genResult(null);
    model.component("comp2").probe("var2").genResult(null);
    model.component("comp1").probe("bnd1").genResult(null);
    model.component("comp1").probe("dom1").genResult(null);
    model.component("comp1").probe("var1").genResult(null);
    model.component("comp3").probe("dom6").genResult(null);
    model.component("comp3").probe("var3").genResult(null);
    model.component("comp3").probe("dom5").genResult(null);
    model.component("comp3").probe("dom7").genResult(null);
    model.component("comp3").probe("dom8").genResult(null);

    model.nodeGroup().create("grp1", "Physics", "tcd");
    model.nodeGroup("grp1").placeAfter("reac1");
    model.nodeGroup().create("grp2", "Physics", "tcd2");
    model.nodeGroup("grp2").placeAfter("reac3");
    model.nodeGroup().create("grp3", "Physics", "tcd3");
    model.nodeGroup("grp3").placeAfter("reac2");
    model.nodeGroup().create("grp4", "Definitions", "comp1");
    model.nodeGroup("grp4").placeAfter(null);
    model.nodeGroup().create("grp5", "Definitions", "comp2");
    model.nodeGroup("grp5").placeAfter(null);
    model.nodeGroup().create("grp6", "GlobalDefinitions");
    model.nodeGroup("grp6").set("type", "param");
    model.nodeGroup("grp6").placeAfter("param", "par8");

    model.study("std1").label("Study 1 [run with 2D]");
    model.study("std1").feature("time").set("tlist", "range(tStart,50,0) range(0,1,50) range(55,15,tMax)");
    model.study("std1").feature("time").set("useinitsol", true);
    model.study("std1").feature("time").set("initstudy", "std1");
    model.study("std1").feature("time").set("solnum", "auto");
    model.study("std1").feature("time").set("usesol", true);
    model.study("std1").feature("time").set("notsolmethod", "sol");
    model.study("std1").feature("time").set("notstudy", "std1");
    model.study("std1").feature("time").set("notsolnum", "auto");
    model.study("std2").label("Study 2 [run with 1D]");
    model.study("std2").feature("time").set("tlist", "range(tStart,50,0) range(0,1,50) range(55,15,tMax)");
    model.study("std3").label("Study 3 [run with 1D multi-ion]");
    model.study("std3").feature("time").set("tlist", "range(tStart,50,0) range(0,1,50) range(55,15,tMax)");

    model.sol("sol3").feature("st1").label("Compile Equations: Stationary");
    model.sol("sol3").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol3").feature("v1").set("clist", new String[]{"14.995000000000001[s]"});
    model.sol("sol3").feature("s1").label("Stationary Solver 1.1");
    model.sol("sol3").feature("s1").feature("dDef").label("Direct 2");
    model.sol("sol3").feature("s1").feature("aDef").label("Advanced 1");
    model.sol("sol3").feature("s1").feature("aDef").set("cachepattern", true);
    model.sol("sol3").feature("s1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol3").feature("s1").feature("fc1").set("linsolver", "d1");
    model.sol("sol3").feature("s1").feature("fc1").set("initstep", 0.01);
    model.sol("sol3").feature("s1").feature("fc1").set("maxiter", 100);
    model.sol("sol3").feature("s1").feature("d1").label("Direct, fluid flow variables (br)");
    model.sol("sol3").feature("s1").feature("d1").set("linsolver", "pardiso");
    model.sol("sol3").feature("s1").feature("d1").set("pivotperturb", 1.0E-13);
    model.sol("sol3").feature("s1").feature("i1").label("AMG, fluid flow variables (br)");
    model.sol("sol3").feature("s1").feature("i1").set("nlinnormuse", true);
    model.sol("sol3").feature("s1").feature("i1").set("maxlinit", 1000);
    model.sol("sol3").feature("s1").feature("i1").set("rhob", 20);
    model.sol("sol3").feature("s1").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").label("Multigrid 1.1");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").set("prefun", "saamg");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").set("maxcoarsedof", 80000);
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").set("strconn", 0.02);
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").set("saamgcompwise", true);
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").set("usesmooth", false);
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("pr").feature("soDef").label("SOR 1");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("pr").feature("va1").label("Vanka 1.1");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("pr").feature("va1")
         .set("linesweeptype", "ssor");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("pr").feature("va1").set("iter", 0);
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("pr").feature("va1")
         .set("vankavars", new String[]{"comp1_p"});
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("pr").feature("va1").set("relax", 0.5);
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("po").feature("soDef").label("SOR 1");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1").label("Vanka 1.1");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1")
         .set("linesweeptype", "ssor");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1").set("iter", 1);
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1")
         .set("vankavars", new String[]{"comp1_p"});
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1").set("seconditer", 2);
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1").set("relax", 0.5);
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol3").feature("s1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("pivotperturb", 1.0E-13);
    model.sol("sol3").feature("su1").label("Solution Store 1.1");
    model.sol("sol3").feature("st2").label("Compile Equations: Time Dependent");
    model.sol("sol3").feature("st2").set("studystep", "time");
    model.sol("sol3").feature("v2").label("Dependent Variables 2.1");
    model.sol("sol3").feature("v2").set("initsol", "sol9");
    model.sol("sol3").feature("v2").set("solnum", "auto");
    model.sol("sol3").feature("v2").set("resscalemethod", "manual");
    model.sol("sol3").feature("v2").set("notsolmethod", "sol");
    model.sol("sol3").feature("v2").set("notsol", "sol9");
    model.sol("sol3").feature("v2").set("notsolnum", "auto");
    model.sol("sol3").feature("v2")
         .set("clist", new String[]{"range(tStart,50,0) range(0,1,50) range(55,15,tMax)", "14.995000000000001[s]"});
    model.sol("sol3").feature("v2").feature("comp1_phil2").set("scalemethod", "manual");
    model.sol("sol3").feature("v2").feature("comp1_phil2").set("scaleval", 1);
    model.sol("sol3").feature("v2").feature("comp1_phis2").set("scalemethod", "manual");
    model.sol("sol3").feature("v2").feature("comp1_phis2").set("scaleval", 1);
    model.sol("sol3").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol3").feature("t1").set("control", "time");
    model.sol("sol3").feature("t1").set("tlist", "range(tStart,50,0) range(0,1,50) range(55,15,tMax)");
    model.sol("sol3").feature("t1").set("rtol", 0.001);
    model.sol("sol3").feature("t1").set("maxorder", 2);
    model.sol("sol3").feature("t1").set("eventout", true);
    model.sol("sol3").feature("t1").feature("dDef").label("Direct 2");
    model.sol("sol3").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol3").feature("t1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol3").feature("t1").feature("fc1").set("linsolver", "d1");
    model.sol("sol3").feature("t1").feature("fc1").set("dtech", "auto");
    model.sol("sol3").feature("t1").feature("d1").label("Direct 1.1");
    model.sol("sol3").feature("t1").feature("i1").label("Algebraic Multigrid (tcd)");
    model.sol("sol3").feature("t1").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").label("Multigrid 1.1");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").set("prefun", "saamg");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("pr").feature("soDef").label("SOR 2");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("pr").feature("so1").label("SOR 1.1");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("po").feature("soDef").label("SOR 2");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("po").feature("so1").label("SOR 1.1");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol3").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol3").feature("t1").feature("i2").label("Geometric Multigrid (tcd)");
    model.sol("sol3").feature("t1").feature("i2").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").label("Multigrid 1.1");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("pr").feature("soDef").label("SOR 2");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("pr").feature("so1").label("SOR 1.1");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("po").feature("soDef").label("SOR 2");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("po").feature("so1").label("SOR 1.1");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol3").feature("t1").feature("i2").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol3").runAll();
    model.sol("sol9").feature("st1").label("Compile Equations: Stationary");
    model.sol("sol9").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol9").feature("v1").set("clist", new String[]{"14.995000000000001[s]"});
    model.sol("sol9").feature("s1").label("Stationary Solver 1.1");
    model.sol("sol9").feature("s1").feature("dDef").label("Direct 2");
    model.sol("sol9").feature("s1").feature("aDef").label("Advanced 1");
    model.sol("sol9").feature("s1").feature("aDef").set("cachepattern", true);
    model.sol("sol9").feature("s1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol9").feature("s1").feature("fc1").set("linsolver", "d1");
    model.sol("sol9").feature("s1").feature("fc1").set("initstep", 0.01);
    model.sol("sol9").feature("s1").feature("fc1").set("maxiter", 100);
    model.sol("sol9").feature("s1").feature("d1").label("Direct, fluid flow variables (br)");
    model.sol("sol9").feature("s1").feature("d1").set("linsolver", "pardiso");
    model.sol("sol9").feature("s1").feature("d1").set("pivotperturb", 1.0E-13);
    model.sol("sol9").feature("s1").feature("i1").label("AMG, fluid flow variables (br)");
    model.sol("sol9").feature("s1").feature("i1").set("nlinnormuse", true);
    model.sol("sol9").feature("s1").feature("i1").set("maxlinit", 1000);
    model.sol("sol9").feature("s1").feature("i1").set("rhob", 20);
    model.sol("sol9").feature("s1").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").label("Multigrid 1.1");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").set("prefun", "saamg");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").set("maxcoarsedof", 80000);
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").set("strconn", 0.02);
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").set("saamgcompwise", true);
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").set("usesmooth", false);
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("pr").feature("soDef").label("SOR 1");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("pr").feature("va1").label("Vanka 1.1");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("pr").feature("va1")
         .set("linesweeptype", "ssor");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("pr").feature("va1").set("iter", 0);
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("pr").feature("va1")
         .set("vankavars", new String[]{"comp1_p"});
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("pr").feature("va1").set("relax", 0.5);
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("po").feature("soDef").label("SOR 1");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1").label("Vanka 1.1");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1")
         .set("linesweeptype", "ssor");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1").set("iter", 1);
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1")
         .set("vankavars", new String[]{"comp1_p"});
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1").set("seconditer", 2);
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("po").feature("va1").set("relax", 0.5);
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol9").feature("s1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("pivotperturb", 1.0E-13);
    model.sol("sol9").feature("su1").label("Solution Store 2");
    model.sol("sol9").feature("st2").label("Compile Equations: Time Dependent");
    model.sol("sol9").feature("st2").set("studystep", "time");
    model.sol("sol9").feature("v2").label("Dependent Variables 2.1");
    model.sol("sol9").feature("v2").set("initsol", "sol9");
    model.sol("sol9").feature("v2").set("solnum", "auto");
    model.sol("sol9").feature("v2").set("resscalemethod", "manual");
    model.sol("sol9").feature("v2").set("notsolmethod", "sol");
    model.sol("sol9").feature("v2").set("notsol", "sol9");
    model.sol("sol9").feature("v2").set("notsolnum", "auto");
    model.sol("sol9").feature("v2")
         .set("clist", new String[]{"range(tStart,50,0) range(0,1,50) range(55,15,tMax)", "14.995000000000001[s]"});
    model.sol("sol9").feature("v2").feature("comp1_phil2").set("scalemethod", "manual");
    model.sol("sol9").feature("v2").feature("comp1_phil2").set("scaleval", 1);
    model.sol("sol9").feature("v2").feature("comp1_phis2").set("scalemethod", "manual");
    model.sol("sol9").feature("v2").feature("comp1_phis2").set("scaleval", 1);
    model.sol("sol9").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol9").feature("t1").set("control", "time");
    model.sol("sol9").feature("t1").set("tlist", "range(tStart,50,0) range(0,1,50) range(55,15,tMax)");
    model.sol("sol9").feature("t1").set("rtol", 0.001);
    model.sol("sol9").feature("t1").set("maxorder", 2);
    model.sol("sol9").feature("t1").set("eventout", true);
    model.sol("sol9").feature("t1").feature("dDef").label("Direct 2");
    model.sol("sol9").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol9").feature("t1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol9").feature("t1").feature("fc1").set("linsolver", "d1");
    model.sol("sol9").feature("t1").feature("fc1").set("dtech", "auto");
    model.sol("sol9").feature("t1").feature("d1").label("Direct 1.1");
    model.sol("sol9").feature("t1").feature("i1").label("Algebraic Multigrid (tcd)");
    model.sol("sol9").feature("t1").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").label("Multigrid 1.1");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").set("prefun", "saamg");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("pr").feature("soDef").label("SOR 2");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("pr").feature("so1").label("SOR 1.1");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("po").feature("soDef").label("SOR 2");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("po").feature("so1").label("SOR 1.1");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol9").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol9").feature("t1").feature("i2").label("Geometric Multigrid (tcd)");
    model.sol("sol9").feature("t1").feature("i2").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").label("Multigrid 1.1");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("pr").feature("soDef").label("SOR 2");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("pr").feature("so1").label("SOR 1.1");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("po").feature("soDef").label("SOR 2");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("po").feature("so1").label("SOR 1.1");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol9").feature("t1").feature("i2").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");

    model.study("std1").runNoGen();

    model.sol("sol8").feature("st1").label("Compile Equations: Time Dependent");
    model.sol("sol8").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol8").feature("v1")
         .set("clist", new String[]{"{range(tStart, 50[s], 0[s]), range(0, 1, 50)[s], range(55[s], 15[s], tMax)}", "14.995000000000001[s]"});
    model.sol("sol8").feature("v1").feature("comp2_phil").set("scalemethod", "manual");
    model.sol("sol8").feature("v1").feature("comp2_phil").set("scaleval", 1);
    model.sol("sol8").feature("v1").feature("comp2_phis").set("scalemethod", "manual");
    model.sol("sol8").feature("v1").feature("comp2_phis").set("scaleval", 1);
    model.sol("sol8").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol8").feature("t1").set("tlist", "range(tStart,50,0) range(0,1,50) range(55,15,tMax)");
    model.sol("sol8").feature("t1").set("rtol", 0.001);
    model.sol("sol8").feature("t1").set("maxorder", 2);
    model.sol("sol8").feature("t1").set("eventout", true);
    model.sol("sol8").feature("t1").feature("dDef").label("Direct 2");
    model.sol("sol8").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol8").feature("t1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol8").feature("t1").feature("fc1").set("linsolver", "d1");
    model.sol("sol8").feature("t1").feature("fc1").set("dtech", "auto");
    model.sol("sol8").feature("t1").feature("d1").label("Direct (Merged)");
    model.sol("sol8").feature("t1").feature("i1").label("Algebraic Multigrid (tcd2)");
    model.sol("sol8").feature("t1").feature("i1").set("maxlinit", 1000);
    model.sol("sol8").feature("t1").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").label("Multigrid 1.1");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").set("prefun", "saamg");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").set("maxcoarsedof", 50000);

    return model;
  }

  public static Model run8(Model model) {
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").set("saamgcompwise", true);
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").set("compactaggregation", true);
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("pr").feature("soDef").label("SOR 1");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("pr").feature("sl1").label("SOR Line 1.1");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("po").feature("soDef").label("SOR 1");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("po").feature("sl1").label("SOR Line 1.1");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol8").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("pivotperturb", 1.0E-13);
    model.sol("sol8").feature("t1").feature("i2").label("Geometric Multigrid (tcd2)");
    model.sol("sol8").feature("t1").feature("i2").set("maxlinit", 1000);
    model.sol("sol8").feature("t1").feature("i2").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").label("Multigrid 1.1");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("pr").feature("soDef").label("SOR 1");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("pr").feature("sl1").label("SOR Line 1.1");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("po").feature("soDef").label("SOR 1");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("po").feature("sl1").label("SOR Line 1.1");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol8").feature("t1").feature("i2").feature("mg1").feature("cs").feature("d1")
         .set("pivotperturb", 1.0E-13);

    model.study("std2").runNoGen();

    model.sol("sol11").feature("st1").label("Compile Equations: Time Dependent");
    model.sol("sol11").feature("v1").label("Dependent Variables 1.1");
    model.sol("sol11").feature("v1")
         .set("clist", new String[]{"{range(tStart, 50[s], 0[s]), range(0, 1, 50)[s], range(55[s], 15[s], tMax)}", "14.995000000000001[s]"});
    model.sol("sol11").feature("v1").feature("comp3_phil").set("scalemethod", "manual");
    model.sol("sol11").feature("v1").feature("comp3_phil").set("scaleval", 1);
    model.sol("sol11").feature("v1").feature("comp3_phis").set("scalemethod", "manual");
    model.sol("sol11").feature("v1").feature("comp3_phis").set("scaleval", 1);
    model.sol("sol11").feature("t1").label("Time-Dependent Solver 1.1");
    model.sol("sol11").feature("t1").set("tlist", "range(tStart,50,0) range(0,1,50) range(55,15,tMax)");
    model.sol("sol11").feature("t1").set("rtol", 0.001);
    model.sol("sol11").feature("t1").set("maxorder", 2);
    model.sol("sol11").feature("t1").set("eventout", true);
    model.sol("sol11").feature("t1").feature("dDef").label("Direct 2");
    model.sol("sol11").feature("t1").feature("aDef").label("Advanced 1");
    model.sol("sol11").feature("t1").feature("fc1").label("Fully Coupled 1.1");
    model.sol("sol11").feature("t1").feature("fc1").set("linsolver", "d1");
    model.sol("sol11").feature("t1").feature("fc1").set("dtech", "auto");
    model.sol("sol11").feature("t1").feature("d1").label("Direct (Merged)");
    model.sol("sol11").feature("t1").feature("i1").label("Algebraic Multigrid (tcd3)");
    model.sol("sol11").feature("t1").feature("i1").set("maxlinit", 1000);
    model.sol("sol11").feature("t1").feature("i1").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").label("Multigrid 1.1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").set("prefun", "saamg");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").set("maxcoarsedof", 50000);
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").set("saamgcompwise", true);
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").set("compactaggregation", true);
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("pr").feature("soDef").label("SOR 1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("pr").feature("sl1").label("SOR Line 1.1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("po").feature("soDef").label("SOR 1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("po").feature("sl1").label("SOR Line 1.1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol11").feature("t1").feature("i1").feature("mg1").feature("cs").feature("d1")
         .set("pivotperturb", 1.0E-13);
    model.sol("sol11").feature("t1").feature("i2").label("Geometric Multigrid (tcd3)");
    model.sol("sol11").feature("t1").feature("i2").set("maxlinit", 1000);
    model.sol("sol11").feature("t1").feature("i2").feature("ilDef").label("Incomplete LU 1");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").label("Multigrid 1.1");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("pr").label("Presmoother 1");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("pr").feature("soDef").label("SOR 1");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("pr").feature("sl1").label("SOR Line 1.1");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("po").label("Postsmoother 1");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("po").feature("soDef").label("SOR 1");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("po").feature("sl1").label("SOR Line 1.1");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("cs").label("Coarse Solver 1");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("cs").feature("dDef").label("Direct 2");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("cs").feature("d1").label("Direct 1.1");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("cs").feature("d1")
         .set("linsolver", "pardiso");
    model.sol("sol11").feature("t1").feature("i2").feature("mg1").feature("cs").feature("d1")
         .set("pivotperturb", 1.0E-13);

    model.study("std3").runNoGen();

    model.result().dataset("dset4").label("Probe Solution 4");
    model.result().dataset("dset5").label("Probe Solution 5");
    model.result().dataset("dset5").set("frametype", "spatial");
    model.result().dataset("avh2").set("data", "dset5");
    model.result().dataset("int2").label("total_current 3");
    model.result().dataset("int2").set("data", "dset5");
    model.result().dataset("avh3").label("State of Charge [enable with intercalation]");
    model.result().dataset("avh3").set("method", "integration");
    model.result().dataset("avh3").set("intorderactive", true);
    model.result().dataset("dset6").label("Probe Solution 6");
    model.result().dataset("dset6").set("frametype", "spatial");
    model.result().dataset("int3").label("total_current 1");
    model.result().dataset("int3").set("data", "dset6");
    model.result().dataset("avh4").set("data", "dset6");
    model.result().dataset("avh5").set("data", "dset6");
    model.result().dataset("avh6").set("data", "dset6");
    model.result().dataset("avh7").label("State of Charge [enable with intercalation] ");
    model.result().dataset("avh7").set("method", "integration");
    model.result().dataset("avh7").set("intorderactive", true);
    model.result().dataset("avh8").label("State of Charge K [enable with intercalation]  ");
    model.result().dataset("avh8").set("method", "integration");
    model.result().dataset("avh8").set("intorderactive", true);
    model.result().dataset("avh9").label("State of Charge Ca [enable with intercalation]   ");
    model.result().dataset("avh9").set("method", "integration");
    model.result().dataset("avh9").set("intorderactive", true);
    model.result().dataset("avh10").label("effluent_K_ft");
    model.result().dataset("avh10").set("method", "integration");
    model.result().dataset("avh10").set("intorderactive", true);
    model.result().dataset("avh11").label("effluent_Ca_ft ");
    model.result().dataset("avh11").set("method", "integration");
    model.result().dataset("avh11").set("intorderactive", true);
    model.result().dataset("avh12").label("effluent_Cl_ft  ");
    model.result().dataset("avh12").set("method", "integration");
    model.result().dataset("avh12").set("intorderactive", true);
    model.result().dataset("avh13").label("State of charge [enable with intercalation]");
    model.result().dataset("avh13").set("method", "integration");
    model.result().dataset("avh13").set("intorderactive", true);
    model.result().dataset("avh14").label("effluent_ft-CDI [enable with ft-CDI]");
    model.result().dataset("avh14").set("method", "integration");
    model.result().dataset("avh14").set("intorderactive", true);
    model.result().dataset().remove("dset13");
    model.result().dataset().remove("dset14");
    model.result().numerical("gev1").set("expr", new String[]{"V", "Vext"});
    model.result().numerical("gev1").set("unit", new String[]{"V", "V"});
    model.result().numerical("gev1").set("descr", new String[]{"State variable V", "State variable Vext"});
    model.result().numerical("gev2").set("expr", new String[]{"c_in"});
    model.result().numerical("gev2").set("unit", new String[]{"mol/m^3"});
    model.result().numerical("gev2").set("descr", new String[]{"State variable c_in"});
    model.result().numerical("gev3").set("expr", new String[]{"cumRem", "cumCh"});
    model.result().numerical("gev3").set("unit", new String[]{"1", "C/kg"});
    model.result().numerical("gev3").set("descr", new String[]{"State variable cumRem", "State variable cumCh"});
    model.result().numerical("pev1").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev1").set("looplevel", new int[]{1});
    model.result().numerical("pev2").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev2").set("looplevel", new int[]{1});
    model.result().numerical("gev4").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("gev4").set("looplevel", new int[]{1});
    model.result().numerical("pev3").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev3").set("looplevel", new int[]{1});
    model.result().numerical("pev4").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev4").set("looplevel", new int[]{1});
    model.result().numerical("gev5").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("gev5").set("looplevel", new int[]{1});
    model.result().numerical("pev5").label("State of Charge [enable with intercalation]");
    model.result().numerical("pev5").set("data", "avh3");
    model.result().numerical("pev5").set("solrepresentation", "solutioninfo");
    model.result().numerical("pev5").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev5").set("looplevel", new int[]{1});
    model.result().numerical("pev5").set("table", "tbl1");
    model.result().numerical("pev5").set("expr", new String[]{"cads_surf/cads_max"});
    model.result().numerical("pev5").set("unit", new String[]{""});
    model.result().numerical("pev6").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev6").set("looplevel", new int[]{1});
    model.result().numerical("gev6").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("gev6").set("looplevel", new int[]{1});
    model.result().numerical("pev7").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev7").set("looplevel", new int[]{1});
    model.result().numerical("pev8").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev8").set("looplevel", new int[]{1});
    model.result().numerical("pev9").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev9").set("looplevel", new int[]{1});
    model.result().numerical("pev10").label("State of Charge [enable with intercalation] ");
    model.result().numerical("pev10").set("data", "avh7");
    model.result().numerical("pev10").set("solrepresentation", "solutioninfo");
    model.result().numerical("pev10").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev10").set("looplevel", new int[]{1});
    model.result().numerical("pev10").set("table", "tbl1");
    model.result().numerical("pev10").set("expr", new String[]{"soc"});
    model.result().numerical("pev10").set("unit", new String[]{""});
    model.result().numerical("pev11").label("State of Charge K [enable with intercalation]  ");
    model.result().numerical("pev11").set("data", "avh8");
    model.result().numerical("pev11").set("solrepresentation", "solutioninfo");
    model.result().numerical("pev11").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev11").set("looplevel", new int[]{1});
    model.result().numerical("pev11").set("table", "tbl1");
    model.result().numerical("pev11").set("expr", new String[]{"soc_average_K"});
    model.result().numerical("pev11").set("unit", new String[]{""});
    model.result().numerical("pev12").label("State of Charge Ca [enable with intercalation]   ");
    model.result().numerical("pev12").set("data", "avh9");
    model.result().numerical("pev12").set("solrepresentation", "solutioninfo");
    model.result().numerical("pev12").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev12").set("looplevel", new int[]{1});
    model.result().numerical("pev12").set("table", "tbl1");
    model.result().numerical("pev12").set("expr", new String[]{"soc_average_Ca"});
    model.result().numerical("pev12").set("unit", new String[]{""});
    model.result().numerical("gev7").set("expr", new String[]{"V", "Vext"});
    model.result().numerical("gev7").set("unit", new String[]{"V", "V"});
    model.result().numerical("gev7").set("descr", new String[]{"State variable V", "State variable Vext"});
    model.result().numerical("gev8").set("expr", new String[]{"c_in"});
    model.result().numerical("gev8").set("unit", new String[]{"mol/m^3"});
    model.result().numerical("gev8").set("descr", new String[]{"State variable c_in"});
    model.result().numerical("gev9").set("expr", new String[]{"cumRem", "cumCh"});
    model.result().numerical("gev9").set("unit", new String[]{"1", "C/kg"});
    model.result().numerical("gev9").set("descr", new String[]{"State variable cumRem", "State variable cumCh"});
    model.result().numerical("gev10").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("gev10").set("looplevel", new int[]{1});
    model.result().numerical("gev10").set("expr", new String[]{"V", "Vext"});
    model.result().numerical("gev10").set("unit", new String[]{"V", "V"});
    model.result().numerical("gev10").set("descr", new String[]{"State variable V", "State variable Vext"});
    model.result().numerical("gev11").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("gev11").set("looplevel", new int[]{1});
    model.result().numerical("gev11").set("expr", new String[]{"c_in_K", "c_in_Ca", "c_in_Cl"});
    model.result().numerical("gev11").set("unit", new String[]{"mol/m^3", "mol/m^3", "mol/m^3"});
    model.result().numerical("gev11")
         .set("descr", new String[]{"State variable c_in_K", "State variable c_in_Ca", "State variable c_in_Cl"});
    model.result().numerical("gev12").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("gev12").set("looplevel", new int[]{1});
    model.result().numerical("gev12").set("expr", new String[]{"cumRem_K", "cumRem_Ca"});
    model.result().numerical("gev12").set("unit", new String[]{"1", "1"});
    model.result().numerical("gev12")
         .set("descr", new String[]{"State variable cumRem_K", "State variable cumRem_Ca"});
    model.result().numerical("pev13").label("effluent_K_ft");
    model.result().numerical("pev13").set("data", "avh10");
    model.result().numerical("pev13").set("solrepresentation", "solutioninfo");
    model.result().numerical("pev13").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev13").set("looplevel", new int[]{1});
    model.result().numerical("pev13").set("table", "tbl1");
    model.result().numerical("pev13").set("expr", new String[]{"cK"});
    model.result().numerical("pev13").set("unit", new String[]{"mol/m^3"});
    model.result().numerical("pev14").label("effluent_Ca_ft ");
    model.result().numerical("pev14").set("data", "avh11");
    model.result().numerical("pev14").set("solrepresentation", "solutioninfo");
    model.result().numerical("pev14").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev14").set("looplevel", new int[]{1});
    model.result().numerical("pev14").set("table", "tbl1");
    model.result().numerical("pev14").set("expr", new String[]{"cCa"});
    model.result().numerical("pev14").set("unit", new String[]{"mol/m^3"});
    model.result().numerical("pev15").label("effluent_Cl_ft  ");
    model.result().numerical("pev15").set("data", "avh12");
    model.result().numerical("pev15").set("solrepresentation", "solutioninfo");
    model.result().numerical("pev15").set("looplevelinput", new String[]{"manual"});
    model.result().numerical("pev15").set("looplevel", new int[]{1});
    model.result().numerical("pev15").set("table", "tbl1");
    model.result().numerical("pev15").set("expr", new String[]{"cCl"});
    model.result().numerical("pev15").set("unit", new String[]{"mol/m^3"});
    model.result().numerical("pev16").label("State of charge [enable with intercalation]");
    model.result().numerical("pev16").set("data", "avh13");
    model.result().numerical("pev16").set("solrepresentation", "solutioninfo");
    model.result().numerical("pev16").set("looplevelinput", new String[]{"all"});
    model.result().numerical("pev16").set("table", "tbl1");
    model.result().numerical("pev16").set("expr", new String[]{"cads_surf/cads_max"});
    model.result().numerical("pev16").set("unit", new String[]{""});
    model.result().numerical("pev17").label("effluent_ft-CDI [enable with ft-CDI]");
    model.result().numerical("pev17").set("data", "avh14");
    model.result().numerical("pev17").set("solrepresentation", "solutioninfo");
    model.result().numerical("pev17").set("looplevelinput", new String[]{"all"});
    model.result().numerical("pev17").set("table", "tbl1");
    model.result().numerical("pev17").set("expr", new String[]{"(cK+cCl)/2"});
    model.result().numerical("pev17").set("unit", new String[]{"mol/m^3"});
    model.result("pg6").label("Probe Plot Group 6");
    model.result("pg6").set("solrepresentation", "solutioninfo");
    model.result("pg6").set("xlabel", "Time (s)");
    model.result("pg6").set("windowtitle", "Probe Plot 2");
    model.result("pg6").set("xlabelactive", false);
    model.result("pg6").feature("tblp1").label("Probe Table Graph 1");
    model.result("pg6").feature("tblp1").set("legend", true);
    model.result("pg44").label("Study 1: Outlet Concentration ");
    model.result("pg44").set("xlabel", "Time (s)");
    model.result("pg44").set("ylabel", "effluent concentration (mol/m<sup>3</sup>)");
    model.result("pg44").set("xlabelactive", false);
    model.result("pg44").set("ylabelactive", false);
    model.result("pg44").feature("glob1").set("descr", new String[]{"effluent concentration"});
    model.result("pg7").label("Study 1: Velocity (br)");
    model.result("pg7").set("frametype", "spatial");
    model.result("pg7").feature("surf1").label("Surface");
    model.result("pg7").feature("surf1").set("colortable", "RainbowClassic");
    model.result("pg7").feature("surf1").set("smooth", "internal");
    model.result("pg7").feature("surf1").set("resolution", "normal");
    model.result("pg8").label("Study 1: Pressure (br)");
    model.result("pg8").set("frametype", "spatial");
    model.result("pg8").feature("con1").label("Contour");
    model.result("pg8").feature("con1").set("number", 40);
    model.result("pg8").feature("con1").set("levelrounding", false);
    model.result("pg8").feature("con1").set("colortable", "RainbowClassic");
    model.result("pg8").feature("con1").set("smooth", "internal");
    model.result("pg8").feature("con1").set("resolution", "normal");
    model.result("pg9").label("Study 1: Electrolyte Potential (tcd)");
    model.result("pg9").feature("surf1").set("colortable", "RainbowClassic");
    model.result("pg9").feature("surf1").set("resolution", "normal");
    model.result("pg9").feature("arws1").set("arrowbase", "center");
    model.result("pg9").feature("arws1").set("scale", 7.508301332953844E11);
    model.result("pg9").feature("arws1").set("color", "gray");
    model.result("pg9").feature("arws1").set("scaleactive", false);
    model.result("pg10").label("Study 1: Electrolyte Current Density (tcd)");
    model.result("pg10").feature("arws1").set("arrowbase", "center");
    model.result("pg10").feature("arws1").set("scale", 5.832912970560904E-4);
    model.result("pg10").feature("arws1").set("scaleactive", false);
    model.result("pg10").feature("arws1").feature("col1").set("colortable", "RainbowClassic");
    model.result("pg11").label("Study 1: Electrode Potential with Respect to Ground (tcd)");
    model.result("pg11").feature("surf1").set("colortable", "RainbowClassic");
    model.result("pg11").feature("surf1").set("resolution", "normal");
    model.result("pg11").feature("arws1").set("arrowbase", "center");
    model.result("pg11").feature("arws1").set("scale", 9.595319123748236E-4);
    model.result("pg11").feature("arws1").set("color", "gray");
    model.result("pg11").feature("arws1").set("scaleactive", false);
    model.result("pg12").label("Study 1: Electrode Current Density (tcd)");
    model.result("pg12").feature("arws1").set("arrowbase", "center");
    model.result("pg12").feature("arws1").set("scale", 6.563635305953356);
    model.result("pg12").feature("arws1").set("scaleactive", false);
    model.result("pg12").feature("arws1").feature("col1").set("colortable", "RainbowClassic");
    model.result("pg13").label("Study 1: Concentration, K (tcd)");
    model.result("pg13").set("titletype", "custom");
    model.result("pg13").set("prefixintitle", "Species K:");
    model.result("pg13").feature("surf1").set("descr", "Concentration");
    model.result("pg13").feature("surf1").set("colortable", "RainbowClassic");
    model.result("pg13").feature("surf1").set("resolution", "normal");
    model.result("pg13").feature("str1").set("posmethod", "uniform");
    model.result("pg13").feature("str1").set("pointtype", "arrow");
    model.result("pg13").feature("str1").set("arrowcount", 9);
    model.result("pg13").feature("str1").set("arrowlength", "logarithmic");
    model.result("pg13").feature("str1").set("arrowscale", 0.4028581502725925);
    model.result("pg13").feature("str1").set("color", "gray");
    model.result("pg13").feature("str1").set("recover", "pprint");
    model.result("pg13").feature("str1").set("arrowcountactive", false);
    model.result("pg13").feature("str1").set("arrowscaleactive", false);
    model.result("pg13").feature("str1").set("resolution", "normal");
    model.result("pg14").label("Study 1: Concentration, Cl (tcd)");
    model.result("pg14").set("titletype", "custom");
    model.result("pg14").set("prefixintitle", "Species Cl:");
    model.result("pg14").feature("surf1").set("descr", "Concentration");
    model.result("pg14").feature("surf1").set("colortable", "RainbowClassic");
    model.result("pg14").feature("surf1").set("resolution", "normal");
    model.result("pg14").feature("str1").active(false);
    model.result("pg14").feature("str1").set("posmethod", "uniform");
    model.result("pg14").feature("str1").set("pointtype", "arrow");
    model.result("pg14").feature("str1").set("arrowcount", 9);
    model.result("pg14").feature("str1").set("arrowlength", "logarithmic");
    model.result("pg14").feature("str1").set("arrowscale", 0.4031884736223892);
    model.result("pg14").feature("str1").set("color", "gray");
    model.result("pg14").feature("str1").set("recover", "pprint");
    model.result("pg14").feature("str1").set("arrowcountactive", false);
    model.result("pg14").feature("str1").set("arrowscaleactive", false);
    model.result("pg14").feature("str1").set("resolution", "normal");
    model.result("pg15").label("Study 1: External Potential");
    model.result("pg15").set("xlabel", "Time (s)");
    model.result("pg15").set("xlabelactive", false);
    model.result("pg15").feature("glob1").set("descr", new String[]{"State variable V", "State variable Vext"});
    model.result("pg16").label("Study 1: Inlet Concentration");
    model.result("pg16").set("xlabel", "Solution number");
    model.result("pg16").set("ylabel", "State variable c_in (mol/m<sup>3</sup>)");
    model.result("pg16").set("xlabelactive", false);
    model.result("pg16").set("ylabelactive", false);
    model.result("pg16").feature("glob1").set("descr", new String[]{"State variable c_in"});
    model.result("pg17").label("Study 1: Adsorption");
    model.result("pg17").feature("surf1").set("colortable", "RainbowClassic");
    model.result("pg17").feature("surf1").set("resolution", "normal");
    model.result("pg18").label("Study 1; Donnan potential");
    model.result("pg18").feature("surf1").set("colortable", "RainbowClassic");
    model.result("pg18").feature("surf1").set("resolution", "normal");
    model.result("pg19").label("Study 1: Cumulative");
    model.result("pg19").set("xlabel", "Time (s)");
    model.result("pg19").set("xlabelactive", false);
    model.result("pg19").feature("glob1").set("unit", new String[]{"mg/g", "C/g"});
    model.result("pg19").feature("glob1")
         .set("descr", new String[]{"State variable cumRem", "State variable cumCh"});
    model.result("pg45").label("Study 1: Current");
    model.result("pg45").set("xlabel", "Time (s)");
    model.result("pg45").set("ylabel", "total current (A)");
    model.result("pg45").set("showlegends", false);
    model.result("pg45").set("xlabelactive", false);
    model.result("pg45").set("ylabelactive", false);
    model.result("pg45").feature("glob1").set("descr", new String[]{"total current"});
    model.result("pg43").label("Study 2: Outlet Concentration ");
    model.result("pg43").set("xlabel", "Time (s)");
    model.result("pg43").set("ylabel", "effluent concentration (mol/m<sup>3</sup>)");
    model.result("pg43").set("xlabelactive", false);
    model.result("pg43").set("ylabelactive", false);
    model.result("pg43").feature("glob1").set("descr", new String[]{"effluent concentration"});
    model.result("pg20").label("Study 2: Electrolyte Potential (tcd2)");
    model.result("pg20").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg20").set("ylabel", "Electrolyte potential (V)");
    model.result("pg20").set("xlabelactive", false);
    model.result("pg20").set("ylabelactive", false);
    model.result("pg20").feature("lngr1").set("xdataexpr", "x");
    model.result("pg20").feature("lngr1").set("xdataunit", "m");
    model.result("pg20").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg20").feature("lngr1").set("resolution", "normal");
    model.result("pg21").label("Study 2: Electrode Potential with Respect to Ground (tcd2)");
    model.result("pg21").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg21").set("ylabel", "Electric potential (V)");
    model.result("pg21").set("xlabelactive", false);
    model.result("pg21").set("ylabelactive", false);
    model.result("pg21").feature("lngr1").set("xdataexpr", "x");
    model.result("pg21").feature("lngr1").set("xdataunit", "m");
    model.result("pg21").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg21").feature("lngr1").set("resolution", "normal");
    model.result("pg22").label("Study 2: Concentrations, All Species (tcd2)");
    model.result("pg22").set("titletype", "manual");
    model.result("pg22").set("title", "Concentrations, All Species");
    model.result("pg22").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg22").set("ylabel", "Concentration (mol/m<sup>3</sup>)");
    model.result("pg22").set("xlabelactive", false);
    model.result("pg22").set("ylabelactive", false);
    model.result("pg22").feature("lngr1").label("Species K");
    model.result("pg22").feature("lngr1").set("xdataexpr", "x");
    model.result("pg22").feature("lngr1").set("xdataunit", "m");
    model.result("pg22").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg22").feature("lngr1").set("legend", true);
    model.result("pg22").feature("lngr1").set("autosolution", false);
    model.result("pg22").feature("lngr1").set("legendprefix", "K ");
    model.result("pg22").feature("lngr1").set("resolution", "normal");
    model.result("pg22").feature("lngr2").label("Species Cl");
    model.result("pg22").feature("lngr2").set("xdataexpr", "x");
    model.result("pg22").feature("lngr2").set("xdataunit", "m");
    model.result("pg22").feature("lngr2").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg22").feature("lngr2").set("legend", true);
    model.result("pg22").feature("lngr2").set("autosolution", false);
    model.result("pg22").feature("lngr2").set("legendprefix", "Cl ");
    model.result("pg22").feature("lngr2").set("resolution", "normal");
    model.result("pg23").label("Study 2: Concentration, K (tcd2)");

    return model;
  }

  public static Model run9(Model model) {
    model.result("pg23").set("looplevelinput", new String[]{"manual"});
    model.result("pg23").set("looplevel", new int[]{16});
    model.result("pg23").set("titletype", "custom");
    model.result("pg23").set("prefixintitle", "Species K:");
    model.result("pg23").set("typeintitle", false);
    model.result("pg23").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg23").set("ylabel", "Concentration (mol/m<sup>3</sup>)");
    model.result("pg23").set("xlabelactive", false);
    model.result("pg23").set("ylabelactive", false);
    model.result("pg23").feature("lngr1").set("xdataexpr", "x");
    model.result("pg23").feature("lngr1").set("xdataunit", "m");
    model.result("pg23").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg23").feature("lngr1").set("resolution", "normal");
    model.result("pg24").label("Study 2: Concentration, Cl (tcd2)");
    model.result("pg24").set("titletype", "custom");
    model.result("pg24").set("prefixintitle", "Species Cl:");
    model.result("pg24").set("typeintitle", false);
    model.result("pg24").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg24").set("ylabel", "Concentration (mol/m<sup>3</sup>)");
    model.result("pg24").set("xlabelactive", false);
    model.result("pg24").set("ylabelactive", false);
    model.result("pg24").feature("lngr1").set("xdataexpr", "x");
    model.result("pg24").feature("lngr1").set("xdataunit", "m");
    model.result("pg24").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg24").feature("lngr1").set("resolution", "normal");
    model.result("pg26").label("Study 2: Donnan Potential");
    model.result("pg26").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg26").set("ylabel", "Dependent variable pd (V)");
    model.result("pg26").set("xlabelactive", false);
    model.result("pg26").set("ylabelactive", false);
    model.result("pg26").feature("lngr1").set("xdataexpr", "x");
    model.result("pg26").feature("lngr1").set("xdataunit", "m");
    model.result("pg26").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg26").feature("lngr1").set("resolution", "normal");
    model.result("pg25").label("Study 2: Adsorption");
    model.result("pg25").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg25").set("ylabel", "Dependent variable cads_K (mol/m<sup>3</sup>)");
    model.result("pg25").set("xlabelactive", false);
    model.result("pg25").set("ylabelactive", false);
    model.result("pg25").feature("lngr1").set("xdataexpr", "x");
    model.result("pg25").feature("lngr1").set("xdataunit", "m");
    model.result("pg25").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg25").feature("lngr1").set("resolution", "normal");
    model.result("pg27").label("Study 2: External Potential");
    model.result("pg27").set("xlabel", "Time (s)");
    model.result("pg27").set("xlabelactive", false);
    model.result("pg27").feature("glob1").set("descr", new String[]{"State variable V", "State variable Vext"});
    model.result("pg28").label("Study 2: Inlet/batch Concentration");
    model.result("pg28").set("xlabel", "Time");
    model.result("pg28").set("ylabel", "State variable c_in (mol/m<sup>3</sup>)");
    model.result("pg28").set("xlabelactive", false);
    model.result("pg28").set("ylabelactive", false);
    model.result("pg28").feature("glob1").set("descr", new String[]{"State variable c_in"});
    model.result("pg29").label("Study 2: Cumulative");
    model.result("pg29").set("xlabel", "Time (s)");
    model.result("pg29").set("showlegends", false);
    model.result("pg29").set("xlabelactive", false);
    model.result("pg29").feature("glob1").set("unit", new String[]{"mg/g", "C/g"});
    model.result("pg29").feature("glob1")
         .set("descr", new String[]{"State variable cumRem", "State variable cumCh"});
    model.result("pg47").label("Study 2: State of Charge");
    model.result("pg47").set("xlabel", "Time");
    model.result("pg47").set("ylabel", "State of charge [enable with intercalation]");
    model.result("pg47").set("showlegends", false);
    model.result("pg47").set("xlabelactive", false);
    model.result("pg47").set("ylabelactive", false);
    model.result("pg47").feature("glob1").set("descr", new String[]{"State of charge [enable with intercalation]"});
    model.result("pg42").label("Study 3: Outlet Concentrations ");
    model.result("pg42").set("xlabel", "Time (s)");
    model.result("pg42").set("showlegends", false);
    model.result("pg42").set("xlabelactive", false);
    model.result("pg42").feature("glob1").set("descr", new String[]{"effluent K", "effluent Ca", "effluent Cl"});
    model.result("pg46").label("Study 3: Outlet Cations");
    model.result("pg46").set("xlabel", "Time");
    model.result("pg46").set("axislimits", true);
    model.result("pg46").set("xmin", -31.19154304606952);
    model.result("pg46").set("xmax", 1226.1915430460695);
    model.result("pg46").set("ymin", -0.6920928980558811);
    model.result("pg46").set("ymax", 23.30084539726914);
    model.result("pg46").set("showlegends", false);
    model.result("pg46").set("xlabelactive", false);
    model.result("pg46").feature("glob1").set("descr", new String[]{"effluent K", "effluent Ca", ""});
    model.result("pg30").label("Study 3: Electrolyte Potential (tcd3)");
    model.result("pg30").set("looplevelinput", new String[]{"manual"});
    model.result("pg30").set("looplevel", new int[]{1});
    model.result("pg30").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg30").set("ylabel", "Electrolyte potential (V)");
    model.result("pg30").set("xlabelactive", false);
    model.result("pg30").set("ylabelactive", false);
    model.result("pg30").feature("lngr1").set("xdataexpr", "x");
    model.result("pg30").feature("lngr1").set("xdataunit", "m");
    model.result("pg30").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg30").feature("lngr1").set("resolution", "normal");
    model.result("pg31").label("Study 3: Electrode Potential with Respect to Ground (tcd3)");
    model.result("pg31").set("looplevelinput", new String[]{"manual"});
    model.result("pg31").set("looplevel", new int[]{1});
    model.result("pg31").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg31").set("ylabel", "Electric potential (V)");
    model.result("pg31").set("xlabelactive", false);
    model.result("pg31").set("ylabelactive", false);
    model.result("pg31").feature("lngr1").set("xdataexpr", "x");
    model.result("pg31").feature("lngr1").set("xdataunit", "m");
    model.result("pg31").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg31").feature("lngr1").set("resolution", "normal");
    model.result("pg32").label("Study 3: Concentrations, All Species (tcd3)");
    model.result("pg32").set("looplevelinput", new String[]{"manual"});
    model.result("pg32").set("looplevel", new int[]{1});
    model.result("pg32").set("titletype", "manual");
    model.result("pg32").set("title", "Concentrations, All Species");
    model.result("pg32").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg32").set("ylabel", "Concentration (mol/m<sup>3</sup>)");
    model.result("pg32").set("xlabelactive", false);
    model.result("pg32").set("ylabelactive", false);
    model.result("pg32").feature("lngr1").label("Species K");
    model.result("pg32").feature("lngr1").set("xdataexpr", "x");
    model.result("pg32").feature("lngr1").set("xdataunit", "m");
    model.result("pg32").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg32").feature("lngr1").set("legend", true);
    model.result("pg32").feature("lngr1").set("autosolution", false);
    model.result("pg32").feature("lngr1").set("legendprefix", "K ");
    model.result("pg32").feature("lngr1").set("resolution", "normal");
    model.result("pg32").feature("lngr2").label("Species Cl");
    model.result("pg32").feature("lngr2").set("xdataexpr", "x");
    model.result("pg32").feature("lngr2").set("xdataunit", "m");
    model.result("pg32").feature("lngr2").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg32").feature("lngr2").set("legend", true);
    model.result("pg32").feature("lngr2").set("autosolution", false);
    model.result("pg32").feature("lngr2").set("legendprefix", "Cl ");
    model.result("pg32").feature("lngr2").set("resolution", "normal");
    model.result("pg32").feature("lngr3").label("Species Ca");
    model.result("pg32").feature("lngr3").set("xdataexpr", "x");
    model.result("pg32").feature("lngr3").set("xdataunit", "m");
    model.result("pg32").feature("lngr3").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg32").feature("lngr3").set("legend", true);
    model.result("pg32").feature("lngr3").set("autosolution", false);
    model.result("pg32").feature("lngr3").set("legendprefix", "Ca ");
    model.result("pg32").feature("lngr3").set("resolution", "normal");
    model.result("pg33").label("Study 3: Concentration, K (tcd3)");
    model.result("pg33").set("looplevelinput", new String[]{"manual"});
    model.result("pg33").set("looplevel", new int[]{1});
    model.result("pg33").set("titletype", "custom");
    model.result("pg33").set("prefixintitle", "Species K:");
    model.result("pg33").set("typeintitle", false);
    model.result("pg33").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg33").set("ylabel", "Concentration (mol/m<sup>3</sup>)");
    model.result("pg33").set("xlabelactive", false);
    model.result("pg33").set("ylabelactive", false);
    model.result("pg33").feature("lngr1").set("xdataexpr", "x");
    model.result("pg33").feature("lngr1").set("xdataunit", "m");
    model.result("pg33").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg33").feature("lngr1").set("resolution", "normal");
    model.result("pg34").label("Study 3: Concentration, Cl (tcd3)");
    model.result("pg34").set("looplevelinput", new String[]{"manual"});
    model.result("pg34").set("looplevel", new int[]{1});
    model.result("pg34").set("titletype", "custom");
    model.result("pg34").set("prefixintitle", "Species Cl:");
    model.result("pg34").set("typeintitle", false);
    model.result("pg34").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg34").set("ylabel", "Concentration (mol/m<sup>3</sup>)");
    model.result("pg34").set("xlabelactive", false);
    model.result("pg34").set("ylabelactive", false);
    model.result("pg34").feature("lngr1").set("xdataexpr", "x");
    model.result("pg34").feature("lngr1").set("xdataunit", "m");
    model.result("pg34").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg34").feature("lngr1").set("resolution", "normal");
    model.result("pg35").label("Study 3: Concentration, Ca (tcd3)");
    model.result("pg35").set("looplevelinput", new String[]{"manual"});
    model.result("pg35").set("looplevel", new int[]{1});
    model.result("pg35").set("titletype", "custom");
    model.result("pg35").set("prefixintitle", "Species Ca:");
    model.result("pg35").set("typeintitle", false);
    model.result("pg35").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg35").set("ylabel", "Concentration (mol/m<sup>3</sup>)");
    model.result("pg35").set("xlabelactive", false);
    model.result("pg35").set("ylabelactive", false);
    model.result("pg35").feature("lngr1").set("xdataexpr", "x");
    model.result("pg35").feature("lngr1").set("xdataunit", "m");
    model.result("pg35").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg35").feature("lngr1").set("resolution", "normal");
    model.result("pg36").label("Study 3: Adsorption K");
    model.result("pg36").set("looplevelinput", new String[]{"manual"});
    model.result("pg36").set("looplevel", new int[]{1});
    model.result("pg36").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg36").set("ylabel", "Dependent variable cads_K (mol/m<sup>3</sup>)");
    model.result("pg36").set("xlabelactive", false);
    model.result("pg36").set("ylabelactive", false);
    model.result("pg36").feature("lngr1").set("xdataexpr", "x");
    model.result("pg36").feature("lngr1").set("xdataunit", "m");
    model.result("pg36").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg36").feature("lngr1").set("resolution", "normal");
    model.result("pg37").label("Study 3: Donnan Potential");
    model.result("pg37").set("looplevelinput", new String[]{"manual"});
    model.result("pg37").set("looplevel", new int[]{1});
    model.result("pg37").set("xlabel", "Spatial coordinates, x component (m)");
    model.result("pg37").set("ylabel", "Dependent variable pd (V)");
    model.result("pg37").set("xlabelactive", false);
    model.result("pg37").set("ylabelactive", false);
    model.result("pg37").feature("lngr1").set("xdataexpr", "x");
    model.result("pg37").feature("lngr1").set("xdataunit", "m");
    model.result("pg37").feature("lngr1").set("xdatadescr", "Spatial coordinates, x component");
    model.result("pg37").feature("lngr1").set("resolution", "normal");
    model.result("pg38").label("Study 3: External Voltage");
    model.result("pg38").set("looplevelinput", new String[]{"manual"});
    model.result("pg38").set("looplevel", new int[]{1});
    model.result("pg38").set("xlabel", "Time (s)");
    model.result("pg38").set("xlabelactive", false);
    model.result("pg38").feature("glob1").set("descr", new String[]{"State variable V", "State variable Vext"});
    model.result("pg39").label("Study 3: Inlet Concentrations");
    model.result("pg39").set("looplevelinput", new String[]{"manual"});
    model.result("pg39").set("looplevel", new int[]{1});
    model.result("pg39").set("xlabel", "Time (s)");
    model.result("pg39").set("showlegends", false);
    model.result("pg39").set("xlabelactive", false);
    model.result("pg39").feature("glob1")
         .set("descr", new String[]{"State variable c_in_K", "State variable c_in_Ca", "State variable c_in_Cl"});
    model.result("pg40").label("Study 3: Cumulative");
    model.result("pg40").set("xlabel", "Time (s)");
    model.result("pg40").set("showlegends", false);
    model.result("pg40").set("xlabelactive", false);
    model.result("pg40").feature("glob1")
         .set("descr", new String[]{"State variable cumRem_K", "State variable cumRem_Ca"});
    model.result("pg41").label("Study 3: Separation Factor");
    model.result("pg41").set("xlabel", "Time (s)");
    model.result("pg41").set("ylabel", "Variable, 2 component");
    model.result("pg41").set("xlabelactive", false);
    model.result("pg41").set("ylabelactive", false);
    model.result("pg41").feature("glob1").set("descr", new String[]{"Variable, 2 component"});
    model.result().export("data1").set("data", "dset12");
    model.result().export("data1").set("solrepresentation", "solutioninfo");
    model.result().export("data1").set("looplevelinput", new String[]{"all"});
    model.result().export("data1").set("expr", new String[]{"t", "c_out_Cl", "c_out_K", "c_out_Ca"});
    model.result().export("data1").set("unit", new String[]{"s", "mol/m^3", "mol/m^3", "mol/m^3"});
    model.result().export("data1").set("descr", new String[]{"Time", "effluent Cl", "effluent K", "effluent Ca"});
    model.result().export("data1")
         .set("filename", "C:\\Users\\nords\\OneDrive\\Dokument\\Doctorate\\Papers\\preliminaray\\software X tert\\multi\\sim_multi_2.txt");
    model.result().export("data1").set("sdim", "global");
    model.result().export("data2").set("data", "dset12");
    model.result().export("data2").set("solrepresentation", "solutioninfo");
    model.result().export("data2").set("looplevelinput", new String[]{"manual"});
    model.result().export("data2").set("looplevel", new int[]{1});
    model.result().export("data2").set("expr", new String[]{"t", "comp3.current"});
    model.result().export("data2").set("unit", new String[]{"s", "A"});
    model.result().export("data2").set("descr", new String[]{"Time", "total current"});
    model.result().export("data2")
         .set("filename", "C:\\Users\\nords\\OneDrive\\Dokument\\Doctorate\\Papers\\preliminaray\\software X tert\\multi\\sim_multi_cur.txt");
    model.result().export("data2").set("sdim", "global");
    model.result().export("data3").set("data", "dset9");
    model.result().export("data3").set("solrepresentation", "solutioninfo");
    model.result().export("data3").set("looplevelinput", new String[]{"all"});
    model.result().export("data3").set("expr", new String[]{"t", "comp2.cumCh", "comp2.cumRem"});
    model.result().export("data3").set("unit", new String[]{"s", "C/g", "mg/g"});
    model.result().export("data3")
         .set("descr", new String[]{"Time", "State variable cumCh", "State variable cumRem"});
    model.result().export("data3")
         .set("filename", "C:\\Users\\nords\\OneDrive\\Dokument\\Doctorate\\Papers\\preliminaray\\software X tert\\basic\\cum_sim_04V.txt");
    model.result().export("data3").set("sdim", "global");
    model.result().export("data3").set("smooth", "internal");
    model.result().export("data4").set("data", "dset9");
    model.result().export("data4").set("solrepresentation", "solutioninfo");
    model.result().export("data4").set("looplevelinput", new String[]{"all"});
    model.result().export("data4").set("expr", new String[]{"t", "comp2.c_in", "comp2.c_out"});
    model.result().export("data4").set("unit", new String[]{"s", "mol/m^3", "mol/m^3"});
    model.result().export("data4")
         .set("descr", new String[]{"Time", "State variable c_in", "effluent concentration"});
    model.result().export("data4")
         .set("filename", "C:\\Users\\nords\\OneDrive\\Dokument\\Doctorate\\Papers\\preliminaray\\software X tert\\basic_extra\\pre_sim.txt");
    model.result().export("data4").set("sdim", "global");
    model.result().export("data4").set("smooth", "internal");
    model.result().export("data5").set("data", "dset9");
    model.result().export("data5").set("solrepresentation", "solutioninfo");
    model.result().export("data5").set("looplevelinput", new String[]{"all"});
    model.result().export("data5").set("expr", new String[]{"t", "comp2.Vext", "comp2.c_out"});
    model.result().export("data5").set("unit", new String[]{"s", "V", "mol/m^3"});
    model.result().export("data5")
         .set("descr", new String[]{"Time", "State variable Vext", "effluent concentration"});
    model.result().export("data5")
         .set("filename", "C:\\Users\\nords\\OneDrive\\Dokument\\Doctorate\\Papers\\preliminaray\\software X tert\\basic_extra\\cc-imp_sim.txt");
    model.result().export("data5").set("sdim", "global");
    model.result().export("data5").set("smooth", "internal");

    model.nodeGroup("grp1").label("Intercalation [enable with intercalation]");
    model.nodeGroup("grp1").add("reac2");
    model.nodeGroup("grp1").add("weak3");
    model.nodeGroup("grp1").add("weak4");
    model.nodeGroup("grp2").label("Intercalation [enable with intercalation]");
    model.nodeGroup("grp2").add("weak2");
    model.nodeGroup("grp2").add("weak1");
    model.nodeGroup("grp3").label("Intercalation [enable with intercalation]");
    model.nodeGroup("grp3").add("reac3");
    model.nodeGroup("grp3").add("weak3");
    model.nodeGroup("grp3").add("weak4");
    model.nodeGroup("grp3").add("weak1");
    model.nodeGroup("grp3").add("weak2");
    model.nodeGroup("grp4").label("Probes");
    model.nodeGroup("grp4").add("probe", "bnd1");
    model.nodeGroup("grp4").add("probe", "dom1");
    model.nodeGroup("grp4").add("probe", "var1");
    model.nodeGroup("grp4").add("probe", "dom2");
    model.nodeGroup("grp5").label("Probes");
    model.nodeGroup("grp5").add("probe", "dom3");
    model.nodeGroup("grp5").add("probe", "dom4");
    model.nodeGroup("grp5").add("probe", "var2");
    model.nodeGroup("grp5").add("probe", "dom12");
    model.nodeGroup("grp5").add("probe", "point4");
    model.nodeGroup("grp6").label("Optional");
    model.nodeGroup("grp6").add("param", "par9");
    model.nodeGroup("grp6").add("param", "par10");
    model.nodeGroup("grp6").add("param", "par11");
    model.nodeGroup("grp6").add("param", "par12");
    model.nodeGroup("grp6").add("param", "par13");
    model.nodeGroup("grp6").add("param", "par14");
    model.nodeGroup("grp6").add("param", "par15");
    model.nodeGroup("grp6").add("param", "par16");

    return model;
  }

  public static void main(String[] args) {
    Model model = run();
    model = run2(model);
    model = run3(model);
    model = run4(model);
    model = run5(model);
    model = run6(model);
    model = run7(model);
    model = run8(model);
    run9(model);
  }

}
