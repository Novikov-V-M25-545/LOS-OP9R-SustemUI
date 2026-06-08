package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.net.TetheringManager;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.UserManager;
import android.util.Log;
import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HotspotControllerImpl implements WifiManager.SoftApCallback, CallbackController, Dumpable {
    public static final boolean DEBUG = Log.isLoggable("HotspotController", 3);
    public final Context mContext;
    public int mHotspotState;
    public final boolean mIsTetheringSupportedConfig;
    public final Handler mMainHandler;
    public volatile int mNumConnectedDevices;
    public final AnonymousClass1 mTetheringCallback;
    public final TetheringManager mTetheringManager;
    public final UserTracker mUserTracker;
    public boolean mWaitingForTerminalState;
    public final WifiManager mWifiManager;
    public final ArrayList mCallbacks = new ArrayList();
    public volatile boolean mIsTetheringSupported = true;
    public volatile boolean mHasTetherableWifiRegexs = true;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.HotspotControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements TetheringManager.TetheringEventCallback {
        public /* synthetic */ HotspotControllerImpl this$0;

        public final void onTetherableInterfaceRegexpsChanged(TetheringManager.TetheringInterfaceRegexps tetheringInterfaceRegexps) {
            boolean z = tetheringInterfaceRegexps.getTetherableWifiRegexs().size() != 0;
            if (this.this$0.mHasTetherableWifiRegexs != z) {
                this.this$0.mHasTetherableWifiRegexs = z;
                HotspotControllerImpl.m2595$$Nest$mfireHotspotAvailabilityChanged(this.this$0);
            }
        }

        public final void onTetheringSupported(boolean z) {
            if (this.this$0.mIsTetheringSupported != z) {
                this.this$0.mIsTetheringSupported = z;
                HotspotControllerImpl.m2595$$Nest$mfireHotspotAvailabilityChanged(this.this$0);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.HotspotControllerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements TetheringManager.StartTetheringCallback {
        public /* synthetic */ HotspotControllerImpl this$0;

        public final void onTetheringFailed(int i) {
            if (HotspotControllerImpl.DEBUG) {
                Log.d("HotspotController", "onTetheringFailed");
            }
            this.this$0.maybeResetSoftApState();
            this.this$0.fireHotspotChangedCallback();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mfireHotspotAvailabilityChanged, reason: not valid java name */
    public static void m2595$$Nest$mfireHotspotAvailabilityChanged(HotspotControllerImpl hotspotControllerImpl) {
        ArrayList arrayList;
        synchronized (hotspotControllerImpl.mCallbacks) {
            arrayList = new ArrayList(hotspotControllerImpl.mCallbacks);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((HotspotController$Callback) obj).onHotspotAvailabilityChanged(hotspotControllerImpl.isHotspotSupported());
        }
    }

    public HotspotControllerImpl(Context context, UserTracker userTracker, Handler handler, Handler handler2, DumpManager dumpManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTetheringCallback = anonymousClass1;
        this.mContext = context;
        this.mUserTracker = userTracker;
        TetheringManager tetheringManager = (TetheringManager) context.getSystemService(TetheringManager.class);
        this.mTetheringManager = tetheringManager;
        this.mWifiManager = (WifiManager) context.getSystemService("wifi");
        this.mMainHandler = handler;
        boolean z = context.getResources().getBoolean(R.bool.config_show_wifi_tethering);
        this.mIsTetheringSupportedConfig = z;
        if (z) {
            tetheringManager.registerTetheringEventCallback(new HandlerExecutor(handler2), anonymousClass1);
        }
        dumpManager.registerDumpable("HotspotControllerImpl", this);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        HotspotController$Callback hotspotController$Callback = (HotspotController$Callback) obj;
        synchronized (this.mCallbacks) {
            if (hotspotController$Callback != null) {
                try {
                    if (!this.mCallbacks.contains(hotspotController$Callback)) {
                        if (DEBUG) {
                            Log.d("HotspotController", "addCallback " + hotspotController$Callback);
                        }
                        this.mCallbacks.add(hotspotController$Callback);
                        if (this.mWifiManager != null) {
                            if (this.mCallbacks.size() == 1) {
                                this.mWifiManager.registerSoftApCallback(new HandlerExecutor(this.mMainHandler), this);
                            } else {
                                Handler handler = this.mMainHandler;
                                HotspotControllerImpl$$ExternalSyntheticLambda0 hotspotControllerImpl$$ExternalSyntheticLambda0 = new HotspotControllerImpl$$ExternalSyntheticLambda0();
                                hotspotControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
                                hotspotControllerImpl$$ExternalSyntheticLambda0.f$1 = hotspotController$Callback;
                                VarHandle.storeStoreFence();
                                handler.post(hotspotControllerImpl$$ExternalSyntheticLambda0);
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        String str;
        printWriter.println("HotspotController state:");
        printWriter.print("  available=");
        printWriter.println(isHotspotSupported());
        printWriter.print("  mHotspotState=");
        switch (this.mHotspotState) {
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                str = "DISABLING";
                break;
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                str = "DISABLED";
                break;
            case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                str = "ENABLING";
                break;
            case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                str = "ENABLED";
                break;
            case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                str = "FAILED";
                break;
            default:
                str = null;
                break;
        }
        printWriter.println(str);
        printWriter.print("  mNumConnectedDevices=");
        printWriter.println(this.mNumConnectedDevices);
        printWriter.print("  mWaitingForTerminalState=");
        printWriter.println(this.mWaitingForTerminalState);
    }

    public final void fireHotspotChangedCallback() {
        ArrayList arrayList;
        synchronized (this.mCallbacks) {
            arrayList = new ArrayList(this.mCallbacks);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((HotspotController$Callback) obj).onHotspotChanged(this.mNumConnectedDevices, isHotspotEnabled());
        }
    }

    public final boolean isHotspotEnabled() {
        return this.mHotspotState == 13;
    }

    public final boolean isHotspotSupported() {
        return this.mIsTetheringSupportedConfig && this.mIsTetheringSupported && this.mHasTetherableWifiRegexs && UserManager.get(this.mContext).isUserAdmin(((UserTrackerImpl) this.mUserTracker).getUserId());
    }

    public final void maybeResetSoftApState() {
        if (this.mWaitingForTerminalState) {
            int i = this.mHotspotState;
            if (i != 11 && i != 13) {
                if (i != 14) {
                    return;
                } else {
                    this.mTetheringManager.stopTethering(0);
                }
            }
            this.mWaitingForTerminalState = false;
        }
    }

    public final void onConnectedClientsChanged(List list) {
        this.mNumConnectedDevices = list.size();
        fireHotspotChangedCallback();
    }

    public final void onStateChanged(int i, int i2) {
        this.mHotspotState = i;
        maybeResetSoftApState();
        if (!isHotspotEnabled()) {
            this.mNumConnectedDevices = 0;
        }
        fireHotspotChangedCallback();
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        WifiManager wifiManager;
        HotspotController$Callback hotspotController$Callback = (HotspotController$Callback) obj;
        if (hotspotController$Callback == null) {
            return;
        }
        if (DEBUG) {
            Log.d("HotspotController", "removeCallback " + hotspotController$Callback);
        }
        synchronized (this.mCallbacks) {
            try {
                this.mCallbacks.remove(hotspotController$Callback);
                if (this.mCallbacks.isEmpty() && (wifiManager = this.mWifiManager) != null) {
                    wifiManager.unregisterSoftApCallback(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
