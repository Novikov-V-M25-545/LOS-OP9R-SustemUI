package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SensitiveNotificationProtectionInteractor f$0;
    public /* synthetic */ SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SensitiveNotificationProtectionInteractor sensitiveNotificationProtectionInteractor = this.f$0;
        ((SensitiveNotificationProtectionControllerImpl) sensitiveNotificationProtectionInteractor.controller).mListeners.remove(this.f$1);
        return Unit.INSTANCE;
    }
}
