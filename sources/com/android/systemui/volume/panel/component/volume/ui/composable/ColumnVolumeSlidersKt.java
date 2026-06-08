package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ColumnVolumeSlidersKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColumnVolumeSliders(java.util.List r21, boolean r22, kotlin.jvm.functions.Function1 r23, com.android.compose.PlatformSliderColors r24, boolean r25, androidx.compose.ui.Modifier r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instruction units count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.volume.ui.composable.ColumnVolumeSlidersKt.ColumnVolumeSliders(java.util.List, boolean, kotlin.jvm.functions.Function1, com.android.compose.PlatformSliderColors, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ExpandButton(RowScope rowScope, boolean z, boolean z2, Function1 function1, Modifier modifier, Composer composer, int i) {
        int i2;
        String strStringResource;
        RowScope rowScope2 = rowScope;
        boolean z3 = z2;
        Modifier modifier2 = modifier;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1679502043);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(rowScope2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z3) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier2) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.volume.ui.composable.ExpandButton (ColumnVolumeSliders.kt:257)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-1971088433);
                strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.volume_panel_expanded_sliders);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1971005074);
                strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.volume_panel_collapsed_sliders);
                composerStartRestartGroup.endReplaceGroup();
            }
            EnterTransitionImpl enterTransitionImplPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(350, 350, null, 4), 2).plus(EnterExitTransitionKt.m8scaleInL8ZKhE$default(AnimationSpecKt.tween$default(350, 350, null, 4), 0.8f, 0L, 4));
            int i3 = i2;
            ExitTransitionImpl exitTransitionImplPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(350, 500, null, 4), 2).plus(EnterExitTransitionKt.m9scaleOutL8ZKhE$default(AnimationSpecKt.tween$default(350, 500, null, 4), 0.8f, 0L, 4));
            ColumnVolumeSlidersKt$$ExternalSyntheticLambda11 columnVolumeSlidersKt$$ExternalSyntheticLambda11 = new ColumnVolumeSlidersKt$$ExternalSyntheticLambda11();
            columnVolumeSlidersKt$$ExternalSyntheticLambda11.f$0 = strStringResource;
            columnVolumeSlidersKt$$ExternalSyntheticLambda11.f$1 = z;
            columnVolumeSlidersKt$$ExternalSyntheticLambda11.f$2 = function1;
            VarHandle.storeStoreFence();
            z3 = z2;
            modifier2 = modifier;
            rowScope2 = rowScope;
            AnimatedVisibilityKt.AnimatedVisibility(rowScope2, z3, modifier2, enterTransitionImplPlus, exitTransitionImplPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(493464397, true, columnVolumeSlidersKt$$ExternalSyntheticLambda11, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 14) | 1572864 | ((i3 >> 3) & 112) | ((i3 >> 6) & 896), 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ColumnVolumeSlidersKt$$ExternalSyntheticLambda12 columnVolumeSlidersKt$$ExternalSyntheticLambda12 = new ColumnVolumeSlidersKt$$ExternalSyntheticLambda12();
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$0 = rowScope2;
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$1 = z;
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$2 = z3;
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$3 = function1;
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$4 = modifier2;
            columnVolumeSlidersKt$$ExternalSyntheticLambda12.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(columnVolumeSlidersKt$$ExternalSyntheticLambda12);
        }
    }
}
