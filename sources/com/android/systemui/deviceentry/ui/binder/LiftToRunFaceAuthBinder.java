package com.android.systemui.deviceentry.ui.binder;

import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.TriggerEvent;
import android.hardware.TriggerEventListener;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.ActiveUnlockConfig;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.CoreStartable;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.util.Assert;
import com.android.systemui.util.sensors.AsyncSensorManager;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LiftToRunFaceAuthBinder implements CoreStartable {
    public final AsyncSensorManager asyncSensorManager;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 bouncerShowing;
    public final DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    public final StateFlowImpl isListening;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 listenForPickupSensor;
    public final LiftToRunFaceAuthBinder$listener$1 listener;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 onAwakeKeyguard;
    public final PackageManager packageManager;
    public Sensor pickupSensor;
    public final CoroutineScope scope;
    public final LiftToRunFaceAuthBinder$special$$inlined$map$1 stoppedListening;

    /* JADX WARN: Type inference failed for: r1v5, types: [com.android.systemui.deviceentry.ui.binder.LiftToRunFaceAuthBinder$listener$1] */
    public LiftToRunFaceAuthBinder(CoroutineScope coroutineScope, PackageManager packageManager, AsyncSensorManager asyncSensorManager, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardInteractor keyguardInteractor, PrimaryBouncerInteractor primaryBouncerInteractor, AlternateBouncerInteractor alternateBouncerInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, PowerInteractor powerInteractor) {
        this.scope = coroutineScope;
        this.packageManager = packageManager;
        this.asyncSensorManager = asyncSensorManager;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.deviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isListening = stateFlowImplMutableStateFlow;
        LiftToRunFaceAuthBinder$special$$inlined$map$1 liftToRunFaceAuthBinder$special$$inlined$map$1 = new LiftToRunFaceAuthBinder$special$$inlined$map$1(1);
        liftToRunFaceAuthBinder$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowImplMutableStateFlow;
        VarHandle.storeStoreFence();
        LiftToRunFaceAuthBinder$special$$inlined$map$1 liftToRunFaceAuthBinder$special$$inlined$map$12 = new LiftToRunFaceAuthBinder$special$$inlined$map$1(0);
        liftToRunFaceAuthBinder$special$$inlined$map$12.$this_unsafeTransform$inlined = liftToRunFaceAuthBinder$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.stoppedListening = liftToRunFaceAuthBinder$special$$inlined$map$12;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(powerInteractor.isInteractive, keyguardInteractor.isKeyguardVisible, new LiftToRunFaceAuthBinder$onAwakeKeyguard$1(3, null));
        this.onAwakeKeyguard = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2 = FlowKt.flowCombine(primaryBouncerInteractor.isShowing, alternateBouncerInteractor.isVisible, new LiftToRunFaceAuthBinder$bouncerShowing$1(3, null));
        this.bouncerShowing = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2;
        this.listenForPickupSensor = FlowKt.combine(liftToRunFaceAuthBinder$special$$inlined$map$12, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new LiftToRunFaceAuthBinder$listenForPickupSensor$1(this, null));
        this.listener = new TriggerEventListener() { // from class: com.android.systemui.deviceentry.ui.binder.LiftToRunFaceAuthBinder$listener$1
            @Override // android.hardware.TriggerEventListener
            public final void onTrigger(TriggerEvent triggerEvent) {
                Assert.isMainThread();
                this.this$0.deviceEntryFaceAuthInteractor.onDeviceLifted();
                this.this$0.keyguardUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.WAKE, "KeyguardLiftController");
                StateFlowImpl stateFlowImpl = this.this$0.isListening;
                Boolean bool = Boolean.FALSE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
            }
        };
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("LiftToRunFaceAuthBinder:");
        printWriter.println("  pickupSensor: " + this.pickupSensor);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  isListening: ", this.isListening.getValue(), printWriter);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.packageManager.hasSystemFeature("android.hardware.biometrics.face")) {
            this.pickupSensor = this.asyncSensorManager.getDefaultSensor(25);
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new LiftToRunFaceAuthBinder$init$1(this, null), 7);
        }
    }
}
