package com.android.wm.shell.windowdecor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WindowDecoration$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowDecoration f$0;

    public /* synthetic */ WindowDecoration$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WindowDecoration windowDecoration = this.f$0;
        switch (i) {
            case 0:
                windowDecoration.mTaskOrganizer.clearExcludeLayersFromTaskSnapshot(windowDecoration.mTaskInfo.token);
                break;
            default:
                windowDecoration.mDisplayController.addDisplayWindowListener(windowDecoration.mOnDisplaysChangedListener);
                break;
        }
    }
}
