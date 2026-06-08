package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FromGlanceableHubTransitionInteractor extends TransitionInteractor {
    public static final long DEFAULT_DURATION;
    public static final long TO_AOD_DURATION;
    public static final long TO_BOUNCER_DURATION;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    public CommunalSceneInteractor communalSceneInteractor;
    public CommunalSettingsInteractor communalSettingsInteractor;
    public InternalKeyguardTransitionInteractor internalTransitionInteractor;
    public CoroutineScope scope;
    public KeyguardTransitionRepositoryImpl transitionRepository;

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        DEFAULT_DURATION = DurationKt.toDuration(400, durationUnit);
        TO_LOCKSCREEN_DURATION = DurationKt.toDuration(1, DurationUnit.SECONDS);
        TO_BOUNCER_DURATION = DurationKt.toDuration(400, durationUnit);
        TO_OCCLUDED_DURATION = DurationKt.toDuration(450, durationUnit);
        TO_AOD_DURATION = DurationKt.toDuration(500, durationUnit);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        long j = TO_BOUNCER_DURATION;
        if (iOrdinal != 4 && iOrdinal != 5) {
            j = iOrdinal != 6 ? iOrdinal != 10 ? DEFAULT_DURATION : TO_OCCLUDED_DURATION : TO_LOCKSCREEN_DURATION;
        }
        valueAnimator.setDuration(Duration.m2659getInWholeMillisecondsimpl(j));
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
        CommunalSettingsInteractor communalSettingsInteractor = this.communalSettingsInteractor;
        if (communalSettingsInteractor.isCommunalFlagEnabled()) {
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromGlanceableHubTransitionInteractor$listenForHubToAodOrDozing$1(this, null), 7);
            CoroutineTracingKt.launchTraced$default(this.scope, "FromGlanceableHubTransitionInteractor#listenForHubToPrimaryBouncer", null, null, new FromGlanceableHubTransitionInteractor$listenForHubToPrimaryBouncer$1(this, null), 6);
            CoroutineTracingKt.launchTraced$default(this.scope, "FromGlanceableHubTransitionInteractor#listenForHubToAlternateBouncer", null, null, new FromGlanceableHubTransitionInteractor$listenForHubToAlternateBouncer$1(this, null), 6);
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromGlanceableHubTransitionInteractor$listenForHubToOccluded$2(this, null), 7);
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromGlanceableHubTransitionInteractor$listenForHubToGone$1(this, null), 7);
            if (communalSettingsInteractor.repository.getV2FlagEnabled()) {
                CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromGlanceableHubTransitionInteractor$listenForHubToDreaming$1(this, null), 7);
            }
        }
    }
}
