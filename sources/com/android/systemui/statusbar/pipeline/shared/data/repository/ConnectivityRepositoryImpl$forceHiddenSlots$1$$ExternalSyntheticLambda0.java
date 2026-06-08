package com.android.systemui.statusbar.pipeline.shared.data.repository;

import com.android.systemui.tuner.TunerService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ConnectivityRepositoryImpl$forceHiddenSlots$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ConnectivityRepositoryImpl$forceHiddenSlots$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((TunerService) this.f$0).removeTunable((ConnectivityRepositoryImpl$forceHiddenSlots$1$callback$1) this.f$1);
                break;
            default:
                ConnectivityRepositoryImpl connectivityRepositoryImpl = (ConnectivityRepositoryImpl) this.f$0;
                connectivityRepositoryImpl.connectivityManager.unregisterNetworkCallback((ConnectivityRepositoryImpl$defaultNetworkCapabilities$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
