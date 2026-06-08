package com.android.systemui.statusbar.policy;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallbackController$$ExternalSyntheticLambda0 implements LifecycleEventObserver {
    public /* synthetic */ CallbackController f$0;
    public /* synthetic */ Object f$1;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        CallbackController callbackController = this.f$0;
        Object obj = this.f$1;
        if (event == Lifecycle.Event.ON_RESUME) {
            callbackController.addCallback(obj);
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            callbackController.removeCallback(obj);
        }
    }
}
