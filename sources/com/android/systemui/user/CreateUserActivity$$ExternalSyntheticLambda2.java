package com.android.systemui.user;

import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CreateUserActivity f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        CreateUserActivity createUserActivity = this.f$0;
        switch (i) {
            case 0:
                createUserActivity.finish();
                break;
            default:
                int i2 = CreateUserActivity.$r8$clinit;
                Log.e("CreateUserActivity", "Unable to create user");
                if (!createUserActivity.isFinishing() && !createUserActivity.isDestroyed()) {
                    createUserActivity.finish();
                    break;
                }
                break;
        }
    }
}
