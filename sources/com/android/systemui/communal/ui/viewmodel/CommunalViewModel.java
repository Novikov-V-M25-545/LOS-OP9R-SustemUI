package com.android.systemui.communal.ui.viewmodel;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalPrefsInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.domain.interactor.CommunalTutorialInteractor;
import com.android.systemui.communal.shared.log.CommunalMetricsLogger;
import com.android.systemui.communal.shared.log.CommunalSceneLogger;
import com.android.systemui.communal.shared.model.EditModeState;
import com.android.systemui.communal.ui.viewmodel.PopupType;
import com.android.systemui.communal.widgets.EditWidgetsActivity;
import com.android.systemui.communal.widgets.EditWidgetsActivityStarterImpl;
import com.android.systemui.communal.widgets.EditWidgetsActivityStarterImpl$startActivity$2;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalViewModel extends BaseCommunalViewModel {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final StateFlowImpl _currentPopup;
    public final StateFlowImpl _isEnableWidgetDialogShowing;
    public final StateFlowImpl _isEnableWorkProfileDialogShowing;
    public final float blurRadiusPx;
    public final Flow communalBackground;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 communalContent;
    public final CommunalInteractor communalInteractor;
    public final CommunalSceneLogger communalSceneLogger;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final ReadonlyStateFlow currentPopup;
    public Job delayedHideCurrentPopupJob;
    public final FalsingInteractor falsingInteractor;
    public List frozenCommunalContent;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 isCommunalContentFlowFrozen;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isCommunalContentVisible;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 isEmptyState;
    public final ReadonlyStateFlow isEnableWidgetDialogShowing;
    public final ReadonlyStateFlow isEnableWorkProfileDialogShowing;
    public final Flow isFocusable;
    public final ReadonlyStateFlow isUiBlurred;
    public final ReadonlyStateFlow isUiBlurredByBouncer;
    public final CommunalViewModel$special$$inlined$map$1 isUiBlurredByShade;
    public final KeyguardIndicationController keyguardIndicationController;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 latestCommunalContent;
    public final Logger logger;
    public final CommunalMetricsLogger metricsLogger;
    public final ChannelFlowTransformLatest ongoingContent;
    public final CoroutineScope scope;
    public final ShadeInteractor shadeInteractor;
    public final CommunalViewModel$special$$inlined$map$2 shouldShowEditModeLayout;
    public final CommunalViewModel$special$$inlined$map$2 showBackgroundForEditModeTransition;
    public final Flow swipeFromHubInLandscape;
    public final boolean swipeToHub;
    public final Lazy swipeToHubEnabled$delegate;
    public final ReadonlyStateFlow touchesAllowed;

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.viewmodel.CommunalViewModel$isEmptyState$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = CommunalViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Logger.d$default(CommunalViewModel.this.logger, KeyguardUpdateMonitorLogger$$ExternalSyntheticOutline0.m("isEmptyState: ", z), null, 2, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.viewmodel.CommunalViewModel$isFocusable$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.Z$2 = zBooleanValue3;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(z && z2 && !z3);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.viewmodel.CommunalViewModel$onDismissCtaTile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06291 extends SuspendLambda implements Function2 {
        int label;

        public C06291(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalViewModel.this.new C06291(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06291) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommunalInteractor communalInteractor = CommunalViewModel.this.communalInteractor;
                this.label = 1;
                CommunalPrefsInteractor communalPrefsInteractor = communalInteractor.communalPrefsInteractor;
                Object booleanKeyValueForUser = communalPrefsInteractor.repository.setBooleanKeyValueForUser(((UserTrackerImpl) communalPrefsInteractor.userTracker).getUserInfo(), "cta_dismissed", "Dismissed CTA tile", this);
                if (booleanKeyValueForUser != coroutineSingletons) {
                    booleanKeyValueForUser = unit;
                }
                if (booleanKeyValueForUser != coroutineSingletons) {
                    booleanKeyValueForUser = unit;
                }
                if (booleanKeyValueForUser != coroutineSingletons) {
                    booleanKeyValueForUser = unit;
                }
                if (booleanKeyValueForUser == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CommunalViewModel communalViewModel = CommunalViewModel.this;
            int i2 = CommunalViewModel.$r8$clinit;
            communalViewModel.setCurrentPopupType(PopupType.CtaTile.INSTANCE);
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.ui.viewmodel.CommunalViewModel$setCurrentPopupType$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06301 extends SuspendLambda implements Function2 {
        int label;

        public C06301(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalViewModel.this.new C06301(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06301) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(12000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CommunalViewModel communalViewModel = CommunalViewModel.this;
            int i2 = CommunalViewModel.$r8$clinit;
            communalViewModel.setCurrentPopupType(null);
            return Unit.INSTANCE;
        }
    }

    static {
        Reflection.factory.getClass();
    }

    public CommunalViewModel(CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor, KeyguardIndicationController keyguardIndicationController, CommunalSceneInteractor communalSceneInteractor, CommunalInteractor communalInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalTutorialInteractor communalTutorialInteractor, ShadeInteractor shadeInteractor, MediaHost mediaHost, LogBuffer logBuffer, CommunalMetricsLogger communalMetricsLogger, MediaCarouselController mediaCarouselController, BlurConfig blurConfig, boolean z, CommunalSceneLogger communalSceneLogger, FalsingInteractor falsingInteractor, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass14 anonymousClass14, dagger.Lazy lazy) {
        super(communalSceneInteractor, communalInteractor, mediaHost, mediaCarouselController, anonymousClass14, lazy);
        this.scope = coroutineScope;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.keyguardIndicationController = keyguardIndicationController;
        this.communalInteractor = communalInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.shadeInteractor = shadeInteractor;
        this.metricsLogger = communalMetricsLogger;
        this.swipeToHub = z;
        this.communalSceneLogger = communalSceneLogger;
        this.falsingInteractor = falsingInteractor;
        this.logger = new Logger(logBuffer, "CommunalViewModel");
        this.ongoingContent = FlowKt.transformLatest(FlowKt.flowOn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new CommunalViewModel$isMediaHostVisible$2(mediaHost, null)), new CommunalViewModel$isMediaHostVisible$3(mediaHost, null))), new CommunalViewModel$isMediaHostVisible$4(this, null)), coroutineDispatcher), new CommunalViewModel$special$$inlined$flatMapLatest$1(null, this, mediaHost));
        this.latestCommunalContent = FlowKt.onEach(FlowKt.transformLatest(communalTutorialInteractor.isTutorialAvailable, new CommunalViewModel$special$$inlined$flatMapLatest$2(this, null)), new CommunalViewModel$latestCommunalContent$2(this, null));
        this.isCommunalContentVisible = FlowKt.flowOf(Boolean.TRUE);
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.GLANCEABLE_HUB;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowKt.distinctUntilChanged(BooleanFlowOperators.allOf(FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(keyguardState)), keyguardInteractor.isKeyguardOccluded, BooleanFlowOperators.not(keyguardInteractor.isAbleToDream))), new CommunalViewModel$isCommunalContentFlowFrozen$1(this, null));
        this.isCommunalContentFlowFrozen = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        this.communalContent = FlowKt.onEach(LatestConflatedKt.flatMapLatestConflated(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, new CommunalViewModel$communalContent$1(this, null)), new CommunalViewModel$communalContent$2(this, null));
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = communalInteractor.widgetContent;
        int i = 0;
        CommunalViewModel$special$$inlined$map$1 communalViewModel$special$$inlined$map$1 = new CommunalViewModel$special$$inlined$map$1(i);
        communalViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1;
        VarHandle.storeStoreFence();
        this.isEmptyState = FlowKt.onEach(FlowKt.distinctUntilChanged(communalViewModel$special$$inlined$map$1), new AnonymousClass2(null));
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._currentPopup = stateFlowImplMutableStateFlow;
        this.currentPopup = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        ShadeInteractorImpl shadeInteractorImpl = (ShadeInteractorImpl) shadeInteractor;
        this.isFocusable = FlowKt.distinctUntilChanged(FlowKt.combine(FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(keyguardState)), communalInteractor.isIdleOnCommunal, shadeInteractorImpl.isAnyFullyExpanded, new AnonymousClass1(4, null)));
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._isEnableWidgetDialogShowing = stateFlowImplMutableStateFlow2;
        this.isEnableWidgetDialogShowing = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isEnableWorkProfileDialogShowing = stateFlowImplMutableStateFlow3;
        this.isEnableWorkProfileDialogShowing = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        ReadonlyStateFlow readonlyStateFlow = communalSceneInteractor.editModeState;
        CommunalViewModel$special$$inlined$map$2 communalViewModel$special$$inlined$map$2 = new CommunalViewModel$special$$inlined$map$2(i);
        communalViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.shouldShowEditModeLayout = communalViewModel$special$$inlined$map$2;
        ReadonlyStateFlow readonlyStateFlow2 = keyguardInteractor.primaryBouncerShowing;
        this.isUiBlurredByBouncer = readonlyStateFlow2;
        StateFlow anyExpansion = shadeInteractorImpl.baseShadeInteractor.getAnyExpansion();
        CommunalViewModel$special$$inlined$map$1 communalViewModel$special$$inlined$map$12 = new CommunalViewModel$special$$inlined$map$1(2);
        communalViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = anyExpansion;
        VarHandle.storeStoreFence();
        this.isUiBlurredByShade = communalViewModel$special$$inlined$map$12;
        Flow[] flowArr = {readonlyStateFlow2, communalViewModel$special$$inlined$map$12};
        int i2 = 1;
        CommunalViewModel$special$$inlined$map$1 communalViewModel$special$$inlined$map$13 = new CommunalViewModel$special$$inlined$map$1(i2);
        communalViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        this.isUiBlurred = FlowKt.stateIn(communalViewModel$special$$inlined$map$13, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.blurRadiusPx = blurConfig.maxBlurRadiusPx;
        this.touchesAllowed = FlowKt.stateIn(BooleanFlowOperators.not(shadeInteractorImpl.isAnyFullyExpanded), coroutineScope2, SharingStarted.Companion.Eagerly, bool);
        this.communalBackground = communalSettingsInteractor.communalBackground;
        CommunalViewModel$special$$inlined$map$2 communalViewModel$special$$inlined$map$22 = new CommunalViewModel$special$$inlined$map$2(i2);
        communalViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.showBackgroundForEditModeTransition = communalViewModel$special$$inlined$map$22;
        CommunalViewModel$$ExternalSyntheticLambda0 communalViewModel$$ExternalSyntheticLambda0 = new CommunalViewModel$$ExternalSyntheticLambda0();
        communalViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.swipeToHubEnabled$delegate = LazyKt__LazyJVMKt.lazy(communalViewModel$$ExternalSyntheticLambda0);
        this.swipeFromHubInLandscape = communalSceneInteractor.willRotateToPortrait;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 getCommunalContent() {
        return this.communalContent;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final Flow getShouldShowEditModeLayout() {
        return this.shouldShowEditModeLayout;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isCommunalContentVisible() {
        return this.isCommunalContentVisible;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final Flow isEmptyState() {
        return this.isEmptyState;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final Flow isFocusable() {
        return this.isFocusable;
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onDismissCtaTile() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C06291(null), 7);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onLongClick() {
        onOpenWidgetEditor(false);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onOpenEnableWorkProfileDialog() {
        Boolean bool = Boolean.TRUE;
        StateFlowImpl stateFlowImpl = this._isEnableWorkProfileDialogShowing;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onOpenWidgetEditor(boolean z) {
        persistScrollPosition("open widget editor");
        EditWidgetsActivityStarterImpl editWidgetsActivityStarterImpl = this.communalInteractor.editWidgetsActivityStarter;
        CommunalSceneInteractor communalSceneInteractor = editWidgetsActivityStarterImpl.communalSceneInteractor;
        if (communalSceneInteractor.editModeState.$$delegate_0.getValue() != null) {
            return;
        }
        communalSceneInteractor._editModeState.setValue(EditModeState.STARTING);
        ActivityOptions activityOptionsMakeCustomTaskAnimation = ActivityOptions.makeCustomTaskAnimation(editWidgetsActivityStarterImpl.applicationContext, R.anim.hub_edit_mode_activity_enter, R.anim.hub_edit_mode_activity_exit, null, null, null);
        activityOptionsMakeCustomTaskAnimation.setOverrideTaskTransition(true);
        ActivityStarter activityStarter = editWidgetsActivityStarterImpl.activityStarter;
        Intent intentAddFlags = new Intent(editWidgetsActivityStarterImpl.applicationContext, (Class<?>) EditWidgetsActivity.class).addFlags(268468224);
        intentAddFlags.putExtra("open_widget_picker_on_start", z);
        String string = editWidgetsActivityStarterImpl.applicationContext.getResources().getString(R.string.unlock_reason_to_customize_widgets);
        EditWidgetsActivityStarterImpl$startActivity$2 editWidgetsActivityStarterImpl$startActivity$2 = new EditWidgetsActivityStarterImpl$startActivity$2();
        editWidgetsActivityStarterImpl$startActivity$2.this$0 = editWidgetsActivityStarterImpl;
        VarHandle.storeStoreFence();
        activityStarter.startActivityDismissingKeyguard(intentAddFlags, true, true, string, activityOptionsMakeCustomTaskAnimation, editWidgetsActivityStarterImpl$startActivity$2);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onShowNextMedia() {
        this.mediaCarouselController.mediaCarouselScrollHandler.scrollByStep(1);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onShowPreviousMedia() {
        this.mediaCarouselController.mediaCarouselScrollHandler.scrollByStep(-1);
    }

    @Override // com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel
    public final void onTapWidget(int i, ComponentName componentName) {
        String strFlattenToString = componentName.flattenToString();
        CommunalMetricsLogger communalMetricsLogger = this.metricsLogger;
        if (communalMetricsLogger.isLoggable(strFlattenToString)) {
            communalMetricsLogger.statsLogProxy.writeCommunalHubWidgetEventReported(strFlattenToString, 3, i, 0);
        }
    }

    public final void setCurrentPopupType(PopupType.CtaTile ctaTile) {
        this._currentPopup.setValue(ctaTile);
        Job job = this.delayedHideCurrentPopupJob;
        if (job != null) {
            job.cancel(null);
        }
        if (ctaTile == null) {
            this.delayedHideCurrentPopupJob = null;
        } else {
            this.delayedHideCurrentPopupJob = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C06301(null), 7);
        }
    }
}
