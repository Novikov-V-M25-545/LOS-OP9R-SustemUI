package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.util.function.BooleanSupplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationPresenter$$ExternalSyntheticLambda5 implements BooleanSupplier {
    public /* synthetic */ KeyguardStateController f$0;

    @Override // java.util.function.BooleanSupplier
    public final boolean getAsBoolean() {
        return ((KeyguardStateControllerImpl) this.f$0).mCanDismissLockScreen;
    }
}
