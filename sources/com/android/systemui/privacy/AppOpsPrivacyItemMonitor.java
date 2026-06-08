package com.android.systemui.privacy;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.PermissionChecker;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.util.IndentingPrintWriter;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.Dumpable;
import com.android.systemui.appops.AppOpItem;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.appops.AppOpsControllerImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.privacy.logging.PrivacyLogger;
import com.android.systemui.privacy.logging.PrivacyLogger$$ExternalSyntheticLambda0;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppOpsPrivacyItemMonitor implements Dumpable {
    public static final Companion Companion = new Companion(0);
    public static final int[] OPS;
    public static final int[] OPS_LOCATION;
    public static final int[] OPS_MIC_CAMERA;
    public static final int[] USER_INDEPENDENT_OPS;
    public final ActivityManager activityManager;
    public final AppOpsPrivacyItemMonitor$appOpsCallback$1 appOpsCallback;
    public final AppOpsController appOpsController;
    public final DelayableExecutor bgExecutor;
    public PrivacyItemController$privacyItemMonitorCallback$1 callback;
    public final AppOpsPrivacyItemMonitor$configCallback$1 configCallback;
    public final Context context;
    public boolean listening;
    public final Object lock = new Object();
    public final PrivacyLogger logger;
    public boolean micCameraAvailable;
    public final PackageManager packageManager;
    public final PrivacyConfig privacyConfig;
    public final UiEventLogger uiEventLogger;
    public final UserTracker userTracker;
    public final UserTracker.Callback userTrackerCallback;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.privacy.AppOpsPrivacyItemMonitor$dispatchOnPrivacyItemsChanged$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ PrivacyItemController$privacyItemMonitorCallback$1 $cb;

        @Override // java.lang.Runnable
        public final void run() {
            this.$cb.this$0.update$4$1();
        }
    }

    static {
        int[] iArr = {26, 101, 27, 100, 120, 121, 136};
        OPS_MIC_CAMERA = iArr;
        int[] iArr2 = {1};
        OPS_LOCATION = iArr2;
        int[] iArrCopyOf = Arrays.copyOf(iArr, 8);
        System.arraycopy(iArr2, 0, iArrCopyOf, 7, 1);
        OPS = iArrCopyOf;
        USER_INDEPENDENT_OPS = new int[]{101, 100};
    }

    public AppOpsPrivacyItemMonitor(AppOpsController appOpsController, UserTracker userTracker, PrivacyConfig privacyConfig, DelayableExecutor delayableExecutor, PrivacyLogger privacyLogger, PackageManager packageManager, ActivityManager activityManager, Context context, UiEventLogger uiEventLogger) {
        this.appOpsController = appOpsController;
        this.userTracker = userTracker;
        this.privacyConfig = privacyConfig;
        this.bgExecutor = delayableExecutor;
        this.logger = privacyLogger;
        this.packageManager = packageManager;
        this.activityManager = activityManager;
        this.context = context;
        this.uiEventLogger = uiEventLogger;
        this.micCameraAvailable = privacyConfig.micCameraAvailable;
        AppOpsPrivacyItemMonitor$appOpsCallback$1 appOpsPrivacyItemMonitor$appOpsCallback$1 = new AppOpsPrivacyItemMonitor$appOpsCallback$1();
        appOpsPrivacyItemMonitor$appOpsCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.appOpsCallback = appOpsPrivacyItemMonitor$appOpsCallback$1;
        AppOpsPrivacyItemMonitor$userTrackerCallback$1 appOpsPrivacyItemMonitor$userTrackerCallback$1 = new AppOpsPrivacyItemMonitor$userTrackerCallback$1();
        appOpsPrivacyItemMonitor$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = appOpsPrivacyItemMonitor$userTrackerCallback$1;
        AppOpsPrivacyItemMonitor$configCallback$1 appOpsPrivacyItemMonitor$configCallback$1 = new AppOpsPrivacyItemMonitor$configCallback$1();
        appOpsPrivacyItemMonitor$configCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configCallback = appOpsPrivacyItemMonitor$configCallback$1;
        privacyConfig.addCallback(appOpsPrivacyItemMonitor$configCallback$1);
    }

    public final void dispatchOnPrivacyItemsChanged() {
        PrivacyItemController$privacyItemMonitorCallback$1 privacyItemController$privacyItemMonitorCallback$1;
        synchronized (this.lock) {
            privacyItemController$privacyItemMonitorCallback$1 = this.callback;
        }
        if (privacyItemController$privacyItemMonitorCallback$1 != null) {
            DelayableExecutor delayableExecutor = this.bgExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$cb = privacyItemController$privacyItemMonitorCallback$1;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("AppOpsPrivacyItemMonitor:");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            synchronized (this.lock) {
                indentingPrintWriterAsIndenting.println("Listening: " + this.listening);
                indentingPrintWriterAsIndenting.println("micCameraAvailable: " + this.micCameraAvailable);
                indentingPrintWriterAsIndenting.println("locationAvailable: false");
                indentingPrintWriterAsIndenting.println("Callback: " + this.callback);
            }
            List userProfiles = ((UserTrackerImpl) this.userTracker).getUserProfiles();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userProfiles, 10));
            Iterator it = userProfiles.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
            }
            indentingPrintWriterAsIndenting.println("Current user ids: " + arrayList);
            indentingPrintWriterAsIndenting.decreaseIndent();
            indentingPrintWriterAsIndenting.flush();
        } catch (Throwable th) {
            indentingPrintWriterAsIndenting.decreaseIndent();
            throw th;
        }
    }

    public final boolean isSystemApp(int i, String str, int i2) {
        UserHandle userHandleForUid = UserHandle.getUserHandleForUid(i2);
        Iterator it = ((UserTrackerImpl) this.userTracker).getUserProfiles().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((UserInfo) it.next()).getUserHandle(), userHandleForUid)) {
                z = true;
            }
        }
        if (!z) {
            return true;
        }
        String strOpToPermission = AppOpsManager.opToPermission(i);
        int permissionFlags = this.packageManager.getPermissionFlags(strOpToPermission, str, userHandleForUid);
        return PermissionChecker.checkPermissionForPreflight(this.context, strOpToPermission, -1, i2, str) == 0 ? (permissionFlags & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) == 0 : (permissionFlags & 512) == 0;
    }

    public final void onCurrentProfilesChanged() {
        List userProfiles = ((UserTrackerImpl) this.userTracker).getUserProfiles();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userProfiles, 10));
        Iterator it = userProfiles.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
        }
        PrivacyLogger privacyLogger = this.logger;
        privacyLogger.getClass();
        LogLevel logLevel = LogLevel.INFO;
        PrivacyLogger$$ExternalSyntheticLambda0 privacyLogger$$ExternalSyntheticLambda0 = new PrivacyLogger$$ExternalSyntheticLambda0(3);
        LogBuffer logBuffer = privacyLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("PrivacyLog", logLevel, privacyLogger$$ExternalSyntheticLambda0, null);
        ((LogMessageImpl) logMessageObtain).str1 = arrayList.toString();
        logBuffer.commit(logMessageObtain);
        dispatchOnPrivacyItemsChanged();
    }

    public final void setListeningStateLocked() {
        UserTracker userTracker = this.userTracker;
        boolean z = this.callback != null && this.micCameraAvailable;
        if (this.listening == z) {
            return;
        }
        this.listening = z;
        AppOpsPrivacyItemMonitor$appOpsCallback$1 appOpsPrivacyItemMonitor$appOpsCallback$1 = this.appOpsCallback;
        int[] iArr = OPS;
        AppOpsController appOpsController = this.appOpsController;
        if (z) {
            ((AppOpsControllerImpl) appOpsController).addCallback(iArr, appOpsPrivacyItemMonitor$appOpsCallback$1);
            ((UserTrackerImpl) userTracker).addCallback(this.userTrackerCallback, this.bgExecutor);
            onCurrentProfilesChanged();
            return;
        }
        AppOpsControllerImpl appOpsControllerImpl = (AppOpsControllerImpl) appOpsController;
        appOpsControllerImpl.getClass();
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (appOpsControllerImpl.mCallbacksByCode.contains(iArr[i])) {
                ((Set) appOpsControllerImpl.mCallbacksByCode.get(iArr[i])).remove(appOpsPrivacyItemMonitor$appOpsCallback$1);
            }
        }
        appOpsControllerImpl.mCallbacks.remove(appOpsPrivacyItemMonitor$appOpsCallback$1);
        if (appOpsControllerImpl.mCallbacks.isEmpty()) {
            appOpsControllerImpl.setListening(false);
        }
        ((UserTrackerImpl) userTracker).removeCallback(this.userTrackerCallback);
    }

    public final PrivacyItem toPrivacyItemLocked(AppOpItem appOpItem) {
        PrivacyType privacyType;
        int i = appOpItem.mCode;
        boolean z = false;
        if (!ArraysKt.contains(i, OPS_LOCATION) && ArraysKt.contains(i, OPS_MIC_CAMERA)) {
            z = this.micCameraAvailable;
        }
        if (!z) {
            return null;
        }
        if (i == 1) {
            privacyType = PrivacyType.TYPE_LOCATION;
        } else if (i == 136) {
            privacyType = PrivacyType.TYPE_MICROPHONE;
        } else {
            if (i != 26) {
                if (i != 27 && i != 100) {
                    if (i != 101) {
                        if (i != 120 && i != 121) {
                            return null;
                        }
                    }
                }
                privacyType = PrivacyType.TYPE_MICROPHONE;
            }
            privacyType = PrivacyType.TYPE_CAMERA;
        }
        String str = appOpItem.mPackageName;
        int i2 = appOpItem.mUid;
        PrivacyApplication privacyApplication = new PrivacyApplication();
        privacyApplication.packageName = str;
        privacyApplication.uid = i2;
        VarHandle.storeStoreFence();
        long j = appOpItem.mTimeStartedElapsed;
        boolean z2 = appOpItem.mIsDisabled;
        PrivacyItem privacyItem = new PrivacyItem();
        privacyItem.privacyType = privacyType;
        privacyItem.application = privacyApplication;
        privacyItem.timeStampElapsed = j;
        privacyItem.paused = z2;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("(", privacyType.getLogName(), ", ", str, "(");
        sbM.append(i2);
        sbM.append("), ");
        sbM.append(j);
        sbM.append(", paused=");
        sbM.append(z2);
        sbM.append(")");
        privacyItem.log = sbM.toString();
        VarHandle.storeStoreFence();
        return privacyItem;
    }

    public static /* synthetic */ void getUserTrackerCallback$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
