package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.compose.PlatformButtonsKt;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SmallScreenPostRecordingActivityKt {
    public static final void PostRecordButton(Function0 function0, int i, int i2, PostRecordingViewModel postRecordingViewModel, Modifier modifier, Composer composer, int i3) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-399024393);
        int i4 = i3 | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | (composerStartRestartGroup.changed(i) ? 32 : 16) | (composerStartRestartGroup.changed(i2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(postRecordingViewModel) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | (composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES);
        if (composerStartRestartGroup.shouldExecute((i4 & 9363) != 9362, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.PostRecordButton (SmallScreenPostRecordingActivity.kt:272)");
            }
            float f = ButtonDefaults.SmallStartPadding;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ButtonColors buttonColorsM251outlinedButtonColorsro_MJ88 = ButtonDefaults.m251outlinedButtonColorsro_MJ88(colorScheme.primary, composerStartRestartGroup);
            float fM739constructorimpl = Dp.m739constructorimpl(1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            BorderStroke borderStrokeM37BorderStrokecXLIe8U = BorderStrokeKt.m37BorderStrokecXLIe8U(fM739constructorimpl, colorScheme2.outlineVariant);
            SmallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0 smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0 = new SmallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0();
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0.f$0 = postRecordingViewModel;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0.f$1 = i;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0.f$2 = i2;
            VarHandle.storeStoreFence();
            PlatformButtonsKt.PlatformOutlinedButton(function0, modifier, false, buttonColorsM251outlinedButtonColorsro_MJ88, borderStrokeM37BorderStrokecXLIe8U, ComposableLambdaKt.rememberComposableLambda(1137676054, true, smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, (i4 & 14) | 196608 | ((i4 >> 9) & 112), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SmallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1 smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1 = new SmallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1();
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$0 = function0;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$1 = i;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$2 = i2;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$3 = postRecordingViewModel;
            smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1.f$4 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(smallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1);
        }
    }
}
