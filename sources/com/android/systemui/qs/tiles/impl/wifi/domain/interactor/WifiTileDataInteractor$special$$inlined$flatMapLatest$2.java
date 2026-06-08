package com.android.systemui.qs.tiles.impl.wifi.domain.interactor;

import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiTileDataInteractor$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ MobileContextProvider $mobileContextProvider$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WifiTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiTileDataInteractor$special$$inlined$flatMapLatest$2(Continuation continuation, MobileContextProvider mobileContextProvider, WifiTileDataInteractor wifiTileDataInteractor) {
        super(3, continuation);
        this.$mobileContextProvider$inlined = mobileContextProvider;
        this.this$0 = wifiTileDataInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        WifiTileDataInteractor$special$$inlined$flatMapLatest$2 wifiTileDataInteractor$special$$inlined$flatMapLatest$2 = new WifiTileDataInteractor$special$$inlined$flatMapLatest$2((Continuation) obj3, this.$mobileContextProvider$inlined, this.this$0);
        wifiTileDataInteractor$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        wifiTileDataInteractor$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return wifiTileDataInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj2;
            Flow flowFlowOf = mobileIconInteractor == null ? FlowKt.flowOf(null) : FlowKt.flowCombine(mobileIconInteractor.isRoaming(), mobileIconInteractor.getNetworkTypeIconGroup(), new WifiTileDataInteractor$mobileDataContentName$1$1(this.$mobileContextProvider$inlined, mobileIconInteractor, this.this$0, null));
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
