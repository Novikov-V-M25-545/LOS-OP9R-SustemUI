package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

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
/* JADX INFO: loaded from: classes2.dex */
final class SharedNotificationContainerViewModel$viewScale$1 extends SuspendLambda implements Function2 {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ SharedNotificationContainerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedNotificationContainerViewModel$viewScale$1(SharedNotificationContainerViewModel sharedNotificationContainerViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sharedNotificationContainerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SharedNotificationContainerViewModel$viewScale$1 sharedNotificationContainerViewModel$viewScale$1 = new SharedNotificationContainerViewModel$viewScale$1(this.this$0, continuation);
        sharedNotificationContainerViewModel$viewScale$1.Z$0 = ((Boolean) obj).booleanValue();
        return sharedNotificationContainerViewModel$viewScale$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((SharedNotificationContainerViewModel$viewScale$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            return FlowKt.flowOf(new Float(1.0f));
        }
        SharedNotificationContainerViewModel sharedNotificationContainerViewModel = this.this$0;
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(sharedNotificationContainerViewModel.lockscreenToGlanceableHubTransitionViewModel.zoomOut, sharedNotificationContainerViewModel.glanceableHubToLockscreenTransitionViewModel.zoomOut);
        SharedNotificationContainerViewModel$special$$inlined$map$3 sharedNotificationContainerViewModel$special$$inlined$map$3 = new SharedNotificationContainerViewModel$special$$inlined$map$3(2);
        sharedNotificationContainerViewModel$special$$inlined$map$3.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        VarHandle.storeStoreFence();
        return sharedNotificationContainerViewModel$special$$inlined$map$3;
    }
}
