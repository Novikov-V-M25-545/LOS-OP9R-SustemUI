package com.android.systemui.controls.controller;

import android.util.Log;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsBindingControllerImpl$LoadSubscriber$loadCancel$1 implements Runnable {
    public /* synthetic */ ControlsBindingControllerImpl.LoadSubscriber this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Function0 function0 = this.this$0._loadCancelInternal;
        if (function0 != null) {
            Log.d("ControlsBindingControllerImpl", "Canceling loadSubscribtion");
            function0.invoke();
        }
        this.this$0.callback.error("Load cancelled");
    }
}
