package com.android.systemui.statusbar.policy;

import android.app.AppOpsManager;
import android.app.admin.DevicePolicyManager;
import android.app.supervision.SupervisionManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.VpnManager;
import android.os.Handler;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.ArrayMap;
import android.util.Log;
import android.util.SparseArray;
import com.android.internal.net.LegacyVpnInfo;
import com.android.internal.net.VpnConfig;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.supervision.data.model.SupervisionModel;
import com.android.wm.shell.R;
import dagger.internal.Provider;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SecurityControllerImpl implements SecurityController {
    public static final boolean DEBUG = Log.isLoggable("SecurityController", 3);
    public static final NetworkRequest REQUEST = new NetworkRequest.Builder().clearCapabilities().addTransportType(4).build();
    public final AppOpsManager mAppOpsManager;
    public final Executor mBgExecutor;
    public final AnonymousClass3 mBroadcastReceiver;
    public final Context mContext;
    public int mCurrentUserId;
    public final DevicePolicyManager mDevicePolicyManager;
    public final AnonymousClass2 mNetworkCallback;
    public final PackageManager mPackageManager;
    public final SupervisionManager mSupervisionManager;
    public SupervisionModel mSupervisionModel;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserManager mUserManager;
    public final VpnManager mVpnManager;
    public int mVpnUserId;
    public final ArrayList mCallbacks = new ArrayList();
    public SparseArray mCurrentVpns = new SparseArray();
    public final SparseArray mNetworkProperties = new SparseArray();
    public final ArrayMap mHasCACerts = new ArrayMap();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.SecurityControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ SecurityControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            this.this$0.onUserSwitched$1(i);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NetworkProperties {
        public String interfaceName;
        public boolean validated;
    }

    /* JADX INFO: renamed from: -$$Nest$mupdateState, reason: not valid java name */
    public static void m2596$$Nest$mupdateState(SecurityControllerImpl securityControllerImpl) {
        LegacyVpnInfo legacyVpnInfo;
        SparseArray sparseArray = new SparseArray();
        for (UserInfo userInfo : securityControllerImpl.mUserManager.getUsers()) {
            VpnConfig vpnConfig = securityControllerImpl.mVpnManager.getVpnConfig(userInfo.id);
            if (vpnConfig != null && (!vpnConfig.legacy || ((legacyVpnInfo = securityControllerImpl.mVpnManager.getLegacyVpnInfo(userInfo.id)) != null && legacyVpnInfo.state == 3))) {
                sparseArray.put(userInfo.id, vpnConfig);
            }
        }
        securityControllerImpl.mCurrentVpns = sparseArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.net.ConnectivityManager$NetworkCallback, com.android.systemui.statusbar.policy.SecurityControllerImpl$2] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.BroadcastReceiver, com.android.systemui.statusbar.policy.SecurityControllerImpl$3] */
    public SecurityControllerImpl(Context context, UserTracker userTracker, Handler handler, BroadcastDispatcher broadcastDispatcher, Executor executor, Executor executor2, DumpManager dumpManager, Provider provider) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        this.mSupervisionModel = null;
        ?? r1 = new ConnectivityManager.NetworkCallback() { // from class: com.android.systemui.statusbar.policy.SecurityControllerImpl.2
            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(Network network) {
                if (SecurityControllerImpl.DEBUG) {
                    Log.d("SecurityController", "onAvailable " + network.getNetId());
                }
                SecurityControllerImpl.m2596$$Nest$mupdateState(SecurityControllerImpl.this);
                SecurityControllerImpl.this.fireCallbacks();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                NetworkProperties networkProperties;
                boolean zHasCapability;
                if (SecurityControllerImpl.DEBUG) {
                    Log.d("SecurityController", "onCapabilitiesChanged " + network.getNetId());
                }
                synchronized (SecurityControllerImpl.this.mNetworkProperties) {
                    networkProperties = (NetworkProperties) SecurityControllerImpl.this.mNetworkProperties.get(network.getNetId());
                }
                if (networkProperties == null || networkProperties.validated == (zHasCapability = networkCapabilities.hasCapability(16))) {
                    return;
                }
                networkProperties.validated = zHasCapability;
                SecurityControllerImpl.this.fireCallbacks();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
                if (SecurityControllerImpl.DEBUG) {
                    Log.d("SecurityController", "onLinkPropertiesChanged " + network.getNetId());
                }
                String interfaceName = linkProperties.getInterfaceName();
                if (interfaceName == null) {
                    Log.w("SecurityController", "onLinkPropertiesChanged event with null interface");
                    return;
                }
                synchronized (SecurityControllerImpl.this.mNetworkProperties) {
                    try {
                        NetworkProperties networkProperties = (NetworkProperties) SecurityControllerImpl.this.mNetworkProperties.get(network.getNetId());
                        if (networkProperties == null) {
                            SparseArray sparseArray = SecurityControllerImpl.this.mNetworkProperties;
                            int netId = network.getNetId();
                            NetworkProperties networkProperties2 = new NetworkProperties();
                            networkProperties2.interfaceName = interfaceName;
                            networkProperties2.validated = false;
                            sparseArray.put(netId, networkProperties2);
                        } else {
                            networkProperties.interfaceName = interfaceName;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                if (SecurityControllerImpl.DEBUG) {
                    Log.d("SecurityController", "onLost " + network.getNetId());
                }
                synchronized (SecurityControllerImpl.this.mNetworkProperties) {
                    SecurityControllerImpl.this.mNetworkProperties.delete(network.getNetId());
                }
                SecurityControllerImpl.m2596$$Nest$mupdateState(SecurityControllerImpl.this);
                SecurityControllerImpl.this.fireCallbacks();
            }
        };
        this.mNetworkCallback = r1;
        ?? r3 = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.policy.SecurityControllerImpl.3
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                int intExtra;
                if ("android.security.action.TRUST_STORE_CHANGED".equals(intent.getAction())) {
                    SecurityControllerImpl securityControllerImpl = SecurityControllerImpl.this;
                    int sendingUserId = getSendingUserId();
                    Executor executor3 = securityControllerImpl.mBgExecutor;
                    SecurityControllerImpl$$ExternalSyntheticLambda0 securityControllerImpl$$ExternalSyntheticLambda0 = new SecurityControllerImpl$$ExternalSyntheticLambda0();
                    securityControllerImpl$$ExternalSyntheticLambda0.f$0 = securityControllerImpl;
                    securityControllerImpl$$ExternalSyntheticLambda0.f$1 = sendingUserId;
                    VarHandle.storeStoreFence();
                    executor3.execute(securityControllerImpl$$ExternalSyntheticLambda0);
                    return;
                }
                if (!"android.intent.action.USER_UNLOCKED".equals(intent.getAction()) || (intExtra = intent.getIntExtra("android.intent.extra.user_handle", -10000)) == -10000) {
                    return;
                }
                SecurityControllerImpl securityControllerImpl2 = SecurityControllerImpl.this;
                Executor executor4 = securityControllerImpl2.mBgExecutor;
                SecurityControllerImpl$$ExternalSyntheticLambda0 securityControllerImpl$$ExternalSyntheticLambda02 = new SecurityControllerImpl$$ExternalSyntheticLambda0();
                securityControllerImpl$$ExternalSyntheticLambda02.f$0 = securityControllerImpl2;
                securityControllerImpl$$ExternalSyntheticLambda02.f$1 = intExtra;
                VarHandle.storeStoreFence();
                executor4.execute(securityControllerImpl$$ExternalSyntheticLambda02);
            }
        };
        this.mBroadcastReceiver = r3;
        this.mContext = context;
        this.mAppOpsManager = (AppOpsManager) context.getSystemService("appops");
        this.mDevicePolicyManager = (DevicePolicyManager) context.getSystemService("device_policy");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.mVpnManager = (VpnManager) context.getSystemService(VpnManager.class);
        this.mPackageManager = context.getPackageManager();
        this.mSupervisionManager = (SupervisionManager) provider.get();
        this.mUserManager = (UserManager) context.getSystemService("user");
        this.mBgExecutor = executor2;
        dumpManager.registerDumpable("SecurityControllerImpl", this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.security.action.TRUST_STORE_CHANGED");
        intentFilter.addAction("android.intent.action.USER_UNLOCKED");
        UserHandle userHandle = UserHandle.ALL;
        broadcastDispatcher.getClass();
        BroadcastDispatcher.registerReceiverWithHandler$default(broadcastDispatcher, r3, intentFilter, handler, userHandle, 48);
        connectivityManager.registerNetworkCallback(REQUEST, (ConnectivityManager.NetworkCallback) r1);
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
        onUserSwitched$1(userTrackerImpl.getUserId());
        userTrackerImpl.addCallback(anonymousClass1, executor);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        SecurityController.SecurityControllerCallback securityControllerCallback = (SecurityController.SecurityControllerCallback) obj;
        synchronized (this.mCallbacks) {
            if (securityControllerCallback != null) {
                try {
                    if (!this.mCallbacks.contains(securityControllerCallback)) {
                        if (DEBUG) {
                            Log.d("SecurityController", "addCallback " + securityControllerCallback);
                        }
                        this.mCallbacks.add(securityControllerCallback);
                    }
                } finally {
                }
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("SecurityController state:");
        printWriter.print("  mCurrentVpns={");
        for (int i = 0; i < this.mCurrentVpns.size(); i++) {
            if (i > 0) {
                printWriter.print(", ");
            }
            printWriter.print(this.mCurrentVpns.keyAt(i));
            printWriter.print('=');
            printWriter.print(((VpnConfig) this.mCurrentVpns.valueAt(i)).user);
        }
        printWriter.println("}");
        printWriter.print("  mNetworkProperties={");
        synchronized (this.mNetworkProperties) {
            for (int i2 = 0; i2 < this.mNetworkProperties.size(); i2++) {
                try {
                    if (i2 > 0) {
                        printWriter.print(", ");
                    }
                    printWriter.print(this.mNetworkProperties.keyAt(i2));
                    printWriter.print("={");
                    printWriter.print(((NetworkProperties) this.mNetworkProperties.valueAt(i2)).interfaceName);
                    printWriter.print(", ");
                    printWriter.print(((NetworkProperties) this.mNetworkProperties.valueAt(i2)).validated);
                    printWriter.print("}");
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        printWriter.println("}");
    }

    public final void fireCallbacks() {
        ArrayList arrayList;
        synchronized (this.mCallbacks) {
            arrayList = new ArrayList(this.mCallbacks);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((SecurityController.SecurityControllerCallback) obj).onStateChanged();
        }
    }

    public final String getNameForVpnConfig(VpnConfig vpnConfig, UserHandle userHandle) {
        if (vpnConfig.legacy) {
            String str = vpnConfig.session;
            return str != null ? str : this.mContext.getString(R.string.legacy_vpn_name);
        }
        String str2 = vpnConfig.user;
        try {
            Context context = this.mContext;
            return VpnConfig.getVpnLabel(context.createPackageContextAsUser(context.getPackageName(), 0, userHandle), str2).toString();
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("SecurityController", "Package " + str2 + " is not present", e);
            return null;
        }
    }

    public final String getPrimaryVpnName() {
        VpnConfig vpnConfig = (VpnConfig) this.mCurrentVpns.get(this.mVpnUserId);
        if (vpnConfig != null) {
            return getNameForVpnConfig(vpnConfig, new UserHandle(this.mVpnUserId));
        }
        return null;
    }

    public final List getVpnAppPackageNames() {
        ArrayList arrayList = new ArrayList();
        List<AppOpsManager.PackageOps> packagesForOps = this.mAppOpsManager.getPackagesForOps(new int[]{47});
        if (packagesForOps != null) {
            for (AppOpsManager.PackageOps packageOps : packagesForOps) {
                if (this.mVpnUserId == UserHandle.getUserId(packageOps.getUid())) {
                    Iterator it = packageOps.getOps().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            AppOpsManager.OpEntry opEntry = (AppOpsManager.OpEntry) it.next();
                            if (opEntry.getOp() == 47 && opEntry.getMode() == 0) {
                                arrayList.add(packageOps.getPackageName());
                                break;
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final boolean getVpnValidationStatus(VpnConfig vpnConfig) {
        synchronized (this.mNetworkProperties) {
            for (int i = 0; i < this.mNetworkProperties.size(); i++) {
                try {
                    if (((NetworkProperties) this.mNetworkProperties.valueAt(i)).interfaceName.equals(vpnConfig.interfaze)) {
                        return ((NetworkProperties) this.mNetworkProperties.valueAt(i)).validated;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
    }

    public final int getWorkProfileUserId(int i) {
        for (UserInfo userInfo : this.mUserManager.getProfiles(i)) {
            if (userInfo.isManagedProfile()) {
                return userInfo.id;
            }
        }
        return -10000;
    }

    public final boolean hasCACertInWorkProfile() {
        Boolean bool;
        int workProfileUserId = getWorkProfileUserId(this.mCurrentUserId);
        return (workProfileUserId == -10000 || (bool = (Boolean) this.mHasCACerts.get(Integer.valueOf(workProfileUserId))) == null || !bool.booleanValue()) ? false : true;
    }

    public final boolean isParentalControlsEnabled() {
        SupervisionModel supervisionModel = this.mSupervisionModel;
        if (supervisionModel != null) {
            return supervisionModel.isSupervisionEnabled;
        }
        SupervisionManager supervisionManager = this.mSupervisionManager;
        if (supervisionManager != null) {
            return supervisionManager.isSupervisionEnabledForUser(this.mCurrentUserId);
        }
        return this.mDevicePolicyManager.getProfileOwnerOrDeviceOwnerSupervisionComponent(new UserHandle(this.mCurrentUserId)) != null;
    }

    public final boolean isVpnBranded() {
        VpnConfig vpnConfig = (VpnConfig) this.mCurrentVpns.get(this.mVpnUserId);
        if (vpnConfig == null) {
            return false;
        }
        String str = vpnConfig.legacy ? null : vpnConfig.user;
        if (str == null) {
            return false;
        }
        try {
            ApplicationInfo applicationInfo = this.mPackageManager.getApplicationInfo(str, 128);
            if (applicationInfo != null && applicationInfo.metaData != null && applicationInfo.isSystemApp()) {
                return applicationInfo.metaData.getBoolean("com.android.systemui.IS_BRANDED", false);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public final boolean isVpnEnabled() {
        for (int i : this.mUserManager.getProfileIdsWithDisabled(this.mVpnUserId)) {
            if (this.mCurrentVpns.get(i) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean isVpnRestricted() {
        return this.mUserManager.getUserInfo(this.mCurrentUserId).isRestricted() || this.mUserManager.hasUserRestriction("no_config_vpn", new UserHandle(this.mCurrentUserId));
    }

    public final void launchVpnApp(String str) {
        try {
            UserHandle userHandleOf = UserHandle.of(this.mCurrentUserId);
            Context context = this.mContext;
            Context contextCreatePackageContextAsUser = context.createPackageContextAsUser(context.getPackageName(), 0, userHandleOf);
            Intent launchIntentForPackage = contextCreatePackageContextAsUser.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                contextCreatePackageContextAsUser.startActivityAsUser(launchIntentForPackage, userHandleOf);
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("SecurityController", "VPN provider does not exist: " + str, e);
        }
    }

    public final void onUserSwitched$1(int i) {
        this.mCurrentUserId = i;
        UserInfo userInfo = this.mUserManager.getUserInfo(i);
        if (userInfo.isRestricted()) {
            this.mVpnUserId = userInfo.restrictedProfileParentId;
        } else {
            this.mVpnUserId = this.mCurrentUserId;
        }
        fireCallbacks();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        SecurityController.SecurityControllerCallback securityControllerCallback = (SecurityController.SecurityControllerCallback) obj;
        synchronized (this.mCallbacks) {
            try {
                if (securityControllerCallback == null) {
                    return;
                }
                if (DEBUG) {
                    Log.d("SecurityController", "removeCallback " + securityControllerCallback);
                }
                this.mCallbacks.remove(securityControllerCallback);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
