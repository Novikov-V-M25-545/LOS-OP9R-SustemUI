package com.android.systemui.keyguard.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ FromPrimaryBouncerTransitionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1(FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = fromPrimaryBouncerTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        if (r6.collect(r1, r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        if (r6.listenForSleepTransition(new com.android.systemui.keyguard.domain.interactor.TransitionInteractor$$ExternalSyntheticLambda0(), r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L61
        L19:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor r6 = r5.this$0
            com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor r6 = r6.communalSettingsInteractor
            com.android.systemui.communal.data.repository.CommunalSettingsRepositoryImpl r6 = r6.repository
            boolean r6 = r6.getV2FlagEnabled()
            if (r6 == 0) goto L51
            com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor r6 = r5.this$0
            com.android.systemui.power.domain.interactor.PowerInteractor r1 = r6.powerInteractor
            com.android.systemui.power.domain.interactor.PowerInteractor$special$$inlined$map$1 r1 = r1.isAsleep
            com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$special$$inlined$map$1 r4 = new com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$special$$inlined$map$1
            r4.<init>(r3)
            r4.$this_unsafeTransform$inlined = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.keyguard.domain.interactor.TransitionInteractor$filterRelevantKeyguardState$$inlined$filter$1 r6 = r6.filterRelevantKeyguardState(r4)
            com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1$2 r1 = new com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1$2
            com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor r4 = r5.this$0
            r1.<init>(r2)
            r1.this$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.label = r3
            java.lang.Object r5 = r6.collect(r1, r5)
            if (r5 != r0) goto L61
            goto L60
        L51:
            com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor r6 = r5.this$0
            r5.label = r2
            com.android.systemui.keyguard.domain.interactor.TransitionInteractor$$ExternalSyntheticLambda0 r1 = new com.android.systemui.keyguard.domain.interactor.TransitionInteractor$$ExternalSyntheticLambda0
            r1.<init>()
            java.lang.Object r5 = r6.listenForSleepTransition(r1, r5)
            if (r5 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
