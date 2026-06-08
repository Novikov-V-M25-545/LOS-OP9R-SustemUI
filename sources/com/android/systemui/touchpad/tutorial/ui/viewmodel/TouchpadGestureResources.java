package com.android.systemui.touchpad.tutorial.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TouchpadGestureResources {
    public ConfigurationInteractor configurationInteractor;
    public Resources resources;

    public final Flow distanceThreshold() {
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = ((ConfigurationInteractorImpl) this.configurationInteractor).onAnyConfigurationChange;
        TouchpadGestureResources$distanceThreshold$$inlined$map$1 touchpadGestureResources$distanceThreshold$$inlined$map$1 = new TouchpadGestureResources$distanceThreshold$$inlined$map$1();
        touchpadGestureResources$distanceThreshold$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        touchpadGestureResources$distanceThreshold$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(touchpadGestureResources$distanceThreshold$$inlined$map$1);
    }
}
