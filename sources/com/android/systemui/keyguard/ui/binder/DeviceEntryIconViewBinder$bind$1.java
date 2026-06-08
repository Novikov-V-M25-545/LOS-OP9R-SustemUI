package com.android.systemui.keyguard.ui.binder;

import android.util.Log;
import android.view.View;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.ui.view.TouchHandlingView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.plugins.FalsingManager;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryIconViewBinder$bind$1 implements TouchHandlingView.Listener {
    public /* synthetic */ CoroutineScope $applicationScope;
    public /* synthetic */ FalsingManager $falsingManager;
    public /* synthetic */ DeviceEntryIconViewModel $viewModel;

    @Override // com.android.systemui.common.ui.view.TouchHandlingView.Listener
    public final void onLongPressDetected(View view, boolean z) {
        if (z || !this.$falsingManager.isFalseLongTap(1)) {
            CoroutineTracingKt.launchTraced$default(this.$applicationScope, null, null, null, new DeviceEntryIconViewBinder$bind$1$onLongPressDetected$1(view, this.$viewModel, null), 7);
        } else {
            Log.d("DeviceEntryIconViewBinder", "Long press rejected because it is not a11yAction and it is a falseLongTap");
        }
    }
}
