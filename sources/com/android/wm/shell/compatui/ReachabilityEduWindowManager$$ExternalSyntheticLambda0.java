package com.android.wm.shell.compatui;

import android.os.SystemClock;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ReachabilityEduWindowManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ReachabilityEduWindowManager f$0;

    public /* synthetic */ ReachabilityEduWindowManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ReachabilityEduWindowManager reachabilityEduWindowManager = this.f$0;
        switch (i) {
            case 0:
                if (reachabilityEduWindowManager.mLayout != null && SystemClock.uptimeMillis() >= reachabilityEduWindowManager.mNextHideTime) {
                    reachabilityEduWindowManager.mLayout.hideAllImmediately();
                    break;
                }
                break;
            default:
                reachabilityEduWindowManager.mOnDismissCallback.accept(reachabilityEduWindowManager.mTaskInfo, reachabilityEduWindowManager.mTaskListener);
                break;
        }
    }
}
