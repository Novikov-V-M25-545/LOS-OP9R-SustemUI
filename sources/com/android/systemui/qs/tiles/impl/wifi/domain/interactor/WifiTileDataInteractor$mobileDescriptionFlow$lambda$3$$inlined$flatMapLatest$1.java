package com.android.systemui.qs.tiles.impl.wifi.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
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
public final class WifiTileDataInteractor$mobileDescriptionFlow$lambda$3$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ MobileIconInteractor $it$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ WifiTileDataInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WifiTileDataInteractor$mobileDescriptionFlow$lambda$3$$inlined$flatMapLatest$1(Continuation continuation, WifiTileDataInteractor wifiTileDataInteractor, MobileIconInteractor mobileIconInteractor) {
        super(3, continuation);
        this.this$0 = wifiTileDataInteractor;
        this.$it$inlined = mobileIconInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        WifiTileDataInteractor$mobileDescriptionFlow$lambda$3$$inlined$flatMapLatest$1 wifiTileDataInteractor$mobileDescriptionFlow$lambda$3$$inlined$flatMapLatest$1 = new WifiTileDataInteractor$mobileDescriptionFlow$lambda$3$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$it$inlined);
        wifiTileDataInteractor$mobileDescriptionFlow$lambda$3$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        wifiTileDataInteractor$mobileDescriptionFlow$lambda$3$$inlined$flatMapLatest$1.L$1 = obj2;
        return wifiTileDataInteractor$mobileDescriptionFlow$lambda$3$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowMapLatestConflated = !((Boolean) obj2).booleanValue() ? this.this$0.notConnectedDescriptionFlow : LatestConflatedKt.mapLatestConflated(FlowKt.combine(this.$it$inlined.getNetworkName(), this.$it$inlined.getSignalLevelIcon(), this.this$0.mobileDataContentName, new WifiTileDataInteractor$mobileDescriptionFlow$1$1$1(4, null)), new WifiTileDataInteractor$mobileDescriptionFlow$1$1$2(this.this$0, null));
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowMapLatestConflated, this) == coroutineSingletons) {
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
