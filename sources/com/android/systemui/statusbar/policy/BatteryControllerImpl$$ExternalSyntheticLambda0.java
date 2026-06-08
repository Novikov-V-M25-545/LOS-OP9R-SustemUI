package com.android.systemui.statusbar.policy;

import android.os.Handler;
import com.android.settingslib.fuelgauge.Estimate;
import com.android.settingslib.utils.PowerUtil;
import com.android.systemui.statusbar.policy.BatteryController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BatteryControllerImpl f$0;

    public /* synthetic */ BatteryControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        int i2 = 0;
        String batteryRemainingShortStringFormatted = null;
        BatteryControllerImpl batteryControllerImpl = this.f$0;
        switch (i) {
            case 0:
                synchronized (batteryControllerImpl.mEstimateLock) {
                    batteryControllerImpl.mEstimate = null;
                    batteryControllerImpl.mEstimates.getClass();
                    break;
                }
                batteryControllerImpl.mFetchingEstimate = false;
                Handler handler = batteryControllerImpl.mMainHandler;
                BatteryControllerImpl$$ExternalSyntheticLambda0 batteryControllerImpl$$ExternalSyntheticLambda0 = new BatteryControllerImpl$$ExternalSyntheticLambda0(1);
                batteryControllerImpl$$ExternalSyntheticLambda0.f$0 = batteryControllerImpl;
                VarHandle.storeStoreFence();
                handler.post(batteryControllerImpl$$ExternalSyntheticLambda0);
                return;
            default:
                synchronized (batteryControllerImpl.mFetchCallbacks) {
                    try {
                        synchronized (batteryControllerImpl.mEstimateLock) {
                            try {
                                Estimate estimate = batteryControllerImpl.mEstimate;
                                if (estimate != null) {
                                    batteryRemainingShortStringFormatted = PowerUtil.getBatteryRemainingShortStringFormatted(batteryControllerImpl.mContext, estimate.estimateMillis);
                                }
                            } finally {
                            }
                        }
                        ArrayList arrayList = batteryControllerImpl.mFetchCallbacks;
                        int size = arrayList.size();
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ((BatteryController.EstimateFetchCompletion) obj).onBatteryRemainingEstimateRetrieved(batteryRemainingShortStringFormatted);
                        }
                        batteryControllerImpl.mFetchCallbacks.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
