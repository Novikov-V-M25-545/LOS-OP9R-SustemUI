package com.android.systemui.statusbar.connectivity;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.MobileStatusTracker;
import com.android.settingslib.mobile.MobileStatusTracker$$ExternalSyntheticLambda0;
import com.android.settingslib.mobile.MobileStatusTracker.MobileTelephonyCallback;
import com.android.systemui.statusbar.connectivity.MobileSignalController;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxyImpl;
import com.android.systemui.util.CarrierConfigTracker;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileSignalControllerFactory {
    public final CallbackHandler callbackHandler;
    public final Context context;
    public final MobileMappingsProxyImpl mobileMappings;

    public MobileSignalControllerFactory(Context context, CallbackHandler callbackHandler, CarrierConfigTracker carrierConfigTracker, MobileMappingsProxyImpl mobileMappingsProxyImpl) {
        this.context = context;
        this.callbackHandler = callbackHandler;
        this.mobileMappings = mobileMappingsProxyImpl;
    }

    /* JADX WARN: Type inference failed for: r7v10, types: [com.android.systemui.statusbar.connectivity.MobileSignalController$2] */
    public final MobileSignalController createMobileSignalController(MobileMappings.Config config, boolean z, TelephonyManager telephonyManager, NetworkControllerImpl networkControllerImpl, SubscriptionInfo subscriptionInfo, MobileStatusTracker.SubscriptionDefaults subscriptionDefaults, Looper looper) {
        final MobileSignalController mobileSignalController = new MobileSignalController("MobileSignalController(" + subscriptionInfo.getSubscriptionId() + ")", this.context, 0, this.callbackHandler, networkControllerImpl);
        mobileSignalController.mInflateSignalStrengths = false;
        mobileSignalController.mMobileStatusHistory = new String[64];
        MobileSignalController.AnonymousClass1 anonymousClass1 = new MobileSignalController.AnonymousClass1();
        anonymousClass1.this$0 = mobileSignalController;
        VarHandle.storeStoreFence();
        mobileSignalController.mConfig = config;
        mobileSignalController.mPhone = telephonyManager;
        mobileSignalController.mDefaults = subscriptionDefaults;
        mobileSignalController.mSubscriptionInfo = subscriptionInfo;
        mobileSignalController.mMobileMappingsProxy = this.mobileMappings;
        mobileSignalController.mNetworkNameSeparator = mobileSignalController.getTextIfExists(R.string.status_bar_network_name_separator).toString();
        String string = mobileSignalController.getTextIfExists(android.R.string.lockscreen_glogin_password_hint).toString();
        mobileSignalController.mNetworkNameDefault = string;
        mobileSignalController.mNetworkToIconLookup = MobileMappings.mapIconSets(mobileSignalController.mConfig);
        mobileSignalController.mDefaultIcons = MobileMappingsProxyImpl.getDefaultIcons(mobileSignalController.mConfig);
        if (subscriptionInfo.getCarrierName() != null) {
            string = subscriptionInfo.getCarrierName().toString();
        }
        MobileState mobileState = (MobileState) mobileSignalController.mLastState;
        MobileState mobileState2 = (MobileState) mobileSignalController.mCurrentState;
        mobileState2.networkName = string;
        mobileState.networkName = string;
        mobileState2.networkNameData = string;
        mobileState.networkNameData = string;
        mobileState2.enabled = z;
        mobileState.enabled = z;
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = mobileSignalController.mDefaultIcons;
        mobileState2.iconGroup = signalIcon$MobileIconGroup;
        mobileState.iconGroup = signalIcon$MobileIconGroup;
        final Handler handler = new Handler(looper);
        mobileSignalController.mObserver = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.connectivity.MobileSignalController.2
            public AnonymousClass2(final Handler handler2) {
                super(handler2);
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z2) {
                MobileSignalController.this.updateTelephony();
            }
        };
        MobileStatusTracker mobileStatusTracker = new MobileStatusTracker();
        mobileStatusTracker.mListening = false;
        mobileStatusTracker.mPhone = telephonyManager;
        Handler handler2 = new Handler(looper);
        mobileStatusTracker.mReceiverHandler = handler2;
        mobileStatusTracker.mTelephonyCallback = mobileStatusTracker.new MobileTelephonyCallback();
        mobileStatusTracker.mSubscriptionInfo = subscriptionInfo;
        mobileStatusTracker.mDefaults = subscriptionDefaults;
        mobileStatusTracker.mCallback = anonymousClass1;
        MobileStatusTracker.MobileStatus mobileStatus = new MobileStatusTracker.MobileStatus();
        mobileStatus.dataState = 0;
        mobileStatus.telephonyDisplayInfo = new TelephonyDisplayInfo(0, 0, false, false, false);
        mobileStatusTracker.mMobileStatus = mobileStatus;
        mobileStatusTracker.updateDataSim();
        MobileStatusTracker$$ExternalSyntheticLambda0 mobileStatusTracker$$ExternalSyntheticLambda0 = new MobileStatusTracker$$ExternalSyntheticLambda0();
        mobileStatusTracker$$ExternalSyntheticLambda0.f$0 = mobileStatusTracker;
        VarHandle.storeStoreFence();
        handler2.post(mobileStatusTracker$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        mobileSignalController.mMobileStatusTracker = mobileStatusTracker;
        VarHandle.storeStoreFence();
        return mobileSignalController;
    }
}
