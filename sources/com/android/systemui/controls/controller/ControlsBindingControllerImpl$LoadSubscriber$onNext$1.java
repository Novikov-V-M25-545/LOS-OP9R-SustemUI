package com.android.systemui.controls.controller;

import android.os.IBinder;
import android.service.controls.Control;
import android.service.controls.IControlsSubscription;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl.OnCancelAndLoadRunnable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsBindingControllerImpl$LoadSubscriber$onNext$1 implements Runnable {
    public /* synthetic */ Control $c;
    public /* synthetic */ IBinder $token;
    public /* synthetic */ ControlsBindingControllerImpl.LoadSubscriber this$0;
    public /* synthetic */ ControlsBindingControllerImpl this$1;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.isTerminated.get()) {
            return;
        }
        this.this$0.loadedControls.add(this.$c);
        long size = this.this$0.loadedControls.size();
        ControlsBindingControllerImpl.LoadSubscriber loadSubscriber = this.this$0;
        if (size >= loadSubscriber.requestLimit) {
            ControlsBindingControllerImpl controlsBindingControllerImpl = this.this$1;
            IBinder iBinder = this.$token;
            ArrayList arrayList = loadSubscriber.loadedControls;
            IControlsSubscription iControlsSubscription = loadSubscriber.subscription;
            if (iControlsSubscription == null) {
                iControlsSubscription = null;
            }
            ControlsBindingController$LoadCallback controlsBindingController$LoadCallback = loadSubscriber.callback;
            ControlsBindingControllerImpl.OnCancelAndLoadRunnable onCancelAndLoadRunnable = controlsBindingControllerImpl.new OnCancelAndLoadRunnable(iBinder);
            onCancelAndLoadRunnable.list = arrayList;
            onCancelAndLoadRunnable.subscription = iControlsSubscription;
            onCancelAndLoadRunnable.callback = controlsBindingController$LoadCallback;
            VarHandle.storeStoreFence();
            loadSubscriber.maybeTerminateAndRun(onCancelAndLoadRunnable);
        }
    }
}
