package com.android.systemui.statusbar.policy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.DeviceConfig;
import android.provider.Settings;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import com.android.systemui.BootCompleteCacheImpl;
import com.android.systemui.appops.AppOpItem;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LocationControllerImpl extends BroadcastReceiver implements LocationController, AppOpsController.Callback {
    public final AppOpsController mAppOpsController;
    public boolean mAreActiveLocationRequests;
    public final Handler mBackgroundHandler;
    public final BootCompleteCacheImpl mBootCompleteCache;
    public final AnonymousClass1 mContentObserver;
    public final Context mContext;
    public final DeviceConfigProxy mDeviceConfigProxy;
    public final H mHandler;
    public final PackageManager mPackageManager;
    public final SecureSettings mSecureSettings;
    public boolean mShouldDisplayAllAccesses;
    public boolean mShowSystemAccessesFlag;
    public boolean mShowSystemAccessesSetting;
    public final UserTracker mUserTracker;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class H extends Handler {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final ArrayList mSettingsChangeCallbacks;

        public H(Looper looper) {
            super(looper);
            this.mSettingsChangeCallbacks = new ArrayList();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                locationSettingsChanged();
                return;
            }
            if (i == 2) {
                synchronized (this.mSettingsChangeCallbacks) {
                    try {
                        int size = this.mSettingsChangeCallbacks.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((LocationController.LocationChangeCallback) this.mSettingsChangeCallbacks.get(i2)).onLocationActiveChanged();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            if (i == 3) {
                synchronized (this.mSettingsChangeCallbacks) {
                    this.mSettingsChangeCallbacks.add((LocationController.LocationChangeCallback) message.obj);
                }
            } else {
                if (i != 4) {
                    return;
                }
                synchronized (this.mSettingsChangeCallbacks) {
                    this.mSettingsChangeCallbacks.remove((LocationController.LocationChangeCallback) message.obj);
                }
            }
        }

        public final void locationSettingsChanged() {
            boolean zIsLocationEnabled = LocationControllerImpl.this.isLocationEnabled();
            synchronized (this.mSettingsChangeCallbacks) {
                try {
                    int size = this.mSettingsChangeCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((LocationController.LocationChangeCallback) this.mSettingsChangeCallbacks.get(i)).onLocationSettingsChanged(zIsLocationEnabled);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.database.ContentObserver, com.android.systemui.statusbar.policy.LocationControllerImpl$1] */
    public LocationControllerImpl(Context context, AppOpsController appOpsController, DeviceConfigProxy deviceConfigProxy, Looper looper, Handler handler, BroadcastDispatcher broadcastDispatcher, BootCompleteCacheImpl bootCompleteCacheImpl, UserTracker userTracker, PackageManager packageManager, SecureSettings secureSettings) {
        this.mContext = context;
        this.mAppOpsController = appOpsController;
        this.mDeviceConfigProxy = deviceConfigProxy;
        this.mBootCompleteCache = bootCompleteCacheImpl;
        H h = new H(looper);
        this.mHandler = h;
        this.mUserTracker = userTracker;
        this.mSecureSettings = secureSettings;
        this.mBackgroundHandler = handler;
        this.mPackageManager = packageManager;
        deviceConfigProxy.getClass();
        this.mShouldDisplayAllAccesses = DeviceConfig.getBoolean("privacy", "location_indicators_small_enabled", false);
        deviceConfigProxy.getClass();
        this.mShowSystemAccessesFlag = DeviceConfig.getBoolean("privacy", "location_indicators_show_system", false);
        this.mShowSystemAccessesSetting = secureSettings.getIntForUser(0, "locationShowSystemOps", -2) == 1;
        ?? r11 = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.policy.LocationControllerImpl.1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                LocationControllerImpl locationControllerImpl = LocationControllerImpl.this;
                locationControllerImpl.mShowSystemAccessesSetting = locationControllerImpl.mSecureSettings.getIntForUser(0, "locationShowSystemOps", -2) == 1;
            }
        };
        this.mContentObserver = r11;
        secureSettings.registerContentObserverForUserSync("locationShowSystemOps", r11, -1);
        ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
        concurrencyHelpers$$ExternalSyntheticLambda0.f$0 = handler;
        VarHandle.storeStoreFence();
        LocationControllerImpl$$ExternalSyntheticLambda0 locationControllerImpl$$ExternalSyntheticLambda0 = new LocationControllerImpl$$ExternalSyntheticLambda0();
        locationControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        DeviceConfig.addOnPropertiesChangedListener("privacy", concurrencyHelpers$$ExternalSyntheticLambda0, locationControllerImpl$$ExternalSyntheticLambda0);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.location.MODE_CHANGED");
        UserHandle userHandle = UserHandle.ALL;
        broadcastDispatcher.getClass();
        BroadcastDispatcher.registerReceiverWithHandler$default(broadcastDispatcher, this, intentFilter, h, userHandle, 48);
        ((AppOpsControllerImpl) appOpsController).addCallback(new int[]{0, 1, 42}, this);
        LocationControllerImpl$$ExternalSyntheticLambda1 locationControllerImpl$$ExternalSyntheticLambda1 = new LocationControllerImpl$$ExternalSyntheticLambda1(0);
        locationControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(locationControllerImpl$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        this.mHandler.obtainMessage(3, (LocationController.LocationChangeCallback) obj).sendToTarget();
        this.mHandler.sendEmptyMessage(1);
    }

    public boolean areActiveHighPowerLocationRequests() {
        ArrayList arrayList = (ArrayList) ((AppOpsControllerImpl) this.mAppOpsController).getActiveAppOps(false);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((AppOpItem) arrayList.get(i)).mCode == 42) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void areActiveLocationRequests() {
        /*
            r18 = this;
            r0 = r18
            boolean r1 = r0.mShouldDisplayAllAccesses
            if (r1 != 0) goto L8
            goto Lb3
        L8:
            boolean r1 = r0.mAreActiveLocationRequests
            boolean r2 = r0.mShowSystemAccessesFlag
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L17
            boolean r2 = r0.mShowSystemAccessesSetting
            if (r2 == 0) goto L15
            goto L17
        L15:
            r2 = r4
            goto L18
        L17:
            r2 = r3
        L18:
            com.android.systemui.appops.AppOpsController r5 = r0.mAppOpsController
            com.android.systemui.appops.AppOpsControllerImpl r5 = (com.android.systemui.appops.AppOpsControllerImpl) r5
            java.util.List r5 = r5.getActiveAppOps(r4)
            com.android.systemui.settings.UserTracker r6 = r0.mUserTracker
            com.android.systemui.settings.UserTrackerImpl r6 = (com.android.systemui.settings.UserTrackerImpl) r6
            java.util.List r6 = r6.getUserProfiles()
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r7 = r5.size()
            r8 = r4
            r9 = r8
        L30:
            if (r8 >= r7) goto La6
            java.lang.Object r10 = r5.get(r8)
            com.android.systemui.appops.AppOpItem r10 = (com.android.systemui.appops.AppOpItem) r10
            int r10 = r10.mCode
            if (r10 == r3) goto L46
            java.lang.Object r10 = r5.get(r8)
            com.android.systemui.appops.AppOpItem r10 = (com.android.systemui.appops.AppOpItem) r10
            int r10 = r10.mCode
            if (r10 != 0) goto La2
        L46:
            java.lang.Object r10 = r5.get(r8)
            com.android.systemui.appops.AppOpItem r10 = (com.android.systemui.appops.AppOpItem) r10
            int r11 = r10.mCode
            java.lang.String r12 = r10.mPackageName
            java.lang.String r11 = android.app.AppOpsManager.opToPermission(r11)
            int r10 = r10.mUid
            android.os.UserHandle r13 = android.os.UserHandle.getUserHandleForUid(r10)
            int r14 = r6.size()
            r15 = r4
            r16 = r15
        L61:
            if (r15 >= r14) goto L79
            java.lang.Object r17 = r6.get(r15)
            android.content.pm.UserInfo r17 = (android.content.pm.UserInfo) r17
            android.os.UserHandle r3 = r17.getUserHandle()
            boolean r3 = r3.equals(r13)
            if (r3 == 0) goto L75
            r16 = 1
        L75:
            int r15 = r15 + 1
            r3 = 1
            goto L61
        L79:
            if (r16 != 0) goto L7d
        L7b:
            r3 = 1
            goto L98
        L7d:
            android.content.pm.PackageManager r3 = r0.mPackageManager
            int r3 = r3.getPermissionFlags(r11, r12, r13)
            android.content.Context r13 = r0.mContext
            r14 = -1
            int r10 = android.content.PermissionChecker.checkPermissionForPreflight(r13, r11, r14, r10, r12)
            if (r10 != 0) goto L93
            r3 = r3 & 256(0x100, float:3.59E-43)
            if (r3 != 0) goto L91
            goto L7b
        L91:
            r3 = r4
            goto L98
        L93:
            r3 = r3 & 512(0x200, float:7.17E-43)
            if (r3 != 0) goto L91
            goto L7b
        L98:
            if (r2 != 0) goto La1
            if (r9 != 0) goto La1
            if (r3 != 0) goto L9f
            goto La1
        L9f:
            r9 = r4
            goto La2
        La1:
            r9 = 1
        La2:
            int r8 = r8 + 1
            r3 = 1
            goto L30
        La6:
            r0.areActiveHighPowerLocationRequests()
            r0.mAreActiveLocationRequests = r9
            if (r9 == r1) goto Lb3
            com.android.systemui.statusbar.policy.LocationControllerImpl$H r0 = r0.mHandler
            r1 = 2
            r0.sendEmptyMessage(r1)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.LocationControllerImpl.areActiveLocationRequests():void");
    }

    public final boolean isLocationEnabled() {
        return this.mBootCompleteCache.bootComplete.get() && ((LocationManager) this.mContext.getSystemService("location")).isLocationEnabledForUser(((UserTrackerImpl) this.mUserTracker).getUserHandle());
    }

    @Override // com.android.systemui.appops.AppOpsController.Callback
    public final void onActiveStateChanged(int i, int i2, String str, boolean z) {
        updateActiveLocationRequests();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.location.MODE_CHANGED".equals(intent.getAction())) {
            H h = this.mHandler;
            int i = H.$r8$clinit;
            h.locationSettingsChanged();
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mHandler.obtainMessage(4, (LocationController.LocationChangeCallback) obj).sendToTarget();
    }

    public final boolean setLocationEnabled(boolean z) {
        int userId = ((UserTrackerImpl) this.mUserTracker).getUserId();
        if (((UserManager) this.mContext.getSystemService("user")).hasUserRestriction("no_share_location", UserHandle.of(userId))) {
            return false;
        }
        Context context = this.mContext;
        Settings.Secure.putIntForUser(context.getContentResolver(), "location_changer", 2, userId);
        ((LocationManager) context.getSystemService(LocationManager.class)).setLocationEnabledForUser(z, UserHandle.of(userId));
        return true;
    }

    public final void updateActiveLocationRequests() {
        if (this.mShouldDisplayAllAccesses) {
            Handler handler = this.mBackgroundHandler;
            LocationControllerImpl$$ExternalSyntheticLambda1 locationControllerImpl$$ExternalSyntheticLambda1 = new LocationControllerImpl$$ExternalSyntheticLambda1(1);
            locationControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(locationControllerImpl$$ExternalSyntheticLambda1);
            return;
        }
        boolean z = this.mAreActiveLocationRequests;
        boolean zAreActiveHighPowerLocationRequests = areActiveHighPowerLocationRequests();
        this.mAreActiveLocationRequests = zAreActiveHighPowerLocationRequests;
        if (zAreActiveHighPowerLocationRequests != z) {
            this.mHandler.sendEmptyMessage(2);
        }
    }
}
