package com.android.systemui.controls.controller;

import android.content.ComponentName;
import com.android.systemui.controls.controller.ControlsBindingControllerImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsBindingControllerImpl$onComponentRemoved$1 implements Runnable {
    public /* synthetic */ Object $componentName;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ ControlsBindingControllerImpl$onComponentRemoved$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ControlsBindingControllerImpl controlsBindingControllerImpl = (ControlsBindingControllerImpl) this.this$0;
                ControlsProviderLifecycleManager controlsProviderLifecycleManager = controlsBindingControllerImpl.currentProvider;
                if (controlsProviderLifecycleManager != null) {
                    if (Intrinsics.areEqual(controlsProviderLifecycleManager.componentName, (ComponentName) this.$componentName)) {
                        controlsBindingControllerImpl.unbind();
                    }
                }
                break;
            default:
                ((ControlsBindingControllerImpl.LoadSubscriber) this.this$0).isTerminated.compareAndSet(false, true);
                ((ControlsBindingControllerImpl.CallbackRunnable) this.$componentName).run();
                break;
        }
    }
}
