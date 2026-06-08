package com.android.systemui.monet;

import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.dynamiccolor.MaterialDynamicColors;
import com.google.ux.material.libmonet.hct.Hct;
import com.google.ux.material.libmonet.utils.MathUtils;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomDynamicColors {
    public MaterialDynamicColors mMdc;

    public static double findBestToneForChroma(double d, double d2, double d3, boolean z) {
        Hct hctFrom = Hct.from(d, d2, d3);
        double d4 = d3;
        while (hctFrom.chroma < d2 && d3 >= 0.0d && d3 <= 100.0d) {
            d3 += z ? -1.0d : 1.0d;
            Hct hctFrom2 = Hct.from(d, d2, d3);
            if (hctFrom.chroma < hctFrom2.chroma) {
                d4 = d3;
                hctFrom = hctFrom2;
            }
        }
        return d4;
    }

    public static double tMaxC(com.google.ux.material.libmonet.palettes.TonalPalette tonalPalette, double d, double d2) {
        return MathUtils.clampDouble(d, d2, findBestToneForChroma(tonalPalette.hue, tonalPalette.chroma * 1.0d, 100.0d, true));
    }

    public static DynamicColor themeApp() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "theme_app";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(25);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(26);
        builder.isBackground = true;
        return builder.build();
    }

    public static DynamicColor underSurface() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "under_surface";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(23);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(24);
        builder.isBackground = true;
        return builder.build();
    }

    public static DynamicColor widgetBackground() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "widget_background";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda22(28);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda99(1);
        builder.isBackground = true;
        return builder.build();
    }

    public final DynamicColor clockHour() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "clock_hour";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda22(0);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda22(5);
        builder.isBackground = false;
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(0);
        customDynamicColors$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = customDynamicColors$$ExternalSyntheticLambda24;
        builder.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda22(6);
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda242 = new CustomDynamicColors$$ExternalSyntheticLambda24(4);
        customDynamicColors$$ExternalSyntheticLambda242.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = customDynamicColors$$ExternalSyntheticLambda242;
        return builder.build();
    }

    public final DynamicColor clockMinute() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "clock_minute";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda22(16);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda22(17);
        builder.isBackground = false;
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(9);
        customDynamicColors$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = customDynamicColors$$ExternalSyntheticLambda24;
        builder.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda22(18);
        return builder.build();
    }

    public final DynamicColor onShadeActive() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_shade_active";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda22(2);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda22(3);
        builder.isBackground = false;
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(2);
        customDynamicColors$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = customDynamicColors$$ExternalSyntheticLambda24;
        builder.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda22(4);
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda242 = new CustomDynamicColors$$ExternalSyntheticLambda24(3);
        customDynamicColors$$ExternalSyntheticLambda242.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = customDynamicColors$$ExternalSyntheticLambda242;
        return builder.build();
    }

    public final DynamicColor onShadeActiveVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_shade_active_variant";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda22(25);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda22(26);
        builder.isBackground = false;
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(13);
        customDynamicColors$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = customDynamicColors$$ExternalSyntheticLambda24;
        builder.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda22(27);
        return builder.build();
    }

    public final DynamicColor onShadeInactive() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_shade_inactive";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(6);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda22(23);
        builder.isBackground = false;
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(16);
        customDynamicColors$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = customDynamicColors$$ExternalSyntheticLambda24;
        builder.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda59(7);
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda242 = new CustomDynamicColors$$ExternalSyntheticLambda24(17);
        customDynamicColors$$ExternalSyntheticLambda242.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = customDynamicColors$$ExternalSyntheticLambda242;
        return builder.build();
    }

    public final DynamicColor onShadeInactiveVariant() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "on_shade_inactive_variant";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(14);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(15);
        builder.isBackground = false;
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(20);
        customDynamicColors$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = customDynamicColors$$ExternalSyntheticLambda24;
        builder.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda59(16);
        return builder.build();
    }

    public final DynamicColor shadeActive() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "shade_active";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda22(22);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda22(23);
        builder.isBackground = true;
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(11);
        customDynamicColors$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = customDynamicColors$$ExternalSyntheticLambda24;
        builder.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda22(24);
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda242 = new CustomDynamicColors$$ExternalSyntheticLambda24(12);
        customDynamicColors$$ExternalSyntheticLambda242.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = customDynamicColors$$ExternalSyntheticLambda242;
        return builder.build();
    }

    public final DynamicColor shadeDisabled() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "shade_disabled";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(8);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(9);
        builder.isBackground = false;
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(18);
        customDynamicColors$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = customDynamicColors$$ExternalSyntheticLambda24;
        builder.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda59(10);
        return builder.build();
    }

    public final DynamicColor shadeInactive() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "shade_inactive";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda59(17);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda59(18);
        builder.isBackground = true;
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(21);
        customDynamicColors$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = customDynamicColors$$ExternalSyntheticLambda24;
        builder.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda59(19);
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda242 = new CustomDynamicColors$$ExternalSyntheticLambda24(22);
        customDynamicColors$$ExternalSyntheticLambda242.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = customDynamicColors$$ExternalSyntheticLambda242;
        return builder.build();
    }

    public final DynamicColor themeAppRing() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "theme_app_ring";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda22(10);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda22(11);
        builder.isBackground = true;
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(7);
        customDynamicColors$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = customDynamicColors$$ExternalSyntheticLambda24;
        builder.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda22(12);
        return builder.build();
    }

    public final DynamicColor themeNotif() {
        DynamicColor.Builder builder = new DynamicColor.Builder();
        builder.name = "theme_notif";
        builder.palette = new CustomDynamicColors$$ExternalSyntheticLambda22(7);
        builder.tone = new CustomDynamicColors$$ExternalSyntheticLambda22(8);
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda24 = new CustomDynamicColors$$ExternalSyntheticLambda24(5);
        customDynamicColors$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        builder.background = customDynamicColors$$ExternalSyntheticLambda24;
        builder.contrastCurve = new CustomDynamicColors$$ExternalSyntheticLambda22(9);
        CustomDynamicColors$$ExternalSyntheticLambda24 customDynamicColors$$ExternalSyntheticLambda242 = new CustomDynamicColors$$ExternalSyntheticLambda24(6);
        customDynamicColors$$ExternalSyntheticLambda242.f$0 = this;
        VarHandle.storeStoreFence();
        builder.toneDeltaPair = customDynamicColors$$ExternalSyntheticLambda242;
        return builder.build();
    }
}
