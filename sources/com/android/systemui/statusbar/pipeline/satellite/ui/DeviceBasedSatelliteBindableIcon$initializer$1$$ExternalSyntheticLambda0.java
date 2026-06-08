package com.android.systemui.statusbar.pipeline.satellite.ui;

import com.android.systemui.statusbar.pipeline.satellite.ui.binder.DeviceBasedSatelliteIconBinder;
import com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarIconView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DeviceBasedSatelliteBindableIcon$initializer$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SingleBindableStatusBarIconView f$0;
    public /* synthetic */ DeviceBasedSatelliteViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return DeviceBasedSatelliteIconBinder.bind(this.f$0, this.f$1);
    }
}
