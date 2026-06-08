package com.android.systemui.statusbar.pipeline.satellite.ui;

import android.R;
import android.content.Context;
import com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon;
import com.android.systemui.statusbar.pipeline.icons.shared.model.ModernStatusBarViewCreator;
import com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModel;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceBasedSatelliteBindableIcon implements BindableIcon {
    public final DeviceBasedSatelliteBindableIcon$initializer$1 initializer;
    public final boolean shouldBindIcon;
    public final String slot;

    public DeviceBasedSatelliteBindableIcon(Context context, DeviceBasedSatelliteViewModel deviceBasedSatelliteViewModel) {
        this.slot = context.getString(R.string.sync_too_many_deletes_desc);
        DeviceBasedSatelliteBindableIcon$initializer$1 deviceBasedSatelliteBindableIcon$initializer$1 = new DeviceBasedSatelliteBindableIcon$initializer$1();
        deviceBasedSatelliteBindableIcon$initializer$1.this$0 = this;
        deviceBasedSatelliteBindableIcon$initializer$1.$viewModel = deviceBasedSatelliteViewModel;
        VarHandle.storeStoreFence();
        this.initializer = deviceBasedSatelliteBindableIcon$initializer$1;
        this.shouldBindIcon = true;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public final ModernStatusBarViewCreator getInitializer() {
        return this.initializer;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public final boolean getShouldBindIcon() {
        return this.shouldBindIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.icons.shared.model.BindableIcon
    public final String getSlot() {
        return this.slot;
    }
}
