package com.android.systemui.controls.controller;

import android.service.controls.IControlsSubscription;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ControlsBindingControllerImpl$LoadSubscriber$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ControlsBindingControllerImpl f$0;
    public /* synthetic */ ControlsBindingControllerImpl.LoadSubscriber f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ControlsBindingControllerImpl controlsBindingControllerImpl = this.f$0;
        ControlsBindingControllerImpl.LoadSubscriber loadSubscriber = this.f$1;
        ControlsProviderLifecycleManager controlsProviderLifecycleManager = controlsBindingControllerImpl.currentProvider;
        if (controlsProviderLifecycleManager != null) {
            IControlsSubscription iControlsSubscription = loadSubscriber.subscription;
            if (iControlsSubscription == null) {
                iControlsSubscription = null;
            }
            controlsProviderLifecycleManager.cancelSubscription(iControlsSubscription);
        }
        return Unit.INSTANCE;
    }
}
