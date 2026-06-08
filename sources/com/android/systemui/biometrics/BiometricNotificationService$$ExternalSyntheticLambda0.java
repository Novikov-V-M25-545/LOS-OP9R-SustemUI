package com.android.systemui.biometrics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricNotificationService$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BiometricNotificationService f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ String f$3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.showNotification("face_action_show_reenroll_dialog", this.f$1, this.f$2, this.f$3, 1, false);
                break;
            default:
                BiometricNotificationService biometricNotificationService = this.f$0;
                biometricNotificationService.showNotification("fingerprint_action_show_reenroll_dialog", this.f$1, this.f$2, this.f$3, 2, biometricNotificationService.mIsFingerprintReenrollForced);
                break;
        }
    }
}
