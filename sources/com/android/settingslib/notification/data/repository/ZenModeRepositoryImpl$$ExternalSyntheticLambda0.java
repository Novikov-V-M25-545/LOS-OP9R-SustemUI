package com.android.settingslib.notification.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ZenModeRepositoryImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZenModeRepositoryImpl f$0;

    public /* synthetic */ ZenModeRepositoryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ZenModeRepositoryImpl zenModeRepositoryImpl = this.f$0;
        switch (i) {
            case 0:
                return FlowKt.shareIn(FlowKt.flowOn(FlowKt.callbackFlow(new ZenModeRepositoryImpl$notificationBroadcasts$2$1(zenModeRepositoryImpl, null)), zenModeRepositoryImpl.backgroundCoroutineContext), zenModeRepositoryImpl.applicationScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
            case 1:
                return FlowKt.flowOn(FlowKt.callbackFlow(new ZenModeRepositoryImpl$zenConfigChanged$2$1(zenModeRepositoryImpl, null)), zenModeRepositoryImpl.backgroundCoroutineContext);
            case 2:
                ZenModeRepositoryImpl$$ExternalSyntheticLambda4 zenModeRepositoryImpl$$ExternalSyntheticLambda4 = new ZenModeRepositoryImpl$$ExternalSyntheticLambda4(1);
                zenModeRepositoryImpl$$ExternalSyntheticLambda4.f$0 = zenModeRepositoryImpl;
                VarHandle.storeStoreFence();
                return zenModeRepositoryImpl.flowFromBroadcast("android.app.action.CONSOLIDATED_NOTIFICATION_POLICY_CHANGED", zenModeRepositoryImpl$$ExternalSyntheticLambda4);
            default:
                ZenModeRepositoryImpl$$ExternalSyntheticLambda4 zenModeRepositoryImpl$$ExternalSyntheticLambda42 = new ZenModeRepositoryImpl$$ExternalSyntheticLambda4(0);
                zenModeRepositoryImpl$$ExternalSyntheticLambda42.f$0 = zenModeRepositoryImpl;
                VarHandle.storeStoreFence();
                return zenModeRepositoryImpl.flowFromBroadcast("android.app.action.INTERRUPTION_FILTER_CHANGED", zenModeRepositoryImpl$$ExternalSyntheticLambda42);
        }
    }
}
