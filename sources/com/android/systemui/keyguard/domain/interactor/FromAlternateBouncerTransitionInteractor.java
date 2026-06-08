package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FromAlternateBouncerTransitionInteractor extends TransitionInteractor {
    public static final long TO_AOD_DURATION;
    public static final long TO_DOZING_DURATION;
    public static final long TO_DREAMING_DURATION;
    public static final long TO_GONE_DURATION;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    public static final long TO_PRIMARY_BOUNCER_DURATION;
    public static final long TRANSITION_DURATION_MS;
    public final CommunalInteractor communalInteractor;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    public final PrimaryBouncerInteractor primaryBouncerInteractor;
    public final CoroutineScope scope;
    public final Flow surfaceBehindVisibility;
    public final KeyguardTransitionRepositoryImpl transitionRepository;

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(300, durationUnit);
        TRANSITION_DURATION_MS = duration;
        TO_AOD_DURATION = duration;
        TO_DOZING_DURATION = duration;
        TO_GONE_DURATION = DurationKt.toDuration(500, durationUnit);
        TO_LOCKSCREEN_DURATION = DurationKt.toDuration(300, durationUnit);
        TO_OCCLUDED_DURATION = duration;
        TO_PRIMARY_BOUNCER_DURATION = duration;
        TO_DREAMING_DURATION = duration;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FromAlternateBouncerTransitionInteractor(KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, KeyguardInteractor keyguardInteractor, CommunalInteractor communalInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalSceneInteractor communalSceneInteractor, PowerInteractor powerInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, PrimaryBouncerInteractor primaryBouncerInteractor) {
        KeyguardState keyguardState = KeyguardState.ALTERNATE_BOUNCER;
        super(keyguardState, keyguardTransitionInteractor, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepositoryImpl;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.communalInteractor = communalInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        Edge.Companion companion = Edge.Companion;
        Edge.Companion.m2319create((ContentKey) Scenes.Gone, keyguardState);
        Edge.StateToState stateToState = new Edge.StateToState(keyguardState, KeyguardState.GONE);
        keyguardTransitionInteractor.getClass();
        Flow flowTransition = keyguardTransitionInteractor.transition(stateToState);
        FromAlternateBouncerTransitionInteractor$special$$inlined$map$1 fromAlternateBouncerTransitionInteractor$special$$inlined$map$1 = new FromAlternateBouncerTransitionInteractor$special$$inlined$map$1(0);
        fromAlternateBouncerTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        this.surfaceBehindVisibility = FlowKt.distinctUntilChanged(FlowKt.onStart(fromAlternateBouncerTransitionInteractor$special$$inlined$map$1, new FromAlternateBouncerTransitionInteractor$surfaceBehindVisibility$2(2, null)));
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        valueAnimator.setDuration(Duration.m2659getInWholeMillisecondsimpl(iOrdinal != 1 ? iOrdinal != 3 ? iOrdinal != 8 ? iOrdinal != 10 ? iOrdinal != 5 ? iOrdinal != 6 ? TRANSITION_DURATION_MS : TO_LOCKSCREEN_DURATION : TO_PRIMARY_BOUNCER_DURATION : TO_OCCLUDED_DURATION : TO_GONE_DURATION : TO_AOD_DURATION : TO_DOZING_DURATION));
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
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToGone$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToLockscreenHubAodOrDozing$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToPrimaryBouncer$1(this, null), 7);
        listenForTransitionToCamera(this.scope, this.keyguardInteractor);
    }
}
