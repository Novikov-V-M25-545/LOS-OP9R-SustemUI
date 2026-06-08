package com.android.wm.shell.pip.phone;

import android.os.SystemClock;
import com.android.wm.shell.pip.PipAnimationController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$IPipImpl$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PipController$IPipImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PipController pipController = (PipController) obj;
        switch (this.$r8$classId) {
            case 0:
                PipAnimationController pipAnimationController = pipController.mPipAnimationController;
                pipAnimationController.mOneShotAnimationType = 1;
                pipAnimationController.mLastOneShotAlphaAnimationTime = SystemClock.uptimeMillis();
                break;
            default:
                pipController.setPinnedStackAnimationListener(null);
                break;
        }
    }
}
