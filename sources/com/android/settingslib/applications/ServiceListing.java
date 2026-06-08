package com.android.settingslib.applications;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.provider.Settings;
import android.util.Slog;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.android.systemui.controls.ControlsServiceInfo;
import com.android.systemui.controls.management.ControlsListingControllerImpl;
import com.android.systemui.controls.management.ControlsListingControllerImpl$changeUser$1;
import com.android.systemui.controls.management.ControlsListingControllerImpl$serviceListingCallback$1;
import com.android.systemui.settings.UserTrackerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceListing {
    public boolean mAddDeviceLockedFlags;
    public List mCallbacks;
    public ContentResolver mContentResolver;
    public Context mContext;
    public HashSet mEnabledServices;
    public String mIntentAction;
    public boolean mListening;
    public String mNoun;
    public AnonymousClass2 mPackageReceiver;
    public String mPermission;
    public String mSetting;
    public AnonymousClass1 mSettingsObserver;
    public String mTag;

    public final void reload() {
        String str = this.mPermission;
        this.mEnabledServices.clear();
        String string = Settings.Secure.getString(this.mContentResolver, this.mSetting);
        if (string != null && !"".equals(string)) {
            for (String str2 : string.split(":")) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str2);
                if (componentNameUnflattenFromString != null) {
                    this.mEnabledServices.add(componentNameUnflattenFromString);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        int currentUser = ActivityManager.getCurrentUser();
        int i = this.mAddDeviceLockedFlags ? 786564 : 132;
        PackageManager packageManager = this.mContext.getPackageManager();
        Iterator it = packageManager.queryIntentServicesAsUser(new Intent(this.mIntentAction), i, currentUser).iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = ((ResolveInfo) it.next()).serviceInfo;
            if (!this.mEnabledServices.contains(serviceInfo.getComponentName())) {
                if (str.equals(serviceInfo.permission)) {
                    arrayList.add(serviceInfo);
                } else {
                    Slog.w(this.mTag, "Skipping " + this.mNoun + " service " + serviceInfo.packageName + "/" + serviceInfo.name + ": it does not require the permission " + str);
                }
            }
        }
        Iterator it2 = this.mEnabledServices.iterator();
        while (it2.hasNext()) {
            Iterator it3 = packageManager.queryIntentServicesAsUser(new Intent().setComponent((ComponentName) it2.next()), i, currentUser).iterator();
            while (it3.hasNext()) {
                arrayList.add(((ResolveInfo) it3.next()).serviceInfo);
            }
        }
        for (ControlsListingControllerImpl$serviceListingCallback$1 controlsListingControllerImpl$serviceListingCallback$1 : this.mCallbacks) {
            controlsListingControllerImpl$serviceListingCallback$1.getClass();
            ExifInterface$$ExternalSyntheticOutline0.m(arrayList.size(), "ServiceConfig reloaded, count: ", "ControlsListingControllerImpl");
            ControlsListingControllerImpl controlsListingControllerImpl = controlsListingControllerImpl$serviceListingCallback$1.this$0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ServiceInfo serviceInfo2 = (ServiceInfo) obj;
                Context userContext = ((UserTrackerImpl) controlsListingControllerImpl.userTracker).getUserContext();
                serviceInfo2.getClass();
                arrayList2.add(new ControlsServiceInfo(userContext, serviceInfo2));
            }
            Executor executor = controlsListingControllerImpl.backgroundExecutor;
            ControlsListingControllerImpl$changeUser$1 controlsListingControllerImpl$changeUser$1 = new ControlsListingControllerImpl$changeUser$1(1);
            controlsListingControllerImpl$changeUser$1.this$0 = controlsListingControllerImpl;
            controlsListingControllerImpl$changeUser$1.$newUser = arrayList2;
            VarHandle.storeStoreFence();
            executor.execute(controlsListingControllerImpl$changeUser$1);
        }
    }

    public final void setListening(boolean z) {
        AnonymousClass1 anonymousClass1 = this.mSettingsObserver;
        AnonymousClass2 anonymousClass2 = this.mPackageReceiver;
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        if (!z) {
            this.mContext.unregisterReceiver(anonymousClass2);
            this.mContentResolver.unregisterContentObserver(anonymousClass1);
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        this.mContext.registerReceiver(anonymousClass2, intentFilter);
        this.mContentResolver.registerContentObserver(Settings.Secure.getUriFor(this.mSetting), false, anonymousClass1);
    }
}
