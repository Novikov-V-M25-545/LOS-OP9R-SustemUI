package com.android.systemui.biometrics;

import com.android.systemui.biometrics.AuthController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AuthController$4$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ boolean f$3;

    public /* synthetic */ AuthController$4$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AuthController.AnonymousClass4 anonymousClass4 = (AuthController.AnonymousClass4) this.f$0;
                AuthController.m936$$Nest$mhandleEnrollmentsChanged(anonymousClass4.this$0, 2, this.f$1, this.f$2, this.f$3);
                break;
            default:
                AuthController.AnonymousClass4 anonymousClass42 = (AuthController.AnonymousClass4) this.f$0;
                AuthController.m936$$Nest$mhandleEnrollmentsChanged(anonymousClass42.this$0, 8, this.f$1, this.f$2, this.f$3);
                break;
        }
    }
}
