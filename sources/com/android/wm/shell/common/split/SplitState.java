package com.android.wm.shell.common.split;

import com.android.wm.shell.splitscreen.SplitStatusBarHider;
import com.android.wm.shell.splitscreen.SplitStatusBarHider$splitStateListener$1;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitState {
    public Set mListeners;
    public SplitSpec mSplitSpec;
    public int mState;

    public final boolean currentStateHasOffscreenApps() {
        int i = this.mState;
        return i == 4 || i == 3 || i == 7 || i == 6;
    }

    public final void set(int i) {
        this.mState = i;
        for (SplitStatusBarHider$splitStateListener$1 splitStatusBarHider$splitStateListener$1 : (HashSet) this.mListeners) {
            int i2 = this.mState;
            SplitStatusBarHider splitStatusBarHider = splitStatusBarHider$splitStateListener$1.this$0;
            splitStatusBarHider.updateStatusBarBehavior(i2, splitStatusBarHider.isLeftRightSplit, splitStatusBarHider.isSplitVisible);
        }
    }
}
