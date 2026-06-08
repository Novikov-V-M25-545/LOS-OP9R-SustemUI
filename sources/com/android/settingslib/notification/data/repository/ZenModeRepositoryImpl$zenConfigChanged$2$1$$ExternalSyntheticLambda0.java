package com.android.settingslib.notification.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ZenModeRepositoryImpl$zenConfigChanged$2$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZenModeRepositoryImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ZenModeRepositoryImpl$zenConfigChanged$2$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ZenModeRepositoryImpl zenModeRepositoryImpl = this.f$0;
                zenModeRepositoryImpl.contentResolver.unregisterContentObserver((ZenModeRepositoryImpl$zenConfigChanged$2$1$observer$1) this.f$1);
                break;
            default:
                ZenModeRepositoryImpl zenModeRepositoryImpl2 = this.f$0;
                zenModeRepositoryImpl2.context.unregisterReceiver((ZenModeRepositoryImpl$notificationBroadcasts$2$1$receiver$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
