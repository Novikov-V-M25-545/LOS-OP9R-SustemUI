package com.android.systemui.qs.pipeline.data.repository;

import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSSettingsRestoredBroadcastRepository$onUserSetupChangedForSomeUser$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QSSettingsRestoredBroadcastRepository f$0;
    public /* synthetic */ QSSettingsRestoredBroadcastRepository$onUserSetupChangedForSomeUser$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QSSettingsRestoredBroadcastRepository qSSettingsRestoredBroadcastRepository = this.f$0;
        ((DeviceProvisionedControllerImpl) qSSettingsRestoredBroadcastRepository.deviceProvisionedController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
