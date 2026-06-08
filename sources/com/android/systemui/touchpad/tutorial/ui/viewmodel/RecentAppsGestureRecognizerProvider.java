package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.touchpad.tutorial.ui.gesture.VerticalVelocityTracker;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecentAppsGestureRecognizerProvider implements GestureRecognizerProvider {
    public final RecentAppsGestureRecognizerProvider$special$$inlined$map$1 recognizer;
    public final VerticalVelocityTracker velocityTracker;

    public RecentAppsGestureRecognizerProvider(TouchpadGestureResources touchpadGestureResources, VerticalVelocityTracker verticalVelocityTracker) {
        this.velocityTracker = verticalVelocityTracker;
        Flow flowDistanceThreshold = touchpadGestureResources.distanceThreshold();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = ((ConfigurationInteractorImpl) touchpadGestureResources.configurationInteractor).onAnyConfigurationChange;
        TouchpadGestureResources$velocityThreshold$$inlined$map$1 touchpadGestureResources$velocityThreshold$$inlined$map$1 = new TouchpadGestureResources$velocityThreshold$$inlined$map$1();
        touchpadGestureResources$velocityThreshold$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        touchpadGestureResources$velocityThreshold$$inlined$map$1.this$0 = touchpadGestureResources;
        touchpadGestureResources$velocityThreshold$$inlined$map$1.$resId$inlined = R.dimen.touchpad_recent_apps_gesture_velocity_threshold;
        VarHandle.storeStoreFence();
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(flowDistanceThreshold, FlowKt.distinctUntilChanged(touchpadGestureResources$velocityThreshold$$inlined$map$1), new RecentAppsGestureRecognizerProvider$recognizer$1(3, null));
        RecentAppsGestureRecognizerProvider$special$$inlined$map$1 recentAppsGestureRecognizerProvider$special$$inlined$map$1 = new RecentAppsGestureRecognizerProvider$special$$inlined$map$1();
        recentAppsGestureRecognizerProvider$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        recentAppsGestureRecognizerProvider$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.recognizer = recentAppsGestureRecognizerProvider$special$$inlined$map$1;
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.viewmodel.GestureRecognizerProvider
    public final Flow getRecognizer() {
        return this.recognizer;
    }
}
