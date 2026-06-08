package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda4;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBypassInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.PulseExpansionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.minmode.MinModeManagerImpl;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.ui.viewmodel.NotificationShadeWindowModel;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationsKeyguardInteractor;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.AODPromotedNotificationInteractor;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.util.ui.AnimatedValue;
import com.android.systemui.util.ui.AnimatedValueKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardRootViewModel extends FlowDumperImpl {
    public final Flow alphaOnShadeExpansion;
    public final AlternateBouncerToAodTransitionViewModel alternateBouncerToAodTransitionViewModel;
    public final AlternateBouncerToDozingTransitionViewModel alternateBouncerToDozingTransitionViewModel;
    public final AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel;
    public final AlternateBouncerToLockscreenTransitionViewModel alternateBouncerToLockscreenTransitionViewModel;
    public final AlternateBouncerToOccludedTransitionViewModel alternateBouncerToOccludedTransitionViewModel;
    public final AlternateBouncerToPrimaryBouncerTransitionViewModel alternateBouncerToPrimaryBouncerTransitionViewModel;
    public final AodBurnInViewModel aodBurnInViewModel;
    public final AodToGlanceableHubTransitionViewModel aodToGlanceableHubTransitionViewModel;
    public final AodToGoneTransitionViewModel aodToGoneTransitionViewModel;
    public final AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel;
    public final AodToOccludedTransitionViewModel aodToOccludedTransitionViewModel;
    public final AodToPrimaryBouncerTransitionViewModel aodToPrimaryBouncerTransitionViewModel;
    public final SafeFlow burnInLayerVisibility;
    public final DeviceEntryBypassInteractor deviceEntryBypassInteractor;
    public final DozeParameters dozeParameters;
    public final DozingToDreamingTransitionViewModel dozingToDreamingTransitionViewModel;
    public final DozingToGoneTransitionViewModel dozingToGoneTransitionViewModel;
    public final DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel;
    public final DozingToOccludedTransitionViewModel dozingToOccludedTransitionViewModel;
    public final DozingToPrimaryBouncerTransitionViewModel dozingToPrimaryBouncerTransitionViewModel;
    public final DreamingToAodTransitionViewModel dreamingToAodTransitionViewModel;
    public final DreamingToGoneTransitionViewModel dreamingToGoneTransitionViewModel;
    public final DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel;
    public final GlanceableHubToAodTransitionViewModel glanceableHubToAodTransitionViewModel;
    public final GlanceableHubToDozingTransitionViewModel glanceableHubToDozingTransitionViewModel;
    public final GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel;
    public final SafeFlow goneToAodTransition;
    public final GoneToAodTransitionViewModel goneToAodTransitionViewModel;
    public final GoneToDozingTransitionViewModel goneToDozingTransitionViewModel;
    public final GoneToDreamingTransitionViewModel goneToDreamingTransitionViewModel;
    public final GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel;
    public final Flow hideKeyguard;
    public final StateFlow isAodPromotedNotifVisible;
    public final ReadonlyStateFlow isNotifIconContainerVisible;
    public final KeyguardInteractor keyguardInteractor;
    public final SafeFlow lastRootViewTapPosition;
    public final LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel;
    public final LockscreenToDozingTransitionViewModel lockscreenToDozingTransitionViewModel;
    public final LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel;
    public final LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel;
    public final LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel;
    public final LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel;
    public final LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel;
    public final ChannelLimitedFlowMerge nonAuthUIAlpha;
    public final NotificationsKeyguardInteractor notificationsKeyguardInteractor;
    public final OccludedToAlternateBouncerTransitionViewModel occludedToAlternateBouncerTransitionViewModel;
    public final OccludedToAodTransitionViewModel occludedToAodTransitionViewModel;
    public final OccludedToDozingTransitionViewModel occludedToDozingTransitionViewModel;
    public final OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel;
    public final OccludedToPrimaryBouncerTransitionViewModel occludedToPrimaryBouncerTransitionViewModel;
    public final OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel;
    public final PrimaryBouncerToAodTransitionViewModel primaryBouncerToAodTransitionViewModel;
    public final PrimaryBouncerToDozingTransitionViewModel primaryBouncerToDozingTransitionViewModel;
    public final PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel;
    public final PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel;
    public final PulseExpansionInteractor pulseExpansionInteractor;
    public final SafeFlow scale;
    public final SafeFlow scaleFromZoomOut;
    public final ScreenOffAnimationController screenOffAnimationController;
    public final SafeFlow topClippingBounds;
    public final SafeFlow translationX;
    public final SafeFlow translationY;
    public final SafeFlow zoomOutFromGlanceableHub;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$alpha$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Float f = new Float(0.0f);
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(f, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$alpha$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ float F$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            float fFloatValue = ((Number) obj2).floatValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.F$0 = fFloatValue;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            float f = this.F$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (z) {
                f = 0.0f;
            }
            return new Float(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardRootViewModel(CoroutineScope coroutineScope, DeviceEntryBypassInteractor deviceEntryBypassInteractor, DozeParameters dozeParameters, KeyguardInteractor keyguardInteractor, CommunalInteractor communalInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, NotificationsKeyguardInteractor notificationsKeyguardInteractor, PulseExpansionInteractor pulseExpansionInteractor, NotificationShadeWindowModel notificationShadeWindowModel, AODPromotedNotificationInteractor aODPromotedNotificationInteractor, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, AlternateBouncerToAodTransitionViewModel alternateBouncerToAodTransitionViewModel, AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel, AlternateBouncerToLockscreenTransitionViewModel alternateBouncerToLockscreenTransitionViewModel, AlternateBouncerToOccludedTransitionViewModel alternateBouncerToOccludedTransitionViewModel, AlternateBouncerToPrimaryBouncerTransitionViewModel alternateBouncerToPrimaryBouncerTransitionViewModel, AodToGoneTransitionViewModel aodToGoneTransitionViewModel, AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel, AodToOccludedTransitionViewModel aodToOccludedTransitionViewModel, AodToPrimaryBouncerTransitionViewModel aodToPrimaryBouncerTransitionViewModel, AodToGlanceableHubTransitionViewModel aodToGlanceableHubTransitionViewModel, DozingToDreamingTransitionViewModel dozingToDreamingTransitionViewModel, DozingToGoneTransitionViewModel dozingToGoneTransitionViewModel, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel, DozingToOccludedTransitionViewModel dozingToOccludedTransitionViewModel, DozingToPrimaryBouncerTransitionViewModel dozingToPrimaryBouncerTransitionViewModel, DreamingToAodTransitionViewModel dreamingToAodTransitionViewModel, DreamingToGoneTransitionViewModel dreamingToGoneTransitionViewModel, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel, GlanceableHubToAodTransitionViewModel glanceableHubToAodTransitionViewModel, GoneToAodTransitionViewModel goneToAodTransitionViewModel, GoneToDozingTransitionViewModel goneToDozingTransitionViewModel, GoneToDreamingTransitionViewModel goneToDreamingTransitionViewModel, GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel, LockscreenToDozingTransitionViewModel lockscreenToDozingTransitionViewModel, LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel, LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel, LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel, LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel, LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel, OccludedToAlternateBouncerTransitionViewModel occludedToAlternateBouncerTransitionViewModel, OccludedToAodTransitionViewModel occludedToAodTransitionViewModel, OccludedToDozingTransitionViewModel occludedToDozingTransitionViewModel, OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel, OccludedToPrimaryBouncerTransitionViewModel occludedToPrimaryBouncerTransitionViewModel, OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel, PrimaryBouncerToAodTransitionViewModel primaryBouncerToAodTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel, PrimaryBouncerToDozingTransitionViewModel primaryBouncerToDozingTransitionViewModel, AlternateBouncerToDozingTransitionViewModel alternateBouncerToDozingTransitionViewModel, GlanceableHubToDozingTransitionViewModel glanceableHubToDozingTransitionViewModel, ScreenOffAnimationController screenOffAnimationController, AodBurnInViewModel aodBurnInViewModel, ShadeInteractor shadeInteractor, DumpManager dumpManager, Optional optional) {
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf;
        super(dumpManager);
        StateFlowImpl stateFlowImpl = notificationsKeyguardInteractor.areNotificationsFullyHidden;
        this.deviceEntryBypassInteractor = deviceEntryBypassInteractor;
        this.dozeParameters = dozeParameters;
        this.keyguardInteractor = keyguardInteractor;
        this.notificationsKeyguardInteractor = notificationsKeyguardInteractor;
        this.pulseExpansionInteractor = pulseExpansionInteractor;
        this.alternateBouncerToAodTransitionViewModel = alternateBouncerToAodTransitionViewModel;
        this.alternateBouncerToGoneTransitionViewModel = alternateBouncerToGoneTransitionViewModel;
        this.alternateBouncerToLockscreenTransitionViewModel = alternateBouncerToLockscreenTransitionViewModel;
        this.alternateBouncerToOccludedTransitionViewModel = alternateBouncerToOccludedTransitionViewModel;
        this.alternateBouncerToPrimaryBouncerTransitionViewModel = alternateBouncerToPrimaryBouncerTransitionViewModel;
        this.aodToGoneTransitionViewModel = aodToGoneTransitionViewModel;
        this.aodToLockscreenTransitionViewModel = aodToLockscreenTransitionViewModel;
        this.aodToOccludedTransitionViewModel = aodToOccludedTransitionViewModel;
        this.aodToPrimaryBouncerTransitionViewModel = aodToPrimaryBouncerTransitionViewModel;
        this.aodToGlanceableHubTransitionViewModel = aodToGlanceableHubTransitionViewModel;
        this.dozingToDreamingTransitionViewModel = dozingToDreamingTransitionViewModel;
        this.dozingToGoneTransitionViewModel = dozingToGoneTransitionViewModel;
        this.dozingToLockscreenTransitionViewModel = dozingToLockscreenTransitionViewModel;
        this.dozingToOccludedTransitionViewModel = dozingToOccludedTransitionViewModel;
        this.dozingToPrimaryBouncerTransitionViewModel = dozingToPrimaryBouncerTransitionViewModel;
        this.dreamingToAodTransitionViewModel = dreamingToAodTransitionViewModel;
        this.dreamingToGoneTransitionViewModel = dreamingToGoneTransitionViewModel;
        this.dreamingToLockscreenTransitionViewModel = dreamingToLockscreenTransitionViewModel;
        this.glanceableHubToLockscreenTransitionViewModel = glanceableHubToLockscreenTransitionViewModel;
        this.glanceableHubToAodTransitionViewModel = glanceableHubToAodTransitionViewModel;
        this.goneToAodTransitionViewModel = goneToAodTransitionViewModel;
        this.goneToDozingTransitionViewModel = goneToDozingTransitionViewModel;
        this.goneToDreamingTransitionViewModel = goneToDreamingTransitionViewModel;
        this.goneToLockscreenTransitionViewModel = goneToLockscreenTransitionViewModel;
        this.lockscreenToAodTransitionViewModel = lockscreenToAodTransitionViewModel;
        this.lockscreenToDozingTransitionViewModel = lockscreenToDozingTransitionViewModel;
        this.lockscreenToDreamingTransitionViewModel = lockscreenToDreamingTransitionViewModel;
        this.lockscreenToGlanceableHubTransitionViewModel = lockscreenToGlanceableHubTransitionViewModel;
        this.lockscreenToGoneTransitionViewModel = lockscreenToGoneTransitionViewModel;
        this.lockscreenToOccludedTransitionViewModel = lockscreenToOccludedTransitionViewModel;
        this.lockscreenToPrimaryBouncerTransitionViewModel = lockscreenToPrimaryBouncerTransitionViewModel;
        this.occludedToAlternateBouncerTransitionViewModel = occludedToAlternateBouncerTransitionViewModel;
        this.occludedToAodTransitionViewModel = occludedToAodTransitionViewModel;
        this.occludedToDozingTransitionViewModel = occludedToDozingTransitionViewModel;
        this.occludedToLockscreenTransitionViewModel = occludedToLockscreenTransitionViewModel;
        this.occludedToPrimaryBouncerTransitionViewModel = occludedToPrimaryBouncerTransitionViewModel;
        this.offToLockscreenTransitionViewModel = offToLockscreenTransitionViewModel;
        this.primaryBouncerToAodTransitionViewModel = primaryBouncerToAodTransitionViewModel;
        this.primaryBouncerToGoneTransitionViewModel = primaryBouncerToGoneTransitionViewModel;
        this.primaryBouncerToLockscreenTransitionViewModel = primaryBouncerToLockscreenTransitionViewModel;
        this.primaryBouncerToDozingTransitionViewModel = primaryBouncerToDozingTransitionViewModel;
        this.alternateBouncerToDozingTransitionViewModel = alternateBouncerToDozingTransitionViewModel;
        this.glanceableHubToDozingTransitionViewModel = glanceableHubToDozingTransitionViewModel;
        this.screenOffAnimationController = screenOffAnimationController;
        this.aodBurnInViewModel = aodBurnInViewModel;
        StateFlow stateFlow = keyguardTransitionInteractor.startedKeyguardTransitionStep;
        int i = 2;
        KeyguardRootViewModel$special$$inlined$map$11 keyguardRootViewModel$special$$inlined$map$11 = new KeyguardRootViewModel$special$$inlined$map$11(i);
        keyguardRootViewModel$special$$inlined$map$11.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$2 = new KeyguardRootViewModel$special$$inlined$map$2(i);
        keyguardRootViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = keyguardRootViewModel$special$$inlined$map$11;
        VarHandle.storeStoreFence();
        this.burnInLayerVisibility = (SafeFlow) dumpWhileCollecting(keyguardRootViewModel$special$$inlined$map$2, "burnInLayerVisibility");
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.AOD;
        Edge.Companion.create((ContentKey) sceneKey, keyguardState);
        KeyguardState keyguardState2 = KeyguardState.GONE;
        SafeFlow safeFlow = (SafeFlow) dumpWhileCollecting(keyguardTransitionInteractor.transition(new Edge.StateToState(keyguardState2, keyguardState)), "goneToAodTransition");
        this.goneToAodTransition = safeFlow;
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$22 = new KeyguardRootViewModel$special$$inlined$map$2(0);
        keyguardRootViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = safeFlow;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.onStart(keyguardRootViewModel$special$$inlined$map$22, new KeyguardRootViewModel$goneToAodTransitionRunning$2(2, null)));
        KeyguardState keyguardState3 = KeyguardState.LOCKSCREEN;
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(keyguardState3);
        KeyguardRootViewModel$special$$inlined$map$3 keyguardRootViewModel$special$$inlined$map$3 = new KeyguardRootViewModel$special$$inlined$map$3(0);
        keyguardRootViewModel$special$$inlined$map$3.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.flowCombine(keyguardRootViewModel$special$$inlined$map$3, keyguardTransitionInteractor.isInTransition(Edge.Companion.create$default(null, keyguardState3, 1), null), new KeyguardRootViewModel$isOnOrGoingToLockscreen$2(3, null)));
        Flow flowIsInTransition = keyguardTransitionInteractor.isInTransition(Edge.Companion.create((ContentKey) Overlays.Bouncer, keyguardState3), new Edge.StateToState(KeyguardState.PRIMARY_BOUNCER, keyguardState3));
        ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) shadeInteractor;
        this.alphaOnShadeExpansion = FlowKt.distinctUntilChanged(FlowKt.combineTransform(flowIsInTransition, flowDistinctUntilChanged2, shadeInteractorImpl.baseShadeInteractor.getQsExpansion(), shadeInteractorImpl.baseShadeInteractor.getShadeExpansion(), new KeyguardRootViewModel$alphaOnShadeExpansion$1(null)));
        if (optional.isPresent()) {
            ((MinModeManagerImpl) optional.get()).getClass();
            flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf = FlowKt.flowOf(Boolean.FALSE);
        } else {
            flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf = FlowKt.flowOf(Boolean.FALSE);
        }
        Flow flow = notificationShadeWindowModel.isKeyguardOccluded;
        ReadonlyStateFlow readonlyStateFlow = communalInteractor.isIdleOnCommunal;
        MutableSharedFlow transitionValueFlow2 = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.OFF);
        KeyguardRootViewModel$special$$inlined$map$4 keyguardRootViewModel$special$$inlined$map$4 = new KeyguardRootViewModel$special$$inlined$map$4(0);
        keyguardRootViewModel$special$$inlined$map$4.$this_unsafeTransform$inlined = transitionValueFlow2;
        keyguardRootViewModel$special$$inlined$map$4.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(keyguardRootViewModel$special$$inlined$map$4, new KeyguardRootViewModel$hideKeyguard$2(2, null));
        MutableSharedFlow transitionValueFlow3 = keyguardTransitionInteractor.getTransitionValueFlow(keyguardState2);
        KeyguardRootViewModel$special$$inlined$map$3 keyguardRootViewModel$special$$inlined$map$32 = new KeyguardRootViewModel$special$$inlined$map$3(2);
        keyguardRootViewModel$special$$inlined$map$32.$this_unsafeTransform$inlined = transitionValueFlow3;
        VarHandle.storeStoreFence();
        this.hideKeyguard = BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf, flow, readonlyStateFlow, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, FlowKt.onStart(keyguardRootViewModel$special$$inlined$map$32, new KeyguardRootViewModel$hideKeyguard$4(2, null))}));
        Flow flowDumpWhileCollecting = dumpWhileCollecting(FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(communalInteractor.isCommunalVisible, new KeyguardRootViewModel$zoomOutFromGlanceableHub$1(this, null))), "zoomOutFromGlanceableHub");
        this.zoomOutFromGlanceableHub = (SafeFlow) flowDumpWhileCollecting;
        this.lastRootViewTapPosition = (SafeFlow) dumpWhileCollecting(keyguardInteractor.lastRootViewTapPosition, "lastRootViewTapPosition");
        this.topClippingBounds = (SafeFlow) dumpWhileCollecting(FlowKt.flowCombine((Flow) keyguardInteractor.topClippingBounds$delegate.getValue(), shadeInteractorImpl.isShadeAnyExpanded, new KeyguardRootViewModel$topClippingBounds$1(3, null)), "topClippingBounds");
        this.nonAuthUIAlpha = FlowKt.merge(alternateBouncerToDozingTransitionViewModel.nonAuthUIAlpha, glanceableHubToDozingTransitionViewModel.nonAuthUIAlpha, goneToDozingTransitionViewModel.nonAuthUIAlpha, lockscreenToDozingTransitionViewModel.nonAuthUIAlpha, occludedToDozingTransitionViewModel.nonAuthUIAlpha, primaryBouncerToDozingTransitionViewModel.nonAuthUIAlpha, dozingToDreamingTransitionViewModel.nonAuthUIAlpha, dozingToGoneTransitionViewModel.nonAuthUIAlpha, dozingToLockscreenTransitionViewModel.nonAuthUIAlpha, dozingToOccludedTransitionViewModel.nonAuthUIAlpha, dozingToPrimaryBouncerTransitionViewModel.nonAuthUIAlpha);
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(keyguardInteractor.zoomOut, flowDumpWhileCollecting);
        int i2 = 0;
        KeyguardRootViewModel$special$$inlined$map$6 keyguardRootViewModel$special$$inlined$map$6 = new KeyguardRootViewModel$special$$inlined$map$6(i2);
        keyguardRootViewModel$special$$inlined$map$6.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        VarHandle.storeStoreFence();
        this.scaleFromZoomOut = (SafeFlow) dumpWhileCollecting(keyguardRootViewModel$special$$inlined$map$6, "scaleFromZoomOut");
        ReadonlyStateFlow readonlyStateFlow2 = aodBurnInViewModel.movement;
        ReadonlyStateFlow readonlyStateFlow3 = aodBurnInViewModel.movement;
        KeyguardRootViewModel$special$$inlined$map$7 keyguardRootViewModel$special$$inlined$map$7 = new KeyguardRootViewModel$special$$inlined$map$7(i2);
        keyguardRootViewModel$special$$inlined$map$7.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        this.translationY = (SafeFlow) dumpWhileCollecting(keyguardRootViewModel$special$$inlined$map$7, "translationY");
        KeyguardRootViewModel$special$$inlined$map$7 keyguardRootViewModel$special$$inlined$map$72 = new KeyguardRootViewModel$special$$inlined$map$7(1);
        keyguardRootViewModel$special$$inlined$map$72.$this_unsafeTransform$inlined = readonlyStateFlow3;
        VarHandle.storeStoreFence();
        this.translationX = (SafeFlow) dumpWhileCollecting(FlowKt.merge(keyguardRootViewModel$special$$inlined$map$72, lockscreenToGlanceableHubTransitionViewModel.keyguardTranslationX, glanceableHubToLockscreenTransitionViewModel.keyguardTranslationX), "translationX");
        KeyguardRootViewModel$special$$inlined$map$7 keyguardRootViewModel$special$$inlined$map$73 = new KeyguardRootViewModel$special$$inlined$map$7(2);
        keyguardRootViewModel$special$$inlined$map$73.$this_unsafeTransform$inlined = readonlyStateFlow3;
        VarHandle.storeStoreFence();
        this.scale = (SafeFlow) dumpWhileCollecting(keyguardRootViewModel$special$$inlined$map$73, "scale");
        MutableSharedFlow transitionValueFlow4 = keyguardTransitionInteractor.getTransitionValueFlow(keyguardState);
        KeyguardRootViewModel$special$$inlined$map$3 keyguardRootViewModel$special$$inlined$map$33 = new KeyguardRootViewModel$special$$inlined$map$3(1);
        keyguardRootViewModel$special$$inlined$map$33.$this_unsafeTransform$inlined = transitionValueFlow4;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged3 = FlowKt.distinctUntilChanged(keyguardRootViewModel$special$$inlined$map$33);
        ChannelFlowTransformLatest animatedValueFlow = AnimatedValueKt.toAnimatedValueFlow(com.android.systemui.util.kotlin.FlowKt.sample(com.android.systemui.util.kotlin.FlowKt.pairwise(stateFlowImpl, null), deviceEntryBypassInteractor.isBypassEnabled, new KeyguardRootViewModel$areNotifsFullyHiddenAnimated$1(this, null)));
        SafeFlow safeFlowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(pulseExpansionInteractor.isPulseExpanding, null);
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$23 = new KeyguardRootViewModel$special$$inlined$map$2(1);
        keyguardRootViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = safeFlowPairwise;
        VarHandle.storeStoreFence();
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(flowDistinctUntilChanged3, animatedValueFlow, AnimatedValueKt.toAnimatedValueFlow(keyguardRootViewModel$special$$inlined$map$23), aODPromotedNotificationInteractor.isPresent, new KeyguardRootViewModel$isAodPromotedNotifVisible$2(5, null));
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, coroutineScope, startedWhileSubscribedWhileSubscribed, new AnimatedValue.NotAnimating(bool));
        dumpValue("isAodPromotedNotifVisible", stateFlowStateIn);
        this.isAodPromotedNotifVisible = FlowExtKt.traceAs("KeyguardRootVM#aodRONVisible", stateFlowStateIn);
        Flow flowDistinctUntilChanged4 = FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(keyguardState2));
        ChannelFlowTransformLatest animatedValueFlow2 = AnimatedValueKt.toAnimatedValueFlow(com.android.systemui.util.kotlin.FlowKt.sample(com.android.systemui.util.kotlin.FlowKt.pairwise(stateFlowImpl, null), deviceEntryBypassInteractor.isBypassEnabled, new KeyguardRootViewModel$areNotifsFullyHiddenAnimated$1(this, null)));
        SafeFlow safeFlowPairwise2 = com.android.systemui.util.kotlin.FlowKt.pairwise(pulseExpansionInteractor.isPulseExpanding, null);
        int i3 = 1;
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$24 = new KeyguardRootViewModel$special$$inlined$map$2(i3);
        keyguardRootViewModel$special$$inlined$map$24.$this_unsafeTransform$inlined = safeFlowPairwise2;
        VarHandle.storeStoreFence();
        ChannelFlowTransformLatest animatedValueFlow3 = AnimatedValueKt.toAnimatedValueFlow(keyguardRootViewModel$special$$inlined$map$24);
        Flow flow2 = notificationIconContainerAlwaysOnDisplayViewModel.icons;
        KeyguardRootViewModel$special$$inlined$map$11 keyguardRootViewModel$special$$inlined$map$112 = new KeyguardRootViewModel$special$$inlined$map$11(0);
        keyguardRootViewModel$special$$inlined$map$112.$this_unsafeTransform$inlined = flow2;
        VarHandle.storeStoreFence();
        Flow[] flowArr = {flowDistinctUntilChanged, flowDistinctUntilChanged4, animatedValueFlow2, animatedValueFlow3, keyguardRootViewModel$special$$inlined$map$112};
        KeyguardRootViewModel$special$$inlined$map$4 keyguardRootViewModel$special$$inlined$map$42 = new KeyguardRootViewModel$special$$inlined$map$4(i3);
        keyguardRootViewModel$special$$inlined$map$42.$this_unsafeTransform$inlined = flowArr;
        keyguardRootViewModel$special$$inlined$map$42.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(keyguardRootViewModel$special$$inlined$map$42, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new AnimatedValue.NotAnimating(bool));
        dumpValue("isNotifIconContainerVisible", readonlyStateFlowStateIn);
        this.isNotifIconContainerVisible = readonlyStateFlowStateIn;
    }

    public final SafeFlow alpha(ViewStateAccessor viewStateAccessor) {
        Flow flow = this.keyguardInteractor.dismissAlpha;
        Flow flowLockscreenAlpha = this.alternateBouncerToAodTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        EmptyFlow emptyFlow = this.alternateBouncerToDozingTransitionViewModel.lockscreenAlpha;
        Flow flowLockscreenAlpha2 = this.alternateBouncerToGoneTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow flowLockscreenAlpha3 = this.alternateBouncerToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 = this.alternateBouncerToPrimaryBouncerTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$12 = this.alternateBouncerToOccludedTransitionViewModel.lockscreenAlpha;
        AodToGoneTransitionViewModel aodToGoneTransitionViewModel = this.aodToGoneTransitionViewModel;
        aodToGoneTransitionViewModel.getClass();
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = aodToGoneTransitionViewModel.transitionAnimation;
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(200, durationUnit);
        AodToGoneTransitionViewModel$$ExternalSyntheticLambda0 aodToGoneTransitionViewModel$$ExternalSyntheticLambda0 = new AodToGoneTransitionViewModel$$ExternalSyntheticLambda0(1);
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AodToGoneTransitionViewModel$$ExternalSyntheticLambda1 aodToGoneTransitionViewModel$$ExternalSyntheticLambda1 = new AodToGoneTransitionViewModel$$ExternalSyntheticLambda1(1);
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        aodToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder, duration, aodToGoneTransitionViewModel$$ExternalSyntheticLambda0, 0L, aodToGoneTransitionViewModel$$ExternalSyntheticLambda1, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 212);
        Flow flowLockscreenAlpha4 = this.aodToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow flowLockscreenAlpha5 = this.aodToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$13 = this.aodToPrimaryBouncerTransitionViewModel.lockscreenAlpha;
        Flow flowLockscreenAlpha6 = this.aodToGlanceableHubTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$14 = this.dozingToDreamingTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default2 = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(this.dozingToGoneTransitionViewModel.transitionAnimation, DurationKt.toDuration(200, durationUnit), new DozingToGoneTransitionViewModel$$ExternalSyntheticLambda0(), 0L, new AnimatedDialog$$ExternalSyntheticLambda4(), null, null, null, null, 244);
        KeyguardRootViewModel$special$$inlined$map$11 keyguardRootViewModel$special$$inlined$map$11 = new KeyguardRootViewModel$special$$inlined$map$11(1);
        keyguardRootViewModel$special$$inlined$map$11.$this_unsafeTransform$inlined = this.alphaOnShadeExpansion;
        VarHandle.storeStoreFence();
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(FlowKt.onStart(FlowKt.distinctUntilChanged(keyguardRootViewModel$special$$inlined$map$11), new KeyguardRootViewModel$dozingToLockscreenAlpha$2(2, null)), new KeyguardRootViewModel$dozingToLockscreenAlpha$$inlined$flatMapLatest$1(null, this, viewStateAccessor));
        Flow flowLockscreenAlpha7 = this.dozingToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$15 = this.dozingToPrimaryBouncerTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$16 = this.dreamingToAodTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$17 = this.dreamingToGoneTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$18 = this.dreamingToLockscreenTransitionViewModel.lockscreenAlpha;
        EmptyFlow emptyFlow2 = this.glanceableHubToDozingTransitionViewModel.lockscreenAlpha;
        ChannelFlowTransformLatest channelFlowTransformLatest = this.glanceableHubToLockscreenTransitionViewModel.keyguardAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$19 = this.glanceableHubToAodTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$110 = this.goneToAodTransitionViewModel.enterFromTopAnimationAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$111 = this.goneToDozingTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1LockscreenAlpha = this.goneToDreamingTransitionViewModel.lockscreenAlpha();
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$112 = this.goneToLockscreenTransitionViewModel.lockscreenAlpha;
        LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel = this.lockscreenToAodTransitionViewModel;
        Flow flowLockscreenAlpha8 = lockscreenToAodTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        SafeFlow safeFlow = lockscreenToAodTransitionViewModel.lockscreenAlphaOnFold;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$113 = this.lockscreenToDozingTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$114 = this.lockscreenToDreamingTransitionViewModel.lockscreenAlpha;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$115 = this.lockscreenToGlanceableHubTransitionViewModel.keyguardAlpha;
        LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel = this.lockscreenToGoneTransitionViewModel;
        lockscreenToGoneTransitionViewModel.getClass();
        Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
        ref$FloatRef2.element = 1.0f;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder2 = lockscreenToGoneTransitionViewModel.transitionAnimation;
        long duration2 = DurationKt.toDuration(200, durationUnit);
        LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda4 lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda4 = new LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda4();
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda4.f$0 = ref$FloatRef2;
        VarHandle.storeStoreFence();
        LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5 lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5 = new LockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5();
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5.f$0 = ref$FloatRef2;
        lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return (SafeFlow) dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.flowCombine(this.hideKeyguard, FlowKt.onStart(FlowKt.merge(this.alphaOnShadeExpansion, flow, flowLockscreenAlpha, emptyFlow, flowLockscreenAlpha2, flowLockscreenAlpha3, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$12, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default, flowLockscreenAlpha4, flowLockscreenAlpha5, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$13, flowLockscreenAlpha6, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$14, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default2, channelFlowTransformLatestTransformLatest, flowLockscreenAlpha7, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$15, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$16, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$17, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$18, emptyFlow2, channelFlowTransformLatest, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$19, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$110, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$111, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1LockscreenAlpha, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$112, flowLockscreenAlpha8, safeFlow, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$113, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$114, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$115, KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder2, duration2, lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda4, 0L, lockscreenToGoneTransitionViewModel$$ExternalSyntheticLambda5, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 196), this.lockscreenToOccludedTransitionViewModel.lockscreenAlpha, this.lockscreenToPrimaryBouncerTransitionViewModel.lockscreenAlpha, this.occludedToAlternateBouncerTransitionViewModel.lockscreenAlpha, this.occludedToAodTransitionViewModel.lockscreenAlpha, this.occludedToDozingTransitionViewModel.lockscreenAlpha, this.occludedToLockscreenTransitionViewModel.lockscreenAlpha, this.occludedToPrimaryBouncerTransitionViewModel.lockscreenAlpha, this.offToLockscreenTransitionViewModel.lockscreenAlpha, this.primaryBouncerToAodTransitionViewModel.lockscreenAlpha, this.primaryBouncerToDozingTransitionViewModel.lockscreenAlpha, this.primaryBouncerToGoneTransitionViewModel.lockscreenAlpha, this.primaryBouncerToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor)), new AnonymousClass1(2, null)), new AnonymousClass2(3, null))), "alpha");
    }
}
