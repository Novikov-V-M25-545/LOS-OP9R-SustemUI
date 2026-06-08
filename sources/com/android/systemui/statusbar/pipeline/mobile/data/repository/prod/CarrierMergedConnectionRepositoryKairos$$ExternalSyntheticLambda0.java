package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ((BuildScopeImpl) ((BuildScope) obj)).toState(((CarrierMergedConnectionRepositoryKairos) obj2).wifiRepository.isWifiEnabled(), TaggingKt.nameTag("CarrierMergedConnectionRepositoryKairos.isWifiEnabled"));
            case 1:
                return ((BuildScopeImpl) ((BuildScope) obj)).toState(((CarrierMergedConnectionRepositoryKairos) obj2).wifiRepository.getWifiActivity(), TaggingKt.nameTag("CarrierMergedConnectionRepositoryKairos.dataActivityDirection"));
            case 2:
                return ((BuildScopeImpl) ((BuildScope) obj)).toState(((CarrierMergedConnectionRepositoryKairos) obj2).wifiRepository.isWifiDefault(), TaggingKt.nameTag("CarrierMergedConnectionRepositoryKairos.isWifiDefault"));
            case 3:
                return ((BuildScopeImpl) ((BuildScope) obj)).toState(((CarrierMergedConnectionRepositoryKairos) obj2).wifiRepository.getWifiNetwork(), TaggingKt.nameTag("CarrierMergedConnectionRepositoryKairos.wifiNetwork"));
            default:
                return ((BuildScopeImpl) ((BuildScope) obj)).toState(((SystemUiCarrierConfig) obj2).shouldInflateSignalStrength, TaggingKt.nameTag("CarrierMergedConnectionRepositoryKairos.inflateSignalStrength"));
        }
    }
}
