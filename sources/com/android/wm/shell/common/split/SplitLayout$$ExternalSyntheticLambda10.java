package com.android.wm.shell.common.split;

import com.android.wm.shell.common.split.DividerSnapAlgorithm;
import com.android.wm.shell.splitscreen.StageCoordinator$$ExternalSyntheticLambda7;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda10 implements Runnable {
    public /* synthetic */ SplitLayout f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ DividerSnapAlgorithm.SnapTarget f$2;
    public /* synthetic */ StageCoordinator$$ExternalSyntheticLambda7 f$3;

    @Override // java.lang.Runnable
    public final void run() {
        SplitLayout splitLayout = this.f$0;
        int i = this.f$1;
        DividerSnapAlgorithm.SnapTarget snapTarget = this.f$2;
        StageCoordinator$$ExternalSyntheticLambda7 stageCoordinator$$ExternalSyntheticLambda7 = this.f$3;
        splitLayout.setDividerPosition(i, true);
        splitLayout.mSplitState.set(snapTarget.snapPosition);
        stageCoordinator$$ExternalSyntheticLambda7.run();
    }
}
