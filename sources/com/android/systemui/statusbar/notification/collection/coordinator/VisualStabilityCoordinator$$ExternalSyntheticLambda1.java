package com.android.systemui.statusbar.notification.collection.coordinator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VisualStabilityCoordinator$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VisualStabilityCoordinator f$0;
    public /* synthetic */ String f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                VisualStabilityCoordinator visualStabilityCoordinator = this.f$0;
                visualStabilityCoordinator.mEntriesThatCanChangeSection.remove(this.f$1);
                break;
            default:
                VisualStabilityCoordinator visualStabilityCoordinator2 = this.f$0;
                visualStabilityCoordinator2.mEntriesThatCanMoveFreely.remove(this.f$1);
                break;
        }
    }
}
