package com.android.systemui.communal.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.communal.data.repository.CommunalSceneRepositoryImpl;
import com.android.systemui.communal.shared.log.CommunalSceneLogger;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.SceneDataSource;
import com.android.systemui.scene.shared.model.SceneDataSourceDelegator;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSceneInteractor {
    public final StateFlowImpl _editModeState;
    public final StateFlowImpl _isLaunchingWidget;
    public final CoroutineScope applicationScope;
    public final ReadonlyStateFlow currentScene;
    public final ReadonlyStateFlow editModeState;
    public final Flow isCommunalSceneTransitioning;
    public final ReadonlyStateFlow isCommunalVisible;
    public final ReadonlyStateFlow isIdleOnCommunal;
    public final Flow isIdleOnCommunalNotEditMode;
    public final ReadonlyStateFlow isLaunchingWidget;
    public final KeyguardStateController keyguardStateController;
    public final CommunalSceneLogger logger;
    public final CoroutineDispatcher mainImmediateDispatcher;
    public final Set onSceneAboutToChangeListener;
    public final CommunalSceneRepositoryImpl repository;
    public final ReadonlyStateFlow rotatedToPortrait;
    public final ReadonlyStateFlow targetSceneChanged;
    public final ReadonlyStateFlow transitionState;
    public final Flow willRotateToPortrait;

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$changeScene$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ KeyguardState $keyguardState;
        final /* synthetic */ String $loggingReason;
        final /* synthetic */ SceneKey $newScene;
        final /* synthetic */ TransitionKey $transitionKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SceneKey sceneKey, String str, TransitionKey transitionKey, KeyguardState keyguardState, Continuation continuation) {
            super(2, continuation);
            this.$newScene = sceneKey;
            this.$loggingReason = str;
            this.$transitionKey = transitionKey;
            this.$keyguardState = keyguardState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalSceneInteractor.this.new AnonymousClass1(this.$newScene, this.$loggingReason, this.$transitionKey, this.$keyguardState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            KeyguardState keyguardState;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean zAreEqual = Intrinsics.areEqual(CommunalSceneInteractor.this.currentScene.$$delegate_0.getValue(), this.$newScene);
            Unit unit = Unit.INSTANCE;
            if (zAreEqual) {
                if (Intrinsics.areEqual(this.$newScene, CommunalScenes.Blank) && (keyguardState = this.$keyguardState) != null) {
                    CommunalSceneInteractor.access$notifyListeners(CommunalSceneInteractor.this, this.$newScene, keyguardState);
                }
                return unit;
            }
            CommunalSceneInteractor communalSceneInteractor = CommunalSceneInteractor.this;
            communalSceneInteractor.logger.logSceneChangeRequested((SceneKey) communalSceneInteractor.currentScene.$$delegate_0.getValue(), this.$newScene, this.$loggingReason, false);
            CommunalSceneInteractor.access$notifyListeners(CommunalSceneInteractor.this, this.$newScene, this.$keyguardState);
            CommunalSceneInteractor.this.repository.changeScene(this.$newScene, this.$transitionKey);
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneInteractor$showHubFromPowerButton$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06211 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $loggingReason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06211(String str, Continuation continuation) {
            super(2, continuation);
            this.$loggingReason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalSceneInteractor.this.new C06211(this.$loggingReason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06211 c06211 = (C06211) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06211.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object value = CommunalSceneInteractor.this.currentScene.$$delegate_0.getValue();
            SceneKey sceneKey = CommunalScenes.Communal;
            boolean zAreEqual = Intrinsics.areEqual(value, sceneKey);
            Unit unit = Unit.INSTANCE;
            if (zAreEqual) {
                return unit;
            }
            CommunalSceneInteractor communalSceneInteractor = CommunalSceneInteractor.this;
            communalSceneInteractor.logger.logSceneChangeRequested((SceneKey) communalSceneInteractor.currentScene.$$delegate_0.getValue(), sceneKey, this.$loggingReason, true);
            CommunalSceneInteractor.access$notifyListeners(CommunalSceneInteractor.this, sceneKey, null);
            SceneDataSourceDelegator sceneDataSourceDelegator = CommunalSceneInteractor.this.repository.delegator;
            CommunalSceneRepositoryImpl.NoOpSceneDataSource noOpSceneDataSource = new CommunalSceneRepositoryImpl.NoOpSceneDataSource();
            noOpSceneDataSource.currentScene = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(sceneKey));
            noOpSceneDataSource.currentOverlays = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(EmptySet.INSTANCE));
            VarHandle.storeStoreFence();
            sceneDataSourceDelegator.setDelegate(noOpSceneDataSource);
            return unit;
        }
    }

    public CommunalSceneInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CommunalSceneRepositoryImpl communalSceneRepositoryImpl, CommunalSceneLogger communalSceneLogger, SceneInteractor sceneInteractor, KeyguardStateController keyguardStateController) {
        this.applicationScope = coroutineScope;
        this.mainImmediateDispatcher = coroutineDispatcher;
        this.repository = communalSceneRepositoryImpl;
        this.logger = communalSceneLogger;
        this.keyguardStateController = keyguardStateController;
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isLaunchingWidget = stateFlowImplMutableStateFlow;
        this.isLaunchingWidget = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        ReadonlyStateFlow readonlyStateFlow = communalSceneRepositoryImpl.communalContainerOrientation;
        CommunalSceneInteractor$special$$inlined$map$1 communalSceneInteractor$special$$inlined$map$1 = new CommunalSceneInteractor$special$$inlined$map$1();
        communalSceneInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        communalSceneInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.willRotateToPortrait = FlowKt.distinctUntilChanged(communalSceneInteractor$special$$inlined$map$1);
        SafeFlow safeFlowPairwiseBy = com.android.systemui.util.kotlin.FlowKt.pairwiseBy(communalSceneRepositoryImpl.communalContainerOrientation, bool, new CommunalSceneInteractor$rotatedToPortrait$1(3, null));
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.rotatedToPortrait = FlowKt.stateIn(safeFlowPairwiseBy, coroutineScope, startedEagerly, bool);
        this.onSceneAboutToChangeListener = new LinkedHashSet();
        SceneDataSource sceneDataSource = communalSceneRepositoryImpl.sceneDataSource;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(sceneDataSource.getCurrentScene(), sceneDataSource.getCurrentScene().getValue(), new CommunalSceneInteractor$currentScene$1(this, null)), coroutineScope, startedEagerly, sceneDataSource.getCurrentScene().getValue());
        this.currentScene = readonlyStateFlowStateIn;
        this.targetSceneChanged = FlowKt.stateIn(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(readonlyStateFlowStateIn, sceneDataSource.getCurrentScene().getValue(), new CommunalSceneInteractor$targetSceneChanged$1(3, null)), coroutineScope, startedEagerly, bool);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._editModeState = stateFlowImplMutableStateFlow2;
        ReadonlyStateFlow readonlyStateFlow2 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        this.editModeState = readonlyStateFlow2;
        ReadonlyStateFlow readonlyStateFlow3 = communalSceneRepositoryImpl.transitionState;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.onEach(readonlyStateFlow3, new CommunalSceneInteractor$transitionState$1(this, null)), coroutineScope, startedEagerly, readonlyStateFlow3.$$delegate_0.getValue());
        this.transitionState = readonlyStateFlowStateIn2;
        CommunalSceneInteractor$special$$inlined$map$2 communalSceneInteractor$special$$inlined$map$2 = new CommunalSceneInteractor$special$$inlined$map$2(0);
        communalSceneInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(communalSceneInteractor$special$$inlined$map$2, coroutineScope, startedEagerly, bool);
        this.isIdleOnCommunal = readonlyStateFlowStateIn3;
        CommunalSceneInteractor$special$$inlined$map$2 communalSceneInteractor$special$$inlined$map$22 = new CommunalSceneInteractor$special$$inlined$map$2(1);
        communalSceneInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        this.isIdleOnCommunalNotEditMode = BooleanFlowOperators.allOf(readonlyStateFlowStateIn3, communalSceneInteractor$special$$inlined$map$22);
        CommunalSceneInteractor$special$$inlined$map$2 communalSceneInteractor$special$$inlined$map$23 = new CommunalSceneInteractor$special$$inlined$map$2(2);
        communalSceneInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.isCommunalVisible = FlowKt.stateIn(communalSceneInteractor$special$$inlined$map$23, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        CommunalSceneInteractor$special$$inlined$map$2 communalSceneInteractor$special$$inlined$map$24 = new CommunalSceneInteractor$special$$inlined$map$2(3);
        communalSceneInteractor$special$$inlined$map$24.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        FlowKt.stateIn(communalSceneInteractor$special$$inlined$map$24, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        CommunalSceneInteractor$special$$inlined$map$2 communalSceneInteractor$special$$inlined$map$25 = new CommunalSceneInteractor$special$$inlined$map$2(4);
        communalSceneInteractor$special$$inlined$map$25.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.isCommunalSceneTransitioning = FlowKt.distinctUntilChanged(communalSceneInteractor$special$$inlined$map$25);
    }

    public static final void access$notifyListeners(CommunalSceneInteractor communalSceneInteractor, SceneKey sceneKey, KeyguardState keyguardState) {
        for (CommunalSceneTransitionInteractor communalSceneTransitionInteractor : communalSceneInteractor.onSceneAboutToChangeListener) {
            communalSceneTransitionInteractor.getClass();
            if (Intrinsics.areEqual(sceneKey, CommunalScenes.Blank) && keyguardState != null) {
                StateFlowImpl stateFlowImpl = communalSceneTransitionInteractor.repository.nextLockscreenTargetState;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, keyguardState);
            }
        }
    }

    public static /* synthetic */ void changeScene$default(CommunalSceneInteractor communalSceneInteractor, SceneKey sceneKey, String str, TransitionKey transitionKey, KeyguardState keyguardState, int i) {
        if ((i & 4) != 0) {
            transitionKey = null;
        }
        if ((i & 8) != 0) {
            keyguardState = null;
        }
        communalSceneInteractor.changeScene(sceneKey, str, transitionKey, keyguardState);
    }

    public static void snapToScene$default(CommunalSceneInteractor communalSceneInteractor, SceneKey sceneKey, String str, KeyguardState keyguardState, int i) {
        long j = (i & 4) != 0 ? 0L : 500L;
        if ((i & 8) != 0) {
            keyguardState = null;
        }
        CoroutineTracingKt.launchTraced$default(communalSceneInteractor.applicationScope, "CommunalSceneInteractor#snapToScene", communalSceneInteractor.mainImmediateDispatcher, null, new CommunalSceneInteractor$snapToScene$1(communalSceneInteractor, sceneKey, str, j, keyguardState, null), 4);
    }

    public final void changeScene(SceneKey sceneKey, String str, TransitionKey transitionKey, KeyguardState keyguardState) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "CommunalSceneInteractor#changeScene", this.mainImmediateDispatcher, null, new AnonymousClass1(sceneKey, str, transitionKey, keyguardState, null), 4);
    }

    public final void setIsLaunchingWidget(boolean z) {
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, this._isLaunchingWidget, null);
    }

    public final void showHubFromPowerButton() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "CommunalSceneInteractor#showHubFromPowerButton", this.mainImmediateDispatcher, null, new C06211("showing hub from power button", null), 4);
    }
}
