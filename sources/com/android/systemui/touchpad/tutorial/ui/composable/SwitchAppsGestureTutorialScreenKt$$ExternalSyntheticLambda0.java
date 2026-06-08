package com.android.systemui.touchpad.tutorial.ui.composable;

import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.TouchpadEventsFilterKt;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.EasterEggGestureViewModel;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.SwitchAppsGestureScreenViewModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SwitchAppsGestureTutorialScreenKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ EasterEggGestureViewModel f$0;
    public /* synthetic */ SwitchAppsGestureScreenViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EasterEggGestureViewModel easterEggGestureViewModel = this.f$0;
        SwitchAppsGestureScreenViewModel switchAppsGestureScreenViewModel = this.f$1;
        MotionEvent motionEvent = (MotionEvent) obj;
        TouchpadEventsFilterKt.handleTouchpadMotionEvent(easterEggGestureViewModel.gestureRecognizer, motionEvent);
        return Boolean.valueOf(TouchpadEventsFilterKt.handleTouchpadMotionEvent(switchAppsGestureScreenViewModel.gestureRecognizer, motionEvent));
    }
}
