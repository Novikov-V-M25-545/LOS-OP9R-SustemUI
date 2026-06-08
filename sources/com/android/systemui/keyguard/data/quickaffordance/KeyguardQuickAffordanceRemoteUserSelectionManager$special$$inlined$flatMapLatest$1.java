package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.shared.customization.data.content.CustomizationProviderClient;
import com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl;
import com.android.systemui.shared.customization.data.content.CustomizationProviderClientImpl$observeSelections$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$flatMapLatest$1 keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$flatMapLatest$1 = new KeyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$flatMapLatest$1(3, (Continuation) obj3);
        keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return keyguardQuickAffordanceRemoteUserSelectionManager$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flow;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CustomizationProviderClient customizationProviderClient = (CustomizationProviderClient) obj2;
            if (customizationProviderClient != null) {
                CustomizationProviderClientImpl$observeSelections$$inlined$map$1 customizationProviderClientImpl$observeSelections$$inlined$map$1ObserveSelections = ((CustomizationProviderClientImpl) customizationProviderClient).observeSelections();
                KeyguardQuickAffordanceRemoteUserSelectionManager$_selections$lambda$4$$inlined$map$1 keyguardQuickAffordanceRemoteUserSelectionManager$_selections$lambda$4$$inlined$map$1 = new KeyguardQuickAffordanceRemoteUserSelectionManager$_selections$lambda$4$$inlined$map$1();
                keyguardQuickAffordanceRemoteUserSelectionManager$_selections$lambda$4$$inlined$map$1.$this_unsafeTransform$inlined = customizationProviderClientImpl$observeSelections$$inlined$map$1ObserveSelections;
                VarHandle.storeStoreFence();
                flow = keyguardQuickAffordanceRemoteUserSelectionManager$_selections$lambda$4$$inlined$map$1;
            } else {
                flow = EmptyFlow.INSTANCE;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flow, this) == coroutineSingletons) {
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
