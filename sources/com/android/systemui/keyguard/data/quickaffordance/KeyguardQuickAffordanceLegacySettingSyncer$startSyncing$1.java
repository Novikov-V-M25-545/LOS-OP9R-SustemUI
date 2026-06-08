package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLegacySettingSyncer;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List $bindings;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ KeyguardQuickAffordanceLegacySettingSyncer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$1(List list, KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer, Continuation continuation) {
        super(2, continuation);
        this.$bindings = list;
        this.this$0 = keyguardQuickAffordanceLegacySettingSyncer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$1 keyguardQuickAffordanceLegacySettingSyncer$startSyncing$1 = new KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$1(this.$bindings, this.this$0, continuation);
        keyguardQuickAffordanceLegacySettingSyncer$startSyncing$1.L$0 = obj;
        return keyguardQuickAffordanceLegacySettingSyncer$startSyncing$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$1 keyguardQuickAffordanceLegacySettingSyncer$startSyncing$1 = (KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        keyguardQuickAffordanceLegacySettingSyncer$startSyncing$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<KeyguardQuickAffordanceLegacySettingSyncer.Binding> list = this.$bindings;
        KeyguardQuickAffordanceLegacySettingSyncer keyguardQuickAffordanceLegacySettingSyncer = this.this$0;
        for (KeyguardQuickAffordanceLegacySettingSyncer.Binding binding : list) {
            Flow flowObserverFlow = SettingsProxyExt.observerFlow(keyguardQuickAffordanceLegacySettingSyncer.secureSettings, -1, binding.settingsKey);
            KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1 keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1 = new KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1();
            keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1.$this_unsafeTransform$inlined = flowObserverFlow;
            keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1.this$0 = keyguardQuickAffordanceLegacySettingSyncer;
            keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1.$binding$inlined = binding;
            VarHandle.storeStoreFence();
            FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowKt.distinctUntilChanged(keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$1), new KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$3(keyguardQuickAffordanceLegacySettingSyncer, binding, null));
            CoroutineDispatcher coroutineDispatcher = keyguardQuickAffordanceLegacySettingSyncer.backgroundDispatcher;
            FlowKt.launchIn(FlowKt.flowOn(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, coroutineDispatcher), coroutineScope);
            ChannelFlowTransformLatest channelFlowTransformLatest = keyguardQuickAffordanceLegacySettingSyncer.selectionsManager.selections;
            KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$2 keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$2 = new KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$2();
            keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$2.$this_unsafeTransform$inlined = channelFlowTransformLatest;
            VarHandle.storeStoreFence();
            KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3 keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3 = new KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3();
            keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3.$this_unsafeTransform$inlined = keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$2;
            keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3.$binding$inlined = binding;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.distinctUntilChanged(keyguardQuickAffordanceLegacySettingSyncer$startSyncing$$inlined$map$3), new KeyguardQuickAffordanceLegacySettingSyncer$startSyncing$6(keyguardQuickAffordanceLegacySettingSyncer, binding, null)), coroutineDispatcher), coroutineScope);
        }
        return Unit.INSTANCE;
    }
}
