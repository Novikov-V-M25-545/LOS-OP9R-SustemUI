package com.android.systemui.communal.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CommunalSettingsInteractor f$0;
    public /* synthetic */ CommunalInteractor f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CommunalSettingsInteractor communalSettingsInteractor = this.f$0;
        CommunalInteractor communalInteractor = this.f$1;
        if (communalSettingsInteractor.repository.getV2FlagEnabled()) {
            return FlowKt.flowOf(EmptyList.INSTANCE);
        }
        ReadonlyStateFlow readonlyStateFlow = communalInteractor.communalPrefsInteractor.isCtaDismissed;
        CommunalInteractor$isCommunalShowing$lambda$6$$inlined$map$2 communalInteractor$isCommunalShowing$lambda$6$$inlined$map$2 = new CommunalInteractor$isCommunalShowing$lambda$6$$inlined$map$2(1);
        communalInteractor$isCommunalShowing$lambda$6$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        return communalInteractor$isCommunalShowing$lambda$6$$inlined$map$2;
    }
}
