package com.android.wm.shell.splitscreen;

import com.android.wm.shell.splitscreen.StageCoordinator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$2$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StageCoordinator.AnonymousClass2 f$0;

    public /* synthetic */ StageCoordinator$2$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        StageCoordinator.AnonymousClass2 anonymousClass2 = this.f$0;
        switch (i) {
            case 0:
                StageCoordinator stageCoordinator = StageCoordinator.this;
                int size = stageCoordinator.mSideStage.mChildrenTaskInfo.size();
                StageCoordinator stageCoordinator2 = StageCoordinator.this;
                stageCoordinator.exitSplitScreen(size == 0 ? stageCoordinator2.mMainStage : stageCoordinator2.mSideStage, 0);
                break;
            default:
                StageCoordinator.this.exitSplitScreen(null, 0);
                break;
        }
    }
}
