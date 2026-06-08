package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.os.OutcomeReceiver;
import android.telephony.satellite.SatelliteManager;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.SatelliteSupport;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteRepositoryImpl$checkSatelliteSupported$2$cb$1 implements OutcomeReceiver {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ SatelliteManager $this_checkSatelliteSupported;
    public /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    @Override // android.os.OutcomeReceiver
    public final void onError(Throwable th) {
        DeviceBasedSatelliteRepositoryImpl.Companion.access$e(this.this$0.logBuffer, "Exception when checking for satellite support. Assuming it is not supported for this device.", (SatelliteManager.SatelliteException) th);
        this.$continuation.resumeWith(SatelliteSupport.NotSupported.INSTANCE);
    }

    @Override // android.os.OutcomeReceiver
    public final void onResult(Object obj) {
        this.$continuation.resumeWith(((Boolean) obj).booleanValue() ? new SatelliteSupport.Supported(this.$this_checkSatelliteSupported) : SatelliteSupport.NotSupported.INSTANCE);
    }
}
