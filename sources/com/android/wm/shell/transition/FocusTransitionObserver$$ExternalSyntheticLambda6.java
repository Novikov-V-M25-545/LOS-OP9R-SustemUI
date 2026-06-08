package com.android.wm.shell.transition;

import android.app.ActivityManager;
import com.android.wm.shell.shared.FocusTransitionListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FocusTransitionObserver$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ FocusTransitionListener f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.onFocusedTaskChanged(this.f$1, this.f$2, this.f$3);
    }
}
