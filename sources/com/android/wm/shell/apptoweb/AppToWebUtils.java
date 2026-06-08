package com.android.wm.shell.apptoweb;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AppToWebUtils {
    public static final Intent GenericBrowserIntent = new Intent().setAction("android.intent.action.VIEW").addCategory("android.intent.category.BROWSABLE").setData(Uri.parse("http:"));

    public static final Intent getAppIntent(Uri uri, PackageManager packageManager, int i) {
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
        ResolveInfo resolveInfoResolveActivityAsUser = packageManager.resolveActivityAsUser(intentAddFlags, 0, i);
        if (resolveInfoResolveActivityAsUser == null || resolveInfoResolveActivityAsUser.activityInfo == null || resolveInfoResolveActivityAsUser.handleAllWebDataURI) {
            return null;
        }
        intentAddFlags.setComponent(resolveInfoResolveActivityAsUser.getComponentInfo().getComponentName());
        return intentAddFlags;
    }

    public static final Intent getBrowserIntent(Uri uri, PackageManager packageManager, int i) {
        Intent intentAddFlags = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER").setData(uri).addFlags(268435456);
        ResolveInfo resolveInfoResolveActivityAsUser = packageManager.resolveActivityAsUser(intentAddFlags, 0, i);
        if (resolveInfoResolveActivityAsUser == null) {
            return null;
        }
        intentAddFlags.setComponent(resolveInfoResolveActivityAsUser.getComponentInfo().getComponentName());
        return intentAddFlags;
    }

    public static final boolean isBrowserApp(Context context, String str, int i) {
        Intent intent = GenericBrowserIntent;
        intent.setPackage(str);
        for (ResolveInfo resolveInfo : context.getPackageManager().queryIntentActivitiesAsUser(intent, LineageHardwareManager.FEATURE_COLOR_BALANCE, i)) {
            if (resolveInfo.activityInfo != null && resolveInfo.handleAllWebDataURI) {
                return true;
            }
        }
        return false;
    }
}
