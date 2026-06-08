package com.android.systemui.shade.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2 shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2 = new ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2(3, (Continuation) obj3);
        shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r7.L$1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r7.label
            r4 = 1
            if (r3 == 0) goto L1b
            if (r3 != r4) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto L77
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.compose.animation.scene.ObservableTransitionState r1 = (com.android.compose.animation.scene.ObservableTransitionState) r1
            boolean r8 = r1 instanceof com.android.compose.animation.scene.ObservableTransitionState.Idle
            if (r8 == 0) goto L2b
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 r8 = kotlinx.coroutines.flow.FlowKt.flowOf(r8)
            goto L69
        L2b:
            boolean r8 = r1 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition
            if (r8 == 0) goto L7a
            com.android.compose.animation.scene.ObservableTransitionState$Transition r1 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r1
            com.android.compose.animation.scene.ContentKey r8 = r1.toContent
            com.android.compose.animation.scene.ContentKey r3 = r1.fromContent
            boolean r5 = r1.isInitiatedByUserInput
            if (r5 == 0) goto L63
            com.android.compose.animation.scene.SceneKey r5 = com.android.systemui.scene.shared.model.Scenes.Shade
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r6 != 0) goto L55
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)
            if (r5 != 0) goto L55
            com.android.compose.animation.scene.SceneKey r5 = com.android.systemui.scene.shared.model.Scenes.QuickSettings
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 != 0) goto L55
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r5)
            if (r8 == 0) goto L63
        L55:
            kotlinx.coroutines.flow.SafeFlow r8 = r1.isUserInputOngoing
            com.android.systemui.shade.domain.interactor.ShadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1 r1 = new com.android.systemui.shade.domain.interactor.ShadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1
            r1.<init>(r4)
            r1.$this_unsafeTransform$inlined = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r8 = r1
            goto L69
        L63:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 r8 = kotlinx.coroutines.flow.FlowKt.flowOf(r8)
        L69:
            r1 = 0
            r7.L$0 = r1
            r7.L$1 = r1
            r7.label = r4
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r8, r7)
            if (r7 != r2) goto L77
            return r2
        L77:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L7a:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
