package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import android.graphics.Rect;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.TrackGroupUtils;
import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.desktop.domain.interactor.DesktopInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.impl.TableLogBufferFactoryImpl;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.chips.sharetoapp.ui.viewmodel.ShareToAppChipViewModel;
import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.OngoingActivityChipsViewModel;
import com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.android.systemui.statusbar.events.domain.interactor.SystemStatusEventAnimationInteractor;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarContentInsetsViewModel;
import com.android.systemui.statusbar.layout.ui.viewmodel.StatusBarContentInsetsViewModelStore;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.HeadsUpNotificationInteractor;
import com.android.systemui.statusbar.phone.domain.interactor.DarkIconInteractor;
import com.android.systemui.statusbar.phone.domain.interactor.DarkIconInteractor$darkState$$inlined$map$1;
import com.android.systemui.statusbar.phone.domain.interactor.LightsOutInteractor;
import com.android.systemui.statusbar.phone.domain.interactor.LightsOutInteractor$isLowProfile$$inlined$map$1;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.HomeStatusBarIconBlockListInteractor;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.HomeStatusBarInteractor;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.HomeStatusBarInteractor$special$$inlined$map$1;
import com.android.systemui.statusbar.pipeline.shared.ui.model.ChipsVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.SystemInfoCombinedVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeStatusBarViewModelImpl extends ExclusiveActivatable implements HomeStatusBarViewModel {
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass7 appHandlesViewModelFactory;
    public final Flow areNotificationsLightsOut;
    public final ParcelableSnapshotMutableState areaDark$delegate;
    public final Flow areaTint;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 canShowOngoingActivityChips;
    public final ReadonlyStateFlow chipsVisibilityModel;
    public final Flow contentArea;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 currentKeyguardState;
    public final HomeStatusBarViewModelImpl$special$$inlined$map$1 hasOngoingActivityChips;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 hideStartSideContentForHeadsUp;
    public final Hydrator hydrator;
    public final Flow iconBlockList;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isAnyChipVisible;
    public final Flow isClockVisible;
    public final ReadonlyStateFlow isHomeScreenStatusBarAllowedLegacy;
    public final ReadonlyStateFlow isHomeStatusBarAllowed;
    public final SafeFlow isHomeStatusBarAllowedByScene;
    public final ReadonlyStateFlow isHomeStatusBarAllowedCompat;
    public final Flow isNotificationIconContainerVisible;
    public final ParcelableSnapshotMutableState isNotificationsChipHighlighted$delegate;
    public final ParcelableSnapshotMutableState isQuickSettingsChipHighlighted$delegate;
    public final ReadonlyStateFlow isShadeExpandedEnough;
    public final ReadonlyStateFlow isShadeVisibleOnAnyDisplay;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isShadeVisibleOnThisDisplay;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isSystemInfoVisible;
    public final ReadonlyStateFlow isTransitioningFromLockscreenToOccluded;
    public final ReadonlyStateFlow mediaProjectionStopDialogDueToCallEndedState;
    public final ParcelableSnapshotMutableState ongoingActivityChips$delegate;
    public final ReadonlyStateFlow ongoingActivityChipsLegacy;
    public final OngoingActivityChipsViewModel ongoingActivityChipsViewModel;
    public final StatusBarOperatorNameViewModel operatorNameViewModel;
    public final ReadonlyStateFlow primaryOngoingActivityChip;
    public final ReadonlyStateFlow shouldHomeStatusBarBeVisible;
    public final Flow shouldShowOperatorNameView;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass6 statusBarBoundsViewModelFactory;
    public final Lazy statusBarPopupChips$delegate;
    public final ReadonlyStateFlow systemInfoCombinedVis;
    public final TableLogBuffer tableLogger;
    public final Flow transitionFromLockscreenToDreamStartedEvent;
    public final StatusBarChipsUiEventLogger uiEventLogger;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass28 unifiedBatteryViewModel;
    public final ParcelableSnapshotMutableState useDesktopStatusBar$delegate;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            HomeStatusBarViewModelImpl.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ HomeStatusBarViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(HomeStatusBarViewModelImpl homeStatusBarViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = homeStatusBarViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                Hydrator hydrator = this.this$0.hydrator;
                this.label = 1;
                hydrator.activate(this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ HomeStatusBarViewModelImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(HomeStatusBarViewModelImpl homeStatusBarViewModelImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = homeStatusBarViewModelImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    HomeStatusBarViewModelImpl homeStatusBarViewModelImpl = this.this$0;
                    StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = homeStatusBarViewModelImpl.uiEventLogger;
                    ReadonlyStateFlow readonlyStateFlow = homeStatusBarViewModelImpl.chipsVisibilityModel;
                    this.label = 1;
                    if (statusBarChipsUiEventLogger.hydrateUiEventLogging(readonlyStateFlow, this) == coroutineSingletons) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = HomeStatusBarViewModelImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(HomeStatusBarViewModelImpl.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(HomeStatusBarViewModelImpl.this, null), 3);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    public HomeStatusBarViewModelImpl(int i, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass29 anonymousClass29, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass28 anonymousClass28, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass107 anonymousClass107, DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass6 anonymousClass6, DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass7 anonymousClass7, TableLogBufferFactoryImpl tableLogBufferFactoryImpl, HomeStatusBarInteractor homeStatusBarInteractor, HomeStatusBarIconBlockListInteractor homeStatusBarIconBlockListInteractor, LightsOutInteractor lightsOutInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, DesktopInteractor desktopInteractor, DarkIconInteractor darkIconInteractor, HeadsUpNotificationInteractor headsUpNotificationInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor, StatusBarOperatorNameViewModel statusBarOperatorNameViewModel, SceneInteractor sceneInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, ShadeInteractor shadeInteractor, ShareToAppChipViewModel shareToAppChipViewModel, OngoingActivityChipsViewModel ongoingActivityChipsViewModel, DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass8 anonymousClass8, SystemStatusEventAnimationInteractor systemStatusEventAnimationInteractor, StatusBarContentInsetsViewModelStore statusBarContentInsetsViewModelStore, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Provider provider, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger) {
        Flow flowFlowOf;
        Flow flow;
        Flow flow2;
        ReadonlyStateFlow readonlyStateFlow;
        this.unifiedBatteryViewModel = anonymousClass28;
        this.statusBarBoundsViewModelFactory = anonymousClass6;
        this.appHandlesViewModelFactory = anonymousClass7;
        this.operatorNameViewModel = statusBarOperatorNameViewModel;
        this.ongoingActivityChipsViewModel = ongoingActivityChipsViewModel;
        this.uiEventLogger = statusBarChipsUiEventLogger;
        Hydrator hydrator = new Hydrator("HomeStatusBarViewModel.hydrator", null);
        this.hydrator = hydrator;
        TableLogBuffer orCreate = tableLogBufferFactoryImpl.getOrCreate(200, "HomeStatusBarViewModel[" + i + "]");
        this.tableLogger = orCreate;
        HomeStatusBarViewModelImpl$$ExternalSyntheticLambda0 homeStatusBarViewModelImpl$$ExternalSyntheticLambda0 = new HomeStatusBarViewModelImpl$$ExternalSyntheticLambda0();
        homeStatusBarViewModelImpl$$ExternalSyntheticLambda0.f$0 = anonymousClass8;
        VarHandle.storeStoreFence();
        this.statusBarPopupChips$delegate = LazyKt__LazyJVMKt.lazy(homeStatusBarViewModelImpl$$ExternalSyntheticLambda0);
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        Edge.StateToState stateToState = new Edge.StateToState(keyguardState, KeyguardState.OCCLUDED);
        String str = KeyguardTransitionInteractor.TAG;
        SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isInTransition(stateToState, null)), orCreate, "", "Lock->Occluded", false);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        this.isTransitioningFromLockscreenToOccluded = FlowKt.stateIn(safeFlowLogDiffsForTable, coroutineScope, startedWhileSubscribedWhileSubscribed, bool);
        KeyguardState keyguardState2 = KeyguardState.DREAMING;
        Flow flowTransition = keyguardTransitionInteractor.transition(new Edge.StateToState(keyguardState, keyguardState2));
        HomeStatusBarViewModelImpl$special$$inlined$map$1 homeStatusBarViewModelImpl$special$$inlined$map$1 = new HomeStatusBarViewModelImpl$special$$inlined$map$1(1);
        homeStatusBarViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        HomeStatusBarViewModelImpl$special$$inlined$map$1 homeStatusBarViewModelImpl$special$$inlined$map$12 = new HomeStatusBarViewModelImpl$special$$inlined$map$1(0);
        homeStatusBarViewModelImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = homeStatusBarViewModelImpl$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.transitionFromLockscreenToDreamStartedEvent = FlowKt.flowOn(homeStatusBarViewModelImpl$special$$inlined$map$12, coroutineDispatcher);
        this.mediaProjectionStopDialogDueToCallEndedState = shareToAppChipViewModel.stopDialogToShow;
        this.primaryOngoingActivityChip = ongoingActivityChipsViewModel.primaryChip;
        this.ongoingActivityChipsLegacy = ongoingActivityChipsViewModel.chipsLegacy;
        ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) shadeInteractor;
        StateFlow anyExpansion = shadeInteractorImpl.baseShadeInteractor.getAnyExpansion();
        HomeStatusBarViewModelImpl$special$$inlined$map$1 homeStatusBarViewModelImpl$special$$inlined$map$13 = new HomeStatusBarViewModelImpl$special$$inlined$map$1(2);
        homeStatusBarViewModelImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = anyExpansion;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(homeStatusBarViewModelImpl$special$$inlined$map$13), orCreate, "", "shadeExpandedEnough", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.isShadeExpandedEnough = readonlyStateFlowStateIn;
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            StateFlowImpl stateFlowImpl = ((ShadeDisplaysInteractorImpl) provider.get()).displayId;
            HomeStatusBarViewModelImpl$special$$inlined$map$3 homeStatusBarViewModelImpl$special$$inlined$map$3 = new HomeStatusBarViewModelImpl$special$$inlined$map$3();
            homeStatusBarViewModelImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = stateFlowImpl;
            homeStatusBarViewModelImpl$special$$inlined$map$3.$thisDisplayId$inlined = i;
            VarHandle.storeStoreFence();
            flowFlowOf = homeStatusBarViewModelImpl$special$$inlined$map$3;
        } else {
            flowFlowOf = FlowKt.flowOf(Boolean.valueOf(i == 0));
        }
        this.isShadeVisibleOnAnyDisplay = readonlyStateFlowStateIn;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(flowFlowOf, readonlyStateFlowStateIn, new HomeStatusBarViewModelImpl$isShadeVisibleOnThisDisplay$1(3, null));
        this.isShadeVisibleOnThisDisplay = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        Flow flowFlowOn = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isInTransition(Edge.Companion.create((ContentKey) Scenes.Gone, keyguardState2), new Edge.StateToState(KeyguardState.GONE, keyguardState2))), orCreate, "", "Gone->Dreaming", false), coroutineDispatcher);
        this.isHomeStatusBarAllowedByScene = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(sceneInteractor.currentScene, readonlyStateFlowStateIn, keyguardOcclusionInteractor.isKeyguardOccluded, flowFlowOf, new HomeStatusBarViewModelImpl$isHomeStatusBarAllowedByScene$1(5, null))), orCreate, "", "allowedByScene", false);
        Flow flow3 = activeNotificationsInteractor.areAnyNotificationsPresent;
        StatusBarModePerDisplayRepository statusBarModePerDisplayRepository = (StatusBarModePerDisplayRepository) lightsOutInteractor.repository.forDisplay(i);
        if (statusBarModePerDisplayRepository == null || (readonlyStateFlow = ((StatusBarModePerDisplayRepositoryImpl) statusBarModePerDisplayRepository).statusBarMode) == null) {
            flow = null;
        } else {
            LightsOutInteractor$isLowProfile$$inlined$map$1 lightsOutInteractor$isLowProfile$$inlined$map$1 = new LightsOutInteractor$isLowProfile$$inlined$map$1();
            lightsOutInteractor$isLowProfile$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
            VarHandle.storeStoreFence();
            flow = lightsOutInteractor$isLowProfile$$inlined$map$1;
        }
        this.areNotificationsLightsOut = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowCombine(flow3, flow == null ? FlowKt.flowOf(bool) : flow, new HomeStatusBarViewModelImpl$areNotificationsLightsOut$1(3, null))), orCreate, "", "notifLightsOut", false), coroutineDispatcher);
        StateFlow stateFlowDarkState = darkIconInteractor.repository.darkState(i);
        DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$1 = new DarkIconInteractor$darkState$$inlined$map$1(0);
        darkIconInteractor$darkState$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowDarkState;
        VarHandle.storeStoreFence();
        HomeStatusBarViewModelImpl$special$$inlined$map$1 homeStatusBarViewModelImpl$special$$inlined$map$14 = new HomeStatusBarViewModelImpl$special$$inlined$map$1(3);
        homeStatusBarViewModelImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = darkIconInteractor$darkState$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.areaTint = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.buffer$default(homeStatusBarViewModelImpl$special$$inlined$map$14, -1, 2)), coroutineDispatcher);
        StateFlow stateFlowDarkState2 = darkIconInteractor.repository.darkState(i);
        DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$12 = new DarkIconInteractor$darkState$$inlined$map$1(1);
        darkIconInteractor$darkState$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowDarkState2;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(darkIconInteractor$darkState$$inlined$map$12);
        DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$13 = new DarkIconInteractor$darkState$$inlined$map$1(2);
        darkIconInteractor$darkState$$inlined$map$13.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        this.areaDark$delegate = hydrator.hydratedStateOf("areaDark", HomeStatusBarViewModelImpl$areaDark$2.INSTANCE, FlowKt.distinctUntilChanged(FlowKt.buffer$default(darkIconInteractor$darkState$$inlined$map$13, -1, 2)));
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(keyguardTransitionInteractor.currentKeyguardState, new HomeStatusBarViewModelImpl$currentKeyguardState$1(this, null));
        this.currentKeyguardState = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        this.useDesktopStatusBar$delegate = hydrator.hydratedStateOf("useDesktopStatusBar", bool, desktopInteractor.useDesktopStatusBar);
        this.isQuickSettingsChipHighlighted$delegate = hydrator.hydratedStateOf("isQsChipHighlighted", bool, shadeInteractorImpl.baseShadeInteractor.isQsExpanded());
        this.isNotificationsChipHighlighted$delegate = hydrator.hydratedStateOf("isNotificationsChipHighlighted", bool, shadeInteractorImpl.baseShadeInteractor.isNotificationsExpanded());
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowCombine(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new HomeStatusBarViewModelImpl$isHomeScreenStatusBarAllowedLegacy$1(3, null))), orCreate, "", "allowedLegacy", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.isHomeScreenStatusBarAllowedLegacy = readonlyStateFlowStateIn2;
        this.isHomeStatusBarAllowedCompat = readonlyStateFlowStateIn2;
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(FlowKt.onEach(readonlyStateFlowStateIn2, new HomeStatusBarViewModelImpl$special$$inlined$traceEach$default$1(new TraceStateLogger(6, TrackGroupUtils.trackGroup("StatusBar", "isHomeStatusBarAllowed"), true), null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.isHomeStatusBarAllowed = readonlyStateFlowStateIn3;
        ReadonlyStateFlow readonlyStateFlowStateIn4 = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(readonlyStateFlowStateIn3, keyguardInteractor.isSecureCameraActive, headsUpNotificationInteractor.statusBarHeadsUpStatus, flowFlowOn, keyguardInteractor.isKeyguardVisible, new HomeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1(null))), orCreate, "", "visible", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.shouldHomeStatusBarBeVisible = readonlyStateFlowStateIn4;
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf = FlowKt.flowOf(bool);
        this.hideStartSideContentForHeadsUp = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf;
        HomeStatusBarInteractor$special$$inlined$map$1 homeStatusBarInteractor$special$$inlined$map$1 = homeStatusBarInteractor.visibilityViaDisableFlags;
        this.shouldShowOperatorNameView = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(readonlyStateFlowStateIn4, flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf, homeStatusBarInteractor$special$$inlined$map$1, homeStatusBarInteractor.shouldShowOperatorName, new HomeStatusBarViewModelImpl$shouldShowOperatorNameView$1(5, null))), orCreate, "", "showOperatorName", false), coroutineDispatcher);
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(readonlyStateFlowStateIn3, keyguardInteractor.isSecureCameraActive, flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf, new HomeStatusBarViewModelImpl$canShowOngoingActivityChips$1(4, null));
        this.canShowOngoingActivityChips = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        ReadonlyStateFlow readonlyStateFlowStateIn5 = FlowKt.stateIn(FlowKt.onEach(FlowKt.flowCombine(ongoingActivityChipsViewModel.chips, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, new HomeStatusBarViewModelImpl$chipsVisibilityModel$1(3, null)), new HomeStatusBarViewModelImpl$special$$inlined$traceEach$default$2(new TraceStateLogger(6, TrackGroupUtils.trackGroup("StatusBar", "chips"), true), null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new ChipsVisibilityModel(new MultipleOngoingActivityChipsModel(), false));
        this.chipsVisibilityModel = readonlyStateFlowStateIn5;
        this.ongoingActivityChips$delegate = hydrator.hydratedStateOf("ongoingActivityChips", new ChipsVisibilityModel(new MultipleOngoingActivityChipsModel(), false), readonlyStateFlowStateIn5);
        HomeStatusBarViewModelImpl$special$$inlined$map$1 homeStatusBarViewModelImpl$special$$inlined$map$15 = new HomeStatusBarViewModelImpl$special$$inlined$map$1(4);
        homeStatusBarViewModelImpl$special$$inlined$map$15.$this_unsafeTransform$inlined = readonlyStateFlowStateIn5;
        VarHandle.storeStoreFence();
        this.hasOngoingActivityChips = homeStatusBarViewModelImpl$special$$inlined$map$15;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2 = FlowKt.flowCombine(homeStatusBarViewModelImpl$special$$inlined$map$15, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, new HomeStatusBarViewModelImpl$isAnyChipVisible$1(3, null));
        this.isAnyChipVisible = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2;
        this.isClockVisible = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowCombine(readonlyStateFlowStateIn4, homeStatusBarInteractor$special$$inlined$map$1, new HomeStatusBarViewModelImpl$isClockVisible$1(this, null))), orCreate, "clock", new VisibilityModel(8, false)), coroutineDispatcher);
        this.isNotificationIconContainerVisible = FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(readonlyStateFlowStateIn4, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2, homeStatusBarInteractor$special$$inlined$map$1, new HomeStatusBarViewModelImpl$isNotificationIconContainerVisible$1(this, null))), orCreate, "notifContainer", new VisibilityModel(4, false)), coroutineDispatcher);
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine3 = FlowKt.flowCombine(readonlyStateFlowStateIn4, homeStatusBarInteractor$special$$inlined$map$1, new HomeStatusBarViewModelImpl$isSystemInfoVisible$1(this, null));
        this.isSystemInfoVisible = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine3;
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine3, systemStatusEventAnimationInteractor.animationState, new HomeStatusBarViewModelImpl$systemInfoCombinedVis$1(3, null)));
        VisibilityModel visibilityModel = new VisibilityModel(0, false);
        SystemEventAnimationState systemEventAnimationState = SystemEventAnimationState.Idle;
        this.systemInfoCombinedVis = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(flowDistinctUntilChanged2, orCreate, "systemInfo", new SystemInfoCombinedVisibilityModel(visibilityModel, systemEventAnimationState)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new SystemInfoCombinedVisibilityModel(new VisibilityModel(0, false), systemEventAnimationState));
        this.iconBlockList = FlowKt.flowOn(homeStatusBarIconBlockListInteractor.iconBlockList, coroutineDispatcher);
        StatusBarContentInsetsViewModel statusBarContentInsetsViewModel = (StatusBarContentInsetsViewModel) statusBarContentInsetsViewModelStore.forDisplay(i);
        this.contentArea = (statusBarContentInsetsViewModel == null || (flow2 = statusBarContentInsetsViewModel.contentArea) == null) ? FlowKt.flowOn(FlowKt.flowOf(new Rect(0, 0, 0, 0)), coroutineDispatcher) : flow2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$1 r0 = (com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$1 r0 = new com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L43
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$2 r5 = new com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl$onActivated$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
