package com.android.systemui;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityIntentHelper {
    public PackageManager mPm;

    public ActivityIntentHelper(Context context) {
        this.mPm = context.getPackageManager();
    }

    public static boolean wouldLaunchResolverActivity(ResolveInfo resolveInfo, List list) {
        for (int i = 0; i < list.size(); i++) {
            ResolveInfo resolveInfo2 = (ResolveInfo) list.get(i);
            if (resolveInfo2.activityInfo.name.equals(resolveInfo.activityInfo.name) && resolveInfo2.activityInfo.packageName.equals(resolveInfo.activityInfo.packageName)) {
                return false;
            }
        }
        return true;
    }

    public final ActivityInfo getPendingTargetActivityInfo(PendingIntent pendingIntent, int i) {
        List listQueryIntentComponents = pendingIntent.queryIntentComponents(852096);
        if (listQueryIntentComponents.size() == 0) {
            return null;
        }
        if (listQueryIntentComponents.size() == 1) {
            return ((ResolveInfo) listQueryIntentComponents.get(0)).activityInfo;
        }
        ResolveInfo resolveInfoResolveActivityAsUser = this.mPm.resolveActivityAsUser(pendingIntent.getIntent(), 852096, i);
        if (resolveInfoResolveActivityAsUser == null || wouldLaunchResolverActivity(resolveInfoResolveActivityAsUser, listQueryIntentComponents)) {
            return null;
        }
        return resolveInfoResolveActivityAsUser.activityInfo;
    }

    public final ActivityInfo getTargetActivityInfo(Intent intent, int i, boolean z) {
        int i2 = !z ? 852096 : 65664;
        List listQueryIntentActivitiesAsUser = this.mPm.queryIntentActivitiesAsUser(intent, i2, i);
        if (listQueryIntentActivitiesAsUser.size() == 0) {
            return null;
        }
        if (listQueryIntentActivitiesAsUser.size() == 1) {
            return ((ResolveInfo) listQueryIntentActivitiesAsUser.get(0)).activityInfo;
        }
        ResolveInfo resolveInfoResolveActivityAsUser = this.mPm.resolveActivityAsUser(intent, i2, i);
        if (resolveInfoResolveActivityAsUser == null || wouldLaunchResolverActivity(resolveInfoResolveActivityAsUser, listQueryIntentActivitiesAsUser)) {
            return null;
        }
        return resolveInfoResolveActivityAsUser.activityInfo;
    }

    public final boolean wouldPendingShowOverLockscreen(PendingIntent pendingIntent, int i) {
        ActivityInfo pendingTargetActivityInfo = getPendingTargetActivityInfo(pendingIntent, i);
        return pendingTargetActivityInfo != null && (pendingTargetActivityInfo.flags & 8389632) > 0;
    }
}
