package com.android.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PlatformButtonsKt {
    public static final PaddingValuesImpl ButtonPaddings;

    static {
        float fM739constructorimpl = Dp.m739constructorimpl(16);
        float fM739constructorimpl2 = Dp.m739constructorimpl(8);
        ButtonPaddings = new PaddingValuesImpl(fM739constructorimpl, fM739constructorimpl2, fM739constructorimpl, fM739constructorimpl2);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void PlatformButton(kotlin.jvm.functions.Function0 r18, androidx.compose.ui.Modifier r19, boolean r20, androidx.compose.material3.ButtonColors r21, androidx.compose.foundation.layout.PaddingValues r22, androidx.compose.ui.graphics.Shape r23, kotlin.jvm.functions.Function3 r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 513
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.PlatformButtonsKt.PlatformButton(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.ButtonColors, androidx.compose.foundation.layout.PaddingValues, androidx.compose.ui.graphics.Shape, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void PlatformIconButton(kotlin.jvm.functions.Function0 r16, androidx.compose.ui.Modifier r17, boolean r18, androidx.compose.material3.IconButtonColors r19, androidx.compose.ui.graphics.Shape r20, int r21, java.lang.String r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.PlatformButtonsKt.PlatformIconButton(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.IconButtonColors, androidx.compose.ui.graphics.Shape, int, java.lang.String, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void PlatformOutlinedButton(kotlin.jvm.functions.Function0 r16, androidx.compose.ui.Modifier r17, boolean r18, androidx.compose.material3.ButtonColors r19, androidx.compose.foundation.BorderStroke r20, kotlin.jvm.functions.Function3 r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.PlatformButtonsKt.PlatformOutlinedButton(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.ButtonColors, androidx.compose.foundation.BorderStroke, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void PlatformTextButton(Function0 function0, Modifier modifier, boolean z, ButtonColors buttonColors, Function3 function3, Composer composer, int i) {
        Modifier modifier2;
        boolean z2;
        ButtonColors buttonColors2;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1853320753);
        int i3 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | 1456;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                Modifier.Companion companion = Modifier.Companion;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.compose.textButtonColors (PlatformButtons.kt:178)");
                }
                float f = ButtonDefaults.SmallStartPadding;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ButtonColors buttonColorsM252textButtonColorsro_MJ88 = ButtonDefaults.m252textButtonColorsro_MJ88(0L, colorScheme.primary, composerStartRestartGroup, 13);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                i2 = i3 & (-7169);
                buttonColors2 = buttonColorsM252textButtonColorsro_MJ88;
                z2 = true;
                modifier2 = companion;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z2 = z;
                buttonColors2 = buttonColors;
                i2 = i3 & (-7169);
                modifier2 = modifier;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.PlatformTextButton (PlatformButtons.kt:89)");
            }
            ButtonKt.TextButton(function0, modifier2, z2, null, buttonColors2, null, null, function3, composerStartRestartGroup, (i2 & 1022) | 805306368, 488);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
            z2 = z;
            buttonColors2 = buttonColors;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PlatformButtonsKt$$ExternalSyntheticLambda2 platformButtonsKt$$ExternalSyntheticLambda2 = new PlatformButtonsKt$$ExternalSyntheticLambda2();
            platformButtonsKt$$ExternalSyntheticLambda2.f$0 = function0;
            platformButtonsKt$$ExternalSyntheticLambda2.f$1 = modifier2;
            platformButtonsKt$$ExternalSyntheticLambda2.f$2 = z2;
            platformButtonsKt$$ExternalSyntheticLambda2.f$3 = buttonColors2;
            platformButtonsKt$$ExternalSyntheticLambda2.f$4 = function3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(platformButtonsKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void PlatformIconButton(Function0 function0, Modifier modifier, boolean z, IconButtonColors iconButtonColors, Shape shape, Drawable drawable, String str, Composer composer, int i) {
        Shape shape2;
        Shape standardShape;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-702298750);
        int i3 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | (composerStartRestartGroup.changed(modifier) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(iconButtonColors) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | LineageHardwareManager.FEATURE_DISPLAY_MODES | (composerStartRestartGroup.changedInstance(drawable) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536) | (composerStartRestartGroup.changed(str) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
        if (composerStartRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                i2 = i3 & (-57345);
                standardShape = shape;
            } else {
                IconButtonDefaults iconButtonDefaults = IconButtonDefaults.INSTANCE;
                standardShape = IconButtonDefaults.getStandardShape(composerStartRestartGroup);
                i2 = i3 & (-57345);
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.PlatformIconButton (PlatformButtons.kt:133)");
            }
            PlatformButtonsKt$$ExternalSyntheticLambda0 platformButtonsKt$$ExternalSyntheticLambda0 = new PlatformButtonsKt$$ExternalSyntheticLambda0();
            platformButtonsKt$$ExternalSyntheticLambda0.f$0 = drawable;
            platformButtonsKt$$ExternalSyntheticLambda0.f$1 = str;
            platformButtonsKt$$ExternalSyntheticLambda0.f$2 = iconButtonColors;
            VarHandle.storeStoreFence();
            shape2 = standardShape;
            IconButtonKt.IconButton((i2 & 7168) | (i2 & 14) | 1572864 | (i2 & 112) | (i2 & 896), 16, iconButtonColors, composerStartRestartGroup, modifier, shape2, function0, ComposableLambdaKt.rememberComposableLambda(-1588772192, true, platformButtonsKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), z);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            shape2 = shape;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PlatformButtonsKt$$ExternalSyntheticLambda1 platformButtonsKt$$ExternalSyntheticLambda1 = new PlatformButtonsKt$$ExternalSyntheticLambda1();
            platformButtonsKt$$ExternalSyntheticLambda1.f$0 = function0;
            platformButtonsKt$$ExternalSyntheticLambda1.f$1 = modifier;
            platformButtonsKt$$ExternalSyntheticLambda1.f$2 = z;
            platformButtonsKt$$ExternalSyntheticLambda1.f$3 = iconButtonColors;
            platformButtonsKt$$ExternalSyntheticLambda1.f$4 = shape2;
            platformButtonsKt$$ExternalSyntheticLambda1.f$5 = drawable;
            platformButtonsKt$$ExternalSyntheticLambda1.f$6 = str;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(platformButtonsKt$$ExternalSyntheticLambda1);
        }
    }
}
