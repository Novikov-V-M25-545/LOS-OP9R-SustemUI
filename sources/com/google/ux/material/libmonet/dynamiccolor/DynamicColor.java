package com.google.ux.material.libmonet.dynamiccolor;

import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import com.google.ux.material.libmonet.hct.Hct;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DynamicColor {
    public final Function background;
    public final Function chromaMultiplier;
    public final Function contrastCurve;
    public final HashMap hctCache = new HashMap();
    public final boolean isBackground;
    public final String name;
    public final Function opacity;
    public final Function palette;
    public final Function secondBackground;
    public final Function tone;
    public final Function toneDeltaPair;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public Function background;
        public Function chromaMultiplier;
        public Function contrastCurve;
        public boolean isBackground;
        public String name;
        public Function opacity;
        public Function palette;
        public Function secondBackground;
        public Function tone;
        public Function toneDeltaPair;

        public final DynamicColor build() {
            Function function = this.background;
            if (function == null && this.secondBackground != null) {
                throw new IllegalArgumentException(MediaType$$ExternalSyntheticOutline0.m(new StringBuilder("Color "), this.name, " has secondBackground defined, but background is not defined."));
            }
            if (function == null && this.contrastCurve != null) {
                throw new IllegalArgumentException(MediaType$$ExternalSyntheticOutline0.m(new StringBuilder("Color "), this.name, " has contrastCurve defined, but background is not defined."));
            }
            if (function != null && this.contrastCurve == null) {
                throw new IllegalArgumentException(MediaType$$ExternalSyntheticOutline0.m(new StringBuilder("Color "), this.name, " has background defined, but contrastCurve is not defined."));
            }
            String str = this.name;
            Function function2 = this.palette;
            Function function3 = this.tone;
            Function dynamicColor$$ExternalSyntheticLambda0 = function3;
            if (function3 == null) {
                if (function == null) {
                    dynamicColor$$ExternalSyntheticLambda0 = new DynamicColor$$ExternalSyntheticLambda0(0);
                } else {
                    DynamicColor$$ExternalSyntheticLambda1 dynamicColor$$ExternalSyntheticLambda1 = new DynamicColor$$ExternalSyntheticLambda1();
                    dynamicColor$$ExternalSyntheticLambda1.f$0 = function;
                    VarHandle.storeStoreFence();
                    dynamicColor$$ExternalSyntheticLambda0 = dynamicColor$$ExternalSyntheticLambda1;
                }
            }
            return new DynamicColor(str, function2, dynamicColor$$ExternalSyntheticLambda0, this.isBackground, this.chromaMultiplier, function, this.secondBackground, this.contrastCurve, this.toneDeltaPair, this.opacity);
        }
    }

    public DynamicColor(String str, Function function, Function function2, boolean z, Function function3, Function function4, Function function5, Function function6, Function function7, Function function8) {
        this.name = str;
        this.palette = function;
        this.tone = function2;
        this.isBackground = z;
        this.chromaMultiplier = function3;
        this.background = function4;
        this.secondBackground = function5;
        this.contrastCurve = function6;
        this.toneDeltaPair = function7;
        this.opacity = function8;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static double foregroundTone(double r10, double r12) {
        /*
            double r0 = com.google.ux.material.libmonet.contrast.Contrast.lighter(r10, r12)
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto Lc
            r0 = 4636737291354636288(0x4059000000000000, double:100.0)
        Lc:
            double r4 = com.google.ux.material.libmonet.contrast.Contrast.darker(r10, r12)
            double r2 = java.lang.Math.max(r2, r4)
            double r4 = com.google.ux.material.libmonet.contrast.Contrast.ratioOfTones(r0, r10)
            double r6 = com.google.ux.material.libmonet.contrast.Contrast.ratioOfTones(r2, r10)
            boolean r10 = tonePrefersLightForeground(r10)
            if (r10 == 0) goto L47
            double r10 = r4 - r6
            double r10 = java.lang.Math.abs(r10)
            r8 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r10 >= 0) goto L3b
            int r10 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r10 >= 0) goto L3b
            int r10 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r10 >= 0) goto L3b
            r10 = 1
            goto L3c
        L3b:
            r10 = 0
        L3c:
            int r11 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r11 >= 0) goto L50
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r11 >= 0) goto L50
            if (r10 == 0) goto L51
            goto L50
        L47:
            int r10 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r10 >= 0) goto L51
            int r10 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r10 < 0) goto L50
            goto L51
        L50:
            return r0
        L51:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ux.material.libmonet.dynamiccolor.DynamicColor.foregroundTone(double, double):double");
    }

    public static boolean tonePrefersLightForeground(double d) {
        return Math.round(d) < 60;
    }

    public final int getArgb(DynamicScheme dynamicScheme) {
        Hct hct = (Hct) this.hctCache.get(dynamicScheme);
        if (hct == null) {
            hct = ColorSpecs.get(dynamicScheme.specVersion).getHct(dynamicScheme, this);
            if (this.hctCache.size() > 4) {
                this.hctCache.clear();
            }
            this.hctCache.put(dynamicScheme, hct);
        }
        int i = hct.argb;
        Function function = this.opacity;
        if (function == null || function.apply(dynamicScheme) == null) {
            return i;
        }
        int iRound = (int) Math.round(((Double) this.opacity.apply(dynamicScheme)).doubleValue() * 255.0d);
        if (iRound < 0) {
            iRound = 0;
        } else if (iRound > 255) {
            iRound = 255;
        }
        return (iRound << 24) | (16777215 & i);
    }

    public final double getTone(DynamicScheme dynamicScheme) {
        return ColorSpecs.get(dynamicScheme.specVersion).getTone(dynamicScheme, this);
    }

    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.palette = this.palette;
        builder.tone = this.tone;
        builder.isBackground = this.isBackground;
        builder.chromaMultiplier = this.chromaMultiplier;
        builder.background = this.background;
        builder.secondBackground = this.secondBackground;
        builder.contrastCurve = this.contrastCurve;
        builder.toneDeltaPair = this.toneDeltaPair;
        builder.opacity = this.opacity;
        return builder;
    }
}
