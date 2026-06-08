package com.android.systemui.stylus;

import android.content.IntentFilter;
import android.hardware.BatteryState;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.UserHandle;
import android.view.InputDevice;
import com.android.systemui.CoreStartable;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.stylus.StylusManager;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StylusUsiPowerStartable implements CoreStartable, StylusManager.StylusCallback {
    public final FeatureFlags featureFlags;
    public final InputManager inputManager;
    public final StylusManager stylusManager;
    public final StylusUsiPowerUI stylusUsiPowerUi;

    static {
        Reflection.getOrCreateKotlinClass(StylusUsiPowerStartable.class).getSimpleName();
    }

    public StylusUsiPowerStartable(StylusManager stylusManager, InputManager inputManager, StylusUsiPowerUI stylusUsiPowerUI, FeatureFlags featureFlags) {
        this.stylusManager = stylusManager;
        this.inputManager = inputManager;
        this.stylusUsiPowerUi = stylusUsiPowerUI;
        this.featureFlags = featureFlags;
    }

    @Override // com.android.systemui.stylus.StylusManager.StylusCallback
    public final void onStylusAdded(int i) {
        InputDevice inputDevice = this.inputManager.getInputDevice(i);
        if (inputDevice == null || inputDevice.isExternal()) {
            return;
        }
        this.stylusUsiPowerUi.updateSuppression(false);
    }

    @Override // com.android.systemui.stylus.StylusManager.StylusCallback
    public final void onStylusUsiBatteryStateChanged(int i, BatteryState batteryState) {
        if (!batteryState.isPresent() || batteryState.getCapacity() <= 0.0f) {
            return;
        }
        StylusUsiPowerUI stylusUsiPowerUI = this.stylusUsiPowerUi;
        Handler handler = stylusUsiPowerUI.handler;
        StylusUsiPowerUI$updateBatteryState$1 stylusUsiPowerUI$updateBatteryState$1 = new StylusUsiPowerUI$updateBatteryState$1();
        stylusUsiPowerUI$updateBatteryState$1.this$0 = stylusUsiPowerUI;
        stylusUsiPowerUI$updateBatteryState$1.$deviceId = i;
        stylusUsiPowerUI$updateBatteryState$1.$batteryState = batteryState;
        VarHandle.storeStoreFence();
        handler.post(stylusUsiPowerUI$updateBatteryState$1);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (!((FeatureFlagsClassicDebug) this.featureFlags).isEnabledInternal(Flags.ENABLE_USI_BATTERY_NOTIFICATIONS)) {
            return;
        }
        Sequence sequenceAsSequence = ArraysKt.asSequence(this.inputManager.getInputDeviceIds());
        StylusUsiPowerStartable$$ExternalSyntheticLambda0 stylusUsiPowerStartable$$ExternalSyntheticLambda0 = new StylusUsiPowerStartable$$ExternalSyntheticLambda0();
        stylusUsiPowerStartable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Iterator it = SequencesKt.mapNotNull(sequenceAsSequence, stylusUsiPowerStartable$$ExternalSyntheticLambda0).iterator();
        while (true) {
            FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                return;
            }
            InputDevice inputDevice = (InputDevice) anonymousClass1.next();
            if (inputDevice.supportsSource(16386) && !inputDevice.isExternal()) {
                StylusUsiPowerUI stylusUsiPowerUI = this.stylusUsiPowerUi;
                stylusUsiPowerUI.getClass();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("StylusUsiPowerUI.dismiss");
                intentFilter.addAction("StylusUsiPowerUI.click");
                stylusUsiPowerUI.context.registerReceiverAsUser(stylusUsiPowerUI.receiver, UserHandle.ALL, intentFilter, "android.permission.DEVICE_POWER", stylusUsiPowerUI.handler, 4);
                StylusManager stylusManager = this.stylusManager;
                stylusManager.stylusCallbacks.add(this);
                Handler handler = stylusManager.handler;
                StylusManager$startListener$1 stylusManager$startListener$1 = new StylusManager$startListener$1();
                stylusManager$startListener$1.this$0 = stylusManager;
                VarHandle.storeStoreFence();
                handler.post(stylusManager$startListener$1);
                return;
            }
        }
    }
}
