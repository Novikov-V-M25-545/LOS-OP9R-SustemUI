package com.android.systemui.keyguard.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.bouncer.data.repository.KeyguardBouncerRepositoryImpl;
import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardInteractor {
    public final StateFlowImpl _notificationPlaceholderBounds = StateFlowKt.MutableStateFlow(new NotificationContainerBounds());
    public final ReadonlyStateFlow alternateBouncerShowing;
    public final ReadonlyStateFlow ambientIndicationVisible;
    public final Lazy animateDozingTransitions$delegate;
    public final ReadonlyStateFlow asleepKeyguardState;
    public final ReadonlyStateFlow biometricUnlockState;
    public final Flow dismissAlpha;
    public final ChannelFlowTransformLatest dozeAmount;
    public final ReadonlyStateFlow dozeTimeTick;
    public final Flow dozeTransitionModel;
    public final Provider fromAlternateBouncerTransitionInteractor;
    public final Provider fromGoneTransitionInteractor;
    public final Provider fromLockscreenTransitionInteractor;
    public final Provider fromOccludedTransitionInteractor;
    public final StateFlowImpl hasTrust;
    public final ReadonlyStateFlow isAbleToDream;
    public final ReadonlyStateFlow isAodAvailable;
    public final ReadonlyStateFlow isDozing;
    public final ReadonlyStateFlow isDreaming;
    public final StateFlowImpl isDreamingAny;
    public final Flow isDreamingWithOverlay;
    public final StateFlowImpl isKeyguardDismissible;
    public final ReadonlySharedFlow isKeyguardGoingAway;
    public final StateFlowImpl isKeyguardOccluded;
    public final StateFlowImpl isKeyguardShowing;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isKeyguardVisible;
    public final KeyguardInteractor$special$$inlined$map$1 isPulsing;
    public final ReadonlyStateFlow isSecureCameraActive;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final ReadonlyStateFlow keyguardTranslationY;
    public final ReadonlyStateFlow lastRootViewTapPosition;
    public final LockPatternUtils lockPatternUtils;
    public final Lazy notificationContainerBounds$delegate;
    public final KeyguardInteractor$special$$inlined$map$1 onCameraLaunchDetected;
    public final ReadonlyStateFlow panelAlpha;
    public final ReadonlyStateFlow primaryBouncerShowing;
    public final KeyguardRepositoryImpl repository;
    public final ReadonlyStateFlow showDismissibleKeyguard;
    public final ReadonlyStateFlow statusBarState;
    public final Lazy topClippingBounds$delegate;
    public final WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor;
    public final StateFlowImpl zoomOut;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class SecureCameraRelatedEventType {
        public static final /* synthetic */ SecureCameraRelatedEventType[] $VALUES;
        public static final SecureCameraRelatedEventType InGoneState;
        public static final SecureCameraRelatedEventType KeyguardBecameVisible;
        public static final SecureCameraRelatedEventType PrimaryBouncerBecameVisible;
        public static final SecureCameraRelatedEventType SecureCameraLaunched;

        static {
            SecureCameraRelatedEventType secureCameraRelatedEventType = new SecureCameraRelatedEventType("KeyguardBecameVisible", 0);
            KeyguardBecameVisible = secureCameraRelatedEventType;
            SecureCameraRelatedEventType secureCameraRelatedEventType2 = new SecureCameraRelatedEventType("PrimaryBouncerBecameVisible", 1);
            PrimaryBouncerBecameVisible = secureCameraRelatedEventType2;
            SecureCameraRelatedEventType secureCameraRelatedEventType3 = new SecureCameraRelatedEventType("SecureCameraLaunched", 2);
            SecureCameraLaunched = secureCameraRelatedEventType3;
            SecureCameraRelatedEventType secureCameraRelatedEventType4 = new SecureCameraRelatedEventType("InGoneState", 3);
            InGoneState = secureCameraRelatedEventType4;
            SecureCameraRelatedEventType[] secureCameraRelatedEventTypeArr = {secureCameraRelatedEventType, secureCameraRelatedEventType2, secureCameraRelatedEventType3, secureCameraRelatedEventType4};
            $VALUES = secureCameraRelatedEventTypeArr;
            EnumEntriesKt.enumEntries(secureCameraRelatedEventTypeArr);
        }

        public static SecureCameraRelatedEventType valueOf(String str) {
            return (SecureCameraRelatedEventType) Enum.valueOf(SecureCameraRelatedEventType.class, str);
        }

        public static SecureCameraRelatedEventType[] values() {
            return (SecureCameraRelatedEventType[]) $VALUES.clone();
        }
    }

    public KeyguardInteractor(KeyguardRepositoryImpl keyguardRepositoryImpl, KeyguardBouncerRepositoryImpl keyguardBouncerRepositoryImpl, WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor, ConfigurationInteractor configurationInteractor, ShadeRepository shadeRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, dagger.internal.Provider provider, dagger.internal.Provider provider2, dagger.internal.Provider provider3, dagger.internal.Provider provider4, dagger.internal.Provider provider5, LockPatternUtils lockPatternUtils, CoroutineScope coroutineScope) {
        this.repository = keyguardRepositoryImpl;
        this.wallpaperFocalAreaInteractor = wallpaperFocalAreaInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.fromGoneTransitionInteractor = provider2;
        this.fromLockscreenTransitionInteractor = provider3;
        this.fromOccludedTransitionInteractor = provider4;
        this.fromAlternateBouncerTransitionInteractor = provider5;
        this.lockPatternUtils = lockPatternUtils;
        KeyguardInteractor$$ExternalSyntheticLambda0 keyguardInteractor$$ExternalSyntheticLambda0 = new KeyguardInteractor$$ExternalSyntheticLambda0();
        keyguardInteractor$$ExternalSyntheticLambda0.f$0 = this;
        keyguardInteractor$$ExternalSyntheticLambda0.f$1 = shadeRepository;
        keyguardInteractor$$ExternalSyntheticLambda0.f$2 = configurationInteractor;
        keyguardInteractor$$ExternalSyntheticLambda0.f$3 = coroutineScope;
        VarHandle.storeStoreFence();
        this.notificationContainerBounds$delegate = LazyKt__LazyJVMKt.lazy(keyguardInteractor$$ExternalSyntheticLambda0);
        this.isDozing = keyguardRepositoryImpl.isDozing;
        this.dozeTimeTick = keyguardRepositoryImpl.dozeTimeTick;
        ReadonlyStateFlow readonlyStateFlow = keyguardRepositoryImpl.isAodAvailable;
        this.isAodAvailable = readonlyStateFlow;
        this.dozeAmount = FlowKt.transformLatest(readonlyStateFlow, new KeyguardInteractor$special$$inlined$flatMapLatest$1(this, null));
        Flow flow = keyguardRepositoryImpl.dozeTransitionModel;
        this.dozeTransitionModel = flow;
        int i = 0;
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$1 = new KeyguardInteractor$special$$inlined$map$1(i);
        keyguardInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.isPulsing = keyguardInteractor$special$$inlined$map$1;
        Flow flow2 = keyguardRepositoryImpl.isDreamingWithOverlay;
        this.isDreamingWithOverlay = flow2;
        StateFlowImpl stateFlowImpl = keyguardRepositoryImpl.isDreaming;
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(stateFlowImpl, flow2);
        Boolean bool = Boolean.FALSE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.isDreaming = FlowKt.stateIn(channelLimitedFlowMergeMerge, coroutineScope, startedEagerly, bool);
        this.isDreamingAny = stateFlowImpl;
        StateFlowImpl stateFlowImpl2 = keyguardRepositoryImpl.onCameraLaunchDetected;
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$12 = new KeyguardInteractor$special$$inlined$map$1(1);
        keyguardInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowImpl2;
        VarHandle.storeStoreFence();
        this.onCameraLaunchDetected = keyguardInteractor$special$$inlined$map$12;
        this.showDismissibleKeyguard = new ReadonlyStateFlow(keyguardRepositoryImpl.showDismissibleKeyguard);
        this.isAbleToDream = FlowKt.stateIn(FlowKt.transformLatest(flow, new KeyguardInteractor$special$$inlined$flatMapLatest$2(this, null)), coroutineScope, startedEagerly, bool);
        StateFlowImpl stateFlowImpl3 = keyguardRepositoryImpl.isKeyguardShowing;
        this.isKeyguardShowing = stateFlowImpl3;
        this.isKeyguardDismissible = keyguardRepositoryImpl.isKeyguardDismissible;
        this.hasTrust = keyguardRepositoryImpl.hasTrust;
        StateFlowImpl stateFlowImpl4 = keyguardRepositoryImpl.isKeyguardOccluded;
        this.isKeyguardOccluded = stateFlowImpl4;
        this.isKeyguardGoingAway = new ReadonlySharedFlow(keyguardRepositoryImpl.isKeyguardGoingAway);
        KeyguardInteractor$$ExternalSyntheticLambda1 keyguardInteractor$$ExternalSyntheticLambda1 = new KeyguardInteractor$$ExternalSyntheticLambda1(i);
        keyguardInteractor$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.topClippingBounds$delegate = LazyKt__LazyJVMKt.lazy(keyguardInteractor$$ExternalSyntheticLambda1);
        this.lastRootViewTapPosition = new ReadonlyStateFlow(keyguardRepositoryImpl.lastRootViewTapPosition);
        this.ambientIndicationVisible = new ReadonlyStateFlow(keyguardRepositoryImpl.ambientIndicationVisible);
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowCombine(keyguardBouncerRepositoryImpl.primaryBouncerShow, keyguardBouncerRepositoryImpl.primaryBouncerShowingSoon, new KeyguardInteractor$primaryBouncerShowing$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.primaryBouncerShowing = readonlyStateFlowStateIn;
        this.alternateBouncerShowing = keyguardBouncerRepositoryImpl.alternateBouncerVisible;
        this.statusBarState = keyguardRepositoryImpl.statusBarState;
        this.biometricUnlockState = keyguardRepositoryImpl.biometricUnlockState;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(stateFlowImpl3, stateFlowImpl4, new KeyguardInteractor$isKeyguardVisible$1(3, null));
        this.isKeyguardVisible = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$13 = new KeyguardInteractor$special$$inlined$map$1(2);
        keyguardInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$14 = new KeyguardInteractor$special$$inlined$map$1(4);
        keyguardInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$map$13;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$15 = new KeyguardInteractor$special$$inlined$map$1(3);
        keyguardInteractor$special$$inlined$map$15.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$16 = new KeyguardInteractor$special$$inlined$map$1(5);
        keyguardInteractor$special$$inlined$map$16.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$map$15;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$8 keyguardInteractor$special$$inlined$map$8 = new KeyguardInteractor$special$$inlined$map$8(1);
        keyguardInteractor$special$$inlined$map$8.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$17 = new KeyguardInteractor$special$$inlined$map$1(6);
        keyguardInteractor$special$$inlined$map$17.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$map$8;
        VarHandle.storeStoreFence();
        SceneKey sceneKey = Scenes.Communal;
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.GONE);
        KeyguardInteractor$special$$inlined$filter$5 keyguardInteractor$special$$inlined$filter$5 = new KeyguardInteractor$special$$inlined$filter$5(0);
        keyguardInteractor$special$$inlined$filter$5.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$18 = new KeyguardInteractor$special$$inlined$map$1(7);
        keyguardInteractor$special$$inlined$map$18.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$filter$5;
        VarHandle.storeStoreFence();
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge2 = FlowKt.merge(keyguardInteractor$special$$inlined$map$14, keyguardInteractor$special$$inlined$map$16, keyguardInteractor$special$$inlined$map$17, keyguardInteractor$special$$inlined$map$18);
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$19 = new KeyguardInteractor$special$$inlined$map$1(8);
        keyguardInteractor$special$$inlined$map$19.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge2;
        VarHandle.storeStoreFence();
        this.isSecureCameraActive = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(keyguardInteractor$special$$inlined$map$19), new KeyguardInteractor$isSecureCameraActive$10(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.panelAlpha = new ReadonlyStateFlow(keyguardRepositoryImpl.panelAlpha);
        this.zoomOut = keyguardRepositoryImpl.zoomOut;
        SafeFlow safeFlowSample = com.android.systemui.util.kotlin.FlowKt.sample(((ShadeRepositoryImpl) shadeRepository).legacyShadeExpansion, FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(KeyguardState.GLANCEABLE_HUB)), KeyguardInteractor$dismissAlpha$3.INSTANCE);
        KeyguardInteractor$special$$inlined$filter$6 keyguardInteractor$special$$inlined$filter$6 = new KeyguardInteractor$special$$inlined$filter$6();
        keyguardInteractor$special$$inlined$filter$6.$this_unsafeTransform$inlined = safeFlowSample;
        keyguardInteractor$special$$inlined$filter$6.this$0 = this;
        VarHandle.storeStoreFence();
        this.dismissAlpha = FlowKt.distinctUntilChanged(FlowKt.onStart(FlowKt.flow(new KeyguardInteractor$special$$inlined$transform$1(keyguardInteractor$special$$inlined$filter$6, null, this, shadeRepository)), new KeyguardInteractor$dismissAlpha$6(2, null)));
        this.keyguardTranslationY = FlowKt.stateIn(FlowKt.transformLatest(((ConfigurationInteractorImpl) configurationInteractor).dimensionPixelSize(R.dimen.keyguard_translate_distance_on_swipe_up), new KeyguardInteractor$special$$inlined$flatMapLatest$3(null, shadeRepository, this)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Float.valueOf(0.0f));
        KeyguardInteractor$$ExternalSyntheticLambda1 keyguardInteractor$$ExternalSyntheticLambda12 = new KeyguardInteractor$$ExternalSyntheticLambda1(1);
        keyguardInteractor$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.animateDozingTransitions$delegate = LazyKt__LazyJVMKt.lazy(keyguardInteractor$$ExternalSyntheticLambda12);
        KeyguardInteractor$special$$inlined$map$8 keyguardInteractor$special$$inlined$map$82 = new KeyguardInteractor$special$$inlined$map$8(0);
        keyguardInteractor$special$$inlined$map$82.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.asleepKeyguardState = FlowKt.stateIn(keyguardInteractor$special$$inlined$map$82, coroutineScope, startedEagerly, KeyguardState.DOZING);
    }

    public final void dismissKeyguard() {
        int iOrdinal = ((TransitionStep) this.keyguardTransitionInteractor.transitionState.getValue()).to.ordinal();
        if (iOrdinal == 4) {
            FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor = (FromAlternateBouncerTransitionInteractor) this.fromAlternateBouncerTransitionInteractor.get();
            CoroutineTracingKt.launchTraced$default(fromAlternateBouncerTransitionInteractor.scope, null, null, null, new FromAlternateBouncerTransitionInteractor$dismissAlternateBouncer$1(fromAlternateBouncerTransitionInteractor, null), 7);
        } else if (iOrdinal == 6) {
            FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor = (FromLockscreenTransitionInteractor) this.fromLockscreenTransitionInteractor.get();
            CoroutineTracingKt.launchTraced$default(fromLockscreenTransitionInteractor.scope, "FromLockscreenTransitionInteractor#dismissKeyguard", null, null, new FromLockscreenTransitionInteractor$dismissKeyguard$1(fromLockscreenTransitionInteractor, null), 6);
        } else {
            if (iOrdinal != 10) {
                return;
            }
            FromOccludedTransitionInteractor fromOccludedTransitionInteractor = (FromOccludedTransitionInteractor) this.fromOccludedTransitionInteractor.get();
            CoroutineTracingKt.launchTraced$default(fromOccludedTransitionInteractor.scope, null, null, null, new FromOccludedTransitionInteractor$dismissFromOccluded$1(fromOccludedTransitionInteractor, null), 7);
        }
    }

    public final void showKeyguard() {
        FromGoneTransitionInteractor fromGoneTransitionInteractor = (FromGoneTransitionInteractor) this.fromGoneTransitionInteractor.get();
        CoroutineTracingKt.launchTraced$default(fromGoneTransitionInteractor.scope, "FromGoneTransitionInteractor#showKeyguard", null, null, new FromGoneTransitionInteractor$showKeyguard$1(fromGoneTransitionInteractor, null), 6);
    }
}
