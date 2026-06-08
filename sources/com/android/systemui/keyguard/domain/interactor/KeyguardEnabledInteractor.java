package com.android.systemui.keyguard.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.kotlin.FlowKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardEnabledInteractor {
    public final CoroutineDispatcher backgroundDispatcher;
    public final BiometricSettingsRepositoryImpl biometricSettingsRepository;
    public final ReadonlyStateFlow isKeyguardEnabled;
    public final LockPatternUtils lockPatternUtils;
    public final KeyguardRepositoryImpl repository;
    public final SelectedUserInteractor selectedUserInteractor;
    public final KeyguardEnabledInteractor$special$$inlined$map$1 showKeyguardWhenReenabled;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ InternalKeyguardTransitionInteractor $internalTransitionInteractor;
        final /* synthetic */ Lazy $keyguardDismissTransitionInteractor;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function3 {
            public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

            public AnonymousClass4() {
                super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                Boolean bool2 = (Boolean) obj2;
                bool2.booleanValue();
                return new Pair(bool, bool2);
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass5 implements FlowCollector {
            public /* synthetic */ InternalKeyguardTransitionInteractor $internalTransitionInteractor;
            public /* synthetic */ Lazy $keyguardDismissTransitionInteractor;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) ((Pair) obj).component2()).booleanValue();
                if (this.$internalTransitionInteractor.currentTransitionInfoInternal$frameworks__base__packages__SystemUI__android_common__SystemUI_core().to != KeyguardState.GONE && !zBooleanValue) {
                    KeyguardDismissTransitionInteractor.startDismissKeyguardTransition$default((KeyguardDismissTransitionInteractor) this.$keyguardDismissTransitionInteractor.get(), "keyguard disabled");
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, Lazy lazy, Continuation continuation) {
            super(2, continuation);
            this.$internalTransitionInteractor = internalKeyguardTransitionInteractor;
            this.$keyguardDismissTransitionInteractor = lazy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardEnabledInteractor.this.new AnonymousClass1(this.$internalTransitionInteractor, this.$keyguardDismissTransitionInteractor, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardEnabledInteractor keyguardEnabledInteractor = KeyguardEnabledInteractor.this;
                ReadonlyStateFlow readonlyStateFlow = keyguardEnabledInteractor.repository.isKeyguardEnabled;
                KeyguardEnabledInteractor$special$$inlined$filter$1 keyguardEnabledInteractor$special$$inlined$filter$1 = new KeyguardEnabledInteractor$special$$inlined$filter$1(i2);
                keyguardEnabledInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = readonlyStateFlow;
                VarHandle.storeStoreFence();
                SafeFlow safeFlowSample = FlowKt.sample(keyguardEnabledInteractor$special$$inlined$filter$1, keyguardEnabledInteractor.biometricSettingsRepository.isCurrentUserInLockdown, AnonymousClass4.INSTANCE);
                InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor = this.$internalTransitionInteractor;
                Lazy lazy = this.$keyguardDismissTransitionInteractor;
                AnonymousClass5 anonymousClass5 = new AnonymousClass5();
                anonymousClass5.$internalTransitionInteractor = internalKeyguardTransitionInteractor;
                anonymousClass5.$keyguardDismissTransitionInteractor = lazy;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (safeFlowSample.collect(anonymousClass5, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardEnabledAndNotSuppressed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06871 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C06871(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return KeyguardEnabledInteractor.this.isKeyguardEnabledAndNotSuppressed(this);
        }
    }

    public KeyguardEnabledInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, KeyguardRepositoryImpl keyguardRepositoryImpl, BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, SelectedUserInteractor selectedUserInteractor, LockPatternUtils lockPatternUtils, Lazy lazy, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.repository = keyguardRepositoryImpl;
        this.biometricSettingsRepository = biometricSettingsRepositoryImpl;
        this.selectedUserInteractor = selectedUserInteractor;
        this.lockPatternUtils = lockPatternUtils;
        ReadonlyStateFlow readonlyStateFlow = keyguardRepositoryImpl.isKeyguardEnabled;
        this.isKeyguardEnabled = readonlyStateFlow;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = kotlinx.coroutines.flow.FlowKt.onEach(readonlyStateFlow, new KeyguardEnabledInteractor$showKeyguardWhenReenabled$1(2, null));
        KeyguardEnabledInteractor$special$$inlined$filter$1 keyguardEnabledInteractor$special$$inlined$filter$1 = new KeyguardEnabledInteractor$special$$inlined$filter$1(0);
        keyguardEnabledInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        VarHandle.storeStoreFence();
        SafeFlow safeFlowSample = FlowKt.sample(keyguardEnabledInteractor$special$$inlined$filter$1, biometricSettingsRepositoryImpl.isCurrentUserInLockdown, KeyguardEnabledInteractor$showKeyguardWhenReenabled$5.INSTANCE);
        KeyguardEnabledInteractor$special$$inlined$map$1 keyguardEnabledInteractor$special$$inlined$map$1 = new KeyguardEnabledInteractor$special$$inlined$map$1();
        keyguardEnabledInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = safeFlowSample;
        keyguardEnabledInteractor$special$$inlined$map$1.$internalTransitionInteractor$inlined = internalKeyguardTransitionInteractor;
        VarHandle.storeStoreFence();
        this.showKeyguardWhenReenabled = keyguardEnabledInteractor$special$$inlined$map$1;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(internalKeyguardTransitionInteractor, lazy, null), 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object isKeyguardEnabledAndNotSuppressed(kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor.C06871
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardEnabledAndNotSuppressed$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor.C06871) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardEnabledAndNotSuppressed$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardEnabledAndNotSuppressed$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L59
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.ReadonlyStateFlow r6 = r5.isKeyguardEnabled
            kotlinx.coroutines.flow.StateFlow r6 = r6.$$delegate_0
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L62
            r0.label = r3
            com.android.systemui.user.domain.interactor.SelectedUserInteractor r6 = r5.selectedUserInteractor
            int r6 = r6.getSelectedUserId()
            com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardSuppressed$2 r2 = new com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardSuppressed$2
            r4 = 0
            r2.<init>(r5, r6, r4)
            kotlinx.coroutines.CoroutineDispatcher r5 = r5.backgroundDispatcher
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r5, r2, r0)
            if (r6 != r1) goto L59
            return r1
        L59:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            if (r5 != 0) goto L62
            goto L63
        L62:
            r3 = 0
        L63:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor.isKeyguardEnabledAndNotSuppressed(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
