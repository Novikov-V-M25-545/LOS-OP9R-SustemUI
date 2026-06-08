package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.data.repository.ShadeRepository;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FromLockscreenTransitionInteractor extends TransitionInteractor {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long DEFAULT_DURATION;
    public static final long TO_AOD_DURATION;
    public static final long TO_AOD_FOLD_DURATION;
    public static final long TO_DOZING_DURATION;
    public static final long TO_DREAMING_DURATION;
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public static final long TO_GONE_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    public static final long TO_PRIMARY_BOUNCER_DURATION;
    public final CoroutineScope applicationScope;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    public final CoroutineScope scope;
    public final ShadeRepository shadeRepository;
    public final Flow surfaceBehindVisibility;
    public final SwipeToDismissInteractor swipeToDismissInteractor;
    public final KeyguardTransitionRepositoryImpl transitionRepository;

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(400, durationUnit);
        DEFAULT_DURATION = duration;
        TO_DOZING_DURATION = DurationKt.toDuration(500, durationUnit);
        TO_DREAMING_DURATION = DurationKt.toDuration(933, durationUnit);
        TO_OCCLUDED_DURATION = DurationKt.toDuration(550, durationUnit);
        TO_AOD_DURATION = DurationKt.toDuration(500, durationUnit);
        TO_AOD_FOLD_DURATION = DurationKt.toDuration(1100, durationUnit);
        TO_PRIMARY_BOUNCER_DURATION = duration;
        TO_GONE_DURATION = DurationKt.toDuration(633, durationUnit);
        TO_GLANCEABLE_HUB_DURATION = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FromLockscreenTransitionInteractor(KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, KeyguardInteractor keyguardInteractor, ShadeRepository shadeRepository, PowerInteractor powerInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalSceneInteractor communalSceneInteractor, SwipeToDismissInteractor swipeToDismissInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor) {
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        super(keyguardState, keyguardTransitionInteractor, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepositoryImpl;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.applicationScope = coroutineScope2;
        this.shadeRepository = shadeRepository;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.swipeToDismissInteractor = swipeToDismissInteractor;
        Edge.Companion companion = Edge.Companion;
        Edge.Companion.m2319create((ContentKey) Scenes.Gone, keyguardState);
        Edge.StateToState stateToState = new Edge.StateToState(keyguardState, KeyguardState.GONE);
        keyguardTransitionInteractor.getClass();
        Flow flowTransition = keyguardTransitionInteractor.transition(stateToState);
        FromLockscreenTransitionInteractor$special$$inlined$map$1 fromLockscreenTransitionInteractor$special$$inlined$map$1 = new FromLockscreenTransitionInteractor$special$$inlined$map$1();
        fromLockscreenTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        this.surfaceBehindVisibility = FlowKt.distinctUntilChanged(FlowKt.onStart(fromLockscreenTransitionInteractor$special$$inlined$map$1, new FromLockscreenTransitionInteractor$surfaceBehindVisibility$2(2, null)));
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        long jM2662plusLRDsOJo;
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        if (iOrdinal == 1) {
            jM2662plusLRDsOJo = TO_DOZING_DURATION;
        } else if (iOrdinal != 2) {
            jM2662plusLRDsOJo = iOrdinal != 3 ? iOrdinal != 7 ? iOrdinal != 10 ? DEFAULT_DURATION : TO_OCCLUDED_DURATION : TO_GLANCEABLE_HUB_DURATION : ((WakefulnessModel) this.powerInteractor.detailedWakefulness.getValue()).lastSleepReason == WakeSleepReason.FOLD ? TO_AOD_FOLD_DURATION : TO_AOD_DURATION;
        } else {
            int i = Duration.$r8$clinit;
            jM2662plusLRDsOJo = Duration.m2662plusLRDsOJo(TO_DREAMING_DURATION, DurationKt.toDuration(100, DurationUnit.MILLISECONDS));
        }
        valueAnimator.setDuration(Duration.m2659getInWholeMillisecondsimpl(jM2662plusLRDsOJo));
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
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToGone", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToGone$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToOccludedOrDreaming", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToOccludedOrDreaming$2(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToOccludedOrDreamingFailSafe", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToOccludedOrDreaming$3(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToAodOrDozing", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToAodOrDozing$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToPrimaryBouncer", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncer$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToDreaming", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToDreaming$1(this, ArraysKt.toSet(new KeyguardState[]{KeyguardState.AOD, KeyguardState.DOZING}), null), 6);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "FromLockscreenTransitionInteractor#listenForLockscreenToPrimaryBouncerDragging", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$1(this, ref$ObjectRef, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$2(this, ref$ObjectRef, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToAlternateBouncer", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToAlternateBouncer$1(this, null), 6);
        listenForTransitionToCamera(this.scope, this.keyguardInteractor);
        if (this.communalSettingsInteractor.repository.getV2FlagEnabled()) {
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToGlanceableHubV2$1(this, null), 7);
        }
    }
}
