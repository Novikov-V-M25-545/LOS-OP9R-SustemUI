package com.android.systemui.shared.rotation;

import android.app.ActivityManager;
import android.os.Handler;
import com.android.systemui.shared.rotation.RotationButtonController;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationButtonController$TaskStackListenerImpl$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ RotationButtonController.TaskStackListenerImpl f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        RotationButtonController.TaskStackListenerImpl taskStackListenerImpl = this.f$0;
        int i = this.f$1;
        taskStackListenerImpl.getClass();
        if (((ActivityManager.RunningTaskInfo) obj).id == i) {
            Handler handler = taskStackListenerImpl.this$0.mMainThreadHandler;
            RotationButtonController$$ExternalSyntheticLambda0 rotationButtonController$$ExternalSyntheticLambda0 = new RotationButtonController$$ExternalSyntheticLambda0(4);
            rotationButtonController$$ExternalSyntheticLambda0.f$0 = taskStackListenerImpl;
            VarHandle.storeStoreFence();
            handler.post(rotationButtonController$$ExternalSyntheticLambda0);
        }
    }
}
