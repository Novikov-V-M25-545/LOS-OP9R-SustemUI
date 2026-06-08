package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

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
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StackedMobileIconViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2(StackedMobileIconViewModelImpl stackedMobileIconViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = stackedMobileIconViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2 stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2 = new StackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2(this.this$0, (Continuation) obj3);
        stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return stackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        List list = (List) obj2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((MobileIconViewModelCommon) it.next()).getContentDescription());
        }
        Flow[] flowArr = (Flow[]) CollectionsKt.toList(arrayList).toArray(new Flow[0]);
        StackedMobileIconViewModelImpl stackedMobileIconViewModelImpl = this.this$0;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        FlowKt.ensureActive(flowCollector);
        StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2 stackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2 = new StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2();
        stackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
        VarHandle.storeStoreFence();
        StackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1$2 stackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1$2 = new StackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1$2(1);
        stackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1$2.$flowArray = flowArr;
        VarHandle.storeStoreFence();
        Object objCombineInternal = CombineKt.combineInternal(this, stackedMobileIconViewModelImpl$_dualSim$lambda$3$$inlined$combine$1$2, new StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3(stackedMobileIconViewModelImpl, null), stackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$map$1$2, flowArr);
        if (objCombineInternal != CoroutineSingletons.COROUTINE_SUSPENDED) {
            objCombineInternal = unit;
        }
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objCombineInternal != coroutineSingletons2) {
            objCombineInternal = unit;
        }
        if (objCombineInternal != coroutineSingletons2) {
            objCombineInternal = unit;
        }
        return objCombineInternal == coroutineSingletons ? coroutineSingletons : unit;
    }
}
