package com.android.systemui.statusbar.policy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LocationControllerImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LocationControllerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        LocationControllerImpl locationControllerImpl = this.f$0;
        switch (i) {
            case 0:
                locationControllerImpl.updateActiveLocationRequests();
                break;
            default:
                locationControllerImpl.areActiveLocationRequests();
                break;
        }
    }
}
