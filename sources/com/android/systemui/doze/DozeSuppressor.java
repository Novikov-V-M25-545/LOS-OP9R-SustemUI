package com.android.systemui.doze;

import android.hardware.display.AmbientDisplayConfiguration;
import android.text.TextUtils;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.util.Assert;
import com.android.systemui.util.CopyOnLoopListenerSet;
import dagger.Lazy;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeSuppressor implements DozeMachine.Part {
    public Lazy mBiometricUnlockControllerLazy;
    public AmbientDisplayConfiguration mConfig;
    public DozeServiceHost mDozeHost;
    public DozeLog mDozeLog;
    public AnonymousClass1 mHostCallback;
    public DozeMachine mMachine;
    public UserTracker mUserTracker;

    /* JADX INFO: renamed from: com.android.systemui.doze.DozeSuppressor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DozeHost$Callback {
        public /* synthetic */ DozeSuppressor this$0;

        @Override // com.android.systemui.doze.DozeHost$Callback
        public final void onAlwaysOnSuppressedChanged(boolean z) {
            DozeSuppressor dozeSuppressor = this.this$0;
            DozeMachine.State state = (!dozeSuppressor.mConfig.alwaysOnEnabled(((UserTrackerImpl) dozeSuppressor.mUserTracker).getUserId()) || z) ? DozeMachine.State.DOZE : DozeMachine.State.DOZE_AOD;
            LogBuffer logBuffer = dozeSuppressor.mDozeLog.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(23), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.bool1 = z;
            logMessageImpl.str1 = state.name();
            logBuffer.commit(logMessageObtain);
            dozeSuppressor.mMachine.requestState(state);
        }

        @Override // com.android.systemui.doze.DozeHost$Callback
        public final void onPowerSaveChanged() {
            DozeSuppressor dozeSuppressor = this.this$0;
            DozeServiceHost dozeServiceHost = dozeSuppressor.mDozeHost;
            boolean z = ((BatteryControllerImpl) dozeServiceHost.mBatteryController).mAodPowerSave;
            DozeMachine.State state = DozeMachine.State.DOZE;
            if (!z) {
                state = (dozeSuppressor.mMachine.getState() == state && dozeSuppressor.mConfig.alwaysOnEnabled(((UserTrackerImpl) dozeSuppressor.mUserTracker).getUserId())) ? DozeMachine.State.DOZE_AOD : null;
            }
            if (state != null) {
                DozeLog dozeLog = dozeSuppressor.mDozeLog;
                boolean z2 = ((BatteryControllerImpl) dozeServiceHost.mBatteryController).mAodPowerSave;
                LogBuffer logBuffer = dozeLog.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(29), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.bool1 = z2;
                logMessageImpl.str1 = state.name();
                logBuffer.commit(logMessageObtain);
                dozeSuppressor.mMachine.requestState(state);
            }
        }
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void destroy() {
        DozeServiceHost dozeServiceHost = this.mDozeHost;
        AnonymousClass1 anonymousClass1 = this.mHostCallback;
        dozeServiceHost.getClass();
        Assert.isMainThread();
        dozeServiceHost.mCallbacks.remove(anonymousClass1);
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void dump(PrintWriter printWriter) {
        printWriter.println(" hasPendingAuth=" + ((BiometricUnlockController) this.mBiometricUnlockControllerLazy.get()).hasPendingAuthentication());
        StringBuilder sb = new StringBuilder(" isProvisioned=");
        DozeServiceHost dozeServiceHost = this.mDozeHost;
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) dozeServiceHost.mDeviceProvisionedController;
        KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(sb, deviceProvisionedControllerImpl.deviceProvisioned.get() && deviceProvisionedControllerImpl.isCurrentUserSetup(), printWriter, " isAlwaysOnSuppressed="), dozeServiceHost.mAlwaysOnSuppressed, printWriter, " aodPowerSaveActive="), ((BatteryControllerImpl) dozeServiceHost.mBatteryController).mAodPowerSave, printWriter);
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void setDozeMachine(DozeMachine dozeMachine) {
        this.mMachine = dozeMachine;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        DozeServiceHost dozeServiceHost = this.mDozeHost;
        int iOrdinal = state2.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 11) {
                return;
            }
            destroy();
            return;
        }
        AnonymousClass1 anonymousClass1 = this.mHostCallback;
        dozeServiceHost.getClass();
        Assert.isMainThread();
        CopyOnLoopListenerSet copyOnLoopListenerSet = dozeServiceHost.mCallbacks;
        if (!copyOnLoopListenerSet.listeners.contains(anonymousClass1)) {
            copyOnLoopListenerSet.listeners.add(anonymousClass1);
        }
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) dozeServiceHost.mDeviceProvisionedController;
        String str = (deviceProvisionedControllerImpl.deviceProvisioned.get() && deviceProvisionedControllerImpl.isCurrentUserSetup()) ? ((BiometricUnlockController) this.mBiometricUnlockControllerLazy.get()).hasPendingAuthentication() ? "has_pending_auth" : null : "device_unprovisioned";
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LogBuffer logBuffer = this.mDozeLog.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda3(5), null);
        ((LogMessageImpl) logMessageObtain).str1 = str;
        logBuffer.commit(logMessageObtain);
        this.mMachine.requestState(DozeMachine.State.FINISH);
    }
}
