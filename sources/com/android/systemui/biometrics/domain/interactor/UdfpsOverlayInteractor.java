package com.android.systemui.biometrics.domain.interactor;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.util.Log;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsOverlayInteractor {
    public final StateFlowImpl _requestId;
    public final StateFlowImpl _shouldHandleTouches;
    public final AuthController authController;
    public final FingerprintManager fingerprintManager;
    public final Flow iconPadding;
    public final int iconSize;
    public Job isUpdatingSetHandleTouchesForKeyguard;
    public final ReadonlyStateFlow requestId;
    public final ReadonlyStateFlow shouldHandleTouches;
    public final ReadonlyStateFlow udfpsOverlayParams;

    public UdfpsOverlayInteractor(Context context, AuthController authController, FingerprintManager fingerprintManager, CoroutineScope coroutineScope) {
        this.authController = authController;
        this.fingerprintManager = fingerprintManager;
        float f = context.getResources().getFloat(R.dimen.pixel_pitch);
        if (f <= 0.0f) {
            Log.e("UdfpsOverlayInteractor", "invalid pixelPitch: " + f + ". Pixel pitch must be updated per device.");
        }
        this.iconSize = (int) (context.getResources().getFloat(R.dimen.udfps_icon_size) / f);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(0L);
        this._requestId = stateFlowImplMutableStateFlow;
        this.requestId = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this._shouldHandleTouches = stateFlowImplMutableStateFlow2;
        this.shouldHandleTouches = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new UdfpsOverlayInteractor$udfpsOverlayParams$1(this, null)), coroutineScope, SharingStarted.Companion.Eagerly, new UdfpsOverlayParams());
        this.udfpsOverlayParams = readonlyStateFlowStateIn;
        UdfpsOverlayInteractor$special$$inlined$map$1 udfpsOverlayInteractor$special$$inlined$map$1 = new UdfpsOverlayInteractor$special$$inlined$map$1();
        udfpsOverlayInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        udfpsOverlayInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.iconPadding = FlowKt.distinctUntilChanged(udfpsOverlayInteractor$special$$inlined$map$1);
    }

    public final void setHandleTouches(boolean z) {
        AuthController authController = this.authController;
        if (authController.isUdfpsSupported()) {
            FingerprintManager fingerprintManager = this.fingerprintManager;
            if (fingerprintManager != null) {
                long jLongValue = ((Number) this.requestId.$$delegate_0.getValue()).longValue();
                List list = authController.mUdfpsProps;
                list.getClass();
                fingerprintManager.setIgnoreDisplayTouches(jLongValue, ((FingerprintSensorPropertiesInternal) list.get(0)).sensorId, !z);
            }
        } else {
            Log.d("UdfpsOverlayInteractor", "setIgnoreDisplayTouches not set, UDFPS not supported");
        }
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, this._shouldHandleTouches, null);
    }
}
