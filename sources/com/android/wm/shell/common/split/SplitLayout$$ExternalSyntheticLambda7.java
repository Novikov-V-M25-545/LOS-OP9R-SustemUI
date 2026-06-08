package com.android.wm.shell.common.split;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitLayout f$0;

    public /* synthetic */ SplitLayout$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        SplitLayout splitLayout = this.f$0;
        switch (i) {
            case 0:
                splitLayout.mSplitLayoutHandler.onSnappedToDismiss(4, false);
                break;
            default:
                splitLayout.mSplitLayoutHandler.onSnappedToDismiss(4, true);
                break;
        }
    }
}
