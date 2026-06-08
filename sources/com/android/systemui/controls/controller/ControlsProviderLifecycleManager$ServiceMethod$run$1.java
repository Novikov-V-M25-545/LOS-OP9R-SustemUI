package com.android.systemui.controls.controller;

import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsProviderLifecycleManager$ServiceMethod$run$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ControlsProviderLifecycleManager this$0;

    public /* synthetic */ ControlsProviderLifecycleManager$ServiceMethod$run$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                this.this$0.unbindAndCleanup("couldn't call through binder");
                break;
            case 1:
                this.this$0.unbindAndCleanup("package updated");
                ControlsProviderLifecycleManager controlsProviderLifecycleManager = this.this$0;
                controlsProviderLifecycleManager.bindService(true, controlsProviderLifecycleManager.lastForPanel);
                break;
            case 2:
                ControlsProviderLifecycleManager controlsProviderLifecycleManager2 = this.this$0;
                if (controlsProviderLifecycleManager2.requiresBound) {
                    DelayableExecutor delayableExecutor = controlsProviderLifecycleManager2.executor;
                    ControlsProviderLifecycleManager$ServiceMethod$run$1 controlsProviderLifecycleManager$ServiceMethod$run$1 = new ControlsProviderLifecycleManager$ServiceMethod$run$1(i);
                    controlsProviderLifecycleManager$ServiceMethod$run$1.this$0 = controlsProviderLifecycleManager2;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(controlsProviderLifecycleManager$ServiceMethod$run$1);
                }
                break;
            case 3:
                this.this$0.unbindAndCleanup("binder died");
                break;
            default:
                this.this$0.unbindAndCleanup("null binding");
                break;
        }
    }
}
