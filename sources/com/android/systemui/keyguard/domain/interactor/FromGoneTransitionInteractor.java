package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FromGoneTransitionInteractor extends TransitionInteractor {
    public static final long DEFAULT_DURATION;
    public static final long TO_AOD_DURATION;
    public static final long TO_DOZING_DURATION;
    public static final long TO_DREAMING_DURATION;
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    public final KeyguardShowWhileAwakeInteractor keyguardShowWhileAwakeInteractor;
    public final CoroutineScope scope;
    public final KeyguardTransitionRepositoryImpl transitionRepository;

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(500, durationUnit);
        DEFAULT_DURATION = duration;
        TO_AOD_DURATION = DurationKt.toDuration(1300, durationUnit);
        TO_DOZING_DURATION = DurationKt.toDuration(933, durationUnit);
        TO_DREAMING_DURATION = DurationKt.toDuration(933, durationUnit);
        TO_LOCKSCREEN_DURATION = duration;
        TO_GLANCEABLE_HUB_DURATION = duration;
        TO_OCCLUDED_DURATION = DurationKt.toDuration(100, durationUnit);
    }

    public FromGoneTransitionInteractor(KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor, CommunalSceneInteractor communalSceneInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, KeyguardShowWhileAwakeInteractor keyguardShowWhileAwakeInteractor) {
        super(KeyguardState.GONE, keyguardTransitionInteractor, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepositoryImpl;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.communalSceneInteractor = communalSceneInteractor;
        this.keyguardShowWhileAwakeInteractor = keyguardShowWhileAwakeInteractor;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        valueAnimator.setDuration(Duration.m2659getInWholeMillisecondsimpl(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 6 ? iOrdinal != 7 ? iOrdinal != 10 ? DEFAULT_DURATION : TO_OCCLUDED_DURATION : TO_GLANCEABLE_HUB_DURATION : TO_LOCKSCREEN_DURATION : TO_AOD_DURATION : TO_DREAMING_DURATION : TO_DOZING_DURATION));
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
        CoroutineTracingKt.launchTraced$default(this.scope, "FromGoneTransitionInteractor#listenForGoneToAodOrDozing", null, null, new FromGoneTransitionInteractor$listenForGoneToAodOrDozing$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromGoneTransitionInteractor#listenForGoneToDreaming", null, null, new FromGoneTransitionInteractor$listenForGoneToDreaming$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromGoneTransitionInteractor#listenForGoneToLockscreenOrHubOrOccluded", null, null, new FromGoneTransitionInteractor$listenForGoneToLockscreenOrHubOrOccluded$2(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromGoneTransitionInteractor#listenForGoneToOccluded", null, null, new FromGoneTransitionInteractor$listenForGoneToOccluded$1(this, null), 6);
    }
}
