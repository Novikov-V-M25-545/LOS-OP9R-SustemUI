package com.android.systemui.statusbar.pipeline.battery.data.repository;

import com.android.systemui.statusbar.policy.BatteryController;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatteryRepositoryImpl$fetchEstimate$2$callback$1 implements BatteryController.EstimateFetchCompletion {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    @Override // com.android.systemui.statusbar.policy.BatteryController.EstimateFetchCompletion
    public final void onBatteryRemainingEstimateRetrieved(String str) {
        this.$continuation.resumeWith(str);
    }
}
