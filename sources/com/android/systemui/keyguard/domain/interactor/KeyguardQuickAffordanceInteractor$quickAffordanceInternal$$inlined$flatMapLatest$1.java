package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.domain.model.KeyguardQuickAffordanceModel;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ KeyguardQuickAffordancePosition $position$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ KeyguardQuickAffordanceInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$flatMapLatest$1(Continuation continuation, KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor, KeyguardQuickAffordancePosition keyguardQuickAffordancePosition) {
        super(3, continuation);
        this.this$0 = keyguardQuickAffordanceInteractor;
        this.$position$inlined = keyguardQuickAffordancePosition;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$flatMapLatest$1 keyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$flatMapLatest$1 = new KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$position$inlined);
        keyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        keyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$flatMapLatest$1.L$1 = obj2;
        return keyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) obj2;
            KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor = this.this$0;
            KeyguardQuickAffordancePosition keyguardQuickAffordancePosition = this.$position$inlined;
            keyguardQuickAffordanceInteractor.getClass();
            if (list.isEmpty()) {
                flowFlowOf = FlowKt.flowOf(KeyguardQuickAffordanceModel.Hidden.INSTANCE);
            } else {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(FlowKt.onStart(((KeyguardQuickAffordanceConfig) it.next()).getLockScreenState(), new KeyguardQuickAffordanceInteractor$combinedConfigs$1$1(2, null)));
                }
                Flow[] flowArr = (Flow[]) CollectionsKt.toList(arrayList).toArray(new Flow[0]);
                KeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1 = new KeyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1(0);
                keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1.$flowArray$inlined = flowArr;
                keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1.$configs$inlined = list;
                keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1.this$0 = keyguardQuickAffordanceInteractor;
                keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1.$position$inlined = keyguardQuickAffordancePosition;
                VarHandle.storeStoreFence();
                flowFlowOf = keyguardQuickAffordanceInteractor$combinedConfigs$$inlined$combine$1;
            }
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
