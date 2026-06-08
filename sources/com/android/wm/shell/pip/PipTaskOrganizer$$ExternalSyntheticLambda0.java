package com.android.wm.shell.pip;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskOrganizer$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipTaskOrganizer f$0;

    public /* synthetic */ PipTaskOrganizer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        PipTaskOrganizer pipTaskOrganizer = this.f$0;
        switch (i) {
            case 0:
                pipTaskOrganizer.onInit();
                break;
            default:
                pipTaskOrganizer.mTaskOrganizer.addListenerForType(pipTaskOrganizer, -4);
                break;
        }
    }
}
