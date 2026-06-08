package com.android.systemui.touchpad.tutorial;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.systemui.inputdevice.tutorial.TouchpadTutorialScreensProvider;
import com.android.systemui.touchpad.tutorial.ui.composable.BackGestureTutorialScreenKt;
import com.android.systemui.touchpad.tutorial.ui.composable.HomeGestureTutorialScreenKt;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.BackGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.EasterEggGestureViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.HomeGestureScreenViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreensProvider implements TouchpadTutorialScreensProvider {
    public BackGestureScreenViewModel backGestureScreenViewModel;
    public EasterEggGestureViewModel easterEggGestureViewModel;
    public HomeGestureScreenViewModel homeGestureScreenViewModel;

    public final void BackGesture(Function0 function0, Function0 function02, Function1 function1, Composer composer, int i) {
        Function0 function03;
        Function0 function04;
        Function1 function12;
        Composer composerStartRestartGroup = composer.startRestartGroup(-668522249);
        int i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i | (composerStartRestartGroup.changedInstance(function02) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ScreensProvider.BackGesture (TouchpadTutorialModule.kt:136)");
            }
            function03 = function0;
            function04 = function02;
            function12 = function1;
            BackGestureTutorialScreenKt.BackGestureTutorialScreen(this.backGestureScreenViewModel, this.easterEggGestureViewModel, function03, function04, function12, composerStartRestartGroup, (i2 << 6) & 65408, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function03 = function0;
            function04 = function02;
            function12 = function1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreensProvider$$ExternalSyntheticLambda0 screensProvider$$ExternalSyntheticLambda0 = new ScreensProvider$$ExternalSyntheticLambda0(i3);
            screensProvider$$ExternalSyntheticLambda0.f$0 = this;
            screensProvider$$ExternalSyntheticLambda0.f$1 = function03;
            screensProvider$$ExternalSyntheticLambda0.f$2 = function04;
            screensProvider$$ExternalSyntheticLambda0.f$3 = function12;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screensProvider$$ExternalSyntheticLambda0);
        }
    }

    public final void HomeGesture(Function0 function0, Function0 function02, Function1 function1, Composer composer, int i) {
        Function0 function03;
        Function0 function04;
        Function1 function12;
        Composer composerStartRestartGroup = composer.startRestartGroup(-623204353);
        int i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i | (composerStartRestartGroup.changedInstance(function02) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ScreensProvider.HomeGesture (TouchpadTutorialModule.kt:151)");
            }
            function03 = function0;
            function04 = function02;
            function12 = function1;
            HomeGestureTutorialScreenKt.HomeGestureTutorialScreen(this.homeGestureScreenViewModel, this.easterEggGestureViewModel, function03, function04, function12, composerStartRestartGroup, (i2 << 6) & 65408, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function03 = function0;
            function04 = function02;
            function12 = function1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ScreensProvider$$ExternalSyntheticLambda0 screensProvider$$ExternalSyntheticLambda0 = new ScreensProvider$$ExternalSyntheticLambda0(i3);
            screensProvider$$ExternalSyntheticLambda0.f$0 = this;
            screensProvider$$ExternalSyntheticLambda0.f$1 = function03;
            screensProvider$$ExternalSyntheticLambda0.f$2 = function04;
            screensProvider$$ExternalSyntheticLambda0.f$3 = function12;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(screensProvider$$ExternalSyntheticLambda0);
        }
    }
}
