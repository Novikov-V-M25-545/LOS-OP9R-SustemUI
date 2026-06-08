package com.android.systemui.statusbar.policy;

import com.android.internal.view.RotationPolicy;
import com.android.systemui.rotation.impl.RotationPolicyWrapperImpl;
import com.android.systemui.statusbar.policy.RotationLockController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationLockControllerImpl$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ RotationLockControllerImpl f$0;
    public /* synthetic */ RotationLockController.RotationLockControllerCallback f$1;

    @Override // java.lang.Runnable
    public final void run() {
        RotationLockControllerImpl rotationLockControllerImpl = this.f$0;
        RotationLockController.RotationLockControllerCallback rotationLockControllerCallback = this.f$1;
        RotationPolicyWrapperImpl rotationPolicyWrapperImpl = rotationLockControllerImpl.mRotationPolicy;
        boolean zIsRotationLocked = RotationPolicy.isRotationLocked(rotationPolicyWrapperImpl.context);
        RotationPolicy.isRotationLockToggleVisible(rotationPolicyWrapperImpl.context);
        Executor executor = rotationLockControllerImpl.mMainExecutor;
        RotationLockControllerImpl$$ExternalSyntheticLambda3 rotationLockControllerImpl$$ExternalSyntheticLambda3 = new RotationLockControllerImpl$$ExternalSyntheticLambda3(0);
        rotationLockControllerImpl$$ExternalSyntheticLambda3.f$0 = rotationLockControllerImpl;
        rotationLockControllerImpl$$ExternalSyntheticLambda3.f$1 = rotationLockControllerCallback;
        rotationLockControllerImpl$$ExternalSyntheticLambda3.f$2 = zIsRotationLocked;
        VarHandle.storeStoreFence();
        executor.execute(rotationLockControllerImpl$$ExternalSyntheticLambda3);
    }
}
