package com.android.systemui.shared.rotation;

import android.content.Intent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationButtonController$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ RotationButtonController f$0;
    public /* synthetic */ Intent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        RotationButtonController rotationButtonController = this.f$0;
        Intent intent = this.f$1;
        rotationButtonController.getClass();
        if (intent == null) {
            return;
        }
        rotationButtonController.mDocked = intent.getIntExtra("android.intent.extra.DOCK_STATE", 0) != 0;
    }
}
