package com.android.wm.shell.unfold;

import android.util.Slog;
import com.android.wm.shell.unfold.animation.UnfoldTaskAnimator;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UnfoldTransitionHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UnfoldTransitionHandler f$0;

    public /* synthetic */ UnfoldTransitionHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        UnfoldTransitionHandler unfoldTransitionHandler = this.f$0;
        switch (i) {
            case 0:
                unfoldTransitionHandler.getClass();
                Slog.wtf("UnfoldTransitionHandler", "Timeout occurred when playing the unfold animation, force finishing the transition");
                unfoldTransitionHandler.finishTransitionIfNeeded();
                break;
            default:
                for (int i2 = 0; i2 < ((ArrayList) unfoldTransitionHandler.mAnimators).size(); i2++) {
                    ((UnfoldTaskAnimator) ((ArrayList) unfoldTransitionHandler.mAnimators).get(i2)).init();
                }
                unfoldTransitionHandler.mTransitions.addHandler(unfoldTransitionHandler);
                unfoldTransitionHandler.mUnfoldProgressProvider.addListener(unfoldTransitionHandler.mExecutor, unfoldTransitionHandler);
                break;
        }
    }
}
