package com.android.systemui.touchpad.tutorial.ui.view;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.BackGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.EasterEggGestureViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.HomeGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.RecentAppsGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.SwitchAppsGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.TouchpadTutorialViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TouchpadTutorialActivity$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TouchpadTutorialActivity f$0;

    public /* synthetic */ TouchpadTutorialActivity$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        byte b = 0;
        TouchpadTutorialActivity touchpadTutorialActivity = this.f$0;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i2 = TouchpadTutorialActivity.$r8$clinit;
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ui.view.TouchpadTutorialActivity.onCreate.<anonymous>.<anonymous> (TouchpadTutorialActivity.kt:76)");
                    }
                    TouchpadTutorialViewModel touchpadTutorialViewModel = (TouchpadTutorialViewModel) touchpadTutorialActivity.tutorialViewModel$delegate.getValue();
                    BackGestureScreenViewModel backGestureScreenViewModel = touchpadTutorialActivity.backGestureViewModel;
                    HomeGestureScreenViewModel homeGestureScreenViewModel = touchpadTutorialActivity.homeGestureViewModel;
                    RecentAppsGestureScreenViewModel recentAppsGestureScreenViewModel = touchpadTutorialActivity.recentAppsGestureViewModel;
                    SwitchAppsGestureScreenViewModel switchAppsGestureScreenViewModel = touchpadTutorialActivity.switchAppsGestureScreenViewModel;
                    EasterEggGestureViewModel easterEggGestureViewModel = touchpadTutorialActivity.easterEggGestureViewModel;
                    boolean zChangedInstance = composer.changedInstance(touchpadTutorialActivity);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                        TouchpadTutorialActivity$onCreate$1$1$1$1 touchpadTutorialActivity$onCreate$1$1$1$1 = new TouchpadTutorialActivity$onCreate$1$1$1$1(0, touchpadTutorialActivity, TouchpadTutorialActivity.class, "finishTutorial", "finishTutorial()V", 0);
                        composer.updateRememberedValue(touchpadTutorialActivity$onCreate$1$1$1$1);
                        objRememberedValue = touchpadTutorialActivity$onCreate$1$1$1$1;
                    }
                    TouchpadTutorialActivityKt.TouchpadTutorialScreen(touchpadTutorialViewModel, backGestureScreenViewModel, homeGestureScreenViewModel, recentAppsGestureScreenViewModel, switchAppsGestureScreenViewModel, easterEggGestureViewModel, (Function0) ((FunctionReference) objRememberedValue), composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i3 = TouchpadTutorialActivity.$r8$clinit;
                if (!composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    composer2.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ui.view.TouchpadTutorialActivity.onCreate.<anonymous> (TouchpadTutorialActivity.kt:75)");
                    }
                    TouchpadTutorialActivity$$ExternalSyntheticLambda2 touchpadTutorialActivity$$ExternalSyntheticLambda2 = new TouchpadTutorialActivity$$ExternalSyntheticLambda2(b == true ? 1 : 0);
                    touchpadTutorialActivity$$ExternalSyntheticLambda2.f$0 = touchpadTutorialActivity;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-2016162462, true, touchpadTutorialActivity$$ExternalSyntheticLambda2, composer2, 54), composer2, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                break;
        }
        return unit;
    }
}
