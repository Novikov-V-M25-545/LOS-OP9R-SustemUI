package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CarrierConfigInteractor {
    public final ReadonlyStateFlow defaultDataSubscriptionCarrierConfig;

    public CarrierConfigInteractor(CarrierConfigRepositoryImpl carrierConfigRepositoryImpl, MobileIconsInteractor mobileIconsInteractor, CoroutineScope coroutineScope) {
        StateFlow defaultDataSubId$1 = mobileIconsInteractor.getDefaultDataSubId$1();
        CarrierConfigInteractor$special$$inlined$map$1 carrierConfigInteractor$special$$inlined$map$1 = new CarrierConfigInteractor$special$$inlined$map$1();
        carrierConfigInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = defaultDataSubId$1;
        carrierConfigInteractor$special$$inlined$map$1.$repo$inlined = carrierConfigRepositoryImpl;
        VarHandle.storeStoreFence();
        this.defaultDataSubscriptionCarrierConfig = FlowKt.stateIn(carrierConfigInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
    }
}
