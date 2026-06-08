package com.android.systemui.qrcodescanner.controller;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.provider.DeviceConfig;
import android.provider.Settings;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QRCodeScannerController implements CallbackController {
    public final boolean mConfigEnableLockScreenButton;
    public final Context mContext;
    public final DeviceConfigProxy mDeviceConfigProxy;
    public final Executor mExecutor;
    public boolean mQRCodeScannerEnabled;
    public final SecureSettings mSecureSettings;
    public final UserTracker mUserTracker;
    public final ArrayList mCallbacks = new ArrayList();
    public HashMap mQRCodeScannerPreferenceObserver = new HashMap();
    public QRCodeScannerController$$ExternalSyntheticLambda3 mOnDefaultQRCodeScannerChangedListener = null;
    public UserTracker.Callback mUserChangedListener = null;
    public Intent mIntent = null;
    public String mQRCodeScannerActivity = null;
    public final AtomicInteger mQRCodeScannerPreferenceChangeEvents = new AtomicInteger(0);
    public final AtomicInteger mDefaultQRCodeScannerChangeEvents = new AtomicInteger(0);
    public Boolean mIsCameraAvailable = null;

    /* JADX INFO: renamed from: com.android.systemui.qrcodescanner.controller.QRCodeScannerController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends ContentObserver {
        public AnonymousClass1() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            Executor executor = QRCodeScannerController.this.mExecutor;
            QRCodeScannerController$$ExternalSyntheticLambda0 qRCodeScannerController$$ExternalSyntheticLambda0 = new QRCodeScannerController$$ExternalSyntheticLambda0(3);
            qRCodeScannerController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(qRCodeScannerController$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qrcodescanner.controller.QRCodeScannerController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ QRCodeScannerController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            QRCodeScannerController qRCodeScannerController = this.this$0;
            qRCodeScannerController.registerQRCodePreferenceObserver();
            qRCodeScannerController.updateQRCodeScannerPreferenceDetails(true);
        }
    }

    public QRCodeScannerController(Context context, Executor executor, SecureSettings secureSettings, DeviceConfigProxy deviceConfigProxy, UserTracker userTracker) {
        this.mContext = context;
        this.mExecutor = executor;
        this.mSecureSettings = secureSettings;
        this.mDeviceConfigProxy = deviceConfigProxy;
        this.mUserTracker = userTracker;
        this.mConfigEnableLockScreenButton = context.getResources().getBoolean(R.bool.config_enableQrCodeScannerOnLockScreen);
        QRCodeScannerController$$ExternalSyntheticLambda0 qRCodeScannerController$$ExternalSyntheticLambda0 = new QRCodeScannerController$$ExternalSyntheticLambda0(0);
        qRCodeScannerController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(qRCodeScannerController$$ExternalSyntheticLambda0);
    }

    public final boolean isAbleToLaunchScannerActivity() {
        Intent intent = this.mIntent;
        if (intent != null) {
            if (intent.getComponent() == null ? false : !this.mContext.getPackageManager().queryIntentActivities(intent, 819200).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isCameraAvailable() {
        if (this.mIsCameraAvailable == null) {
            this.mIsCameraAvailable = Boolean.valueOf(this.mContext.getPackageManager().hasSystemFeature("android.hardware.camera"));
        }
        return this.mIsCameraAvailable.booleanValue();
    }

    public final void registerQRCodePreferenceObserver() {
        if (this.mConfigEnableLockScreenButton) {
            int userId = ((UserTrackerImpl) this.mUserTracker).getUserId();
            if (this.mQRCodeScannerPreferenceObserver.getOrDefault(Integer.valueOf(userId), null) != null) {
                return;
            }
            Executor executor = this.mExecutor;
            QRCodeScannerController$$ExternalSyntheticLambda0 qRCodeScannerController$$ExternalSyntheticLambda0 = new QRCodeScannerController$$ExternalSyntheticLambda0(1);
            qRCodeScannerController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(qRCodeScannerController$$ExternalSyntheticLambda0);
            this.mQRCodeScannerPreferenceObserver.put(Integer.valueOf(userId), new AnonymousClass1());
            SecureSettings secureSettings = this.mSecureSettings;
            ((SecureSettingsImpl) secureSettings).getClass();
            secureSettings.registerContentObserverForUserSync(Settings.Secure.getUriFor("lock_screen_show_qr_code_scanner"), false, (ContentObserver) this.mQRCodeScannerPreferenceObserver.get(Integer.valueOf(userId)), userId);
        }
    }

    public final void registerQRCodeScannerChangeObservers(int... iArr) {
        if (isCameraAvailable()) {
            for (int i : iArr) {
                if (i == 0) {
                    this.mDefaultQRCodeScannerChangeEvents.incrementAndGet();
                    if (this.mOnDefaultQRCodeScannerChangedListener == null) {
                        Executor executor = this.mExecutor;
                        QRCodeScannerController$$ExternalSyntheticLambda0 qRCodeScannerController$$ExternalSyntheticLambda0 = new QRCodeScannerController$$ExternalSyntheticLambda0(2);
                        qRCodeScannerController$$ExternalSyntheticLambda0.f$0 = this;
                        VarHandle.storeStoreFence();
                        executor.execute(qRCodeScannerController$$ExternalSyntheticLambda0);
                        QRCodeScannerController$$ExternalSyntheticLambda3 qRCodeScannerController$$ExternalSyntheticLambda3 = new QRCodeScannerController$$ExternalSyntheticLambda3();
                        qRCodeScannerController$$ExternalSyntheticLambda3.f$0 = this;
                        VarHandle.storeStoreFence();
                        this.mOnDefaultQRCodeScannerChangedListener = qRCodeScannerController$$ExternalSyntheticLambda3;
                        Executor executor2 = this.mExecutor;
                        this.mDeviceConfigProxy.getClass();
                        DeviceConfig.addOnPropertiesChangedListener("systemui", executor2, qRCodeScannerController$$ExternalSyntheticLambda3);
                    }
                } else if (i != 1) {
                    InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Unrecognised event: ", "QRCodeScannerController");
                } else {
                    this.mQRCodeScannerPreferenceChangeEvents.incrementAndGet();
                    registerQRCodePreferenceObserver();
                    if (this.mUserChangedListener == null) {
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                        anonymousClass2.this$0 = this;
                        VarHandle.storeStoreFence();
                        this.mUserChangedListener = anonymousClass2;
                        ((UserTrackerImpl) this.mUserTracker).addCallback(anonymousClass2, this.mExecutor);
                    }
                }
            }
        }
    }

    public final void unregisterQRCodeScannerChangeObservers(int... iArr) {
        UserTracker userTracker = this.mUserTracker;
        if (isCameraAvailable()) {
            for (int i : iArr) {
                if (i != 0) {
                    if (i != 1) {
                        InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Unrecognised event: ", "QRCodeScannerController");
                    } else if (userTracker != null && this.mQRCodeScannerPreferenceChangeEvents.decrementAndGet() == 0) {
                        if (this.mConfigEnableLockScreenButton) {
                            HashMap map = this.mQRCodeScannerPreferenceObserver;
                            QRCodeScannerController$$ExternalSyntheticLambda4 qRCodeScannerController$$ExternalSyntheticLambda4 = new QRCodeScannerController$$ExternalSyntheticLambda4();
                            qRCodeScannerController$$ExternalSyntheticLambda4.f$0 = this;
                            VarHandle.storeStoreFence();
                            map.forEach(qRCodeScannerController$$ExternalSyntheticLambda4);
                            this.mQRCodeScannerPreferenceObserver = new HashMap();
                            ((SecureSettingsImpl) this.mSecureSettings).putStringForUser(((UserTrackerImpl) userTracker).getUserId(), "show_qr_code_scanner_setting", null);
                        }
                        ((UserTrackerImpl) userTracker).removeCallback(this.mUserChangedListener);
                        this.mUserChangedListener = null;
                        this.mQRCodeScannerEnabled = false;
                    }
                } else if (this.mOnDefaultQRCodeScannerChangedListener != null && this.mDefaultQRCodeScannerChangeEvents.decrementAndGet() == 0) {
                    QRCodeScannerController$$ExternalSyntheticLambda3 qRCodeScannerController$$ExternalSyntheticLambda3 = this.mOnDefaultQRCodeScannerChangedListener;
                    this.mDeviceConfigProxy.getClass();
                    DeviceConfig.removeOnPropertiesChangedListener(qRCodeScannerController$$ExternalSyntheticLambda3);
                    this.mOnDefaultQRCodeScannerChangedListener = null;
                }
            }
        }
    }

    public final void updateQRCodeScannerActivityDetails() {
        ArrayList arrayList;
        this.mDeviceConfigProxy.getClass();
        String string = DeviceConfig.getString("systemui", "default_qr_code_scanner", "");
        if (Objects.equals(string, "")) {
            string = this.mContext.getResources().getString(R.string.config_defaultTextClassifierPackage);
        }
        String str = this.mQRCodeScannerActivity;
        Intent intent = new Intent();
        if (string != null) {
            intent.setComponent(ComponentName.unflattenFromString(string));
            intent.addFlags(335544320);
        }
        if (intent.getComponent() == null ? false : !this.mContext.getPackageManager().queryIntentActivities(intent, 537698816).isEmpty()) {
            this.mQRCodeScannerActivity = string;
            this.mIntent = intent;
        } else {
            this.mQRCodeScannerActivity = null;
            this.mIntent = null;
        }
        if (Objects.equals(this.mQRCodeScannerActivity, str)) {
            return;
        }
        synchronized (this.mCallbacks) {
            arrayList = (ArrayList) this.mCallbacks.clone();
        }
        arrayList.forEach(new QRCodeScannerController$$ExternalSyntheticLambda5(0));
    }

    public final void updateQRCodeScannerPreferenceDetails(boolean z) {
        ArrayList arrayList;
        if (this.mConfigEnableLockScreenButton) {
            boolean z2 = this.mQRCodeScannerEnabled;
            this.mQRCodeScannerEnabled = this.mSecureSettings.getIntForUser(0, "lock_screen_show_qr_code_scanner", ((UserTrackerImpl) this.mUserTracker).getUserId()) != 0;
            if (z) {
                ((SecureSettingsImpl) this.mSecureSettings).putStringForUser(((UserTrackerImpl) this.mUserTracker).getUserId(), "show_qr_code_scanner_setting", this.mQRCodeScannerActivity);
            }
            if (Boolean.valueOf(this.mQRCodeScannerEnabled).equals(Boolean.valueOf(z2))) {
                return;
            }
            synchronized (this.mCallbacks) {
                arrayList = (ArrayList) this.mCallbacks.clone();
            }
            arrayList.forEach(new QRCodeScannerController$$ExternalSyntheticLambda5(1));
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Callback callback) {
        if (isCameraAvailable()) {
            synchronized (this.mCallbacks) {
                this.mCallbacks.add(callback);
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Callback callback) {
        if (isCameraAvailable()) {
            synchronized (this.mCallbacks) {
                this.mCallbacks.remove(callback);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onQRCodeScannerActivityChanged();

        default void onQRCodeScannerPreferenceChanged() {
        }
    }
}
