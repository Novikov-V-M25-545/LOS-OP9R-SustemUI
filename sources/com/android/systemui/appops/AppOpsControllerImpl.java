package com.android.systemui.appops;

import android.app.AppOpsManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Handler;
import android.os.Looper;
import android.permission.PermissionManager;
import android.util.ArraySet;
import android.util.SparseArray;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.appops.AppOpsController;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyController;
import com.android.systemui.statusbar.policy.IndividualSensorPrivacyControllerImpl;
import com.android.systemui.util.Assert;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppOpsControllerImpl extends BroadcastReceiver implements AppOpsController, AppOpsManager.OnOpActiveChangedListener, AppOpsManager.OnOpNotedInternalListener, IndividualSensorPrivacyController.Callback, Dumpable {
    public static final int[] OPS;
    public static final int[] OPS_CAMERA;
    protected static final int[] OPS_MIC;
    public final AppOpsManager mAppOps;
    public final AudioManager mAudioManager;
    public H mBGHandler;
    public final Executor mBgExecutor;
    public boolean mCameraDisabled;
    public final SystemClock mClock;
    public final Context mContext;
    public final BroadcastDispatcher mDispatcher;
    public boolean mListening;
    public boolean mMicMuted;
    public final IndividualSensorPrivacyController mSensorPrivacyController;
    public final List mCallbacks = new ArrayList();
    public final SparseArray mCallbacksByCode = new SparseArray();
    public final List mActiveItems = new ArrayList();
    public final List mNotedItems = new ArrayList();
    public final SparseArray mRecordingsByUid = new SparseArray();
    public final AnonymousClass1 mAudioRecordingCallback = new AnonymousClass1();

    /* JADX INFO: renamed from: com.android.systemui.appops.AppOpsControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends AudioManager.AudioRecordingCallback {
        public AnonymousClass1() {
        }

        @Override // android.media.AudioManager.AudioRecordingCallback
        public final void onRecordingConfigChanged(List list) {
            synchronized (AppOpsControllerImpl.this.mActiveItems) {
                try {
                    AppOpsControllerImpl.this.mRecordingsByUid.clear();
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        AudioRecordingConfiguration audioRecordingConfiguration = (AudioRecordingConfiguration) list.get(i);
                        ArrayList arrayList = (ArrayList) AppOpsControllerImpl.this.mRecordingsByUid.get(audioRecordingConfiguration.getClientUid());
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            AppOpsControllerImpl.this.mRecordingsByUid.put(audioRecordingConfiguration.getClientUid(), arrayList);
                        }
                        arrayList.add(audioRecordingConfiguration);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            AppOpsControllerImpl.this.updateSensorDisabledStatus();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class H extends Handler {

        /* JADX INFO: renamed from: com.android.systemui.appops.AppOpsControllerImpl$H$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ H this$1;
            public /* synthetic */ AppOpItem val$item;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                AppOpsControllerImpl appOpsControllerImpl = AppOpsControllerImpl.this;
                AppOpItem appOpItem = this.val$item;
                int i = appOpItem.mCode;
                int i2 = appOpItem.mUid;
                String str = appOpItem.mPackageName;
                synchronized (appOpsControllerImpl.mNotedItems) {
                    try {
                        AppOpItem appOpItemLocked = AppOpsControllerImpl.getAppOpItemLocked(appOpsControllerImpl.mNotedItems, i, i2, str);
                        if (appOpItemLocked == null) {
                            return;
                        }
                        appOpsControllerImpl.mNotedItems.remove(appOpItemLocked);
                        synchronized (appOpsControllerImpl.mActiveItems) {
                            z = AppOpsControllerImpl.getAppOpItemLocked(appOpsControllerImpl.mActiveItems, i, i2, str) != null;
                        }
                        if (z) {
                            return;
                        }
                        appOpsControllerImpl.notifySuscribersWorker(i, i2, str, false);
                    } finally {
                    }
                }
            }
        }

        public H(Looper looper) {
            super(looper);
        }
    }

    static {
        int[] iArr = {27, 100, 120, 136, 121};
        OPS_MIC = iArr;
        int[] iArr2 = {26, 101};
        OPS_CAMERA = iArr2;
        int[][] iArr3 = {iArr, iArr2, new int[]{1, 0, 42}, new int[]{24}};
        int length = 0;
        for (int i = 0; i < 4; i++) {
            int[] iArr4 = iArr3[i];
            if (iArr4 != null && iArr4.length != 0) {
                length += iArr4.length;
            }
        }
        int[] iArr5 = new int[length];
        int length2 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int[] iArr6 = iArr3[i2];
            if (iArr6 != null && iArr6.length != 0) {
                System.arraycopy(iArr6, 0, iArr5, length2, iArr6.length);
                length2 += iArr6.length;
            }
        }
        OPS = iArr5;
    }

    public AppOpsControllerImpl(Context context, Looper looper, Executor executor, DumpManager dumpManager, AudioManager audioManager, IndividualSensorPrivacyController individualSensorPrivacyController, BroadcastDispatcher broadcastDispatcher, SystemClock systemClock) {
        this.mDispatcher = broadcastDispatcher;
        this.mAppOps = (AppOpsManager) context.getSystemService("appops");
        this.mBGHandler = new H(looper);
        this.mBgExecutor = executor;
        int length = OPS.length;
        for (int i = 0; i < length; i++) {
            this.mCallbacksByCode.put(OPS[i], new ArraySet());
        }
        this.mAudioManager = audioManager;
        this.mSensorPrivacyController = individualSensorPrivacyController;
        this.mMicMuted = audioManager.isMicrophoneMute() || ((IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController).isSensorBlocked(1);
        this.mCameraDisabled = ((IndividualSensorPrivacyControllerImpl) individualSensorPrivacyController).isSensorBlocked(2);
        this.mContext = context;
        this.mClock = systemClock;
        dumpManager.registerDumpable("AppOpsControllerImpl", this);
    }

    public static AppOpItem getAppOpItemLocked(List list, int i, int i2, String str) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            AppOpItem appOpItem = (AppOpItem) list.get(i3);
            if (appOpItem.mCode == i && appOpItem.mUid == i2 && appOpItem.mPackageName.equals(str)) {
                return appOpItem;
            }
        }
        return null;
    }

    public final void addCallback(int[] iArr, AppOpsController.Callback callback) {
        int length = iArr.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            if (this.mCallbacksByCode.contains(iArr[i])) {
                ((Set) this.mCallbacksByCode.get(iArr[i])).add(callback);
                z = true;
            }
        }
        if (z) {
            this.mCallbacks.add(callback);
        }
        if (this.mCallbacks.isEmpty()) {
            return;
        }
        setListening(true);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "AppOpsController state:", "  Listening: ");
        sbM.append(this.mListening);
        printWriter.println(sbM.toString());
        printWriter.println("  Active Items:");
        for (int i = 0; i < ((ArrayList) this.mActiveItems).size(); i++) {
            AppOpItem appOpItem = (AppOpItem) ((ArrayList) this.mActiveItems).get(i);
            printWriter.print("    ");
            printWriter.println(appOpItem.toString());
        }
        printWriter.println("  Noted Items:");
        for (int i2 = 0; i2 < ((ArrayList) this.mNotedItems).size(); i2++) {
            AppOpItem appOpItem2 = (AppOpItem) ((ArrayList) this.mNotedItems).get(i2);
            printWriter.print("    ");
            printWriter.println(appOpItem2.toString());
        }
    }

    public final List getActiveAppOps(boolean z) {
        int i;
        Assert.isNotMainThread();
        ArrayList arrayList = new ArrayList();
        synchronized (this.mActiveItems) {
            try {
                int size = ((ArrayList) this.mActiveItems).size();
                for (int i2 = 0; i2 < size; i2++) {
                    AppOpItem appOpItem = (AppOpItem) ((ArrayList) this.mActiveItems).get(i2);
                    if (PermissionManager.shouldShowPackageForIndicatorCached(this.mContext, appOpItem.mPackageName) && (z || !appOpItem.mIsDisabled)) {
                        arrayList.add(appOpItem);
                    }
                }
            } finally {
            }
        }
        synchronized (this.mNotedItems) {
            try {
                int size2 = ((ArrayList) this.mNotedItems).size();
                for (i = 0; i < size2; i++) {
                    AppOpItem appOpItem2 = (AppOpItem) ((ArrayList) this.mNotedItems).get(i);
                    if (PermissionManager.shouldShowPackageForIndicatorCached(this.mContext, appOpItem2.mPackageName)) {
                        arrayList.add(appOpItem2);
                    }
                }
            } finally {
            }
        }
        return arrayList;
    }

    public final boolean isAllRecordingPausedLocked(int i) {
        if (this.mMicMuted) {
            return true;
        }
        List list = (List) this.mRecordingsByUid.get(i);
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!((AudioRecordingConfiguration) list.get(i2)).isClientSilenced()) {
                return false;
            }
        }
        return true;
    }

    public final void notifySuscribers(int i, int i2, String str, boolean z) {
        H h = this.mBGHandler;
        AppOpsControllerImpl$$ExternalSyntheticLambda0 appOpsControllerImpl$$ExternalSyntheticLambda0 = new AppOpsControllerImpl$$ExternalSyntheticLambda0();
        appOpsControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        appOpsControllerImpl$$ExternalSyntheticLambda0.f$1 = i;
        appOpsControllerImpl$$ExternalSyntheticLambda0.f$2 = i2;
        appOpsControllerImpl$$ExternalSyntheticLambda0.f$3 = str;
        appOpsControllerImpl$$ExternalSyntheticLambda0.f$4 = z;
        VarHandle.storeStoreFence();
        h.post(appOpsControllerImpl$$ExternalSyntheticLambda0);
    }

    public final void notifySuscribersWorker(int i, int i2, String str, boolean z) {
        if (this.mCallbacksByCode.contains(i) && PermissionManager.shouldShowPackageForIndicatorCached(this.mContext, str)) {
            Iterator it = ((Set) this.mCallbacksByCode.get(i)).iterator();
            while (it.hasNext()) {
                ((AppOpsController.Callback) it.next()).onActiveStateChanged(i, i2, str, z);
            }
        }
    }

    @Override // android.app.AppOpsManager.OnOpActiveChangedListener
    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        onOpActiveChanged(str, i, str2, null, 0, z, 0, -1);
    }

    public final void onOpNoted(int i, int i2, String str, String str2, int i3, int i4) {
        AppOpItem appOpItemLocked;
        int i5;
        int i6;
        String str3;
        boolean z;
        boolean z2;
        if (i4 != 0) {
            return;
        }
        synchronized (this.mNotedItems) {
            try {
                appOpItemLocked = getAppOpItemLocked(this.mNotedItems, i, i2, str);
                if (appOpItemLocked == null) {
                    ((SystemClockImpl) this.mClock).getClass();
                    i5 = i;
                    i6 = i2;
                    str3 = str;
                    AppOpItem appOpItem = new AppOpItem(i5, i6, str3, android.os.SystemClock.elapsedRealtime());
                    this.mNotedItems.add(appOpItem);
                    z = true;
                    appOpItemLocked = appOpItem;
                } else {
                    i5 = i;
                    i6 = i2;
                    str3 = str;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mBGHandler.removeCallbacksAndMessages(appOpItemLocked);
        H h = this.mBGHandler;
        h.removeCallbacksAndMessages(appOpItemLocked);
        H.AnonymousClass1 anonymousClass1 = new H.AnonymousClass1();
        anonymousClass1.this$1 = h;
        anonymousClass1.val$item = appOpItemLocked;
        VarHandle.storeStoreFence();
        h.postDelayed(anonymousClass1, appOpItemLocked, 5000L);
        if (z) {
            synchronized (this.mActiveItems) {
                z2 = getAppOpItemLocked(this.mActiveItems, i5, i6, str3) != null;
            }
            if (z2) {
                return;
            }
            notifySuscribers(i5, i6, str3, true);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean z = true;
        if (!this.mAudioManager.isMicrophoneMute() && !((IndividualSensorPrivacyControllerImpl) this.mSensorPrivacyController).isSensorBlocked(1)) {
            z = false;
        }
        this.mMicMuted = z;
        updateSensorDisabledStatus();
    }

    @Override // com.android.systemui.statusbar.policy.IndividualSensorPrivacyController.Callback
    public final void onSensorBlockedChanged(int i, boolean z) {
        H h = this.mBGHandler;
        AppOpsControllerImpl$$ExternalSyntheticLambda3 appOpsControllerImpl$$ExternalSyntheticLambda3 = new AppOpsControllerImpl$$ExternalSyntheticLambda3();
        appOpsControllerImpl$$ExternalSyntheticLambda3.f$0 = this;
        appOpsControllerImpl$$ExternalSyntheticLambda3.f$1 = i;
        appOpsControllerImpl$$ExternalSyntheticLambda3.f$2 = z;
        VarHandle.storeStoreFence();
        h.post(appOpsControllerImpl$$ExternalSyntheticLambda3);
    }

    public void setBGHandler(H h) {
        this.mBGHandler = h;
    }

    public void setListening(boolean z) {
        this.mListening = z;
        Executor executor = this.mBgExecutor;
        AppOpsControllerImpl$$ExternalSyntheticLambda1 appOpsControllerImpl$$ExternalSyntheticLambda1 = new AppOpsControllerImpl$$ExternalSyntheticLambda1();
        appOpsControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        appOpsControllerImpl$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        executor.execute(appOpsControllerImpl$$ExternalSyntheticLambda1);
    }

    public final void updateSensorDisabledStatus() {
        boolean z;
        boolean z2;
        boolean zIsAllRecordingPausedLocked;
        synchronized (this.mActiveItems) {
            try {
                int size = ((ArrayList) this.mActiveItems).size();
                for (int i = 0; i < size; i++) {
                    AppOpItem appOpItem = (AppOpItem) ((ArrayList) this.mActiveItems).get(i);
                    int i2 = appOpItem.mCode;
                    int i3 = 0;
                    while (true) {
                        int[] iArr = OPS_MIC;
                        z = true;
                        if (i3 >= iArr.length) {
                            z2 = false;
                            break;
                        } else {
                            if (i2 == iArr[i3]) {
                                z2 = true;
                                break;
                            }
                            i3++;
                        }
                    }
                    if (z2) {
                        zIsAllRecordingPausedLocked = isAllRecordingPausedLocked(appOpItem.mUid);
                    } else {
                        int i4 = appOpItem.mCode;
                        int i5 = 0;
                        while (true) {
                            int[] iArr2 = OPS_CAMERA;
                            if (i5 >= 2) {
                                z = false;
                                break;
                            } else if (i4 == iArr2[i5]) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        zIsAllRecordingPausedLocked = z ? this.mCameraDisabled : false;
                    }
                    if (appOpItem.mIsDisabled != zIsAllRecordingPausedLocked) {
                        appOpItem.mIsDisabled = zIsAllRecordingPausedLocked;
                        notifySuscribers(appOpItem.mCode, appOpItem.mUid, appOpItem.mPackageName, !zIsAllRecordingPausedLocked);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onOpActiveChanged(String str, int i, String str2, String str3, int i2, boolean z, int i3, int i4) {
        int i5;
        String str4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int iStrOpToOp = AppOpsManager.strOpToOp(str);
        if (z && i4 != -1 && i3 != 0 && (i3 & 1) == 0 && (i3 & 8) == 0) {
            return;
        }
        synchronized (this.mActiveItems) {
            try {
                AppOpItem appOpItemLocked = getAppOpItemLocked(this.mActiveItems, iStrOpToOp, i, str2);
                if (appOpItemLocked == null && z) {
                    ((SystemClockImpl) this.mClock).getClass();
                    i5 = i;
                    str4 = str2;
                    AppOpItem appOpItem = new AppOpItem(iStrOpToOp, i5, str4, android.os.SystemClock.elapsedRealtime());
                    int i6 = 0;
                    while (true) {
                        int[] iArr = OPS_MIC;
                        if (i6 >= iArr.length) {
                            z4 = false;
                            break;
                        } else {
                            if (iStrOpToOp == iArr[i6]) {
                                z4 = true;
                                break;
                            }
                            i6++;
                        }
                    }
                    if (z4) {
                        appOpItem.mIsDisabled = isAllRecordingPausedLocked(i5);
                    } else {
                        int i7 = 0;
                        while (true) {
                            int[] iArr2 = OPS_CAMERA;
                            if (i7 >= 2) {
                                z5 = false;
                                break;
                            } else {
                                if (iStrOpToOp == iArr2[i7]) {
                                    z5 = true;
                                    break;
                                }
                                i7++;
                            }
                        }
                        if (z5) {
                            appOpItem.mIsDisabled = this.mCameraDisabled;
                        }
                    }
                    this.mActiveItems.add(appOpItem);
                    z2 = !appOpItem.mIsDisabled;
                } else {
                    i5 = i;
                    str4 = str2;
                    if (appOpItemLocked == null || z) {
                        z2 = false;
                    } else {
                        this.mActiveItems.remove(appOpItemLocked);
                        z2 = true;
                    }
                }
            } finally {
            }
        }
        if (z2) {
            synchronized (this.mNotedItems) {
                z3 = getAppOpItemLocked(this.mNotedItems, iStrOpToOp, i5, str4) != null;
            }
            if (z3) {
                return;
            }
            notifySuscribers(iStrOpToOp, i5, str4, z);
        }
    }
}
