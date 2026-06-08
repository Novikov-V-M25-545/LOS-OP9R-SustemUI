package com.android.systemui.keyguard.data.repository;

import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager;
import java.lang.invoke.VarHandle;
import java.util.Set;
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
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Set $configs$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1(Set set, Continuation continuation) {
        super(3, continuation);
        this.$configs$inlined = set;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1 keyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1 = new KeyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1(this.$configs$inlined, (Continuation) obj3);
        keyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        keyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return keyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
        Flow flowMo2318getSelections = ((KeyguardQuickAffordanceSelectionManager) obj2).mo2318getSelections();
        Set set = this.$configs$inlined;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        FlowKt.ensureActive(flowCollector);
        KeyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1$2 keyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1$2 = new KeyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1$2();
        keyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
        keyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1$2.$configs$inlined = set;
        VarHandle.storeStoreFence();
        Object objCollect = flowMo2318getSelections.collect(keyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1$2, this);
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
    }
}
