package com.android.systemui.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.Assert;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserTrackerImpl extends BroadcastReceiver implements UserTracker, Dumpable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public Job afterUserSwitchingJob;
    public CoroutineScope appScope;
    public CoroutineDispatcher backgroundContext;
    public List callbacks;
    public Context context;
    public Provider featureFlagsProvider;
    public boolean initialized;
    public boolean isUserSwitching;
    public Object mutex;
    public SynchronizedDelegate userContext$delegate;
    public SynchronizedDelegate userHandle$delegate;
    public SynchronizedDelegate userId$delegate;
    public SynchronizedDelegate userInfo$delegate;
    public UserManager userManager;
    public SynchronizedDelegate userProfiles$delegate;
    public Job userSwitchingJob;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(UserTrackerImpl.class, "userId", "getUserId()I", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, new MutablePropertyReference1Impl(UserTrackerImpl.class, "userHandle", "getUserHandle()Landroid/os/UserHandle;", 0), new MutablePropertyReference1Impl(UserTrackerImpl.class, "userContext", "getUserContext()Landroid/content/Context;", 0), new MutablePropertyReference1Impl(UserTrackerImpl.class, "userInfo", "getUserInfo()Landroid/content/pm/UserInfo;", 0), new MutablePropertyReference1Impl(UserTrackerImpl.class, "userProfiles", "getUserProfiles()Ljava/util/List;", 0)};
    }

    public final void addCallback(UserTracker.Callback callback, Executor executor) {
        synchronized (this.callbacks) {
            List list = this.callbacks;
            WeakReference weakReference = new WeakReference(callback);
            DataItem dataItem = new DataItem();
            dataItem.callback = weakReference;
            dataItem.executor = executor;
            VarHandle.storeStoreFence();
            list.add(dataItem);
        }
    }

    public final Context createCurrentUserContext(Context context) {
        Context contextCreateContextAsUser;
        synchronized (this.mutex) {
            contextCreateContextAsUser = context.createContextAsUser(getUserHandle(), 0);
        }
        return contextCreateContextAsUser;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        List list;
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "Initialized: ", this.initialized);
        if (this.initialized) {
            printWriter.println("userId: " + getUserId());
            List userProfiles = getUserProfiles();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(userProfiles, 10));
            Iterator it = userProfiles.iterator();
            while (it.hasNext()) {
                arrayList.add(((UserInfo) it.next()).toFullString());
            }
            printWriter.println("userProfiles: " + arrayList);
        }
        synchronized (this.callbacks) {
            list = CollectionsKt.toList(this.callbacks);
        }
        printWriter.println("Callbacks:");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            UserTracker.Callback callback = (UserTracker.Callback) ((DataItem) it2.next()).callback.get();
            if (callback != null) {
                printWriter.println("  " + callback);
            }
        }
    }

    public final Context getUserContext() {
        return (Context) this.userContext$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final UserHandle getUserHandle() {
        return (UserHandle) this.userHandle$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final int getUserId() {
        return ((Number) this.userId$delegate.getValue(this, $$delegatedProperties[0])).intValue();
    }

    public final UserInfo getUserInfo() {
        return (UserInfo) this.userInfo$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final List getUserProfiles() {
        return (List) this.userProfiles$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final void handleUserSwitchComplete(int i) {
        List<DataItem> list;
        Assert.isNotMainThread();
        Log.i("UserTrackerImpl", "Switched to user " + i);
        synchronized (this.callbacks) {
            list = CollectionsKt.toList(this.callbacks);
        }
        CountDownLatch countDownLatch = new CountDownLatch(list.size());
        for (DataItem dataItem : list) {
            UserTracker.Callback callback = (UserTracker.Callback) dataItem.callback.get();
            if (callback != null) {
                Executor executor = dataItem.executor;
                UserTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1 userTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1 = new UserTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1(0);
                userTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1.$callback = callback;
                userTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1.$newUserId$inlined = i;
                userTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1.this$0 = this;
                VarHandle.storeStoreFence();
                executor.execute(userTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1);
            } else {
                countDownLatch.countDown();
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        List<DataItem> list;
        String action = intent.getAction();
        if (action != null) {
            switch (action.hashCode()) {
                case -1823736795:
                    if (!action.equals("android.intent.action.PROFILE_REMOVED")) {
                        return;
                    }
                    break;
                case -1462075554:
                    if (!action.equals("android.intent.action.MANAGED_PROFILE_UNLOCKED")) {
                        return;
                    }
                    break;
                case -1238404651:
                    if (!action.equals("android.intent.action.MANAGED_PROFILE_UNAVAILABLE")) {
                        return;
                    }
                    break;
                case -1112607227:
                    if (!action.equals("android.intent.action.PROFILE_ADDED")) {
                        return;
                    }
                    break;
                case -1062385259:
                    if (!action.equals("android.intent.action.PROFILE_UNAVAILABLE")) {
                        return;
                    }
                    break;
                case -864107122:
                    if (!action.equals("android.intent.action.MANAGED_PROFILE_AVAILABLE")) {
                        return;
                    }
                    break;
                case -385593787:
                    if (!action.equals("android.intent.action.MANAGED_PROFILE_ADDED")) {
                        return;
                    }
                    break;
                case -201513518:
                    if (!action.equals("android.intent.action.USER_INFO_CHANGED")) {
                        return;
                    }
                    break;
                case -19011148:
                    if (!action.equals("android.intent.action.LOCALE_CHANGED")) {
                        return;
                    }
                    break;
                case 1051477093:
                    if (!action.equals("android.intent.action.MANAGED_PROFILE_REMOVED")) {
                        return;
                    }
                    break;
                case 2014285134:
                    if (!action.equals("android.intent.action.PROFILE_AVAILABLE")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            Assert.isNotMainThread();
            List profiles = this.userManager.getProfiles(getUserId());
            synchronized (this.mutex) {
                try {
                    profiles.getClass();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(profiles, 10));
                    Iterator it = profiles.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new UserInfo((UserInfo) it.next()));
                    }
                    SynchronizedDelegate synchronizedDelegate = this.userProfiles$delegate;
                    KProperty kProperty = $$delegatedProperties[4];
                    synchronizedDelegate.setValue(this, arrayList);
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (this.callbacks) {
                list = CollectionsKt.toList(this.callbacks);
            }
            CountDownLatch countDownLatch = new CountDownLatch(list.size());
            for (DataItem dataItem : list) {
                UserTracker.Callback callback = (UserTracker.Callback) dataItem.callback.get();
                if (callback != null) {
                    Executor executor = dataItem.executor;
                    UserTrackerImpl$handleProfilesChanged$$inlined$notifySubscribers$1 userTrackerImpl$handleProfilesChanged$$inlined$notifySubscribers$1 = new UserTrackerImpl$handleProfilesChanged$$inlined$notifySubscribers$1();
                    userTrackerImpl$handleProfilesChanged$$inlined$notifySubscribers$1.$callback = callback;
                    userTrackerImpl$handleProfilesChanged$$inlined$notifySubscribers$1.$profiles$inlined = profiles;
                    VarHandle.storeStoreFence();
                    executor.execute(userTrackerImpl$handleProfilesChanged$$inlined$notifySubscribers$1);
                } else {
                    countDownLatch.countDown();
                }
            }
        }
    }

    public final void removeCallback(UserTracker.Callback callback) {
        synchronized (this.callbacks) {
            List list = this.callbacks;
            UserTrackerImpl$removeCallback$1$1 userTrackerImpl$removeCallback$1$1 = new UserTrackerImpl$removeCallback$1$1();
            userTrackerImpl$removeCallback$1$1.$callback = callback;
            VarHandle.storeStoreFence();
            ((ArrayList) list).removeIf(userTrackerImpl$removeCallback$1$1);
        }
    }

    public final void setUserIdInternal(int i) {
        List profiles = this.userManager.getProfiles(i);
        UserHandle userHandle = new UserHandle(i);
        Context contextCreateContextAsUser = this.context.createContextAsUser(userHandle, 0);
        synchronized (this.mutex) {
            try {
                SynchronizedDelegate synchronizedDelegate = this.userId$delegate;
                KProperty[] kPropertyArr = $$delegatedProperties;
                KProperty kProperty = kPropertyArr[0];
                synchronizedDelegate.setValue(this, Integer.valueOf(i));
                SynchronizedDelegate synchronizedDelegate2 = this.userHandle$delegate;
                KProperty kProperty2 = kPropertyArr[1];
                synchronizedDelegate2.setValue(this, userHandle);
                SynchronizedDelegate synchronizedDelegate3 = this.userContext$delegate;
                KProperty kProperty3 = kPropertyArr[2];
                synchronizedDelegate3.setValue(this, contextCreateContextAsUser);
                profiles.getClass();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(profiles, 10));
                Iterator it = profiles.iterator();
                while (it.hasNext()) {
                    arrayList.add(new UserInfo((UserInfo) it.next()));
                }
                SynchronizedDelegate synchronizedDelegate4 = this.userProfiles$delegate;
                KProperty kProperty4 = $$delegatedProperties[4];
                synchronizedDelegate4.setValue(this, arrayList);
                for (Object obj : profiles) {
                    if (((UserInfo) obj).id == i) {
                        SynchronizedDelegate synchronizedDelegate5 = this.userInfo$delegate;
                        KProperty kProperty5 = $$delegatedProperties[3];
                        synchronizedDelegate5.setValue(this, (UserInfo) obj);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SynchronizedDelegate implements ReadWriteProperty {
        public Object value;

        public SynchronizedDelegate(Object obj) {
            this.value = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object getValue(UserTrackerImpl userTrackerImpl, KProperty kProperty) {
            Object obj;
            if (!userTrackerImpl.initialized) {
                throw new IllegalStateException(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Must initialize before getting ", ((CallableReference) kProperty).getName()));
            }
            synchronized (userTrackerImpl.mutex) {
                obj = this.value;
            }
            return obj;
        }

        public final void setValue(UserTrackerImpl userTrackerImpl, Object obj) {
            synchronized (userTrackerImpl.mutex) {
                this.value = obj;
            }
        }

        @Override // kotlin.properties.ReadWriteProperty
        public final /* bridge */ /* synthetic */ void setValue(Object obj, KProperty kProperty, Object obj2) {
            setValue((UserTrackerImpl) obj, obj2);
        }
    }
}
