package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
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
public final class FromPrimaryBouncerTransitionInteractor extends TransitionInteractor {
    public static final long DEFAULT_DURATION;
    public static final long TO_AOD_DURATION;
    public static final long TO_DOZING_DURATION;
    public static final long TO_DREAMING_DURATION;
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public static final long TO_GONE_DURATION;
    public static final long TO_GONE_SHORT_DURATION;
    public static final float TO_GONE_SURFACE_BEHIND_VISIBLE_THRESHOLD;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    public final KeyguardSecurityModel keyguardSecurityModel;
    public final CoroutineScope scope;
    public final SelectedUserInteractor selectedUserInteractor;
    public final Flow surfaceBehindVisibility;
    public final KeyguardTransitionRepositoryImpl transitionRepository;

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(300, durationUnit);
        DEFAULT_DURATION = duration;
        TO_AOD_DURATION = duration;
        TO_DOZING_DURATION = duration;
        TO_GONE_DURATION = DurationKt.toDuration(500, durationUnit);
        TO_GONE_SHORT_DURATION = DurationKt.toDuration(200, durationUnit);
        TO_LOCKSCREEN_DURATION = DurationKt.toDuration(450, durationUnit);
        TO_OCCLUDED_DURATION = DurationKt.toDuration(550, durationUnit);
        TO_GLANCEABLE_HUB_DURATION = duration;
        TO_GONE_SURFACE_BEHIND_VISIBLE_THRESHOLD = 0.1f;
        TO_DREAMING_DURATION = duration;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FromPrimaryBouncerTransitionInteractor(KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, KeyguardInteractor keyguardInteractor, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, KeyguardSecurityModel keyguardSecurityModel, SelectedUserInteractor selectedUserInteractor, PowerInteractor powerInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor) {
        KeyguardState keyguardState = KeyguardState.PRIMARY_BOUNCER;
        super(keyguardState, keyguardTransitionInteractor, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepositoryImpl;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.communalSceneInteractor = communalSceneInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.keyguardSecurityModel = keyguardSecurityModel;
        this.selectedUserInteractor = selectedUserInteractor;
        Edge.Companion companion = Edge.Companion;
        Edge.StateToState stateToState = new Edge.StateToState(keyguardState, KeyguardState.GONE);
        keyguardTransitionInteractor.getClass();
        Flow flowTransition = keyguardTransitionInteractor.transition(stateToState);
        FromPrimaryBouncerTransitionInteractor$special$$inlined$map$1 fromPrimaryBouncerTransitionInteractor$special$$inlined$map$1 = new FromPrimaryBouncerTransitionInteractor$special$$inlined$map$1(0);
        fromPrimaryBouncerTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        this.surfaceBehindVisibility = FlowKt.distinctUntilChanged(FlowKt.onStart(fromPrimaryBouncerTransitionInteractor$special$$inlined$map$1, new FromPrimaryBouncerTransitionInteractor$surfaceBehindVisibility$2(2, null)));
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        valueAnimator.setDuration(Duration.m2659getInWholeMillisecondsimpl(iOrdinal != 1 ? iOrdinal != 3 ? iOrdinal != 10 ? iOrdinal != 6 ? iOrdinal != 7 ? iOrdinal != 8 ? DEFAULT_DURATION : TO_GONE_DURATION : TO_GLANCEABLE_HUB_DURATION : TO_LOCKSCREEN_DURATION : TO_OCCLUDED_DURATION : TO_AOD_DURATION : TO_DOZING_DURATION));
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
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerNotShowing$2(this, null), 7);
        listenForTransitionToCamera(this.scope, this.keyguardInteractor);
    }
}
