package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShortcutHelperKt {
    /* JADX WARN: Removed duplicated region for block: B:72:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ActiveShortcutHelper(com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState.Active r17, kotlin.jvm.functions.Function2 r18, kotlin.jvm.functions.Function1 r19, kotlin.jvm.functions.Function1 r20, androidx.compose.ui.Modifier r21, kotlin.jvm.functions.Function0 r22, kotlin.jvm.functions.Function1 r23, androidx.compose.runtime.Composer r24, int r25) {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperKt.ActiveShortcutHelper(com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState$Active, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ShortcutHelper(Function1 function1, Function0 function0, Modifier modifier, ShortcutsUiState shortcutsUiState, Function2 function2, Function1 function12, Function1 function13, Composer composer, int i) {
        Function2 shortcutHelperKt$$ExternalSyntheticLambda0;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1007329510);
        int i3 = i | (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function0) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(shortcutsUiState) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | LineageHardwareManager.FEATURE_DISPLAY_MODES | (composerStartRestartGroup.changedInstance(function12) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536) | (composerStartRestartGroup.changedInstance(function13) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
        if (composerStartRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                shortcutHelperKt$$ExternalSyntheticLambda0 = new ShortcutHelperKt$$ExternalSyntheticLambda0();
                i2 = i3 & (-57345);
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                i2 = i3 & (-57345);
                shortcutHelperKt$$ExternalSyntheticLambda0 = function2;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelper (ShortcutHelper.kt:36)");
            }
            if (shortcutsUiState instanceof ShortcutsUiState.Active) {
                composerStartRestartGroup.startReplaceGroup(417424471);
                int i4 = i2;
                int i5 = i4 << 6;
                ActiveShortcutHelper((ShortcutsUiState.Active) shortcutsUiState, shortcutHelperKt$$ExternalSyntheticLambda0, function1, function13, modifier, function0, function12, composerStartRestartGroup, ((i4 >> 9) & 7168) | (i5 & 896) | (i5 & 57344) | ((i4 << 12) & 458752) | ((i4 << 3) & 3670016));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(417755923);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            shortcutHelperKt$$ExternalSyntheticLambda0 = function2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperKt$$ExternalSyntheticLambda1 shortcutHelperKt$$ExternalSyntheticLambda1 = new ShortcutHelperKt$$ExternalSyntheticLambda1();
            shortcutHelperKt$$ExternalSyntheticLambda1.f$0 = function1;
            shortcutHelperKt$$ExternalSyntheticLambda1.f$1 = function0;
            shortcutHelperKt$$ExternalSyntheticLambda1.f$2 = modifier;
            shortcutHelperKt$$ExternalSyntheticLambda1.f$3 = shortcutsUiState;
            shortcutHelperKt$$ExternalSyntheticLambda1.f$4 = shortcutHelperKt$$ExternalSyntheticLambda0;
            shortcutHelperKt$$ExternalSyntheticLambda1.f$5 = function12;
            shortcutHelperKt$$ExternalSyntheticLambda1.f$6 = function13;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperKt$$ExternalSyntheticLambda1);
        }
    }
}
