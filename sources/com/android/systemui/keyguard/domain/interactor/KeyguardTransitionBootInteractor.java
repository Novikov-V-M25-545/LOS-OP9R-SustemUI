package com.android.systemui.keyguard.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardTransitionBootInteractor {
    public final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    public final OnBootTransitionInteractor onBootTransitionInteractor;
    public final KeyguardTransitionRepositoryImpl repository;
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionBootInteractor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionBootInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x008a A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r6.label
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                r3 = 3
                r4 = 2
                if (r1 == 0) goto L26
                r5 = 1
                if (r1 == r5) goto L22
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                goto L22
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.L$0
                com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl r1 = (com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L54
            L22:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L8a
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                com.android.systemui.keyguard.domain.interactor.KeyguardTransitionBootInteractor r7 = com.android.systemui.keyguard.domain.interactor.KeyguardTransitionBootInteractor.this
                com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r7 = r7.internalTransitionInteractor
                com.android.systemui.keyguard.shared.model.TransitionInfo r7 = r7.currentTransitionInfoInternal$frameworks__base__packages__SystemUI__android_common__SystemUI_core()
                com.android.systemui.keyguard.shared.model.KeyguardState r7 = r7.from
                com.android.systemui.keyguard.shared.model.KeyguardState r1 = com.android.systemui.keyguard.shared.model.KeyguardState.OFF
                if (r7 == r1) goto L43
                java.lang.String r6 = "KeyguardTransitionBootInteractor"
                java.lang.String r7 = "We've already transitioned to a state other than OFF. We'll respect that transition, but this should not happen."
                int r6 = android.util.Log.e(r6, r7)
                kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
                goto L8a
            L43:
                com.android.systemui.keyguard.domain.interactor.KeyguardTransitionBootInteractor r7 = com.android.systemui.keyguard.domain.interactor.KeyguardTransitionBootInteractor.this
                com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl r1 = r7.repository
                com.android.systemui.scene.domain.interactor.OnBootTransitionInteractor r7 = r7.onBootTransitionInteractor
                r6.L$0 = r1
                r6.label = r4
                java.lang.Object r7 = r7.showLockscreenOnBoot(r6)
                if (r7 != r0) goto L54
                goto L89
            L54:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L5f
                com.android.systemui.keyguard.shared.model.KeyguardState r7 = com.android.systemui.keyguard.shared.model.KeyguardState.LOCKSCREEN
                goto L61
            L5f:
                com.android.systemui.keyguard.shared.model.KeyguardState r7 = com.android.systemui.keyguard.shared.model.KeyguardState.GONE
            L61:
                r4 = 0
                r6.L$0 = r4
                r6.label = r3
                r1.getClass()
                android.animation.ValueAnimator r3 = new android.animation.ValueAnimator
                r3.<init>()
                android.view.animation.Interpolator r4 = com.android.app.animation.Interpolators.LINEAR
                r3.setInterpolator(r4)
                r4 = 933(0x3a5, double:4.61E-321)
                r3.setDuration(r4)
                com.android.systemui.keyguard.shared.model.TransitionInfo r4 = new com.android.systemui.keyguard.shared.model.TransitionInfo
                java.lang.String r5 = "KeyguardTransitionRepository(boot)"
                r4.<init>(r5, r7, r3)
                java.lang.Object r6 = r1.startTransition(r4, r6)
                if (r6 != r0) goto L86
                goto L87
            L86:
                r6 = r2
            L87:
                if (r6 != r0) goto L8a
            L89:
                return r0
            L8a:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionBootInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public KeyguardTransitionBootInteractor(CoroutineScope coroutineScope, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, OnBootTransitionInteractor onBootTransitionInteractor, KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl) {
        this.scope = coroutineScope;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.onBootTransitionInteractor = onBootTransitionInteractor;
        this.repository = keyguardTransitionRepositoryImpl;
    }

    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }
}
