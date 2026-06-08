package com.android.systemui.biometrics;

import com.android.systemui.util.concurrency.DelayableExecutor;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UdfpsController$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ UdfpsController f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;

    @Override // java.lang.Runnable
    public final void run() {
        UdfpsController udfpsController = this.f$0;
        long j = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        float f = this.f$4;
        float f2 = this.f$5;
        udfpsController.mIsAodInterruptActive = true;
        DelayableExecutor delayableExecutor = udfpsController.mFgExecutor;
        UdfpsController$$ExternalSyntheticLambda3 udfpsController$$ExternalSyntheticLambda3 = new UdfpsController$$ExternalSyntheticLambda3(0);
        udfpsController$$ExternalSyntheticLambda3.f$0 = udfpsController;
        VarHandle.storeStoreFence();
        udfpsController.mCancelAodFingerUpAction = delayableExecutor.executeDelayed(udfpsController$$ExternalSyntheticLambda3, 1000L);
        udfpsController.onFingerDown(j, -1, i, i2, f, f2, 0.0f, 0L, 0L, true);
    }
}
