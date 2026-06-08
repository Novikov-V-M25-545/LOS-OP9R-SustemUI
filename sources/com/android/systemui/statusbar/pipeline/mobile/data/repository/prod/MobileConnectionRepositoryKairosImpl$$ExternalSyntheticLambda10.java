package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SystemUiCarrierConfig f$0;

    public /* synthetic */ MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SystemUiCarrierConfig systemUiCarrierConfig = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                return ((BuildScopeImpl) buildScope).toState(systemUiCarrierConfig.shouldInflateSignalStrength, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.inflateSignalStrength"));
            default:
                return ((BuildScopeImpl) buildScope).toState(systemUiCarrierConfig.allowNetworkSliceIndicator, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.allowNetworkSliceIndicator"));
        }
    }
}
