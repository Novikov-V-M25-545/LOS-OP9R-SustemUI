package com.android.systemui.assist;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ResolveInfo;
import android.os.RemoteException;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shared.system.PackageManagerWrapper;
import com.android.systemui.shared.system.TaskStackChangeListener;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PhoneStateMonitor {
    public static final String[] DEFAULT_HOME_CHANGE_ACTIONS = {"android.intent.action.ACTION_PREFERRED_ACTIVITY_CHANGED", "android.intent.action.PACKAGE_ADDED", "android.intent.action.PACKAGE_CHANGED", "android.intent.action.PACKAGE_REMOVED"};
    public Lazy mCentralSurfacesOptionalLazy;
    public Context mContext;
    public ComponentName mDefaultHome;
    public boolean mLauncherShowing;
    public StatusBarStateController mStatusBarStateController;

    /* JADX INFO: renamed from: com.android.systemui.assist.PhoneStateMonitor$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements TaskStackChangeListener {
        public /* synthetic */ PhoneStateMonitor this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
            ComponentName componentName;
            PhoneStateMonitor phoneStateMonitor = this.this$0;
            phoneStateMonitor.mLauncherShowing = (runningTaskInfo == null || (componentName = runningTaskInfo.topActivity) == null) ? false : componentName.equals(phoneStateMonitor.mDefaultHome);
        }
    }

    public static ComponentName getCurrentDefaultHome() {
        ComponentName homeActivities;
        ArrayList arrayList = new ArrayList();
        PackageManagerWrapper packageManagerWrapper = PackageManagerWrapper.sInstance;
        try {
            homeActivities = PackageManagerWrapper.mIPackageManager.getHomeActivities(arrayList);
        } catch (RemoteException e) {
            e.printStackTrace();
            homeActivities = null;
        }
        if (homeActivities != null) {
            return homeActivities;
        }
        int size = arrayList.size();
        int i = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        int i2 = 0;
        while (true) {
            ComponentName componentName = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ResolveInfo resolveInfo = (ResolveInfo) obj;
                int i3 = resolveInfo.priority;
                if (i3 > i) {
                    componentName = resolveInfo.activityInfo.getComponentName();
                    i = resolveInfo.priority;
                } else if (i3 == i) {
                    break;
                }
            }
            return componentName;
        }
    }

    public final int getPhoneState() {
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        int state = statusBarStateController.getState();
        if (state != 1 && state != 2) {
            return this.mLauncherShowing ? 5 : 9;
        }
        if (statusBarStateController.isDozing()) {
            return 1;
        }
        if (((Boolean) ((Optional) this.mCentralSurfacesOptionalLazy.get()).map(new PhoneStateMonitor$$ExternalSyntheticLambda1()).orElse(Boolean.FALSE)).booleanValue()) {
            return 3;
        }
        KeyguardManager keyguardManager = (KeyguardManager) this.mContext.getSystemService(KeyguardManager.class);
        return (keyguardManager == null || !keyguardManager.isKeyguardLocked()) ? 4 : 2;
    }
}
