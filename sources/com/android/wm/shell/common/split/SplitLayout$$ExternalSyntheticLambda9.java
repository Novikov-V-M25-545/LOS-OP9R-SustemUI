package com.android.wm.shell.common.split;

import com.android.wm.shell.common.split.DividerSnapAlgorithm;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda9 implements Runnable {
    public /* synthetic */ SplitLayout f$0;
    public /* synthetic */ DividerSnapAlgorithm.SnapTarget f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SplitLayout splitLayout = this.f$0;
        DividerSnapAlgorithm.SnapTarget snapTarget = this.f$1;
        splitLayout.getClass();
        splitLayout.setDividerPosition(snapTarget.position, true);
        splitLayout.mSplitState.set(snapTarget.snapPosition);
    }
}
