package androidx.compose.material3;

import android.R;
import android.content.Context;
import androidx.compose.material3.tokens.ColorDarkTokens;
import androidx.compose.runtime.StaticProvidableCompositionLocal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DynamicTonalPaletteKt {
    public static final ColorScheme dynamicDarkColorScheme(Context context) {
        long jM254getColorWaAFU9c = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_dark, context);
        long jM254getColorWaAFU9c2 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_primary_dark, context);
        long jM254getColorWaAFU9c3 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_container_dark, context);
        long jM254getColorWaAFU9c4 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_primary_container_dark, context);
        long jM254getColorWaAFU9c5 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_light, context);
        long jM254getColorWaAFU9c6 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_secondary_dark, context);
        long jM254getColorWaAFU9c7 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_secondary_dark, context);
        long jM254getColorWaAFU9c8 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_secondary_container_dark, context);
        long jM254getColorWaAFU9c9 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_secondary_container_dark, context);
        long jM254getColorWaAFU9c10 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_tertiary_dark, context);
        long jM254getColorWaAFU9c11 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_tertiary_dark, context);
        long jM254getColorWaAFU9c12 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_tertiary_container_dark, context);
        long jM254getColorWaAFU9c13 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_tertiary_container_dark, context);
        long jM254getColorWaAFU9c14 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_background_dark, context);
        long jM254getColorWaAFU9c15 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_background_dark, context);
        long jM254getColorWaAFU9c16 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_dark, context);
        long jM254getColorWaAFU9c17 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_surface_dark, context);
        long jM254getColorWaAFU9c18 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_variant_dark, context);
        long jM254getColorWaAFU9c19 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_surface_variant_dark, context);
        long jM254getColorWaAFU9c20 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_light, context);
        long jM254getColorWaAFU9c21 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_surface_light, context);
        long jM254getColorWaAFU9c22 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_outline_dark, context);
        long jM254getColorWaAFU9c23 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_outline_variant_dark, context);
        long jM254getColorWaAFU9c24 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_bright_dark, context);
        long jM254getColorWaAFU9c25 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_dim_dark, context);
        long jM254getColorWaAFU9c26 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_container_dark, context);
        long jM254getColorWaAFU9c27 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_container_high_dark, context);
        long jM254getColorWaAFU9c28 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_container_highest_dark, context);
        long jM254getColorWaAFU9c29 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_container_low_dark, context);
        long jM254getColorWaAFU9c30 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_container_lowest_dark, context);
        long jM254getColorWaAFU9c31 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_dark, context);
        long jM254getColorWaAFU9c32 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_fixed, context);
        long jM254getColorWaAFU9c33 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_fixed_dim, context);
        long jM254getColorWaAFU9c34 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_primary_fixed, context);
        long jM254getColorWaAFU9c35 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_primary_fixed_variant, context);
        long jM254getColorWaAFU9c36 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_secondary_fixed, context);
        long jM254getColorWaAFU9c37 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_secondary_fixed_dim, context);
        long jM254getColorWaAFU9c38 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_secondary_fixed, context);
        long jM254getColorWaAFU9c39 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_secondary_fixed_variant, context);
        long jM254getColorWaAFU9c40 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_tertiary_fixed, context);
        long jM254getColorWaAFU9c41 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_tertiary_fixed_dim, context);
        long jM254getColorWaAFU9c42 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_tertiary_fixed, context);
        long jM254getColorWaAFU9c43 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_tertiary_fixed_variant, context);
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
        return new ColorScheme(jM254getColorWaAFU9c, jM254getColorWaAFU9c2, jM254getColorWaAFU9c3, jM254getColorWaAFU9c4, jM254getColorWaAFU9c5, jM254getColorWaAFU9c6, jM254getColorWaAFU9c7, jM254getColorWaAFU9c8, jM254getColorWaAFU9c9, jM254getColorWaAFU9c10, jM254getColorWaAFU9c11, jM254getColorWaAFU9c12, jM254getColorWaAFU9c13, jM254getColorWaAFU9c14, jM254getColorWaAFU9c15, jM254getColorWaAFU9c16, jM254getColorWaAFU9c17, jM254getColorWaAFU9c18, jM254getColorWaAFU9c19, jM254getColorWaAFU9c31, jM254getColorWaAFU9c20, jM254getColorWaAFU9c21, ColorDarkTokens.Error, ColorDarkTokens.OnError, ColorDarkTokens.ErrorContainer, ColorDarkTokens.OnErrorContainer, jM254getColorWaAFU9c22, jM254getColorWaAFU9c23, ColorDarkTokens.Scrim, jM254getColorWaAFU9c24, jM254getColorWaAFU9c25, jM254getColorWaAFU9c26, jM254getColorWaAFU9c27, jM254getColorWaAFU9c28, jM254getColorWaAFU9c29, jM254getColorWaAFU9c30, jM254getColorWaAFU9c32, jM254getColorWaAFU9c33, jM254getColorWaAFU9c34, jM254getColorWaAFU9c35, jM254getColorWaAFU9c36, jM254getColorWaAFU9c37, jM254getColorWaAFU9c38, jM254getColorWaAFU9c39, jM254getColorWaAFU9c40, jM254getColorWaAFU9c41, jM254getColorWaAFU9c42, jM254getColorWaAFU9c43);
    }

    public static final ColorScheme dynamicLightColorScheme(Context context) {
        long jM254getColorWaAFU9c = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_light, context);
        long jM254getColorWaAFU9c2 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_primary_light, context);
        long jM254getColorWaAFU9c3 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_container_light, context);
        long jM254getColorWaAFU9c4 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_primary_container_light, context);
        long jM254getColorWaAFU9c5 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_dark, context);
        long jM254getColorWaAFU9c6 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_secondary_light, context);
        long jM254getColorWaAFU9c7 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_secondary_light, context);
        long jM254getColorWaAFU9c8 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_secondary_container_light, context);
        long jM254getColorWaAFU9c9 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_secondary_container_light, context);
        long jM254getColorWaAFU9c10 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_tertiary_light, context);
        long jM254getColorWaAFU9c11 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_tertiary_light, context);
        long jM254getColorWaAFU9c12 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_tertiary_container_light, context);
        long jM254getColorWaAFU9c13 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_tertiary_container_light, context);
        long jM254getColorWaAFU9c14 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_background_light, context);
        long jM254getColorWaAFU9c15 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_background_light, context);
        long jM254getColorWaAFU9c16 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_light, context);
        long jM254getColorWaAFU9c17 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_surface_light, context);
        long jM254getColorWaAFU9c18 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_variant_light, context);
        long jM254getColorWaAFU9c19 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_surface_variant_light, context);
        long jM254getColorWaAFU9c20 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_dark, context);
        long jM254getColorWaAFU9c21 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_surface_dark, context);
        long jM254getColorWaAFU9c22 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_outline_light, context);
        long jM254getColorWaAFU9c23 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_outline_variant_light, context);
        long jM254getColorWaAFU9c24 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_bright_light, context);
        long jM254getColorWaAFU9c25 = ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_dim_light, context);
        return ColorSchemeKt.m258lightColorScheme_VG5OTI$default(jM254getColorWaAFU9c, jM254getColorWaAFU9c2, jM254getColorWaAFU9c3, jM254getColorWaAFU9c4, jM254getColorWaAFU9c5, jM254getColorWaAFU9c6, jM254getColorWaAFU9c7, jM254getColorWaAFU9c8, jM254getColorWaAFU9c9, jM254getColorWaAFU9c10, jM254getColorWaAFU9c11, jM254getColorWaAFU9c12, jM254getColorWaAFU9c13, jM254getColorWaAFU9c14, jM254getColorWaAFU9c15, jM254getColorWaAFU9c16, jM254getColorWaAFU9c17, jM254getColorWaAFU9c18, jM254getColorWaAFU9c19, ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_light, context), jM254getColorWaAFU9c20, jM254getColorWaAFU9c21, jM254getColorWaAFU9c22, jM254getColorWaAFU9c23, jM254getColorWaAFU9c24, ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_container_light, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_container_high_light, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_container_highest_light, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_container_low_light, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_surface_container_lowest_light, context), jM254getColorWaAFU9c25, ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_fixed, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_primary_fixed_dim, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_primary_fixed, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_primary_fixed_variant, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_secondary_fixed, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_secondary_fixed_dim, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_secondary_fixed, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_secondary_fixed_variant, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_tertiary_fixed, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_tertiary_fixed_dim, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_tertiary_fixed, context), ColorResourceHelper.m254getColorWaAFU9c(R.color.system_on_tertiary_fixed_variant, context), 331350016, 0);
    }
}
