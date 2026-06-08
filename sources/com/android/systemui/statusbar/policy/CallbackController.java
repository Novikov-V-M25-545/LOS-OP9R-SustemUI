package com.android.systemui.statusbar.policy;

import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface CallbackController {
    void addCallback(Object obj);

    default void observe(Lifecycle lifecycle, Object obj) {
        CallbackController$$ExternalSyntheticLambda0 callbackController$$ExternalSyntheticLambda0 = new CallbackController$$ExternalSyntheticLambda0();
        callbackController$$ExternalSyntheticLambda0.f$0 = this;
        callbackController$$ExternalSyntheticLambda0.f$1 = obj;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(callbackController$$ExternalSyntheticLambda0);
    }

    void removeCallback(Object obj);
}
