package com.android.systemui.statusbar.policy;

import com.android.internal.view.RotationPolicy;
import com.android.systemui.rotation.impl.RotationPolicyWrapperImpl;
import com.android.systemui.statusbar.policy.RotationLockController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationLockControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RotationLockControllerImpl f$0;

    public /* synthetic */ RotationLockControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        RotationLockControllerImpl rotationLockControllerImpl = this.f$0;
        switch (i) {
            case 0:
                RotationPolicyWrapperImpl rotationPolicyWrapperImpl = rotationLockControllerImpl.mRotationPolicy;
                RotationPolicy.registerRotationPolicyListener(rotationPolicyWrapperImpl.context, rotationLockControllerImpl.mRotationPolicyListener, -1);
                break;
            default:
                RotationPolicyWrapperImpl rotationPolicyWrapperImpl2 = rotationLockControllerImpl.mRotationPolicy;
                boolean zIsRotationLocked = RotationPolicy.isRotationLocked(rotationPolicyWrapperImpl2.context);
                RotationPolicy.isRotationLockToggleVisible(rotationPolicyWrapperImpl2.context);
                for (RotationLockController.RotationLockControllerCallback rotationLockControllerCallback : rotationLockControllerImpl.mCallbacks) {
                    Executor executor = rotationLockControllerImpl.mMainExecutor;
                    RotationLockControllerImpl$$ExternalSyntheticLambda3 rotationLockControllerImpl$$ExternalSyntheticLambda3 = new RotationLockControllerImpl$$ExternalSyntheticLambda3(1);
                    rotationLockControllerImpl$$ExternalSyntheticLambda3.f$1 = rotationLockControllerCallback;
                    rotationLockControllerImpl$$ExternalSyntheticLambda3.f$2 = zIsRotationLocked;
                    VarHandle.storeStoreFence();
                    executor.execute(rotationLockControllerImpl$$ExternalSyntheticLambda3);
                }
                break;
        }
    }
}
