package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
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
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$1 stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$1 = new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$1(3, (Continuation) obj3);
        stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<MobileIconViewModelCommon> list = (List) obj2;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (MobileIconViewModelCommon mobileIconViewModelCommon : list) {
                Flow icon = mobileIconViewModelCommon.getIcon();
                StackedMobileIconViewModelImpl$special$$inlined$map$4 stackedMobileIconViewModelImpl$special$$inlined$map$4 = new StackedMobileIconViewModelImpl$special$$inlined$map$4(i2);
                stackedMobileIconViewModelImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = icon;
                stackedMobileIconViewModelImpl$special$$inlined$map$4.this$0 = mobileIconViewModelCommon;
                VarHandle.storeStoreFence();
                arrayList.add(stackedMobileIconViewModelImpl$special$$inlined$map$4);
            }
            Flow[] flowArr = (Flow[]) CollectionsKt.toList(arrayList).toArray(new Flow[0]);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            FlowKt.ensureActive(flowCollector);
            StackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1$2 stackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1$2 = new StackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1$2(0);
            stackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1$2.$flowArray = flowArr;
            VarHandle.storeStoreFence();
            Object objCombineInternal = CombineKt.combineInternal(this, stackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1$2, new StackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1$3(3, null), flowCollector, flowArr);
            if (objCombineInternal != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objCombineInternal = unit;
            }
            if (objCombineInternal != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objCombineInternal = unit;
            }
            if (objCombineInternal == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
