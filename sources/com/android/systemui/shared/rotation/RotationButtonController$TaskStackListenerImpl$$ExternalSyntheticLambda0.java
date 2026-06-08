package com.android.systemui.shared.rotation;

import com.android.systemui.shared.rotation.RotationButtonController;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RotationButtonController.TaskStackListenerImpl f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        RotationButtonController.TaskStackListenerImpl taskStackListenerImpl = this.f$0;
        int i = this.f$1;
        taskStackListenerImpl.getClass();
        Optional map = Optional.ofNullable(ActivityManagerWrapper.sInstance).map(new RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda1());
        RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda2 rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda2 = new RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda2();
        rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda2.f$0 = taskStackListenerImpl;
        rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda2.f$1 = i;
        VarHandle.storeStoreFence();
        map.ifPresent(rotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda2);
    }
}
