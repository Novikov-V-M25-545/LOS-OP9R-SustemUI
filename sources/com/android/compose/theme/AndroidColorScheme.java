package com.android.compose.theme;

import android.R;
import android.content.Context;
import androidx.compose.ui.graphics.ColorKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidColorScheme {
    public long onPrimaryFixed;
    public long onPrimaryFixedVariant;
    public long onSecondaryFixed;
    public long onSecondaryFixedVariant;
    public long onTertiaryFixed;
    public long onTertiaryFixedVariant;
    public long primaryFixedDim;
    public long secondaryFixedDim;
    public long surfaceEffect1;
    public long surfaceEffect2;
    public long surfaceEffect3;
    public long tertiaryFixedDim;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        /* JADX INFO: renamed from: color-WaAFU9c$frameworks__base__packages__SystemUI__compose__core__android_common__PlatformComposeCore, reason: not valid java name */
        public static long m855x8200f6a6(int i, Context context) {
            return ColorKt.Color(context.getResources().getColor(i, context.getTheme()));
        }

        public static AndroidColorScheme invoke(Context context) {
            m855x8200f6a6(R.color.system_primary_fixed, context);
            long jM855x8200f6a6 = m855x8200f6a6(R.color.system_primary_fixed_dim, context);
            long jM855x8200f6a62 = m855x8200f6a6(R.color.system_on_primary_fixed, context);
            long jM855x8200f6a63 = m855x8200f6a6(R.color.system_on_primary_fixed_variant, context);
            m855x8200f6a6(R.color.system_secondary_fixed, context);
            long jM855x8200f6a64 = m855x8200f6a6(R.color.system_secondary_fixed_dim, context);
            long jM855x8200f6a65 = m855x8200f6a6(R.color.system_on_secondary_fixed, context);
            long jM855x8200f6a66 = m855x8200f6a6(R.color.system_on_secondary_fixed_variant, context);
            m855x8200f6a6(R.color.system_tertiary_fixed, context);
            long jM855x8200f6a67 = m855x8200f6a6(R.color.system_tertiary_fixed_dim, context);
            long jM855x8200f6a68 = m855x8200f6a6(R.color.system_on_tertiary_fixed, context);
            long jM855x8200f6a69 = m855x8200f6a6(R.color.system_on_tertiary_fixed_variant, context);
            m855x8200f6a6(R.color.customColorBrandD, context);
            m855x8200f6a6(R.color.customColorClockHour, context);
            m855x8200f6a6(R.color.customColorClockMinute, context);
            m855x8200f6a6(R.color.customColorClockSecond, context);
            m855x8200f6a6(R.color.customColorOnShadeActive, context);
            m855x8200f6a6(R.color.customColorOnShadeActiveVariant, context);
            m855x8200f6a6(R.color.customColorOnShadeInactive, context);
            m855x8200f6a6(R.color.customColorOnShadeInactiveVariant, context);
            m855x8200f6a6(R.color.customColorOnThemeApp, context);
            m855x8200f6a6(R.color.customColorOverviewBackground, context);
            m855x8200f6a6(R.color.customColorShadeActive, context);
            m855x8200f6a6(R.color.customColorShadeDisabled, context);
            m855x8200f6a6(R.color.customColorShadeInactive, context);
            m855x8200f6a6(R.color.customColorThemeApp, context);
            m855x8200f6a6(R.color.customColorThemeAppRing, context);
            m855x8200f6a6(R.color.customColorThemeNotif, context);
            m855x8200f6a6(R.color.customColorUnderSurface, context);
            m855x8200f6a6(R.color.customColorWeatherTemp, context);
            m855x8200f6a6(R.color.customColorWidgetBackground, context);
            m855x8200f6a6(R.color.datepicker_default_circle_background_color_material_dark, context);
            m855x8200f6a6(R.color.datepicker_default_circle_background_color_material_light, context);
            m855x8200f6a6(R.color.datepicker_default_disabled_text_color_material_dark, context);
            m855x8200f6a6(R.color.switch_thumb_disabled_material_light, context);
            long jM855x8200f6a610 = m855x8200f6a6(R.color.switch_thumb_material_light, context);
            long jM855x8200f6a611 = m855x8200f6a6(R.color.switch_thumb_normal_material_light, context);
            long jM855x8200f6a612 = m855x8200f6a6(R.color.switch_track_material, context);
            AndroidColorScheme androidColorScheme = new AndroidColorScheme();
            androidColorScheme.primaryFixedDim = jM855x8200f6a6;
            androidColorScheme.onPrimaryFixed = jM855x8200f6a62;
            androidColorScheme.onPrimaryFixedVariant = jM855x8200f6a63;
            androidColorScheme.secondaryFixedDim = jM855x8200f6a64;
            androidColorScheme.onSecondaryFixed = jM855x8200f6a65;
            androidColorScheme.onSecondaryFixedVariant = jM855x8200f6a66;
            androidColorScheme.tertiaryFixedDim = jM855x8200f6a67;
            androidColorScheme.onTertiaryFixed = jM855x8200f6a68;
            androidColorScheme.onTertiaryFixedVariant = jM855x8200f6a69;
            androidColorScheme.surfaceEffect1 = jM855x8200f6a610;
            androidColorScheme.surfaceEffect2 = jM855x8200f6a611;
            androidColorScheme.surfaceEffect3 = jM855x8200f6a612;
            VarHandle.storeStoreFence();
            return androidColorScheme;
        }
    }
}
