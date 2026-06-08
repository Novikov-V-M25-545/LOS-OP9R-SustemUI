package com.google.ux.material.libmonet.dynamiccolor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ColorSpecs {
    public static final ColorSpec2021 SPEC_2021 = new ColorSpec2021();
    public static final ColorSpec2025 SPEC_2025 = new ColorSpec2025();

    public static final ColorSpec2021 get(ColorSpec$SpecVersion colorSpec$SpecVersion) {
        return colorSpec$SpecVersion == ColorSpec$SpecVersion.SPEC_2025 ? SPEC_2025 : SPEC_2021;
    }
}
