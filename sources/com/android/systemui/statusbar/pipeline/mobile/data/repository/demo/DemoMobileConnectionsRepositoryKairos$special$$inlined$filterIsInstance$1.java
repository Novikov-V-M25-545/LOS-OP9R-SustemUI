package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.model.FakeWifiEventModel;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DemoMobileConnectionsRepositoryKairos$special$$inlined$filterIsInstance$1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public static final DemoMobileConnectionsRepositoryKairos$special$$inlined$filterIsInstance$1 INSTANCE$1 = new DemoMobileConnectionsRepositoryKairos$special$$inlined$filterIsInstance$1(1);
    public static final DemoMobileConnectionsRepositoryKairos$special$$inlined$filterIsInstance$1 INSTANCE = new DemoMobileConnectionsRepositoryKairos$special$$inlined$filterIsInstance$1(0);

    public /* synthetic */ DemoMobileConnectionsRepositoryKairos$special$$inlined$filterIsInstance$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                if (!(obj2 instanceof FakeWifiEventModel.CarrierMerged)) {
                    obj2 = null;
                }
                return (FakeWifiEventModel.CarrierMerged) obj2;
            default:
                if (!(obj2 instanceof FakeNetworkEventModel.Mobile)) {
                    obj2 = null;
                }
                return (FakeNetworkEventModel.Mobile) obj2;
        }
    }
}
