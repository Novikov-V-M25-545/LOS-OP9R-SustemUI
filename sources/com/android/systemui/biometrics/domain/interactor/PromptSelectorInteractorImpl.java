package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.PromptInfo;
import android.util.Log;
import com.android.internal.logging.InstanceId;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.biometrics.BiometricPromptLogger;
import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl;
import com.android.systemui.biometrics.data.repository.PromptRepositoryImpl;
import com.android.systemui.biometrics.data.repository.PromptRepositoryImpl$special$$inlined$map$1;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import com.android.systemui.display.shared.model.DisplayRotation;
import com.android.systemui.display.shared.model.DisplayRotationKt;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.shared.system.SysUiStatsLog;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptSelectorInteractorImpl {
    public final StateFlowImpl _currentView;
    public final BiometricManager biometricManager;
    public final BiometricPromptLogger biometricPromptLogger;
    public final CredentialInteractorImpl credentialInteractor;
    public final PromptSelectorInteractorImpl$special$$inlined$map$3 credentialKind;
    public final StateFlowImpl currentView;
    public final DisplayStateInteractor displayStateInteractor;
    public final PromptRepositoryImpl$special$$inlined$map$1 fallbackOptions;
    public final Flow isConfirmationRequired;
    public final Flow isCredentialAllowed;
    public final Flow isIdentityCheckActive;
    public final LockPatternUtils lockPatternUtils;
    public final ReadonlyStateFlow modalities;
    public final PromptSelectorInteractorImpl$special$$inlined$map$3 prompt;
    public final ReadonlyStateFlow promptKind;
    public final PromptRepositoryImpl promptRepository;
    public final SessionTracker sessionTracker;
    public final ReadonlySharedFlow watchRangingState;

    public PromptSelectorInteractorImpl(FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl, DisplayStateInteractor displayStateInteractor, CredentialInteractorImpl credentialInteractorImpl, PromptRepositoryImpl promptRepositoryImpl, LockPatternUtils lockPatternUtils, BiometricManager biometricManager, CoroutineScope coroutineScope, SessionTracker sessionTracker, BiometricPromptLogger biometricPromptLogger) {
        this.displayStateInteractor = displayStateInteractor;
        this.credentialInteractor = credentialInteractorImpl;
        this.promptRepository = promptRepositoryImpl;
        this.lockPatternUtils = lockPatternUtils;
        this.biometricManager = biometricManager;
        this.sessionTracker = sessionTracker;
        this.biometricPromptLogger = biometricPromptLogger;
        ReadonlyStateFlow readonlyStateFlow = promptRepositoryImpl.promptInfo;
        ReadonlyStateFlow readonlyStateFlow2 = promptRepositoryImpl.challenge;
        ReadonlyStateFlow readonlyStateFlow3 = promptRepositoryImpl.userId;
        ReadonlyStateFlow readonlyStateFlow4 = promptRepositoryImpl.promptKind;
        ReadonlyStateFlow readonlyStateFlow5 = promptRepositoryImpl.opPackageName;
        ReadonlyStateFlow readonlyStateFlow6 = promptRepositoryImpl.modalities;
        int i = 1;
        PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$3 = new PromptSelectorInteractorImpl$special$$inlined$map$3(i);
        promptSelectorInteractorImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = new Flow[]{readonlyStateFlow, readonlyStateFlow2, readonlyStateFlow3, readonlyStateFlow4, readonlyStateFlow5, readonlyStateFlow6};
        promptSelectorInteractorImpl$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        this.prompt = promptSelectorInteractorImpl$special$$inlined$map$3;
        this.promptKind = readonlyStateFlow4;
        this.modalities = readonlyStateFlow6;
        this.isConfirmationRequired = FlowKt.distinctUntilChanged(promptRepositoryImpl.isConfirmationRequired);
        ReadonlyStateFlow readonlyStateFlow7 = promptRepositoryImpl.promptInfo;
        int i2 = 0;
        PromptSelectorInteractorImpl$special$$inlined$map$1 promptSelectorInteractorImpl$special$$inlined$map$1 = new PromptSelectorInteractorImpl$special$$inlined$map$1(i2);
        promptSelectorInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow7;
        VarHandle.storeStoreFence();
        this.isCredentialAllowed = FlowKt.distinctUntilChanged(promptSelectorInteractorImpl$special$$inlined$map$1);
        PromptSelectorInteractorImpl$special$$inlined$map$1 promptSelectorInteractorImpl$special$$inlined$map$12 = new PromptSelectorInteractorImpl$special$$inlined$map$1(i);
        promptSelectorInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow7;
        VarHandle.storeStoreFence();
        this.isIdentityCheckActive = FlowKt.distinctUntilChanged(promptSelectorInteractorImpl$special$$inlined$map$12);
        this.watchRangingState = FlowKt.shareIn(FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new PromptSelectorInteractorImpl$watchRangingState$1(this, null))), coroutineScope, SharingStarted.Companion.Eagerly, 1);
        this.fallbackOptions = promptRepositoryImpl.fallbackOptions;
        ReadonlyStateFlow readonlyStateFlow8 = promptRepositoryImpl.userId;
        PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$32 = new PromptSelectorInteractorImpl$special$$inlined$map$3(i2);
        promptSelectorInteractorImpl$special$$inlined$map$32.$this_unsafeTransform$inlined = readonlyStateFlow8;
        promptSelectorInteractorImpl$special$$inlined$map$32.this$0 = this;
        VarHandle.storeStoreFence();
        this.credentialKind = promptSelectorInteractorImpl$special$$inlined$map$32;
        ReadonlyStateFlow readonlyStateFlow9 = fingerprintPropertyRepositoryImpl.sensorType;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(BiometricPromptView.BIOMETRIC);
        this._currentView = stateFlowImplMutableStateFlow;
        this.currentView = stateFlowImplMutableStateFlow;
    }

    public final void logEvent(int i) {
        InstanceId sessionId = this.sessionTracker.getSessionId(2);
        this.biometricPromptLogger.getClass();
        if (sessionId == null) {
            Log.d("BiometricPromptLogger", "Failed to log PromptEvent - SessionId null");
        } else {
            SysUiStatsLog.write(1155, sessionId.getId(), i);
        }
    }

    public final void onSwitchToAuth() {
        BiometricPromptView biometricPromptView = BiometricPromptView.BIOMETRIC;
        StateFlowImpl stateFlowImpl = this._currentView;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, biometricPromptView);
        PromptRepositoryImpl promptRepositoryImpl = this.promptRepository;
        Object value = promptRepositoryImpl.promptInfo.$$delegate_0.getValue();
        value.getClass();
        PromptInfo promptInfo = (PromptInfo) value;
        Object value2 = promptRepositoryImpl.userId.$$delegate_0.getValue();
        value2.getClass();
        int iIntValue = ((Number) value2).intValue();
        Object value3 = promptRepositoryImpl.requestId.$$delegate_0.getValue();
        value3.getClass();
        long jLongValue = ((Number) value3).longValue();
        BiometricModalities biometricModalities = (BiometricModalities) promptRepositoryImpl.modalities.$$delegate_0.getValue();
        Object value4 = promptRepositoryImpl.challenge.$$delegate_0.getValue();
        value4.getClass();
        long jLongValue2 = ((Number) value4).longValue();
        Object value5 = promptRepositoryImpl.opPackageName.$$delegate_0.getValue();
        value5.getClass();
        setPrompt(promptInfo, iIntValue, jLongValue, biometricModalities, jLongValue2, (String) value5, false, !DisplayRotationKt.isDefaultOrientation((DisplayRotation) ((DisplayStateInteractorImpl) this.displayStateInteractor).currentRotation.$$delegate_0.getValue()), true);
        logEvent(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setPrompt(android.hardware.biometrics.PromptInfo r8, int r9, long r10, com.android.systemui.biometrics.shared.model.BiometricModalities r12, long r13, java.lang.String r15, boolean r16, boolean r17, boolean r18) {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl.setPrompt(android.hardware.biometrics.PromptInfo, int, long, com.android.systemui.biometrics.shared.model.BiometricModalities, long, java.lang.String, boolean, boolean, boolean):void");
    }
}
