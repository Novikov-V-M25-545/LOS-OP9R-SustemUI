package com.android.systemui.touchpad.tutorial.ui.view;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.ViewModelLazy;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger;
import com.android.systemui.inputdevice.tutorial.InputDeviceTutorialLogger$$ExternalSyntheticLambda0;
import com.android.systemui.inputdevice.tutorial.KeyboardTouchpadTutorialMetricsLogger;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.BackGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.EasterEggGestureViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.HomeGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.RecentAppsGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.SwitchAppsGestureScreenViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.TouchpadTutorialViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TouchpadTutorialActivity extends ComponentActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final BackGestureScreenViewModel backGestureViewModel;
    public final EasterEggGestureViewModel easterEggGestureViewModel;
    public final HomeGestureScreenViewModel homeGestureViewModel;
    public final InputDeviceTutorialLogger logger;
    public final KeyboardTouchpadTutorialMetricsLogger metricsLogger;
    public final RecentAppsGestureScreenViewModel recentAppsGestureViewModel;
    public final SwitchAppsGestureScreenViewModel switchAppsGestureScreenViewModel;
    public final ViewModelLazy tutorialViewModel$delegate;
    public final TouchpadTutorialViewModel.Factory viewModelFactory;

    public TouchpadTutorialActivity(TouchpadTutorialViewModel.Factory factory, InputDeviceTutorialLogger inputDeviceTutorialLogger, KeyboardTouchpadTutorialMetricsLogger keyboardTouchpadTutorialMetricsLogger, BackGestureScreenViewModel backGestureScreenViewModel, HomeGestureScreenViewModel homeGestureScreenViewModel, RecentAppsGestureScreenViewModel recentAppsGestureScreenViewModel, SwitchAppsGestureScreenViewModel switchAppsGestureScreenViewModel, EasterEggGestureViewModel easterEggGestureViewModel) {
        this.viewModelFactory = factory;
        this.logger = inputDeviceTutorialLogger;
        this.metricsLogger = keyboardTouchpadTutorialMetricsLogger;
        this.backGestureViewModel = backGestureScreenViewModel;
        this.homeGestureViewModel = homeGestureScreenViewModel;
        this.recentAppsGestureViewModel = recentAppsGestureScreenViewModel;
        this.switchAppsGestureScreenViewModel = switchAppsGestureScreenViewModel;
        this.easterEggGestureViewModel = easterEggGestureViewModel;
        TouchpadTutorialActivity$$ExternalSyntheticLambda0 touchpadTutorialActivity$$ExternalSyntheticLambda0 = new TouchpadTutorialActivity$$ExternalSyntheticLambda0();
        touchpadTutorialActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(TouchpadTutorialViewModel.class);
        TouchpadTutorialActivity$special$$inlined$viewModels$default$2 touchpadTutorialActivity$special$$inlined$viewModels$default$2 = new TouchpadTutorialActivity$special$$inlined$viewModels$default$2(0);
        touchpadTutorialActivity$special$$inlined$viewModels$default$2.$this_viewModels = this;
        VarHandle.storeStoreFence();
        TouchpadTutorialActivity$special$$inlined$viewModels$default$2 touchpadTutorialActivity$special$$inlined$viewModels$default$22 = new TouchpadTutorialActivity$special$$inlined$viewModels$default$2(1);
        touchpadTutorialActivity$special$$inlined$viewModels$default$22.$this_viewModels = this;
        VarHandle.storeStoreFence();
        this.tutorialViewModel$delegate = new ViewModelLazy(orCreateKotlinClass, touchpadTutorialActivity$special$$inlined$viewModels$default$2, touchpadTutorialActivity$$ExternalSyntheticLambda0, touchpadTutorialActivity$special$$inlined$viewModels$default$22);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EdgeToEdge.enable$default(this);
        setTitle(getString(R.string.launch_touchpad_tutorial_notification_content));
        TouchpadTutorialActivity$$ExternalSyntheticLambda2 touchpadTutorialActivity$$ExternalSyntheticLambda2 = new TouchpadTutorialActivity$$ExternalSyntheticLambda2(1);
        touchpadTutorialActivity$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentActivityKt.setContent$default(this, ComposableLambdaKt.composableLambdaInstance(-404230632, true, touchpadTutorialActivity$$ExternalSyntheticLambda2));
        getWindow().addPrivateFlags(536870912);
        this.metricsLogger.getClass();
        SysUiStatsLog.write(942, 1, 2);
        InputDeviceTutorialLogger.TutorialContext tutorialContext = InputDeviceTutorialLogger.TutorialContext.TOUCHPAD_TUTORIAL;
        InputDeviceTutorialLogger$$ExternalSyntheticLambda0 inputDeviceTutorialLogger$$ExternalSyntheticLambda0 = new InputDeviceTutorialLogger$$ExternalSyntheticLambda0(1);
        LogBuffer logBuffer = this.logger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("InputDeviceTutorial", LogLevel.INFO, inputDeviceTutorialLogger$$ExternalSyntheticLambda0, null);
        ((LogMessageImpl) logMessageObtain).str1 = tutorialContext.getString();
        logBuffer.commit(logMessageObtain);
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        ((TouchpadTutorialViewModel) this.tutorialViewModel$delegate.getValue()).gesturesInteractor.enableGestures();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        ((TouchpadTutorialViewModel) this.tutorialViewModel$delegate.getValue()).gesturesInteractor.disableGestures();
    }
}
