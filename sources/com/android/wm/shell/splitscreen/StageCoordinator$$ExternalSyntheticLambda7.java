package com.android.wm.shell.splitscreen;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StageCoordinator f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        StageCoordinator stageCoordinator = this.f$0;
        switch (i) {
            case 0:
                stageCoordinator.setLaunchAdjacentDisabled(false);
                break;
            case 1:
                stageCoordinator.notifySplitAnimationStatus(false);
                break;
            default:
                stageCoordinator.onTransitionAnimationComplete();
                break;
        }
    }
}
