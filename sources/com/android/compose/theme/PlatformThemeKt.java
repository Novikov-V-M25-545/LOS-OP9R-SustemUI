package com.android.compose.theme;

import android.content.Context;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.material3.MotionScheme;
import com.android.compose.theme.AndroidColorScheme;
import com.android.internal.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PlatformThemeKt {
    public static final MotionScheme.ExpressiveMotionSchemeImpl ExpressiveMotionScheme = MotionScheme.ExpressiveMotionSchemeImpl.INSTANCE;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fb A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0844  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void PlatformTheme(boolean r300, kotlin.jvm.functions.Function2 r301, androidx.compose.runtime.Composer r302, int r303, int r304) {
        /*
            Method dump skipped, instruction units count: 2275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.theme.PlatformThemeKt.PlatformTheme(boolean, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final ColorScheme access$platformColorScheme(Context context, boolean z) {
        if (z) {
            return ColorScheme.m255copy_VG5OTI$default(DynamicTonalPaletteKt.dynamicDarkColorScheme(context), AndroidColorScheme.Companion.m855x8200f6a6(R.color.system_inverse_primary_dark, context), 0L, AndroidColorScheme.Companion.m855x8200f6a6(R.color.system_inverse_surface_dark, context), AndroidColorScheme.Companion.m855x8200f6a6(R.color.system_inverse_on_surface_dark, context), AndroidColorScheme.Companion.m855x8200f6a6(android.R.color.system_error_dark, context), AndroidColorScheme.Companion.m855x8200f6a6(android.R.color.system_on_error_dark, context), AndroidColorScheme.Companion.m855x8200f6a6(android.R.color.system_error_container_dark, context), AndroidColorScheme.Companion.m855x8200f6a6(android.R.color.system_on_error_container_dark, context), -66060305);
        }
        return ColorScheme.m255copy_VG5OTI$default(DynamicTonalPaletteKt.dynamicLightColorScheme(context), AndroidColorScheme.Companion.m855x8200f6a6(R.color.system_inverse_primary_light, context), 0L, AndroidColorScheme.Companion.m855x8200f6a6(R.color.system_inverse_surface_light, context), AndroidColorScheme.Companion.m855x8200f6a6(R.color.system_inverse_on_surface_light, context), AndroidColorScheme.Companion.m855x8200f6a6(android.R.color.system_error_light, context), AndroidColorScheme.Companion.m855x8200f6a6(android.R.color.system_on_error_light, context), AndroidColorScheme.Companion.m855x8200f6a6(android.R.color.system_error_container_light, context), AndroidColorScheme.Companion.m855x8200f6a6(android.R.color.system_on_error_container_light, context), -66060305);
    }
}
