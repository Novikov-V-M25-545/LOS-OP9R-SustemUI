package com.android.systemui.statusbar.pipeline.satellite.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator;
import com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarIconView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteBindableIcon$initializer$1 implements ModernStatusBarViewCreator {
    public /* synthetic */ DeviceBasedSatelliteViewModel $viewModel;
    public /* synthetic */ DeviceBasedSatelliteBindableIcon this$0;

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator
    public final ModernStatusBarView createAndBind(Context context) {
        int i = SingleBindableStatusBarIconView.$r8$clinit;
        SingleBindableStatusBarIconView singleBindableStatusBarIconView = (SingleBindableStatusBarIconView) LayoutInflater.from(context).inflate(R.layout.bindable_status_bar_icon, (ViewGroup) null);
        DeviceBasedSatelliteBindableIcon deviceBasedSatelliteBindableIcon = this.this$0;
        DeviceBasedSatelliteViewModel deviceBasedSatelliteViewModel = this.$viewModel;
        String str = deviceBasedSatelliteBindableIcon.slot;
        DeviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0 deviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0();
        deviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$0 = singleBindableStatusBarIconView;
        deviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0.f$1 = deviceBasedSatelliteViewModel;
        VarHandle.storeStoreFence();
        singleBindableStatusBarIconView.initView(str, deviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0);
        return singleBindableStatusBarIconView;
    }
}
