package com.android.systemui.media.dialog;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaOutputBaseDialog$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaOutputBaseDialog f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        MediaOutputBaseDialog mediaOutputBaseDialog = this.f$0;
        switch (i) {
            case 0:
                mediaOutputBaseDialog.refresh(true);
                break;
            case 1:
                mediaOutputBaseDialog.refreshQuickAccessShelf();
                break;
            case 2:
                mediaOutputBaseDialog.refresh();
                break;
            default:
                mediaOutputBaseDialog.refresh();
                break;
        }
    }
}
