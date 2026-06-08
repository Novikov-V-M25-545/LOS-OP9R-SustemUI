package com.android.systemui.statusbar.phone;

import android.R;
import android.content.Context;
import android.os.Handler;
import android.util.ArraySet;
import com.android.systemui.CoreStartable;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor;
import com.android.systemui.statusbar.pipeline.ethernet.domain.EthernetInteractor$special$$inlined$map$1;
import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.kotlin.JavaAdapter;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarSignalPolicy implements SecurityController.SecurityControllerCallback, TunerService.Tunable, CoreStartable {
    public final AirplaneModeInteractor mAirplaneModeInteractor;
    public final Context mContext;
    public final EthernetInteractor mEthernetInteractor;
    public final Handler mHandler = Handler.getMain();
    public boolean mHideAirplane;
    public boolean mHideEthernet;
    public boolean mHideMobile;
    public final StatusBarIconController mIconController;
    public final JavaAdapter mJavaAdapter;
    public final SecurityController mSecurityController;
    public final String mSlotAirplane;
    public final String mSlotEthernet;
    public final String mSlotMobile;
    public final String mSlotVpn;
    public final TunerService mTunerService;

    public StatusBarSignalPolicy(Context context, StatusBarIconController statusBarIconController, SecurityController securityController, TunerService tunerService, JavaAdapter javaAdapter, AirplaneModeInteractor airplaneModeInteractor, EthernetInteractor ethernetInteractor) {
        this.mContext = context;
        this.mIconController = statusBarIconController;
        this.mJavaAdapter = javaAdapter;
        this.mSecurityController = securityController;
        this.mTunerService = tunerService;
        this.mAirplaneModeInteractor = airplaneModeInteractor;
        this.mEthernetInteractor = ethernetInteractor;
        this.mSlotAirplane = context.getString(R.string.status_bar_zen);
        this.mSlotMobile = context.getString(R.string.sync_binding_label);
        this.mSlotEthernet = context.getString(R.string.storage_usb);
        this.mSlotVpn = context.getString(R.string.time_picker_decrement_set_am_button);
    }

    @Override // com.android.systemui.statusbar.policy.SecurityController.SecurityControllerCallback
    public final void onStateChanged() {
        StatusBarSignalPolicy$$ExternalSyntheticLambda0 statusBarSignalPolicy$$ExternalSyntheticLambda0 = new StatusBarSignalPolicy$$ExternalSyntheticLambda0();
        statusBarSignalPolicy$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHandler.post(statusBarSignalPolicy$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        if ("icon_blacklist".equals(str)) {
            ArraySet iconHideList = StatusBarIconController.getIconHideList(this.mContext, str2);
            boolean zContains = iconHideList.contains(this.mSlotAirplane);
            boolean zContains2 = iconHideList.contains(this.mSlotMobile);
            boolean zContains3 = iconHideList.contains(this.mSlotEthernet);
            if (zContains == this.mHideAirplane && zContains2 == this.mHideMobile && zContains3 == this.mHideEthernet) {
                return;
            }
            this.mHideAirplane = zContains;
            this.mHideMobile = zContains2;
            this.mHideEthernet = zContains3;
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mTunerService.addTunable(this, "icon_blacklist");
        ((SecurityControllerImpl) this.mSecurityController).addCallback(this);
        ReadonlyStateFlow readonlyStateFlow = this.mAirplaneModeInteractor.isAirplaneMode;
        StatusBarSignalPolicy$$ExternalSyntheticLambda1 statusBarSignalPolicy$$ExternalSyntheticLambda1 = new StatusBarSignalPolicy$$ExternalSyntheticLambda1(0);
        statusBarSignalPolicy$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapter javaAdapter = this.mJavaAdapter;
        javaAdapter.alwaysCollectFlow(readonlyStateFlow, statusBarSignalPolicy$$ExternalSyntheticLambda1);
        EthernetInteractor$special$$inlined$map$1 ethernetInteractor$special$$inlined$map$1 = this.mEthernetInteractor.icon;
        StatusBarSignalPolicy$$ExternalSyntheticLambda1 statusBarSignalPolicy$$ExternalSyntheticLambda12 = new StatusBarSignalPolicy$$ExternalSyntheticLambda1(1);
        statusBarSignalPolicy$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(ethernetInteractor$special$$inlined$map$1, statusBarSignalPolicy$$ExternalSyntheticLambda12);
    }
}
