package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxyImpl;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionsRepositoryKairosImpl f$0;
    public /* synthetic */ MobileMappingsProxyImpl f$1;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl = this.f$0;
                MobileMappingsProxyImpl mobileMappingsProxyImpl = this.f$1;
                State state = mobileConnectionsRepositoryKairosImpl.defaultDataSubRatConfig;
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33(0);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33.f$0 = mobileMappingsProxyImpl;
                VarHandle.storeStoreFence();
                StateInit map = StateKt.map(state, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33);
                PartialNameTag partialNameTagNameTag = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultMobileIconMapping");
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(2);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4.f$0 = mobileConnectionsRepositoryKairosImpl;
                VarHandle.storeStoreFence();
                ((BuildScopeImpl) ((BuildScope) obj)).observe(map, EmptyCoroutineContext.INSTANCE, partialNameTagNameTag, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4);
                return map;
            default:
                MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl2 = this.f$0;
                MobileMappingsProxyImpl mobileMappingsProxyImpl2 = this.f$1;
                State state2 = mobileConnectionsRepositoryKairosImpl2.defaultDataSubRatConfig;
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda332 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33(1);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda332.f$0 = mobileMappingsProxyImpl2;
                VarHandle.storeStoreFence();
                StateInit map2 = StateKt.map(state2, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda332);
                PartialNameTag partialNameTagNameTag2 = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultMobileIconGroup");
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(5);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42.f$0 = mobileConnectionsRepositoryKairosImpl2;
                VarHandle.storeStoreFence();
                ((BuildScopeImpl) ((BuildScope) obj)).observe(map2, EmptyCoroutineContext.INSTANCE, partialNameTagNameTag2, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42);
                return map2;
        }
    }
}
