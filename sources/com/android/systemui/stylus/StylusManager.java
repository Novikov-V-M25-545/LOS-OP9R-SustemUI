package com.android.systemui.stylus;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.hardware.BatteryState;
import android.hardware.input.InputManager;
import android.hardware.input.InputSettings;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import android.util.Log;
import android.view.InputDevice;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.logging.BiometricMessageDeferralLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StylusManager implements InputManager.InputDeviceListener, InputManager.InputDeviceBatteryListener, BluetoothAdapter.OnMetadataChangedListener {
    public static final String TAG;
    public final BluetoothAdapter bluetoothAdapter;
    public final Context context;
    public final Executor executor;
    public final FeatureFlags featureFlags;
    public final Handler handler;
    public boolean hasStarted;
    public final InputManager inputManager;
    public final UiEventLogger uiEventLogger;
    public InstanceId usiSessionId;
    public final CopyOnWriteArrayList stylusCallbacks = new CopyOnWriteArrayList();
    public final Map inputDeviceAddressMap = new ArrayMap();
    public final Map inputDeviceBtSessionIdMap = new ArrayMap();
    public final InstanceIdSequence instanceIdSequence = new InstanceIdSequence(LineageHardwareManager.FEATURE_DISPLAY_MODES);

    /* JADX INFO: renamed from: com.android.systemui.stylus.StylusManager$onBatteryStateChanged$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ BatteryState $batteryState;
        public /* synthetic */ int $deviceId;
        public /* synthetic */ StylusManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            String str;
            if (this.this$0.hasStarted) {
                int i = this.$deviceId;
                BatteryState batteryState = this.$batteryState;
                boolean z = Build.IS_DEBUGGABLE;
                String simpleName = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
                if (simpleName == null) {
                    simpleName = "";
                }
                if (z) {
                    boolean zIsPresent = batteryState.isPresent();
                    float capacity = batteryState.getCapacity();
                    StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("Battery state changed for ", i, ". batteryState present: ", zIsPresent, ", capacity: ");
                    sbM.append(capacity);
                    Log.println(3, simpleName, sbM.toString());
                }
                boolean zAccess$isBatteryStateValid = StylusManager.access$isBatteryStateValid(this.this$0, this.$batteryState);
                StylusManager stylusManager = this.this$0;
                int i2 = this.$deviceId;
                int i3 = !((ArrayMap) stylusManager.inputDeviceBtSessionIdMap).isEmpty() ? 1 : 0;
                if (zAccess$isBatteryStateValid && stylusManager.usiSessionId == null) {
                    String simpleName2 = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
                    str = simpleName2 != null ? simpleName2 : "";
                    if (z) {
                        Log.println(3, str, "USI battery newly present, entering new USI session: " + i2);
                    }
                    InstanceId instanceIdNewInstanceId = stylusManager.instanceIdSequence.newInstanceId();
                    stylusManager.usiSessionId = instanceIdNewInstanceId;
                    stylusManager.uiEventLogger.logWithInstanceIdAndPosition(StylusUiEvent.USI_STYLUS_BATTERY_PRESENCE_FIRST_DETECTED, 0, (String) null, instanceIdNewInstanceId, i3);
                } else if (!zAccess$isBatteryStateValid && stylusManager.usiSessionId != null) {
                    String simpleName3 = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
                    str = simpleName3 != null ? simpleName3 : "";
                    if (z) {
                        Log.println(3, str, "USI battery newly absent, exiting USI session: " + i2);
                    }
                    stylusManager.uiEventLogger.logWithInstanceIdAndPosition(StylusUiEvent.USI_STYLUS_BATTERY_PRESENCE_REMOVED, 0, (String) null, stylusManager.usiSessionId, i3);
                    stylusManager.usiSessionId = null;
                }
                if (zAccess$isBatteryStateValid) {
                    this.this$0.onStylusUsed();
                }
                StylusManager stylusManager2 = this.this$0;
                int i4 = this.$deviceId;
                BatteryState batteryState2 = this.$batteryState;
                Iterator it = stylusManager2.stylusCallbacks.iterator();
                while (it.hasNext()) {
                    ((StylusCallback) it.next()).onStylusUsiBatteryStateChanged(i4, batteryState2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.stylus.StylusManager$onMetadataChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC08061 implements Runnable {
        public /* synthetic */ BluetoothDevice $device;
        public /* synthetic */ int $key;
        public /* synthetic */ byte[] $value;
        public /* synthetic */ StylusManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            StylusManager stylusManager = this.this$0;
            if (stylusManager.hasStarted && this.$key == 19 && this.$value != null) {
                Map map = stylusManager.inputDeviceAddressMap;
                BluetoothDevice bluetoothDevice = this.$device;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((ArrayMap) map).entrySet()) {
                    if (Intrinsics.areEqual((String) entry.getValue(), bluetoothDevice.getAddress())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Integer num = (Integer) CollectionsKt.firstOrNull(linkedHashMap.keySet());
                if (num != null) {
                    int iIntValue = num.intValue();
                    boolean zEquals = new String(this.$value, Charsets.UTF_8).equals("true");
                    BluetoothDevice bluetoothDevice2 = this.$device;
                    boolean z = Build.IS_DEBUGGABLE;
                    String simpleName = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "";
                    }
                    if (z) {
                        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(iIntValue, "Charging state metadata changed for device ", " ", bluetoothDevice2.getAddress(), ": ");
                        sbM.append(zEquals);
                        Log.println(3, simpleName, sbM.toString());
                    }
                    Iterator it = this.this$0.stylusCallbacks.iterator();
                    while (it.hasNext()) {
                        ((StylusCallback) it.next()).getClass();
                    }
                }
            }
        }
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        TAG = simpleName;
    }

    public StylusManager(Context context, InputManager inputManager, BluetoothAdapter bluetoothAdapter, Handler handler, Executor executor, FeatureFlags featureFlags, UiEventLogger uiEventLogger) {
        this.context = context;
        this.inputManager = inputManager;
        this.bluetoothAdapter = bluetoothAdapter;
        this.handler = handler;
        this.executor = executor;
        this.featureFlags = featureFlags;
        this.uiEventLogger = uiEventLogger;
    }

    public static final boolean access$isBatteryStateValid(StylusManager stylusManager, BatteryState batteryState) {
        stylusManager.getClass();
        return batteryState.isPresent() && batteryState.getCapacity() > 0.0f;
    }

    public final void onBatteryStateChanged(int i, long j, BatteryState batteryState) {
        Handler handler = this.handler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$batteryState = batteryState;
        anonymousClass1.$deviceId = i;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i) {
        InputDevice inputDevice;
        if (this.hasStarted && (inputDevice = this.inputManager.getInputDevice(i)) != null && inputDevice.supportsSource(16386)) {
            boolean z = Build.IS_DEBUGGABLE;
            String simpleName = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            if (z) {
                String name = inputDevice.getName();
                boolean zIsExternal = inputDevice.isExternal();
                StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(i, "Stylus InputDevice added: ", " ", name, ", External: ");
                sbM.append(zIsExternal);
                Log.println(3, simpleName, sbM.toString());
            }
            if (!inputDevice.isExternal()) {
                registerBatteryListener(i);
            }
            String bluetoothAddress = inputDevice.getBluetoothAddress();
            ((ArrayMap) this.inputDeviceAddressMap).put(Integer.valueOf(i), bluetoothAddress);
            Iterator it = this.stylusCallbacks.iterator();
            while (it.hasNext()) {
                ((StylusCallback) it.next()).onStylusAdded(i);
            }
            if (bluetoothAddress != null) {
                onStylusUsed();
                onStylusBluetoothConnected(i, bluetoothAddress);
                Iterator it2 = this.stylusCallbacks.iterator();
                while (it2.hasNext()) {
                    ((StylusCallback) it2.next()).getClass();
                }
            }
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i) {
        InputDevice inputDevice;
        if (this.hasStarted && (inputDevice = this.inputManager.getInputDevice(i)) != null && inputDevice.supportsSource(16386)) {
            boolean z = Build.IS_DEBUGGABLE;
            String simpleName = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            if (z) {
                Log.println(3, simpleName, BiometricMessageDeferralLogger$$ExternalSyntheticOutline0.m(i, "Stylus InputDevice changed: ", " ", inputDevice.getName()));
            }
            String bluetoothAddress = inputDevice.getBluetoothAddress();
            String str = (String) ((ArrayMap) this.inputDeviceAddressMap).get(Integer.valueOf(i));
            ((ArrayMap) this.inputDeviceAddressMap).put(Integer.valueOf(i), bluetoothAddress);
            if (str == null && bluetoothAddress != null) {
                onStylusBluetoothConnected(i, bluetoothAddress);
                Iterator it = this.stylusCallbacks.iterator();
                while (it.hasNext()) {
                    ((StylusCallback) it.next()).getClass();
                }
            }
            if (str == null || bluetoothAddress != null) {
                return;
            }
            onStylusBluetoothDisconnected(i, str);
            Iterator it2 = this.stylusCallbacks.iterator();
            while (it2.hasNext()) {
                ((StylusCallback) it2.next()).getClass();
            }
        }
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i) {
        if (this.hasStarted) {
            if (((ArrayMap) this.inputDeviceAddressMap).containsKey(Integer.valueOf(i))) {
                boolean z = Build.IS_DEBUGGABLE;
                String simpleName = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
                if (simpleName == null) {
                    simpleName = "";
                }
                if (z) {
                    Log.println(3, simpleName, "Stylus InputDevice removed: " + i);
                }
                try {
                    this.inputManager.removeInputDeviceBatteryListener(i, this);
                } catch (SecurityException e) {
                    Log.e(TAG, e + ": Failed to remove registered battery listener for " + i + ".");
                }
                String str = (String) ((ArrayMap) this.inputDeviceAddressMap).get(Integer.valueOf(i));
                ((ArrayMap) this.inputDeviceAddressMap).remove(Integer.valueOf(i));
                if (str != null) {
                    onStylusBluetoothDisconnected(i, str);
                    Iterator it = this.stylusCallbacks.iterator();
                    while (it.hasNext()) {
                        ((StylusCallback) it.next()).getClass();
                    }
                }
                Iterator it2 = this.stylusCallbacks.iterator();
                while (it2.hasNext()) {
                    ((StylusCallback) it2.next()).getClass();
                }
            }
        }
    }

    public final void onMetadataChanged(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        Handler handler = this.handler;
        RunnableC08061 runnableC08061 = new RunnableC08061();
        runnableC08061.this$0 = this;
        runnableC08061.$key = i;
        runnableC08061.$value = bArr;
        runnableC08061.$device = bluetoothDevice;
        VarHandle.storeStoreFence();
        handler.post(runnableC08061);
    }

    public final void onStylusBluetoothConnected(int i, String str) {
        BluetoothDevice remoteDevice;
        trackAndLogBluetoothSession(i, str, true);
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null || (remoteDevice = bluetoothAdapter.getRemoteDevice(str)) == null) {
            return;
        }
        try {
            this.bluetoothAdapter.addOnMetadataChangedListener(remoteDevice, this.executor, this);
        } catch (IllegalArgumentException e) {
            Log.e(TAG, e + ": Metadata listener already registered for device. Ignoring.");
        }
    }

    public final void onStylusBluetoothDisconnected(int i, String str) {
        BluetoothDevice remoteDevice;
        trackAndLogBluetoothSession(i, str, false);
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null || (remoteDevice = bluetoothAdapter.getRemoteDevice(str)) == null) {
            return;
        }
        try {
            this.bluetoothAdapter.removeOnMetadataChangedListener(remoteDevice, this);
        } catch (IllegalArgumentException e) {
            Log.e(TAG, e + ": Metadata listener does not exist for device. Ignoring.");
        }
    }

    public final void onStylusUsed() {
        if (((FeatureFlagsClassicDebug) this.featureFlags).isEnabledInternal(Flags.TRACK_STYLUS_EVER_USED) && !InputSettings.isStylusEverUsed(this.context)) {
            boolean z = Build.IS_DEBUGGABLE;
            String simpleName = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            if (z) {
                Log.println(3, simpleName, "Stylus used for the first time.");
            }
            InputSettings.setStylusEverUsed(this.context, true);
            StylusManager$$ExternalSyntheticLambda0 stylusManager$$ExternalSyntheticLambda0 = new StylusManager$$ExternalSyntheticLambda0();
            Iterator it = this.stylusCallbacks.iterator();
            while (it.hasNext()) {
                stylusManager$$ExternalSyntheticLambda0.invoke(it.next());
            }
        }
    }

    public final void registerBatteryListener(int i) {
        try {
            this.inputManager.addInputDeviceBatteryListener(i, this.executor, this);
        } catch (SecurityException e) {
            Log.e(TAG, e + ": Failed to register battery listener for " + i + ".");
        }
    }

    public final void trackAndLogBluetoothSession(int i, String str, boolean z) {
        boolean z2 = Build.IS_DEBUGGABLE;
        String simpleName = Reflection.getOrCreateKotlinClass(StylusManager.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        if (z2) {
            StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(i, "Bluetooth stylus ", z ? "connected" : "disconnected", ": ", " ");
            sbM791m.append(str);
            Log.println(3, simpleName, sbM791m.toString());
        }
        if (z) {
            ((ArrayMap) this.inputDeviceBtSessionIdMap).put(Integer.valueOf(i), this.instanceIdSequence.newInstanceId());
            this.uiEventLogger.logWithInstanceId(StylusUiEvent.BLUETOOTH_STYLUS_CONNECTED, 0, (String) null, (InstanceId) ((ArrayMap) this.inputDeviceBtSessionIdMap).get(Integer.valueOf(i)));
        } else {
            this.uiEventLogger.logWithInstanceId(StylusUiEvent.BLUETOOTH_STYLUS_DISCONNECTED, 0, (String) null, (InstanceId) ((ArrayMap) this.inputDeviceBtSessionIdMap).get(Integer.valueOf(i)));
            ((ArrayMap) this.inputDeviceBtSessionIdMap).remove(Integer.valueOf(i));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface StylusCallback {
        default void onStylusFirstUsed() {
        }

        default void onStylusAdded(int i) {
        }

        default void onStylusUsiBatteryStateChanged(int i, BatteryState batteryState) {
        }
    }

    public static /* synthetic */ void getInstanceIdSequence$annotations() {
    }
}
