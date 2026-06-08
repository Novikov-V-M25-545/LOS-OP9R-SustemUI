package com.android.wm.shell.pip2.phone;

import android.graphics.Rect;
import com.android.wm.shell.common.pip.PipPerfHintController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipMotionHelper$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ PipMotionHelper f$0;
    public /* synthetic */ Rect f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PipMotionHelper pipMotionHelper = this.f$0;
        Rect rect = this.f$1;
        pipMotionHelper.mPipBoundsState.mMotionBoundsState.setBoundsInMotion(rect);
        pipMotionHelper.settlePipBoundsAfterPhysicsAnimation(false);
        PipPerfHintController.PipHighPerfSession pipHighPerfSession = pipMotionHelper.mPipHighPerfSession;
        if (pipHighPerfSession != null) {
            pipHighPerfSession.close();
            pipMotionHelper.mPipHighPerfSession = null;
        }
        pipMotionHelper.mPipScheduler.scheduleFinishPipBoundsChange(rect);
    }
}
