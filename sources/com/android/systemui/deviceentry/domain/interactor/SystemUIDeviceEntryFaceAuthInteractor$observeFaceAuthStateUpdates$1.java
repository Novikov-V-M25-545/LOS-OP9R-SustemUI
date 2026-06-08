package com.android.systemui.deviceentry.domain.interactor;

import android.hardware.biometrics.BiometricSourceType;
import android.hardware.face.FaceManager;
import android.os.Trace;
import com.android.keyguard.ActiveUnlockConfig;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3;
import com.android.systemui.deviceentry.shared.model.AcquiredFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.ErrorFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.FaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.FailedFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.SuccessFaceAuthenticationStatus;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.util.Assert;
import com.android.wm.shell.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1(SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = systemUIDeviceEntryFaceAuthInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1 systemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1 = new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1(this.this$0, continuation);
        systemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1.L$0 = obj;
        return systemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1 systemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1 = (SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1) create((FaceAuthenticationStatus) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        systemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor;
        FaceAuthenticationStatus faceAuthenticationStatus = (FaceAuthenticationStatus) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Iterator it = this.this$0.listeners.iterator();
        while (it.hasNext()) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = ((KeyguardUpdateMonitor.AnonymousClass6) it.next()).this$0;
            int i = 0;
            if (faceAuthenticationStatus instanceof AcquiredFaceAuthenticationStatus) {
                int i2 = ((AcquiredFaceAuthenticationStatus) faceAuthenticationStatus).acquiredInfo;
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                Assert.isMainThread();
                while (i < keyguardUpdateMonitor.mCallbacks.size()) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i)).get();
                    if (keyguardUpdateMonitorCallback != null) {
                        keyguardUpdateMonitorCallback.onBiometricAcquired(BiometricSourceType.FACE, i2);
                    }
                    i++;
                }
                if (keyguardUpdateMonitor.mActiveUnlockConfig.faceAcquireInfoToTriggerBiometricFailOn.contains(Integer.valueOf(i2))) {
                    keyguardUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.BIOMETRIC_FAIL, "faceAcquireInfo-" + i2);
                }
            } else if (faceAuthenticationStatus instanceof ErrorFaceAuthenticationStatus) {
                ErrorFaceAuthenticationStatus errorFaceAuthenticationStatus = (ErrorFaceAuthenticationStatus) faceAuthenticationStatus;
                int i4 = errorFaceAuthenticationStatus.msgId;
                String string = errorFaceAuthenticationStatus.msg;
                int i5 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                Assert.isMainThread();
                LogBuffer logBuffer = keyguardUpdateMonitor.mLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(11), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = string;
                logMessageImpl.int1 = i4;
                logBuffer.commit(logMessageObtain);
                boolean zIsSensorPrivacyEnabled = keyguardUpdateMonitor.mSensorPrivacyManager.isSensorPrivacyEnabled(1, 2);
                boolean z = i4 == 1;
                if (i4 == 9 && (systemUIDeviceEntryFaceAuthInteractor = keyguardUpdateMonitor.mFaceAuthInteractor) != null && systemUIDeviceEntryFaceAuthInteractor.isFaceAuthStrong()) {
                    keyguardUpdateMonitor.updateFingerprintListeningState(1);
                }
                if (z && zIsSensorPrivacyEnabled) {
                    string = keyguardUpdateMonitor.mContext.getString(R.string.kg_face_sensor_privacy_enabled);
                }
                while (i < keyguardUpdateMonitor.mCallbacks.size()) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback2 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i)).get();
                    if (keyguardUpdateMonitorCallback2 != null) {
                        keyguardUpdateMonitorCallback2.onBiometricError(i4, string, BiometricSourceType.FACE);
                    }
                    i++;
                }
                if (keyguardUpdateMonitor.mActiveUnlockConfig.faceErrorsToTriggerBiometricFailOn.contains(Integer.valueOf(i4))) {
                    keyguardUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.BIOMETRIC_FAIL, "faceError-" + i4);
                }
            } else if (faceAuthenticationStatus instanceof FailedFaceAuthenticationStatus) {
                int i6 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                Assert.isMainThread();
                keyguardUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.BIOMETRIC_FAIL, "faceFailure-".concat(keyguardUpdateMonitor.mKeyguardBypassController.canBypass() ? "bypass" : keyguardUpdateMonitor.mAlternateBouncerShowing ? "alternateBouncer" : keyguardUpdateMonitor.mPrimaryBouncerFullyShown ? "bouncer" : "udfpsFpDown"));
                keyguardUpdateMonitor.mLogger.d("onFaceAuthFailed");
                while (i < keyguardUpdateMonitor.mCallbacks.size()) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback3 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i)).get();
                    if (keyguardUpdateMonitorCallback3 != null) {
                        keyguardUpdateMonitorCallback3.onBiometricAuthFailed(BiometricSourceType.FACE);
                    }
                    i++;
                }
                keyguardUpdateMonitor.handleFaceHelp(-2, keyguardUpdateMonitor.mContext.getString(R.string.kg_face_not_recognized));
            } else if (faceAuthenticationStatus instanceof HelpFaceAuthenticationStatus) {
                HelpFaceAuthenticationStatus helpFaceAuthenticationStatus = (HelpFaceAuthenticationStatus) faceAuthenticationStatus;
                int i7 = helpFaceAuthenticationStatus.msgId;
                String str = helpFaceAuthenticationStatus.msg;
                int i8 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                keyguardUpdateMonitor.handleFaceHelp(i7, str);
            } else if (faceAuthenticationStatus instanceof SuccessFaceAuthenticationStatus) {
                FaceManager.AuthenticationResult authenticationResult = ((SuccessFaceAuthenticationStatus) faceAuthenticationStatus).successResult;
                int userId = authenticationResult.getUserId();
                boolean zIsStrongBiometric = authenticationResult.isStrongBiometric();
                int i9 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                Trace.beginSection("KeyGuardUpdateMonitor#handlerFaceAuthenticated");
                if (keyguardUpdateMonitor.mGoingToSleep) {
                    keyguardUpdateMonitor.mLogger.d("Aborted successful auth because device is going to sleep.");
                } else {
                    int selectedUserId = keyguardUpdateMonitor.mSelectedUserInteractor.getSelectedUserId();
                    if (selectedUserId != userId) {
                        LogBuffer logBuffer2 = keyguardUpdateMonitor.mLogger.logBuffer;
                        LogMessage logMessageObtain2 = logBuffer2.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(8), null);
                        ((LogMessageImpl) logMessageObtain2).int1 = userId;
                        logBuffer2.commit(logMessageObtain2);
                    } else {
                        LogBuffer logBuffer3 = keyguardUpdateMonitor.mLogger.logBuffer;
                        LogMessage logMessageObtain3 = logBuffer3.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(10), null);
                        ((LogMessageImpl) logMessageObtain3).int1 = selectedUserId;
                        logBuffer3.commit(logMessageObtain3);
                        keyguardUpdateMonitor.onFaceAuthenticated(selectedUserId, zIsStrongBiometric);
                        Trace.endSection();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
