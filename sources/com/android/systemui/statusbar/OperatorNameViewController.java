package com.android.systemui.statusbar;

import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.util.SubscriptionManagerProxyImpl;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.CarrierConfigTracker;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapter;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OperatorNameViewController extends ViewController {
    public AirplaneModeInteractor mAirplaneModeInteractor;
    public Job mAirplaneModeJob;
    public CarrierConfigTracker mCarrierConfigTracker;
    public DarkIconDispatcher mDarkIconDispatcher;
    public OperatorNameViewController$$ExternalSyntheticLambda1 mDarkReceiver;
    public JavaAdapter mJavaAdapter;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public SubscriptionManagerProxyImpl mSubscriptionManagerProxy;
    public TelephonyManager mTelephonyManager;
    public OperatorNameViewController$$ExternalSyntheticLambda2 mTunable;
    public TunerService mTunerService;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.OperatorNameViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ OperatorNameViewController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRefreshCarrierInfo() {
            OperatorNameViewController operatorNameViewController = this.this$0;
            ((OperatorNameView) operatorNameViewController.mView).updateText(operatorNameViewController.getDefaultSubInfo());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public AirplaneModeInteractor mAirplaneModeInteractor;
        public CarrierConfigTracker mCarrierConfigTracker;
        public JavaAdapter mJavaAdapter;
        public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
        public SubscriptionManagerProxyImpl mSubscriptionManagerProxy;
        public TelephonyManager mTelephonyManager;
        public TunerService mTunerService;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SubInfo {
        public CharSequence mCarrierName;
        public ServiceState mServiceState;
        public int mSimState;
        public int mSubId;
    }

    public final SubInfo getDefaultSubInfo() {
        this.mSubscriptionManagerProxy.getClass();
        int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        SubscriptionInfo subscriptionInfoForSubId = keyguardUpdateMonitor.getSubscriptionInfoForSubId(defaultDataSubscriptionId);
        int subscriptionId = subscriptionInfoForSubId.getSubscriptionId();
        CharSequence carrierName = subscriptionInfoForSubId.getCarrierName();
        int simStateForSlotId = keyguardUpdateMonitor.getSimStateForSlotId(subscriptionInfoForSubId.getSimSlotIndex());
        ServiceState serviceState = (ServiceState) keyguardUpdateMonitor.mServiceStates.get(Integer.valueOf(defaultDataSubscriptionId));
        SubInfo subInfo = new SubInfo();
        subInfo.mSubId = subscriptionId;
        subInfo.mCarrierName = carrierName;
        subInfo.mSimState = simStateForSlotId;
        subInfo.mServiceState = serviceState;
        VarHandle.storeStoreFence();
        return subInfo;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mDarkIconDispatcher.addDarkReceiver(this.mDarkReceiver);
        JavaAdapter javaAdapter = this.mJavaAdapter;
        ReadonlyStateFlow readonlyStateFlow = this.mAirplaneModeInteractor.isAirplaneMode;
        OperatorNameViewController$$ExternalSyntheticLambda0 operatorNameViewController$$ExternalSyntheticLambda0 = new OperatorNameViewController$$ExternalSyntheticLambda0();
        operatorNameViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAirplaneModeJob = JavaAdapter.alwaysCollectFlow(javaAdapter.applicationScope, readonlyStateFlow, operatorNameViewController$$ExternalSyntheticLambda0);
        this.mTunerService.addTunable(this.mTunable, "show_operator_name");
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mDarkIconDispatcher.removeDarkReceiver(this.mDarkReceiver);
        this.mAirplaneModeJob.cancel(null);
        this.mTunerService.removeTunable(this.mTunable);
        this.mKeyguardUpdateMonitor.removeCallback(this.mKeyguardUpdateMonitorCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void update$140() {
        /*
            r6 = this;
            com.android.systemui.statusbar.OperatorNameViewController$SubInfo r0 = r6.getDefaultSubInfo()
            com.android.systemui.util.CarrierConfigTracker r1 = r6.mCarrierConfigTracker
            int r0 = r0.mSubId
            boolean r0 = r1.getShowOperatorNameInStatusBarConfig(r0)
            r1 = 0
            if (r0 == 0) goto L31
            com.android.systemui.tuner.TunerService r0 = r6.mTunerService
            android.view.View r2 = r6.mView
            com.android.systemui.statusbar.OperatorNameView r2 = (com.android.systemui.statusbar.OperatorNameView) r2
            android.content.res.Resources r2 = r2.getResources()
            r3 = 17695055(0x10e014f, float:2.608222E-38)
            int r2 = r2.getInteger(r3)
            com.android.systemui.tuner.TunerServiceImpl r0 = (com.android.systemui.tuner.TunerServiceImpl) r0
            android.content.ContentResolver r3 = r0.mContentResolver
            int r0 = r0.mCurrentUser
            java.lang.String r4 = "show_operator_name"
            int r0 = android.provider.Settings.Secure.getIntForUser(r3, r4, r2, r0)
            if (r0 == 0) goto L31
            r0 = 1
            goto L32
        L31:
            r0 = r1
        L32:
            android.view.View r2 = r6.mView
            com.android.systemui.statusbar.OperatorNameView r2 = (com.android.systemui.statusbar.OperatorNameView) r2
            android.telephony.TelephonyManager r3 = r6.mTelephonyManager
            boolean r3 = r3.isDataCapable()
            com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor r4 = r6.mAirplaneModeInteractor
            kotlinx.coroutines.flow.ReadonlyStateFlow r4 = r4.isAirplaneMode
            kotlinx.coroutines.flow.StateFlow r4 = r4.$$delegate_0
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            com.android.systemui.statusbar.OperatorNameViewController$SubInfo r6 = r6.getDefaultSubInfo()
            r2.getClass()
            r5 = 8
            if (r0 == 0) goto L58
            goto L59
        L58:
            r1 = r5
        L59:
            r2.setVisibility(r1)
            if (r3 == 0) goto L65
            if (r4 == 0) goto L61
            goto L65
        L61:
            r2.updateText(r6)
            return
        L65:
            r6 = 0
            r2.setText(r6)
            r2.setVisibility(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.OperatorNameViewController.update$140():void");
    }
}
