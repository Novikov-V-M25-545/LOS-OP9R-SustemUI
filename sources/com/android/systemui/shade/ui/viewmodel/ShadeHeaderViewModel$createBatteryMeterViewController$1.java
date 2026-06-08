package com.android.systemui.shade.ui.viewmodel;

import android.view.View;
import com.android.systemui.battery.BatteryMeterView;
import com.android.systemui.battery.BatteryMeterViewController;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class ShadeHeaderViewModel$createBatteryMeterViewController$1 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BatteryMeterViewController.Factory factory = (BatteryMeterViewController.Factory) this.receiver;
        factory.getClass();
        return new BatteryMeterViewController((BatteryMeterView) ((View) obj), (StatusBarLocation) obj2, factory.mUserTracker, factory.mConfigurationController, factory.mTunerService, factory.mMainHandler, factory.mContentResolver, factory.mFeatureFlags, factory.mBatteryController);
    }
}
