package com.android.wm.shell.transition;

import android.util.ArraySet;
import com.android.wm.shell.shared.FocusTransitionListener;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FocusTransitionObserver$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FocusTransitionObserver f$0;
    public /* synthetic */ FocusTransitionListener f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FocusTransitionObserver focusTransitionObserver = this.f$0;
                this.f$1.onFocusedDisplayChanged(focusTransitionObserver.mFocusedDisplayId);
                ArraySet arraySet = focusTransitionObserver.mTmpTasksToBeNotified;
                FocusTransitionObserver$$ExternalSyntheticLambda3 focusTransitionObserver$$ExternalSyntheticLambda3 = new FocusTransitionObserver$$ExternalSyntheticLambda3();
                focusTransitionObserver$$ExternalSyntheticLambda3.f$0 = focusTransitionObserver;
                VarHandle.storeStoreFence();
                arraySet.forEach(focusTransitionObserver$$ExternalSyntheticLambda3);
                break;
            default:
                this.f$1.onFocusedDisplayChanged(this.f$0.mFocusedDisplayId);
                break;
        }
    }
}
