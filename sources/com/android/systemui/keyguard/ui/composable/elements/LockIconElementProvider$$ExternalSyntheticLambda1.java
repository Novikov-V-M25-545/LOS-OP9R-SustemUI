package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.ui.graphics.Color;
import com.android.systemui.keyguard.ui.binder.DeviceEntryIconViewBinder;
import com.android.systemui.keyguard.ui.view.DeviceEntryIconView;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryBackgroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryForegroundViewModel;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.log.TouchHandlingViewLogger;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.wm.shell.R;
import com.google.android.msdl.domain.MSDLPlayer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockIconElementProvider$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ LockIconElementProvider f$0;
    public /* synthetic */ Color f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LockIconElementProvider lockIconElementProvider = this.f$0;
        Color color = this.f$1;
        DeviceEntryIconView deviceEntryIconView = new DeviceEntryIconView((Context) obj, new TouchHandlingViewLogger(lockIconElementProvider.logBuffer, "LockSection"));
        deviceEntryIconView.setId(R.id.device_entry_icon_view);
        DeviceEntryIconViewBinder.m2325bind7D8XEZs(lockIconElementProvider.applicationScope, lockIconElementProvider.mainDispatcher, deviceEntryIconView, (DeviceEntryIconViewModel) lockIconElementProvider.deviceEntryIconViewModel.get(), (DeviceEntryForegroundViewModel) lockIconElementProvider.deviceEntryForegroundViewModel.get(), (DeviceEntryBackgroundViewModel) lockIconElementProvider.deviceEntryBackgroundViewModel.get(), (FalsingManager) lockIconElementProvider.falsingManager.get(), (VibratorHelper) lockIconElementProvider.vibratorHelper.get(), (MSDLPlayer) lockIconElementProvider.msdlPlayer.get(), color);
        return deviceEntryIconView;
    }
}
