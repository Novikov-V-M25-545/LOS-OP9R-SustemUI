package com.android.keyguard;

import android.content.Context;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.keyguard.logging.CarrierTextManagerLogger;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticLambda3;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModel;
import com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModelImpl;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.telephony.TelephonyListenerManager;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CarrierTextManager {
    public Executor mBgExecutor;
    protected KeyguardUpdateMonitorCallback mCallback;
    public CarrierTextCallback mCarrierTextCallback;
    public Context mContext;
    public DeviceBasedSatelliteViewModel mDeviceBasedSatelliteViewModel;
    public boolean mIsEmergencyCallCapable;
    public JavaAdapter mJavaAdapter;
    protected KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public CarrierTextManagerLogger mLogger;
    public Executor mMainExecutor;
    public AtomicBoolean mNetworkSupported;
    public AnonymousClass3 mPhoneStateListener;
    public String mSatelliteCarrierText;
    public Job mSatelliteConnectionJob;
    public CharSequence mSeparator;
    public boolean mShowAirplaneMode;
    public boolean mShowMissingSim;
    public boolean[] mSimErrorState;
    public int mSimSlotsNumber;
    public boolean mTelephonyCapable;
    public TelephonyListenerManager mTelephonyListenerManager;
    public TelephonyManager mTelephonyManager;
    public WakefulnessLifecycle mWakefulnessLifecycle;
    public AnonymousClass1 mWakefulnessObserver;
    public WifiRepository mWifiRepository;

    /* JADX INFO: renamed from: com.android.keyguard.CarrierTextManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ CarrierTextManager this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedWakingUp() {
            CarrierTextCallback carrierTextCallback = this.this$0.mCarrierTextCallback;
            if (carrierTextCallback != null) {
                carrierTextCallback.finishedWakingUp();
            }
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            CarrierTextCallback carrierTextCallback = this.this$0.mCarrierTextCallback;
            if (carrierTextCallback != null) {
                carrierTextCallback.startedGoingToSleep();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.CarrierTextManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ CarrierTextManager this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRefreshCarrierInfo() {
            CarrierTextManager carrierTextManager = this.this$0;
            carrierTextManager.mLogger.logUpdateCarrierTextForReason(1);
            carrierTextManager.updateCarrierText();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) {
            CarrierTextManager carrierTextManager = this.this$0;
            if (i2 < 0 || i2 >= carrierTextManager.mSimSlotsNumber) {
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i2, "onSimStateChanged() - slotId invalid: ", " mTelephonyCapable: ");
                sbM.append(Boolean.toString(carrierTextManager.mTelephonyCapable));
                Log.d("CarrierTextController", sbM.toString());
                return;
            }
            LogBuffer logBuffer = carrierTextManager.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", LogLevel.VERBOSE, new CarrierTextManagerLogger$$ExternalSyntheticLambda3(5), null);
            long j = i;
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.long1 = j;
            logMessageImpl.int1 = i2;
            logMessageImpl.int2 = i3;
            logBuffer.commit(logMessageObtain);
            if (carrierTextManager.getStatusForIccState(i3) == StatusMode.SimIoError) {
                carrierTextManager.mSimErrorState[i2] = true;
                carrierTextManager.mLogger.logUpdateCarrierTextForReason(3);
                carrierTextManager.updateCarrierText();
            } else {
                boolean[] zArr = carrierTextManager.mSimErrorState;
                if (zArr[i2]) {
                    zArr[i2] = false;
                    carrierTextManager.mLogger.logUpdateCarrierTextForReason(3);
                    carrierTextManager.updateCarrierText();
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTelephonyCapable(boolean z) {
            CarrierTextManager carrierTextManager = this.this$0;
            carrierTextManager.mLogger.logUpdateCarrierTextForReason(2);
            carrierTextManager.mTelephonyCapable = z;
            carrierTextManager.updateCarrierText();
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.CarrierTextManager$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements TelephonyCallback.ActiveDataSubscriptionIdListener {
        public /* synthetic */ CarrierTextManager this$0;

        @Override // android.telephony.TelephonyCallback.ActiveDataSubscriptionIdListener
        public final void onActiveDataSubscriptionIdChanged(int i) {
            if (this.this$0.mNetworkSupported.get()) {
                CarrierTextManager carrierTextManager = this.this$0;
                if (carrierTextManager.mCarrierTextCallback != null) {
                    carrierTextManager.mLogger.logUpdateCarrierTextForReason(4);
                    this.this$0.updateCarrierText();
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public Executor mBgExecutor;
        public Context mContext;
        public String mDebugLocation;
        public DeviceBasedSatelliteViewModel mDeviceBasedSatelliteViewModel;
        public JavaAdapter mJavaAdapter;
        public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
        public CarrierTextManagerLogger mLogger;
        public Executor mMainExecutor;
        public String mSeparator;
        public boolean mShowAirplaneMode;
        public boolean mShowMissingSim;
        public TelephonyListenerManager mTelephonyListenerManager;
        public TelephonyManager mTelephonyManager;
        public WakefulnessLifecycle mWakefulnessLifecycle;
        public WifiRepository mWifiRepository;

        public final CarrierTextManager build() {
            CarrierTextManagerLogger carrierTextManagerLogger = this.mLogger;
            carrierTextManagerLogger.location = this.mDebugLocation;
            Context context = this.mContext;
            String str = this.mSeparator;
            boolean z = this.mShowAirplaneMode;
            boolean z2 = this.mShowMissingSim;
            WifiRepository wifiRepository = this.mWifiRepository;
            DeviceBasedSatelliteViewModel deviceBasedSatelliteViewModel = this.mDeviceBasedSatelliteViewModel;
            JavaAdapter javaAdapter = this.mJavaAdapter;
            TelephonyManager telephonyManager = this.mTelephonyManager;
            TelephonyListenerManager telephonyListenerManager = this.mTelephonyListenerManager;
            WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
            Executor executor = this.mMainExecutor;
            Executor executor2 = this.mBgExecutor;
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
            CarrierTextManager carrierTextManager = new CarrierTextManager();
            carrierTextManager.mNetworkSupported = new AtomicBoolean();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = carrierTextManager;
            VarHandle.storeStoreFence();
            carrierTextManager.mWakefulnessObserver = anonymousClass1;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = carrierTextManager;
            VarHandle.storeStoreFence();
            carrierTextManager.mCallback = anonymousClass2;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = carrierTextManager;
            VarHandle.storeStoreFence();
            carrierTextManager.mPhoneStateListener = anonymousClass3;
            carrierTextManager.mContext = context;
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.telephony");
            carrierTextManager.mIsEmergencyCallCapable = telephonyManager.isVoiceCapable() && zHasSystemFeature;
            carrierTextManager.mShowAirplaneMode = z;
            carrierTextManager.mShowMissingSim = z2;
            carrierTextManager.mWifiRepository = wifiRepository;
            carrierTextManager.mDeviceBasedSatelliteViewModel = deviceBasedSatelliteViewModel;
            carrierTextManager.mJavaAdapter = javaAdapter;
            carrierTextManager.mTelephonyManager = telephonyManager;
            carrierTextManager.mSeparator = str;
            carrierTextManager.mTelephonyListenerManager = telephonyListenerManager;
            carrierTextManager.mWakefulnessLifecycle = wakefulnessLifecycle;
            int supportedModemCount = telephonyManager.getSupportedModemCount();
            carrierTextManager.mSimSlotsNumber = supportedModemCount;
            carrierTextManager.mSimErrorState = new boolean[supportedModemCount];
            carrierTextManager.mMainExecutor = executor;
            carrierTextManager.mBgExecutor = executor2;
            carrierTextManager.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
            carrierTextManager.mLogger = carrierTextManagerLogger;
            CarrierTextManager$$ExternalSyntheticLambda1 carrierTextManager$$ExternalSyntheticLambda1 = new CarrierTextManager$$ExternalSyntheticLambda1();
            carrierTextManager$$ExternalSyntheticLambda1.f$0 = carrierTextManager;
            carrierTextManager$$ExternalSyntheticLambda1.f$1 = zHasSystemFeature;
            carrierTextManager$$ExternalSyntheticLambda1.f$2 = executor;
            VarHandle.storeStoreFence();
            executor2.execute(carrierTextManager$$ExternalSyntheticLambda1);
            VarHandle.storeStoreFence();
            return carrierTextManager;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CarrierTextCallbackInfo {
        public final boolean airplaneMode;
        public final boolean anySimReady;
        public final CharSequence carrierText;
        public final boolean isInSatelliteMode;
        public final CharSequence[] listOfCarriers;
        public final int[] subscriptionIds;

        public CarrierTextCallbackInfo(CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, int[] iArr) {
            this(charSequence, charSequenceArr, z, false, iArr, false);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CarrierTextCallbackInfo{carrierText=");
            sb.append((Object) this.carrierText);
            sb.append(", listOfCarriers=");
            sb.append(Arrays.toString(this.listOfCarriers));
            sb.append(", anySimReady=");
            sb.append(this.anySimReady);
            sb.append(", isInSatelliteMode=");
            sb.append(this.isInSatelliteMode);
            sb.append(", subscriptionIds=");
            sb.append(Arrays.toString(this.subscriptionIds));
            sb.append(", airplaneMode=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.airplaneMode, '}');
        }

        public CarrierTextCallbackInfo(CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, boolean z2, int[] iArr, boolean z3) {
            this.carrierText = charSequence;
            this.listOfCarriers = charSequenceArr;
            this.anySimReady = z;
            this.isInSatelliteMode = z2;
            this.subscriptionIds = iArr;
            this.airplaneMode = z3;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StatusMode {
        public static final /* synthetic */ StatusMode[] $VALUES;
        public static final StatusMode NetworkLocked;
        public static final StatusMode Normal;
        public static final StatusMode SimIoError;
        public static final StatusMode SimLocked;
        public static final StatusMode SimMissing;
        public static final StatusMode SimMissingLocked;
        public static final StatusMode SimNotReady;
        public static final StatusMode SimPermDisabled;
        public static final StatusMode SimPukLocked;
        public static final StatusMode SimRestricted;
        public static final StatusMode SimUnknown;

        static {
            StatusMode statusMode = new StatusMode("Normal", 0);
            Normal = statusMode;
            StatusMode statusMode2 = new StatusMode("NetworkLocked", 1);
            NetworkLocked = statusMode2;
            StatusMode statusMode3 = new StatusMode("SimMissing", 2);
            SimMissing = statusMode3;
            StatusMode statusMode4 = new StatusMode("SimMissingLocked", 3);
            SimMissingLocked = statusMode4;
            StatusMode statusMode5 = new StatusMode("SimPukLocked", 4);
            SimPukLocked = statusMode5;
            StatusMode statusMode6 = new StatusMode("SimLocked", 5);
            SimLocked = statusMode6;
            StatusMode statusMode7 = new StatusMode("SimPermDisabled", 6);
            SimPermDisabled = statusMode7;
            StatusMode statusMode8 = new StatusMode("SimNotReady", 7);
            SimNotReady = statusMode8;
            StatusMode statusMode9 = new StatusMode("SimIoError", 8);
            SimIoError = statusMode9;
            StatusMode statusMode10 = new StatusMode("SimRestricted", 9);
            SimRestricted = statusMode10;
            StatusMode statusMode11 = new StatusMode("SimUnknown", 10);
            SimUnknown = statusMode11;
            $VALUES = new StatusMode[]{statusMode, statusMode2, statusMode3, statusMode4, statusMode5, statusMode6, statusMode7, statusMode8, statusMode9, statusMode10, statusMode11};
        }

        public static StatusMode valueOf(String str) {
            return (StatusMode) Enum.valueOf(StatusMode.class, str);
        }

        public static StatusMode[] values() {
            return (StatusMode[]) $VALUES.clone();
        }
    }

    static {
        boolean z = KeyguardConstants.DEBUG;
    }

    public static CharSequence concatenate(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
        if (zIsEmpty || zIsEmpty2) {
            return !zIsEmpty ? charSequence : !zIsEmpty2 ? charSequence2 : "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence);
        sb.append(charSequence3);
        sb.append(charSequence2);
        return sb.toString();
    }

    public final void cancelSatelliteCollectionJob(String str) {
        Job job = this.mSatelliteConnectionJob;
        if (job != null) {
            CarrierTextManagerLogger carrierTextManagerLogger = this.mLogger;
            LogBuffer logBuffer = carrierTextManagerLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", LogLevel.DEBUG, new CarrierTextManagerLogger$$ExternalSyntheticLambda3(0), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = carrierTextManagerLogger.location;
            logMessageImpl.str2 = str;
            logBuffer.commit(logMessageObtain);
            job.cancel(new CancellationException(str));
        }
    }

    public final CharSequence getCarrierTextForSimState(int i, CharSequence charSequence) {
        switch (getStatusForIccState(i).ordinal()) {
            case 0:
                return charSequence;
            case 1:
                return makeCarrierStringOnEmergencyCapable(this.mContext.getText(R.string.keyguard_network_locked_message), charSequence);
            case 2:
            case 3:
                return null;
            case 4:
                return makeCarrierStringOnLocked(this.mContext.getText(R.string.keyguard_sim_puk_locked_message), charSequence);
            case 5:
                return makeCarrierStringOnLocked(this.mContext.getText(R.string.keyguard_sim_locked_message), charSequence);
            case 6:
                return makeCarrierStringOnEmergencyCapable(this.mContext.getText(R.string.keyguard_permanent_disabled_sim_message_short), charSequence);
            case 7:
                return "";
            case 8:
                return makeCarrierStringOnEmergencyCapable(this.mContext.getText(R.string.keyguard_sim_error_message_short), charSequence);
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
            default:
                return null;
        }
    }

    public StatusMode getStatusForIccState(int i) {
        if (!this.mKeyguardUpdateMonitor.mDeviceProvisioned && (i == 1 || i == 7)) {
            return StatusMode.SimMissingLocked;
        }
        StatusMode statusMode = StatusMode.SimUnknown;
        switch (i) {
            case 0:
                return statusMode;
            case 1:
                return StatusMode.SimMissing;
            case 2:
                return StatusMode.SimLocked;
            case 3:
                return StatusMode.SimPukLocked;
            case 4:
                return StatusMode.NetworkLocked;
            case 5:
                return StatusMode.Normal;
            case 6:
                return StatusMode.SimNotReady;
            case 7:
                return StatusMode.SimPermDisabled;
            case 8:
                return StatusMode.SimIoError;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return StatusMode.SimRestricted;
            default:
                return statusMode;
        }
    }

    public final void handleSetListening(CarrierTextCallback carrierTextCallback) {
        AnonymousClass3 anonymousClass3 = this.mPhoneStateListener;
        TelephonyListenerManager telephonyListenerManager = this.mTelephonyListenerManager;
        if (carrierTextCallback == null) {
            this.mCarrierTextCallback = null;
            Executor executor = this.mMainExecutor;
            CarrierTextManager$$ExternalSyntheticLambda7 carrierTextManager$$ExternalSyntheticLambda7 = new CarrierTextManager$$ExternalSyntheticLambda7(2);
            carrierTextManager$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(carrierTextManager$$ExternalSyntheticLambda7);
            telephonyListenerManager.mTelephonyCallback.mActiveDataSubscriptionIdListeners.remove(anonymousClass3);
            telephonyListenerManager.updateListening();
            cancelSatelliteCollectionJob("#handleSetListening has null callback");
            return;
        }
        this.mCarrierTextCallback = carrierTextCallback;
        if (!this.mNetworkSupported.get()) {
            Executor executor2 = this.mMainExecutor;
            CarrierTextManager$$ExternalSyntheticLambda7 carrierTextManager$$ExternalSyntheticLambda72 = new CarrierTextManager$$ExternalSyntheticLambda7(3);
            carrierTextManager$$ExternalSyntheticLambda72.f$0 = carrierTextCallback;
            VarHandle.storeStoreFence();
            executor2.execute(carrierTextManager$$ExternalSyntheticLambda72);
            return;
        }
        Executor executor3 = this.mMainExecutor;
        CarrierTextManager$$ExternalSyntheticLambda7 carrierTextManager$$ExternalSyntheticLambda73 = new CarrierTextManager$$ExternalSyntheticLambda7(1);
        carrierTextManager$$ExternalSyntheticLambda73.f$0 = this;
        VarHandle.storeStoreFence();
        executor3.execute(carrierTextManager$$ExternalSyntheticLambda73);
        telephonyListenerManager.mTelephonyCallback.mActiveDataSubscriptionIdListeners.add(anonymousClass3);
        telephonyListenerManager.updateListening();
        cancelSatelliteCollectionJob("Starting new job");
        CarrierTextManagerLogger carrierTextManagerLogger = this.mLogger;
        LogBuffer logBuffer = carrierTextManagerLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("CarrierTextManagerLog", LogLevel.DEBUG, new CarrierTextManagerLogger$$ExternalSyntheticLambda3(7), null);
        ((LogMessageImpl) logMessageObtain).str1 = carrierTextManagerLogger.location;
        logBuffer.commit(logMessageObtain);
        JavaAdapter javaAdapter = this.mJavaAdapter;
        ReadonlyStateFlow readonlyStateFlow = ((DeviceBasedSatelliteViewModelImpl) this.mDeviceBasedSatelliteViewModel).carrierText;
        CarrierTextManager$$ExternalSyntheticLambda4 carrierTextManager$$ExternalSyntheticLambda4 = new CarrierTextManager$$ExternalSyntheticLambda4();
        carrierTextManager$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSatelliteConnectionJob = JavaAdapter.alwaysCollectFlow(javaAdapter.applicationScope, readonlyStateFlow, carrierTextManager$$ExternalSyntheticLambda4);
    }

    public final CharSequence makeCarrierStringOnEmergencyCapable(CharSequence charSequence, CharSequence charSequence2) {
        return this.mIsEmergencyCallCapable ? concatenate(charSequence, charSequence2, this.mSeparator) : charSequence;
    }

    public final CharSequence makeCarrierStringOnLocked(CharSequence charSequence, CharSequence charSequence2) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
        return (zIsEmpty || zIsEmpty2) ? !zIsEmpty ? charSequence : !zIsEmpty2 ? charSequence2 : "" : this.mContext.getString(R.string.keyguard_carrier_name_with_sim_locked_template, charSequence2, charSequence);
    }

    public void postToCallback(CarrierTextCallbackInfo carrierTextCallbackInfo) {
        CarrierTextCallback carrierTextCallback = this.mCarrierTextCallback;
        if (carrierTextCallback != null) {
            Executor executor = this.mMainExecutor;
            CarrierTextManager$$ExternalSyntheticLambda0 carrierTextManager$$ExternalSyntheticLambda0 = new CarrierTextManager$$ExternalSyntheticLambda0(0);
            carrierTextManager$$ExternalSyntheticLambda0.f$0 = carrierTextCallback;
            carrierTextManager$$ExternalSyntheticLambda0.f$1 = carrierTextCallbackInfo;
            VarHandle.storeStoreFence();
            executor.execute(carrierTextManager$$ExternalSyntheticLambda0);
        }
    }

    public final void setListening(CarrierTextCallback carrierTextCallback) {
        Executor executor = this.mBgExecutor;
        CarrierTextManager$$ExternalSyntheticLambda0 carrierTextManager$$ExternalSyntheticLambda0 = new CarrierTextManager$$ExternalSyntheticLambda0(1);
        carrierTextManager$$ExternalSyntheticLambda0.f$1 = this;
        carrierTextManager$$ExternalSyntheticLambda0.f$0 = carrierTextCallback;
        VarHandle.storeStoreFence();
        executor.execute(carrierTextManager$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateCarrierText() {
        /*
            Method dump skipped, instruction units count: 651
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.CarrierTextManager.updateCarrierText():void");
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface CarrierTextCallback {
        void updateCarrierInfo(CarrierTextCallbackInfo carrierTextCallbackInfo);

        default void finishedWakingUp() {
        }

        default void startedGoingToSleep() {
        }
    }
}
