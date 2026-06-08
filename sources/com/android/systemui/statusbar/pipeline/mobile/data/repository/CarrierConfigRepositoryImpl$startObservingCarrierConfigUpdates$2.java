package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import android.os.PersistableBundle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CarrierConfigRepositoryImpl$startObservingCarrierConfigUpdates$2 implements FlowCollector {
    public /* synthetic */ CarrierConfigRepositoryImpl this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        Pair pair = (Pair) obj;
        CarrierConfigRepositoryImpl carrierConfigRepositoryImpl = this.this$0;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        carrierConfigRepositoryImpl.getOrCreateConfigForSubId(Integer.valueOf(iIntValue)).processNewCarrierConfig((PersistableBundle) pair.getSecond());
        return Unit.INSTANCE;
    }
}
