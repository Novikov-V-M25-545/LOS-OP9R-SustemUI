package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import android.app.DreamManager;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.shared.model.CommunalTransitionKeys;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FromDreamingTransitionInteractor extends TransitionInteractor {
    public static final long DEFAULT_DURATION;
    public static final long TO_AOD_DURATION;
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public static final long TO_GONE_DURATION;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_PRIMARY_BOUNCER_DURATION;
    public final CommunalInteractor communalInteractor;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final DreamManager dreamManager;
    public final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    public final CoroutineScope scope;
    public final KeyguardTransitionRepositoryImpl transitionRepository;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor$startToLockscreenOrGlanceableHubTransition$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $openHub;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$openHub = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FromDreamingTransitionInteractor.this.new AnonymousClass1(this.$openHub, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (((TransitionStep) FromDreamingTransitionInteractor.this.transitionInteractor.startedKeyguardTransitionStep.getValue()).to == KeyguardState.DREAMING && ((WakefulnessModel) FromDreamingTransitionInteractor.this.powerInteractor.detailedWakefulness.getValue()).isAwake()) {
                    if (this.$openHub) {
                        FromDreamingTransitionInteractor fromDreamingTransitionInteractor = FromDreamingTransitionInteractor.this;
                        CommunalSceneInteractor.changeScene$default(fromDreamingTransitionInteractor.communalSceneInteractor, CommunalScenes.Communal, "FromDreamingTransitionInteractor", fromDreamingTransitionInteractor.communalSettingsInteractor.repository.getV2FlagEnabled() ? CommunalTransitionKeys.FromOccluded : null, null, 8);
                    } else {
                        FromDreamingTransitionInteractor fromDreamingTransitionInteractor2 = FromDreamingTransitionInteractor.this;
                        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
                        this.label = 1;
                        if (TransitionInteractor.startTransitionTo$default(fromDreamingTransitionInteractor2, keyguardState, null, null, "Dream has ended and device is awake", this, 6) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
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

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(500, durationUnit);
        DEFAULT_DURATION = duration;
        TO_GLANCEABLE_HUB_DURATION = DurationKt.toDuration(1, DurationUnit.SECONDS);
        TO_LOCKSCREEN_DURATION = DurationKt.toDuration(1167, durationUnit);
        TO_AOD_DURATION = DurationKt.toDuration(300, durationUnit);
        TO_GONE_DURATION = duration;
        TO_PRIMARY_BOUNCER_DURATION = duration;
    }

    public FromDreamingTransitionInteractor(KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, KeyguardInteractor keyguardInteractor, CommunalInteractor communalInteractor, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, PowerInteractor powerInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, DreamManager dreamManager) {
        super(KeyguardState.DREAMING, keyguardTransitionInteractor, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepositoryImpl;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.communalInteractor = communalInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.dreamManager = dreamManager;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        valueAnimator.setDuration(Duration.m2659getInWholeMillisecondsimpl(iOrdinal != 6 ? iOrdinal != 7 ? DEFAULT_DURATION : TO_GLANCEABLE_HUB_DURATION : TO_LOCKSCREEN_DURATION));
        return valueAnimator;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final InternalKeyguardTransitionInteractor getInternalTransitionInteractor() {
        return this.internalTransitionInteractor;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final KeyguardTransitionRepositoryImpl getTransitionRepository() {
        return this.transitionRepository;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, "FromDreamingTransitionInteractor#listenForDreamingToAlternateBouncer", null, null, new FromDreamingTransitionInteractor$listenForDreamingToAlternateBouncer$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDreamingTransitionInteractor$listenForDreamingToOccludedOrGoneOrLockscreen$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDreamingTransitionInteractor$listenForDreamingToGoneFromBiometricUnlock$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDreamingTransitionInteractor$listenForDreamingToAodOrDozing$1(this, null), 7);
        listenForTransitionToCamera(this.scope, this.keyguardInteractor);
        CommunalSettingsInteractor communalSettingsInteractor = this.communalSettingsInteractor;
        if (!communalSettingsInteractor.repository.getV2FlagEnabled() && communalSettingsInteractor.isCommunalFlagEnabled()) {
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDreamingTransitionInteractor$listenForDreamingToGlanceableHubFromPowerButton$1(this, null), 7);
        }
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDreamingTransitionInteractor$listenForDreamingToPrimaryBouncer$1(this, null), 7);
    }

    public final void startToLockscreenOrGlanceableHubTransition(boolean z) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(z, null), 7);
    }
}
