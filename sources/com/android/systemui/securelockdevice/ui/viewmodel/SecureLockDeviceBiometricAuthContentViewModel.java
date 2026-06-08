package com.android.systemui.securelockdevice.ui.viewmodel;

import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.DebugSysProps;
import com.android.app.tracing.coroutines.TraceContextElementKt;
import com.android.app.tracing.coroutines.TraceStorage;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.shared.model.BiometricModality;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptAuthState;
import com.android.systemui.bouncer.domain.interactor.BouncerActionButtonInteractor;
import com.android.systemui.bouncer.shared.model.SecureLockDeviceBouncerActionButtonModel;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor;
import com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$1;
import com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$3;
import com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor$special$$inlined$map$7;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFingerprintAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.deviceentry.ui.viewmodel.AlternateBouncerUdfpsAccessibilityOverlayViewModel;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor$$ExternalSyntheticLambda3;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SecureLockDeviceBiometricAuthContentViewModel extends HydratedActivatable {
    public final StateFlowImpl _canTryAgainNow;
    public final StateFlowImpl _isAuthenticated;
    public final StateFlowImpl _isAuthenticating;
    public final StateFlowImpl _isReadyToDismissBiometricAuth;
    public final StateFlowImpl _showingError;
    public final ParcelableSnapshotMutableState actionButton$delegate;
    public final BouncerActionButtonInteractor actionButtonInteractor;
    public final BouncerHapticPlayer bouncerHapticPlayer;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 canTryAgainNow;
    public final SystemUIDeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    public StandaloneCoroutine displayErrorJob;
    public final long displayErrorLength;
    public final Flow enrolledStrongBiometrics;
    public final BiometricMessageInteractor$special$$inlined$map$7 faceErrorMessage;
    public final BiometricMessageInteractor$special$$inlined$map$3 faceFailureMessage;
    public final BiometricMessageInteractor$special$$inlined$map$1 faceHelpMessage;
    public final SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 faceSuccessStatus;
    public final BiometricMessageInteractor$special$$inlined$map$1 fingerprintErrorMessage;
    public final ChannelFlowTransformLatest fingerprintFailureMessage;
    public final BiometricMessageInteractor$special$$inlined$map$1 fingerprintHelpMessage;
    public final DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 fingerprintSuccessStatus;
    public final Lazy iconViewModel$delegate;
    public final InteractionJankMonitor interactionJankMonitor;
    public final ReadonlyStateFlow isAuthenticated;
    public final ReadonlyStateFlow isAuthenticating;
    public final ParcelableSnapshotMutableState isAuthenticationComplete$delegate;
    public final ParcelableSnapshotMutableState isReadyToDismissBiometricAuth$delegate;
    public final SecureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1 isRetrySupported;
    public final ParcelableSnapshotMutableState isVisible$delegate;
    public final ParcelableSnapshotMutableState lastAnimatedFaceAuthSuccessTime$delegate;
    public final ReadonlyStateFlow requiresStrongBiometricAuthForSecureLockDevice;
    public final SecureLockDeviceInteractor secureLockDeviceInteractor;
    public final ParcelableSnapshotMutableState shouldListenForBiometricAuth$delegate;
    public final ReadonlyStateFlow showingError;
    public final AlternateBouncerUdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel;

    /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$1, reason: invalid class name */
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
            SecureLockDeviceBiometricAuthContentViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C03191 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                public /* synthetic */ C03191(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            WithPrev withPrev = (WithPrev) obj;
                            boolean zBooleanValue = ((Boolean) withPrev.previousValue).booleanValue();
                            boolean zBooleanValue2 = ((Boolean) withPrev.newValue).booleanValue();
                            if (!zBooleanValue && zBooleanValue2) {
                                SecureLockDeviceInteractor secureLockDeviceInteractor = this.this$0.secureLockDeviceInteractor;
                                secureLockDeviceInteractor.logBuffer.log("SecureLockDeviceInteractor", LogLevel.DEBUG, "onBiometricAuthRequested", null);
                                secureLockDeviceInteractor.resetBiometricAuthState(true);
                                StateFlowImpl stateFlowImpl = secureLockDeviceInteractor._isFullyUnlockedAndReadyToDismiss;
                                Boolean bool = Boolean.FALSE;
                                stateFlowImpl.getClass();
                                stateFlowImpl.updateState(null, bool);
                                StateFlowImpl stateFlowImpl2 = secureLockDeviceInteractor._isBiometricAuthVisible;
                                Boolean bool2 = Boolean.TRUE;
                                stateFlowImpl2.getClass();
                                stateFlowImpl2.updateState(null, bool2);
                                SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = secureLockDeviceInteractor.deviceEntryFaceAuthInteractor;
                                systemUIDeviceEntryFaceAuthInteractor.getClass();
                                systemUIDeviceEntryFaceAuthInteractor.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_UPDATED_BIOMETRIC_ENABLED_ON_KEYGUARD, false);
                            }
                            break;
                        case 1:
                            SecureLockDeviceBouncerActionButtonModel secureLockDeviceBouncerActionButtonModel = (SecureLockDeviceBouncerActionButtonModel) obj;
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            if (!(secureLockDeviceBouncerActionButtonModel instanceof SecureLockDeviceBouncerActionButtonModel.ConfirmStrongBiometricAuthButtonModel) && !(secureLockDeviceBouncerActionButtonModel instanceof SecureLockDeviceBouncerActionButtonModel.TryAgainButtonModel)) {
                                secureLockDeviceBouncerActionButtonModel = null;
                            }
                            secureLockDeviceBiometricAuthContentViewModel.actionButton$delegate.setValue(secureLockDeviceBouncerActionButtonModel);
                            break;
                        case 2:
                            PromptAuthState promptAuthState = (PromptAuthState) obj;
                            SecureLockDeviceInteractor secureLockDeviceInteractor2 = this.this$0.secureLockDeviceInteractor;
                            LogBuffer logBuffer = secureLockDeviceInteractor2.logBuffer;
                            LogMessage logMessageObtain = logBuffer.obtain("SecureLockDeviceInteractor", LogLevel.DEBUG, new SecureLockDeviceInteractor$$ExternalSyntheticLambda3(2), null);
                            ((LogMessageImpl) logMessageObtain).str1 = promptAuthState.toString();
                            logBuffer.commit(logMessageObtain);
                            boolean z = promptAuthState.needsUserConfirmation;
                            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, secureLockDeviceInteractor2._showConfirmBiometricAuthButton, null);
                            SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor2 = secureLockDeviceInteractor2.deviceEntryFaceAuthInteractor;
                            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, systemUIDeviceEntryFaceAuthInteractor2._pendingFaceAuthConfirmationInSecureLockDevice, null);
                            systemUIDeviceEntryFaceAuthInteractor2.repository.cancel();
                            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(promptAuthState.isAuthenticated && !z, secureLockDeviceInteractor2._strongBiometricAuthenticationComplete, null);
                            break;
                        case 3:
                            Boolean bool3 = (Boolean) obj;
                            boolean zBooleanValue3 = bool3.booleanValue();
                            SecureLockDeviceInteractor secureLockDeviceInteractor3 = this.this$0.secureLockDeviceInteractor;
                            LogBuffer logBuffer2 = secureLockDeviceInteractor3.logBuffer;
                            LogMessage logMessageObtain2 = logBuffer2.obtain("SecureLockDeviceInteractor", LogLevel.DEBUG, new SecureLockDeviceInteractor$$ExternalSyntheticLambda3(1), null);
                            ((LogMessageImpl) logMessageObtain2).bool1 = zBooleanValue3;
                            logBuffer2.commit(logMessageObtain2);
                            StateFlowImpl stateFlowImpl3 = secureLockDeviceInteractor3._showTryAgainButton;
                            stateFlowImpl3.getClass();
                            stateFlowImpl3.updateState(null, bool3);
                            SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor3 = secureLockDeviceInteractor3.deviceEntryFaceAuthInteractor;
                            StateFlowImpl stateFlowImpl4 = systemUIDeviceEntryFaceAuthInteractor3._pendingRetryBiometricAuthInSecureLockDevice;
                            stateFlowImpl4.getClass();
                            stateFlowImpl4.updateState(null, bool3);
                            systemUIDeviceEntryFaceAuthInteractor3.repository.cancel();
                            break;
                        case 4:
                            Boolean bool4 = (Boolean) obj;
                            boolean zBooleanValue4 = bool4.booleanValue();
                            SecureLockDeviceInteractor secureLockDeviceInteractor4 = this.this$0.secureLockDeviceInteractor;
                            LogBuffer logBuffer3 = secureLockDeviceInteractor4.logBuffer;
                            LogMessage logMessageObtain3 = logBuffer3.obtain("SecureLockDeviceInteractor", LogLevel.DEBUG, new SecureLockDeviceInteractor$$ExternalSyntheticLambda3(3), null);
                            ((LogMessageImpl) logMessageObtain3).bool1 = zBooleanValue4;
                            logBuffer3.commit(logMessageObtain3);
                            StateFlowImpl stateFlowImpl5 = secureLockDeviceInteractor4._showingError;
                            stateFlowImpl5.getClass();
                            stateFlowImpl5.updateState(null, bool4);
                            break;
                        default:
                            ((Boolean) obj).getClass();
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel2 = this.this$0;
                            SecureLockDeviceInteractor secureLockDeviceInteractor5 = secureLockDeviceBiometricAuthContentViewModel2.secureLockDeviceInteractor;
                            secureLockDeviceInteractor5.logBuffer.log("SecureLockDeviceInteractor", LogLevel.DEBUG, "onReadyToDismissBiometricAuth", null);
                            StateFlowImpl stateFlowImpl6 = secureLockDeviceInteractor5._isFullyUnlockedAndReadyToDismiss;
                            Boolean bool5 = Boolean.TRUE;
                            stateFlowImpl6.getClass();
                            stateFlowImpl6.updateState(null, bool5);
                            secureLockDeviceBiometricAuthContentViewModel2.isVisible$delegate.setValue(Boolean.FALSE);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SafeFlow safeFlowPairwise = FlowKt.pairwise(this.this$0.requiresStrongBiometricAuthForSecureLockDevice, Boolean.FALSE);
                    SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                    C03191 c03191 = new C03191(0);
                    c03191.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (safeFlowPairwise.collect(c03191, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03202 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

            /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ CoroutineScope $$this$launch;
                /* synthetic */ boolean Z$0;
                int label;
                final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C03211 extends SuspendLambda implements Function2 {
                    int I$0;
                    int I$1;
                    int I$2;
                    private /* synthetic */ Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03211(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C03211 c03211 = new C03211(this.this$0, continuation);
                        c03211.L$0 = obj;
                        return c03211;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((C03211) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                        return CoroutineSingletons.COROUTINE_SUSPENDED;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        TraceStorage traceStorage;
                        TraceStorage traceStorage2;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        try {
                            if (i != 0) {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                throw new KotlinNothingValueException();
                            }
                            ResultKt.throwOnFailure(obj);
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            if (DebugSysProps.coroutineTracingEnabled && (traceStorage2 = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                                traceStorage2.beginCoroutineTrace("iconViewModel");
                            }
                            BiometricAuthIconViewModel iconViewModel = secureLockDeviceBiometricAuthContentViewModel.getIconViewModel();
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.I$2 = 0;
                            this.label = 1;
                            iconViewModel.activate(this);
                            return coroutineSingletons;
                        } catch (Throwable th) {
                            if (DebugSysProps.coroutineTracingEnabled && (traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                                traceStorage.endCoroutineTrace();
                            }
                            throw th;
                        }
                    }
                }

                /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C03222 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03222(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new C03222(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((C03222) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        int i2 = 1;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            Flow flow = secureLockDeviceBiometricAuthContentViewModel.actionButtonInteractor.secureLockDeviceActionButton;
                            AnonymousClass1.C03191 c03191 = new AnonymousClass1.C03191(i2);
                            c03191.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flow.collect(c03191, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass3 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass3(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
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
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            ReadonlyStateFlow readonlyStateFlow = secureLockDeviceBiometricAuthContentViewModel.isAuthenticated;
                            AnonymousClass1.C03191 c03191 = new AnonymousClass1.C03191(2);
                            c03191.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (readonlyStateFlow.$$delegate_0.collect(c03191, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$4, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass4 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass4(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass4(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = secureLockDeviceBiometricAuthContentViewModel.canTryAgainNow;
                            AnonymousClass1.C03191 c03191 = new AnonymousClass1.C03191(3);
                            c03191.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.collect(c03191, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$5, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass5 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass5(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass5(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                            ReadonlyStateFlow readonlyStateFlow = secureLockDeviceBiometricAuthContentViewModel.showingError;
                            AnonymousClass1.C03191 c03191 = new AnonymousClass1.C03191(4);
                            c03191.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                            VarHandle.storeStoreFence();
                            this.label = 1;
                            if (readonlyStateFlow.$$delegate_0.collect(c03191, this) == coroutineSingletons) {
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

                /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6, reason: invalid class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class AnonymousClass6 extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass6(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                        super(2, continuation);
                        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        return new AnonymousClass6(this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i = this.label;
                        if (i != 0) {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        ResultKt.throwOnFailure(obj);
                        SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                        StateFlowImpl stateFlowImpl = secureLockDeviceBiometricAuthContentViewModel._isReadyToDismissBiometricAuth;
                        AnonymousClass1.C03191 c03191 = new AnonymousClass1.C03191(5);
                        c03191.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6$invokeSuspend$$inlined$filter$1$2 secureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6$invokeSuspend$$inlined$filter$1$2 = new SecureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6$invokeSuspend$$inlined$filter$1$2();
                        secureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c03191;
                        VarHandle.storeStoreFence();
                        stateFlowImpl.collect(secureLockDeviceBiometricAuthContentViewModel$onActivated$2$2$1$6$invokeSuspend$$inlined$filter$1$2, this);
                        return coroutineSingletons;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(CoroutineScope coroutineScope, SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$$this$launch = coroutineScope;
                    this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$launch, this.this$0, continuation);
                    anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    AnonymousClass1 anonymousClass1 = (AnonymousClass1) create(bool, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    anonymousClass1.invokeSuspend(unit);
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
                    if (z) {
                        BuildersKt.launch$default(this.$$this$launch, null, null, new C03211(this.this$0, null), 3);
                        this.this$0.showAuthenticating(false);
                        SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                        CoroutineScope coroutineScope = this.$$this$launch;
                        secureLockDeviceBiometricAuthContentViewModel.getClass();
                        BuildersKt.launch$default(coroutineScope, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$1(secureLockDeviceBiometricAuthContentViewModel, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$2(secureLockDeviceBiometricAuthContentViewModel, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$3(secureLockDeviceBiometricAuthContentViewModel, null), 3);
                        BuildersKt.launch$default(coroutineScope, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFaceMessages$4(secureLockDeviceBiometricAuthContentViewModel, null), 3);
                        SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel2 = this.this$0;
                        CoroutineScope coroutineScope2 = this.$$this$launch;
                        secureLockDeviceBiometricAuthContentViewModel2.getClass();
                        BuildersKt.launch$default(coroutineScope2, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$1(secureLockDeviceBiometricAuthContentViewModel2, null), 3);
                        BuildersKt.launch$default(coroutineScope2, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$2(secureLockDeviceBiometricAuthContentViewModel2, null), 3);
                        BuildersKt.launch$default(coroutineScope2, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$3(secureLockDeviceBiometricAuthContentViewModel2, null), 3);
                        BuildersKt.launch$default(coroutineScope2, null, null, new SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$4(secureLockDeviceBiometricAuthContentViewModel2, null), 3);
                        BuildersKt.launch$default(this.$$this$launch, null, null, new C03222(this.this$0, null), 3);
                        BuildersKt.launch$default(this.$$this$launch, null, null, new AnonymousClass3(this.this$0, null), 3);
                        BuildersKt.launch$default(this.$$this$launch, null, null, new AnonymousClass4(this.this$0, null), 3);
                        BuildersKt.launch$default(this.$$this$launch, null, null, new AnonymousClass5(this.this$0, null), 3);
                        BuildersKt.launch$default(this.$$this$launch, null, null, new AnonymousClass6(this.this$0, null), 3);
                    } else {
                        StateFlowImpl stateFlowImpl = this.this$0._isAuthenticating;
                        Boolean bool = Boolean.FALSE;
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, bool);
                        StateFlowImpl stateFlowImpl2 = this.this$0._showingError;
                        stateFlowImpl2.getClass();
                        stateFlowImpl2.updateState(null, bool);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03202(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03202 c03202 = new C03202(this.this$0, continuation);
                c03202.L$0 = obj;
                return c03202;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03202) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                    ReadonlyStateFlow readonlyStateFlow = secureLockDeviceBiometricAuthContentViewModel.secureLockDeviceInteractor.isBiometricAuthVisible;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(coroutineScope, secureLockDeviceBiometricAuthContentViewModel, null);
                    this.L$0 = null;
                    this.label = 1;
                    if (kotlinx.coroutines.flow.FlowKt.collectLatest(readonlyStateFlow, anonymousClass1, this) == coroutineSingletons) {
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
            AnonymousClass2 anonymousClass2 = SecureLockDeviceBiometricAuthContentViewModel.this.new AnonymousClass2(continuation);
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
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(SecureLockDeviceBiometricAuthContentViewModel.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C03202(SecureLockDeviceBiometricAuthContentViewModel.this, null), 3);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onConfirmButtonClicked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07591 extends SuspendLambda implements Function1 {
        int label;

        public C07591(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return SecureLockDeviceBiometricAuthContentViewModel.this.new C07591(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((C07591) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = SecureLockDeviceBiometricAuthContentViewModel.this;
                this.label = 1;
                secureLockDeviceBiometricAuthContentViewModel.getClass();
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new SecureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2(secureLockDeviceBiometricAuthContentViewModel, null));
                if (objCoroutineScope != coroutineSingletons) {
                    objCoroutineScope = unit;
                }
                if (objCoroutineScope == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$showAuthenticated$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07602 extends SuspendLambda implements Function2 {
        final /* synthetic */ BiometricModality $modality;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07602(BiometricModality biometricModality, Continuation continuation) {
            super(2, continuation);
            this.$modality = biometricModality;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SecureLockDeviceBiometricAuthContentViewModel.this.new C07602(this.$modality, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C07602 c07602 = (C07602) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c07602.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StateFlowImpl stateFlowImpl = SecureLockDeviceBiometricAuthContentViewModel.this._isAuthenticating;
            Boolean bool = Boolean.FALSE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = SecureLockDeviceBiometricAuthContentViewModel.this;
            BiometricModality biometricModality = this.$modality;
            secureLockDeviceBiometricAuthContentViewModel.getClass();
            boolean z = biometricModality == BiometricModality.Face;
            StateFlowImpl stateFlowImpl2 = SecureLockDeviceBiometricAuthContentViewModel.this._isAuthenticated;
            PromptAuthState promptAuthState = new PromptAuthState(true, this.$modality, z, 8);
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, promptAuthState);
            if (!z) {
                SecureLockDeviceBiometricAuthContentViewModel.this.secureLockDeviceInteractor.suppressBouncerMessages();
                SecureLockDeviceBiometricAuthContentViewModel.this.bouncerHapticPlayer.playAuthenticationFeedback(true);
            }
            StateFlowImpl stateFlowImpl3 = SecureLockDeviceBiometricAuthContentViewModel.this._showingError;
            stateFlowImpl3.getClass();
            stateFlowImpl3.updateState(null, bool);
            StandaloneCoroutine standaloneCoroutine = SecureLockDeviceBiometricAuthContentViewModel.this.displayErrorJob;
            if (standaloneCoroutine != null) {
                standaloneCoroutine.cancel(null);
            }
            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel2 = SecureLockDeviceBiometricAuthContentViewModel.this;
            secureLockDeviceBiometricAuthContentViewModel2.displayErrorJob = null;
            if (z) {
                secureLockDeviceBiometricAuthContentViewModel2.showHelp();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$showTemporaryError$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07612 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $authenticateAfterError;
        final /* synthetic */ BiometricModality $failedModality;
        final /* synthetic */ boolean $hapticFeedback;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$showTemporaryError$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $authenticateAfterError;
            int label;
            final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, boolean z, Continuation continuation) {
                super(2, continuation);
                this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
                this.$authenticateAfterError = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$authenticateAfterError, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.this$0.displayErrorLength;
                    this.label = 1;
                    if (DelayKt.delay(j, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (this.$authenticateAfterError) {
                    this.this$0.showAuthenticating(false);
                } else {
                    this.this$0.showHelp();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07612(BiometricModality biometricModality, boolean z, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.$failedModality = biometricModality;
            this.$hapticFeedback = z;
            this.$authenticateAfterError = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C07612 c07612 = SecureLockDeviceBiometricAuthContentViewModel.this.new C07612(this.$failedModality, this.$hapticFeedback, this.$authenticateAfterError, continuation);
            c07612.L$0 = obj;
            return c07612;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C07612 c07612 = (C07612) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c07612.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = ((PromptAuthState) SecureLockDeviceBiometricAuthContentViewModel.this._isAuthenticated.getValue()).isAuthenticated;
            Unit unit = Unit.INSTANCE;
            if (z) {
                return unit;
            }
            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(this.$failedModality == BiometricModality.Face, SecureLockDeviceBiometricAuthContentViewModel.this._canTryAgainNow, null);
            StateFlowImpl stateFlowImpl = SecureLockDeviceBiometricAuthContentViewModel.this._isAuthenticating;
            Boolean bool = Boolean.FALSE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
            StateFlowImpl stateFlowImpl2 = SecureLockDeviceBiometricAuthContentViewModel.this._showingError;
            Boolean bool2 = Boolean.TRUE;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, bool2);
            StateFlowImpl stateFlowImpl3 = SecureLockDeviceBiometricAuthContentViewModel.this._isAuthenticated;
            PromptAuthState promptAuthState = new PromptAuthState(false, (BiometricModality) null, false, 14);
            stateFlowImpl3.getClass();
            stateFlowImpl3.updateState(null, promptAuthState);
            if (this.$hapticFeedback) {
                SecureLockDeviceBiometricAuthContentViewModel.this.bouncerHapticPlayer.playAuthenticationFeedback(false);
            }
            StandaloneCoroutine standaloneCoroutine = SecureLockDeviceBiometricAuthContentViewModel.this.displayErrorJob;
            if (standaloneCoroutine != null) {
                standaloneCoroutine.cancel(null);
            }
            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = SecureLockDeviceBiometricAuthContentViewModel.this;
            secureLockDeviceBiometricAuthContentViewModel.displayErrorJob = BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(secureLockDeviceBiometricAuthContentViewModel, this.$authenticateAfterError, null), 3);
            return unit;
        }
    }

    public SecureLockDeviceBiometricAuthContentViewModel(AccessibilityManager accessibilityManager, BouncerActionButtonInteractor bouncerActionButtonInteractor, BiometricAuthIconViewModel.Factory factory, BiometricMessageInteractor biometricMessageInteractor, BouncerHapticPlayer bouncerHapticPlayer, SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, SecureLockDeviceInteractor secureLockDeviceInteractor, AlternateBouncerUdfpsAccessibilityOverlayViewModel alternateBouncerUdfpsAccessibilityOverlayViewModel, InteractionJankMonitor interactionJankMonitor) {
        super(true);
        this.actionButtonInteractor = bouncerActionButtonInteractor;
        this.bouncerHapticPlayer = bouncerHapticPlayer;
        this.deviceEntryFaceAuthInteractor = systemUIDeviceEntryFaceAuthInteractor;
        this.secureLockDeviceInteractor = secureLockDeviceInteractor;
        this.udfpsAccessibilityOverlayViewModel = alternateBouncerUdfpsAccessibilityOverlayViewModel;
        this.interactionJankMonitor = interactionJankMonitor;
        secureLockDeviceInteractor.getClass();
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = secureLockDeviceInteractor.shouldListenForBiometricAuth;
        Boolean bool = Boolean.FALSE;
        this.shouldListenForBiometricAuth$delegate = this.hydrator.hydratedStateOf("shouldListenForBiometricAuth", bool, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1);
        Flow flow = (Flow) secureLockDeviceInteractor.enrolledStrongBiometricModalities$delegate.getValue();
        this.enrolledStrongBiometrics = flow;
        this.requiresStrongBiometricAuthForSecureLockDevice = secureLockDeviceInteractor.requiresStrongBiometricAuthForSecureLockDevice;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isAuthenticating = stateFlowImplMutableStateFlow;
        this.isAuthenticating = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._showingError = stateFlowImplMutableStateFlow2;
        this.showingError = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(new PromptAuthState(false, (BiometricModality) null, false, 14));
        this._isAuthenticated = stateFlowImplMutableStateFlow3;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        this.isAuthenticated = readonlyStateFlow;
        SecureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1 secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1 = new SecureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1(0);
        secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isAuthenticationComplete$delegate = this.hydrator.hydratedStateOf("isAuthenticationComplete", bool, secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1);
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._isReadyToDismissBiometricAuth = stateFlowImplMutableStateFlow4;
        this.isReadyToDismissBiometricAuth$delegate = this.hydrator.hydratedStateOf("isReadyToDismissBiometricAuth", bool, stateFlowImplMutableStateFlow4);
        this.isVisible$delegate = SnapshotStateKt.mutableStateOf$default(bool);
        SecureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0 secureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0 = new SecureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0();
        secureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0.f$0 = factory;
        secureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.iconViewModel$delegate = LazyKt__LazyJVMKt.lazy(secureLockDeviceBiometricAuthContentViewModel$$ExternalSyntheticLambda0);
        SecureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1 secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$12 = new SecureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$1(1);
        secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.isRetrySupported = secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$12;
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(bool);
        this._canTryAgainNow = stateFlowImplMutableStateFlow5;
        this.canTryAgainNow = kotlinx.coroutines.flow.FlowKt.combine(stateFlowImplMutableStateFlow5, readonlyStateFlow, secureLockDeviceBiometricAuthContentViewModel$special$$inlined$map$12, new SecureLockDeviceBiometricAuthContentViewModel$canTryAgainNow$1(4, null));
        this.actionButton$delegate = SnapshotStateKt.mutableStateOf$default(null);
        this.faceHelpMessage = biometricMessageInteractor.faceHelpMessage;
        this.faceErrorMessage = biometricMessageInteractor.faceErrorMessage;
        this.faceFailureMessage = biometricMessageInteractor.faceFailureMessage;
        this.fingerprintHelpMessage = biometricMessageInteractor.fingerprintHelpMessage;
        this.fingerprintErrorMessage = biometricMessageInteractor.fingerprintErrorMessage;
        this.fingerprintFailureMessage = biometricMessageInteractor.fingerprintFailMessage;
        this.fingerprintSuccessStatus = deviceEntryFingerprintAuthInteractor.fingerprintSuccess;
        this.faceSuccessStatus = systemUIDeviceEntryFaceAuthInteractor.faceSuccess;
        this.lastAnimatedFaceAuthSuccessTime$delegate = SnapshotStateKt.mutableStateOf$default(null);
        this.displayErrorLength = accessibilityManager.getRecommendedTimeoutMillis(2000, 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$hasFingerprint(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel r4, kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1
            if (r0 == 0) goto L16
            r0 = r5
            com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1 r0 = (com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1 r0 = new com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$hasFingerprint$1
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.flow.Flow r4 = r4.enrolledStrongBiometrics
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.first(r0, r4)
            if (r5 != r1) goto L40
            return r1
        L40:
            com.android.systemui.biometrics.shared.model.BiometricModalities r5 = (com.android.systemui.biometrics.shared.model.BiometricModalities) r5
            boolean r4 = r5.getHasFingerprint()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel.access$hasFingerprint(com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static /* synthetic */ Object showTemporaryError$default(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, boolean z, BiometricModality biometricModality, SuspendLambda suspendLambda, int i) {
        boolean z2 = (i & 2) != 0;
        if ((i & 4) != 0) {
            biometricModality = BiometricModality.None;
        }
        return secureLockDeviceBiometricAuthContentViewModel.showTemporaryError(z, z2, biometricModality, suspendLambda);
    }

    public final BiometricAuthIconViewModel getIconViewModel() {
        return (BiometricAuthIconViewModel) this.iconViewModel$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$1 r0 = (com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$1 r0 = new com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$1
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
            com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2 r5 = new com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$onActivated$2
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onConfirmButtonClicked() {
        C07591 c07591 = new C07591(null);
        if (!this.enableEnqueuedActivations) {
            throw new IllegalStateException("enableEnqueuedActivations needs to be enabled.");
        }
        BufferedChannel bufferedChannel = this.requestChannel;
        if (bufferedChannel != null) {
            ChannelResult.m2677boximpl(bufferedChannel.mo2676trySendJP2dKIU(c07591));
        }
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public final void onDeactivated() {
        StandaloneCoroutine standaloneCoroutine = this.displayErrorJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.displayErrorJob = null;
        SecureLockDeviceInteractor secureLockDeviceInteractor = this.secureLockDeviceInteractor;
        if (((Boolean) secureLockDeviceInteractor.isBiometricAuthVisible.$$delegate_0.getValue()).booleanValue()) {
            secureLockDeviceInteractor.onBiometricAuthUiHidden();
        }
        this.isVisible$delegate.setValue(Boolean.FALSE);
    }

    public final Object showAuthenticated(BiometricModality biometricModality, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new C07602(biometricModality, null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void showAuthenticating(boolean z) {
        Boolean bool = Boolean.TRUE;
        StateFlowImpl stateFlowImpl = this._isAuthenticating;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.deviceEntryFaceAuthInteractor;
        systemUIDeviceEntryFaceAuthInteractor.getClass();
        systemUIDeviceEntryFaceAuthInteractor.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_UPDATED_BIOMETRIC_ENABLED_ON_KEYGUARD, false);
        PromptAuthState promptAuthState = new PromptAuthState(false, (BiometricModality) null, false, 14);
        StateFlowImpl stateFlowImpl2 = this._isAuthenticated;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, promptAuthState);
        if (z) {
            Boolean bool2 = Boolean.FALSE;
            StateFlowImpl stateFlowImpl3 = this._canTryAgainNow;
            stateFlowImpl3.getClass();
            stateFlowImpl3.updateState(null, bool2);
        }
        Boolean bool3 = Boolean.FALSE;
        StateFlowImpl stateFlowImpl4 = this._showingError;
        stateFlowImpl4.getClass();
        stateFlowImpl4.updateState(null, bool3);
        StandaloneCoroutine standaloneCoroutine = this.displayErrorJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.displayErrorJob = null;
    }

    public final void showHelp() {
        StateFlowImpl stateFlowImpl = this._isAuthenticated;
        if (!((PromptAuthState) stateFlowImpl.getValue()).isAuthenticated) {
            Boolean bool = Boolean.FALSE;
            StateFlowImpl stateFlowImpl2 = this._isAuthenticating;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, bool);
            PromptAuthState promptAuthState = new PromptAuthState(false, (BiometricModality) null, false, 14);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, promptAuthState);
        }
        Boolean bool2 = Boolean.FALSE;
        StateFlowImpl stateFlowImpl3 = this._showingError;
        stateFlowImpl3.getClass();
        stateFlowImpl3.updateState(null, bool2);
        StandaloneCoroutine standaloneCoroutine = this.displayErrorJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.displayErrorJob = null;
    }

    public final Object showTemporaryError(boolean z, boolean z2, BiometricModality biometricModality, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new C07612(biometricModality, z2, z, null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }
}
