package com.android.wm.shell.pip;

import com.android.wm.shell.pip.phone.PipController;
import com.android.wm.shell.pip.phone.PipController$$ExternalSyntheticLambda2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipTransitionState {
    public boolean mInSwipePipToHomeTransition;
    public List mOnPipTransitionStateChangedListeners;
    public int mState;

    public static boolean isInPip(int i) {
        return i >= 1 && i != 5;
    }

    public final boolean hasEnteredPip() {
        return this.mState == 4;
    }

    public final void setTransitionState(int i) {
        if (this.mState != i) {
            for (int i2 = 0; i2 < ((ArrayList) this.mOnPipTransitionStateChangedListeners).size(); i2++) {
                PipController$$ExternalSyntheticLambda2 pipController$$ExternalSyntheticLambda2 = (PipController$$ExternalSyntheticLambda2) ((ArrayList) this.mOnPipTransitionStateChangedListeners).get(i2);
                int i3 = this.mState;
                PipController pipController = pipController$$ExternalSyntheticLambda2.f$0;
                boolean zIsInPip = isInPip(i3);
                boolean zIsInPip2 = isInPip(i);
                if (zIsInPip2 != zIsInPip) {
                    Iterator it = pipController.mOnIsInPipStateChangedListeners.iterator();
                    while (it.hasNext()) {
                        ((Consumer) it.next()).accept(Boolean.valueOf(zIsInPip2));
                    }
                }
            }
            this.mState = i;
        }
    }

    public final String toString() {
        String str;
        int i = this.mState;
        if (i == 0) {
            str = "undefined";
        } else if (i == 1) {
            str = "task-appeared";
        } else if (i == 2) {
            str = "entry-scheduled";
        } else if (i == 3) {
            str = "entering-pip";
        } else if (i == 4) {
            str = "entered-pip";
        } else {
            if (i != 5) {
                throw new IllegalStateException("Unknown state: " + this.mState);
            }
            str = "exiting-pip";
        }
        return "PipTransitionState(mState=" + str + ", mInSwipePipToHomeTransition=" + this.mInSwipePipToHomeTransition + ")";
    }
}
