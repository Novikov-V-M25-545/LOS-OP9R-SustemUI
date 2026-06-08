package com.android.systemui.keyguard.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardRootViewModel$zoomOutFromGlanceableHub$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ KeyguardRootViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardRootViewModel$zoomOutFromGlanceableHub$1(KeyguardRootViewModel keyguardRootViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardRootViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardRootViewModel$zoomOutFromGlanceableHub$1 keyguardRootViewModel$zoomOutFromGlanceableHub$1 = new KeyguardRootViewModel$zoomOutFromGlanceableHub$1(this.this$0, continuation);
        keyguardRootViewModel$zoomOutFromGlanceableHub$1.Z$0 = ((Boolean) obj).booleanValue();
        return keyguardRootViewModel$zoomOutFromGlanceableHub$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((KeyguardRootViewModel$zoomOutFromGlanceableHub$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            return FlowKt.flowOf(new Float(0.0f));
        }
        KeyguardRootViewModel keyguardRootViewModel = this.this$0;
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(keyguardRootViewModel.lockscreenToGlanceableHubTransitionViewModel.zoomOut, keyguardRootViewModel.glanceableHubToLockscreenTransitionViewModel.zoomOut, keyguardRootViewModel.aodToGlanceableHubTransitionViewModel.zoomOut, keyguardRootViewModel.glanceableHubToAodTransitionViewModel.zoomOut);
        KeyguardRootViewModel$special$$inlined$map$6 keyguardRootViewModel$special$$inlined$map$6 = new KeyguardRootViewModel$special$$inlined$map$6(1);
        keyguardRootViewModel$special$$inlined$map$6.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        VarHandle.storeStoreFence();
        return keyguardRootViewModel$special$$inlined$map$6;
    }
}
