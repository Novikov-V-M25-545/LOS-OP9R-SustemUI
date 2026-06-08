package com.android.systemui.controls.controller;

import android.util.Log;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl;
import com.android.systemui.util.concurrency.ExecutorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsProviderLifecycleManager$maybeBindAndLoad$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ControlsBindingControllerImpl.LoadSubscriber $subscriber;
    public /* synthetic */ ControlsProviderLifecycleManager this$0;

    public /* synthetic */ ControlsProviderLifecycleManager$maybeBindAndLoad$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.this$0;
                Log.d(controlsProviderLifecycleManager.TAG, "Timeout waiting onLoad for " + controlsProviderLifecycleManager.componentName);
                this.$subscriber.onError(this.this$0.token, "Timeout waiting onLoad");
                ControlsProviderLifecycleManager controlsProviderLifecycleManager2 = this.this$0;
                ExecutorImpl.ExecutionToken executionToken = controlsProviderLifecycleManager2.onLoadCanceller;
                if (executionToken != null) {
                    executionToken.run();
                }
                controlsProviderLifecycleManager2.onLoadCanceller = null;
                controlsProviderLifecycleManager2.bindService(false, false);
                break;
            default:
                ControlsProviderLifecycleManager controlsProviderLifecycleManager3 = this.this$0;
                Log.d(controlsProviderLifecycleManager3.TAG, "Timeout waiting onLoadSuggested for " + controlsProviderLifecycleManager3.componentName);
                this.$subscriber.onError(this.this$0.token, "Timeout waiting onLoadSuggested");
                ControlsProviderLifecycleManager controlsProviderLifecycleManager4 = this.this$0;
                ExecutorImpl.ExecutionToken executionToken2 = controlsProviderLifecycleManager4.onLoadCanceller;
                if (executionToken2 != null) {
                    executionToken2.run();
                }
                controlsProviderLifecycleManager4.onLoadCanceller = null;
                controlsProviderLifecycleManager4.bindService(false, false);
                break;
        }
    }
}
