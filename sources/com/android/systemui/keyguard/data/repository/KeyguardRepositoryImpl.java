package com.android.systemui.keyguard.data.repository;

import android.content.Context;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeTransitionListener;
import com.android.systemui.dreams.DreamOverlayCallbackController;
import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.keyguard.shared.model.BiometricUnlockModel;
import com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel;
import com.android.systemui.keyguard.shared.model.DismissAction$None;
import com.android.systemui.keyguard.shared.model.DozeStateModel;
import com.android.systemui.keyguard.shared.model.StatusBarState;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardRepositoryImpl {
    public final StateFlowImpl _animateBottomAreaDozingTransitions;
    public final StateFlowImpl _biometricUnlockState;
    public final StateFlowImpl _canIgnoreAuthAndReturnToGone;
    public final StateFlowImpl _dismissAction;
    public final StateFlowImpl _dozeTimeTick;
    public final StateFlowImpl _isAodAvailable;
    public final StateFlowImpl _isDozing;
    public final StateFlowImpl _isKeyguardEnabled;
    public final StateFlowImpl _isQuickSettingsVisible;
    public final StateFlowImpl _keyguardAlpha;
    public final SharedFlowImpl _keyguardDone;
    public final StateFlowImpl _lastDozeTapToWakePosition;
    public final StateFlowImpl ambientIndicationVisible;
    public final ReadonlyStateFlow animateBottomAreaDozingTransitions;
    public final AuthController authController;
    public final ReadonlyStateFlow biometricUnlockState;
    public final ReadonlyStateFlow canIgnoreAuthAndReturnToGone;
    public final ReadonlyStateFlow dismissAction;
    public final ReadonlyStateFlow dozeTimeTick;
    public final DozeTransitionListener dozeTransitionListener;
    public final Flow dozeTransitionModel;
    public final DreamOverlayCallbackController dreamOverlayCallbackController;
    public final ReadonlyStateFlow faceSensorLocation;
    public final Flow fingerprintSensorLocation;
    public final StateFlowImpl hasTrust;
    public final ReadonlyStateFlow isAodAvailable;
    public final ReadonlyStateFlow isDozing;
    public final StateFlowImpl isDreaming;
    public final Flow isDreamingWithOverlay;
    public final Flow isEncryptedOrLockdown;
    public final StateFlowImpl isKeyguardDismissible;
    public final ReadonlyStateFlow isKeyguardEnabled;
    public final SharedFlowImpl isKeyguardGoingAway;
    public final StateFlowImpl isKeyguardOccluded;
    public final StateFlowImpl isKeyguardShowing;
    public final ReadonlyStateFlow isQuickSettingsVisible;
    public final ReadonlySharedFlow keyguardDone;
    public final SharedFlowImpl keyguardDoneAnimationsFinished;
    public final KeyguardStateController keyguardStateController;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final ReadonlyStateFlow lastDozeTapToWakePosition;
    public final StateFlowImpl lastRootViewTapPosition;
    public final StateFlowImpl onCameraLaunchDetected;
    public final StateFlowImpl panelAlpha;
    public final StateFlowImpl showDismissibleKeyguard;
    public final ReadonlyStateFlow statusBarState;
    public final SystemClock systemClock;
    public final StateFlowImpl topClippingBounds;
    public final UserTracker userTracker;
    public final StateFlowImpl zoomOut;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01451 implements FlowCollector {
            public static final C01451 INSTANCE = new C01451();

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).getClass();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardRepositoryImpl.this.new AnonymousClass1(continuation);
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
            StateFlowImpl stateFlowImpl = KeyguardRepositoryImpl.this.isKeyguardShowing;
            this.label = 1;
            stateFlowImpl.collect(C01451.INSTANCE, this);
            return coroutineSingletons;
        }
    }

    public KeyguardRepositoryImpl(StatusBarStateController statusBarStateController, KeyguardStateController keyguardStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, DozeTransitionListener dozeTransitionListener, AuthController authController, DreamOverlayCallbackController dreamOverlayCallbackController, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, Context context, SystemClock systemClock, FacePropertyRepositoryImpl facePropertyRepositoryImpl, UserTracker userTracker, LockPatternUtils lockPatternUtils) {
        this.keyguardStateController = keyguardStateController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.dozeTransitionListener = dozeTransitionListener;
        this.authController = authController;
        this.dreamOverlayCallbackController = dreamOverlayCallbackController;
        this.systemClock = systemClock;
        this.userTracker = userTracker;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(DismissAction$None.INSTANCE);
        this._dismissAction = stateFlowImplMutableStateFlow;
        this.dismissAction = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._keyguardDone = sharedFlowImplMutableSharedFlow$default;
        this.keyguardDone = new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow$default);
        this.keyguardDoneAnimationsFinished = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._animateBottomAreaDozingTransitions = stateFlowImplMutableStateFlow2;
        this.animateBottomAreaDozingTransitions = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        Float fValueOf = Float.valueOf(1.0f);
        this._keyguardAlpha = StateFlowKt.MutableStateFlow(fValueOf);
        this.onCameraLaunchDetected = StateFlowKt.MutableStateFlow(new CameraLaunchSourceModel(null, false, 7));
        this.panelAlpha = StateFlowKt.MutableStateFlow(fValueOf);
        this.zoomOut = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        this.topClippingBounds = StateFlowKt.MutableStateFlow(null);
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        this.isKeyguardShowing = StateFlowKt.MutableStateFlow(Boolean.valueOf(keyguardStateControllerImpl.mShowing));
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isAodAvailable = stateFlowImplMutableStateFlow3;
        this.isAodAvailable = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        this.isKeyguardOccluded = StateFlowKt.MutableStateFlow(Boolean.valueOf(keyguardStateControllerImpl.mOccluded));
        this.isKeyguardDismissible = StateFlowKt.MutableStateFlow(Boolean.valueOf(keyguardStateController.isUnlocked()));
        KeyguardStateControllerImpl keyguardStateControllerImpl2 = (KeyguardStateControllerImpl) keyguardStateController;
        this.hasTrust = StateFlowKt.MutableStateFlow(Boolean.valueOf(keyguardStateControllerImpl2.mCanDismissLockScreen));
        this.isKeyguardGoingAway = SharedFlowKt.MutableSharedFlow$default(0, 3, BufferOverflow.DROP_OLDEST, 1);
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(Boolean.valueOf(!lockPatternUtils.isLockScreenDisabled(((UserTrackerImpl) userTracker).getUserId())));
        this._isKeyguardEnabled = stateFlowImplMutableStateFlow4;
        this.isKeyguardEnabled = new ReadonlyStateFlow(stateFlowImplMutableStateFlow4);
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(bool);
        this._canIgnoreAuthAndReturnToGone = stateFlowImplMutableStateFlow5;
        this.canIgnoreAuthAndReturnToGone = new ReadonlyStateFlow(stateFlowImplMutableStateFlow5);
        StateFlowImpl stateFlowImplMutableStateFlow6 = StateFlowKt.MutableStateFlow(Boolean.valueOf(statusBarStateController.isDozing()));
        this._isDozing = stateFlowImplMutableStateFlow6;
        this.isDozing = new ReadonlyStateFlow(stateFlowImplMutableStateFlow6);
        StateFlowImpl stateFlowImplMutableStateFlow7 = StateFlowKt.MutableStateFlow(0L);
        this._dozeTimeTick = stateFlowImplMutableStateFlow7;
        this.dozeTimeTick = new ReadonlyStateFlow(stateFlowImplMutableStateFlow7);
        this.showDismissibleKeyguard = StateFlowKt.MutableStateFlow(0L);
        StateFlowImpl stateFlowImplMutableStateFlow8 = StateFlowKt.MutableStateFlow(null);
        this._lastDozeTapToWakePosition = stateFlowImplMutableStateFlow8;
        this.lastDozeTapToWakePosition = new ReadonlyStateFlow(stateFlowImplMutableStateFlow8);
        this.lastRootViewTapPosition = StateFlowKt.MutableStateFlow(null);
        this.ambientIndicationVisible = StateFlowKt.MutableStateFlow(bool);
        this.isDreamingWithOverlay = FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new KeyguardRepositoryImpl$isDreamingWithOverlay$1(this, null)));
        this.isDreaming = StateFlowKt.MutableStateFlow(bool);
        this.dozeTransitionModel = FlowConflatedKt.conflatedCallbackFlow(new KeyguardRepositoryImpl$dozeTransitionModel$1(this, null));
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new KeyguardRepositoryImpl$isEncryptedOrLockdown$1(this, null));
        KeyguardRepositoryImpl$special$$inlined$filter$1 keyguardRepositoryImpl$special$$inlined$filter$1 = new KeyguardRepositoryImpl$special$$inlined$filter$1();
        keyguardRepositoryImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowConflatedCallbackFlow;
        keyguardRepositoryImpl$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isEncryptedOrLockdown = FlowKt.flowOn(FlowKt.mapLatest(FlowKt.onStart(keyguardRepositoryImpl$special$$inlined$filter$1, new KeyguardRepositoryImpl$isEncryptedOrLockdown$3(this, null)), new KeyguardRepositoryImpl$isEncryptedOrLockdown$4(this, null)), coroutineDispatcher);
        this.statusBarState = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new KeyguardRepositoryImpl$statusBarState$1(statusBarStateController, this, null)), coroutineScope, SharingStarted.Companion.Eagerly, statusBarStateIntToObject(statusBarStateController.getState()));
        StateFlowImpl stateFlowImplMutableStateFlow9 = StateFlowKt.MutableStateFlow(new BiometricUnlockModel(BiometricUnlockMode.NONE, null));
        this._biometricUnlockState = stateFlowImplMutableStateFlow9;
        this.biometricUnlockState = new ReadonlyStateFlow(stateFlowImplMutableStateFlow9);
        this.fingerprintSensorLocation = FlowConflatedKt.conflatedCallbackFlow(new KeyguardRepositoryImpl$fingerprintSensorLocation$1(this, null));
        this.faceSensorLocation = facePropertyRepositoryImpl.sensorLocation;
        StateFlowImpl stateFlowImplMutableStateFlow10 = StateFlowKt.MutableStateFlow(bool);
        this._isQuickSettingsVisible = stateFlowImplMutableStateFlow10;
        this.isQuickSettingsVisible = new ReadonlyStateFlow(stateFlowImplMutableStateFlow10);
        KeyguardRepositoryImpl$callback$1 keyguardRepositoryImpl$callback$1 = new KeyguardRepositoryImpl$callback$1();
        keyguardRepositoryImpl$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        keyguardStateControllerImpl2.addCallback(keyguardRepositoryImpl$callback$1);
        Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
        KeyguardRepositoryImpl$$ExternalSyntheticLambda0 keyguardRepositoryImpl$$ExternalSyntheticLambda0 = new KeyguardRepositoryImpl$$ExternalSyntheticLambda0();
        keyguardRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        keyguardRepositoryImpl$$ExternalSyntheticLambda0.f$1 = keyguardRepositoryImpl$callback$1;
        VarHandle.storeStoreFence();
        jobLaunchTraced$default.invokeOnCompletion(keyguardRepositoryImpl$$ExternalSyntheticLambda0);
    }

    public static final DozeStateModel access$dozeMachineStateToModel(KeyguardRepositoryImpl keyguardRepositoryImpl, DozeMachine.State state) {
        keyguardRepositoryImpl.getClass();
        switch (state.ordinal()) {
            case 0:
                return DozeStateModel.UNINITIALIZED;
            case 1:
                return DozeStateModel.INITIALIZED;
            case 2:
                return DozeStateModel.DOZE;
            case 3:
                return DozeStateModel.DOZE_SUSPEND_TRIGGERS;
            case 4:
                return DozeStateModel.DOZE_AOD;
            case 5:
                return DozeStateModel.DOZE_REQUEST_PULSE;
            case 6:
                return DozeStateModel.DOZE_PULSING;
            case 7:
                return DozeStateModel.DOZE_PULSING_BRIGHT;
            case 8:
                return DozeStateModel.DOZE_PULSING_WITHOUT_UI;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return DozeStateModel.DOZE_PULSING_AUTH_UI;
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return DozeStateModel.DOZE_PULSE_DONE;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return DozeStateModel.FINISH;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                return DozeStateModel.DOZE_AOD_PAUSED;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                return DozeStateModel.DOZE_AOD_PAUSING;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                return DozeStateModel.DOZE_AOD_DOCKED;
            case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                return DozeStateModel.DOZE_AOD_MINMODE;
            default:
                throw new IllegalArgumentException("Invalid DozeMachine.State: state");
        }
    }

    public static StatusBarState statusBarStateIntToObject(int i) {
        if (i == 0) {
            return StatusBarState.SHADE;
        }
        if (i == 1) {
            return StatusBarState.KEYGUARD;
        }
        if (i == 2) {
            return StatusBarState.SHADE_LOCKED;
        }
        throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Invalid StatusBarState value: "));
    }

    public final boolean isKeyguardShowing() {
        return ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing;
    }
}
