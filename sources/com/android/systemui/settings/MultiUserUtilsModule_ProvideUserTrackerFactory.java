package com.android.systemui.settings;

import android.app.ActivityManager;
import android.app.IActivityManager;
import android.app.UserSwitchObserver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.IRemoteCallback;
import android.os.UserManager;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.util.Assert;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MultiUserUtilsModule_ProvideUserTrackerFactory implements Provider {
    public static UserTrackerImpl provideUserTracker(Context context, Provider provider, UserManager userManager, IActivityManager iActivityManager, DumpManager dumpManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, Handler handler) {
        int currentUser = ActivityManager.getCurrentUser();
        final UserTrackerImpl userTrackerImpl = new UserTrackerImpl();
        userTrackerImpl.context = context;
        userTrackerImpl.featureFlagsProvider = provider;
        userTrackerImpl.userManager = userManager;
        userTrackerImpl.appScope = coroutineScope;
        userTrackerImpl.backgroundContext = coroutineDispatcher;
        userTrackerImpl.mutex = new Object();
        userTrackerImpl.userId$delegate = new UserTrackerImpl.SynchronizedDelegate(Integer.valueOf(context.getUserId()));
        userTrackerImpl.userHandle$delegate = new UserTrackerImpl.SynchronizedDelegate(context.getUser());
        userTrackerImpl.userContext$delegate = new UserTrackerImpl.SynchronizedDelegate(context);
        userTrackerImpl.userInfo$delegate = new UserTrackerImpl.SynchronizedDelegate(new UserInfo(context.getUserId(), "", 0));
        userTrackerImpl.userProfiles$delegate = new UserTrackerImpl.SynchronizedDelegate(EmptyList.INSTANCE);
        userTrackerImpl.callbacks = new ArrayList();
        VarHandle.storeStoreFence();
        if (userTrackerImpl.initialized) {
            return userTrackerImpl;
        }
        Log.i("UserTrackerImpl", "Starting user: " + currentUser);
        userTrackerImpl.initialized = true;
        userTrackerImpl.setUserIdInternal(currentUser);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction("android.intent.action.USER_INFO_CHANGED");
        intentFilter.addAction("android.intent.action.PROFILE_ADDED");
        intentFilter.addAction("android.intent.action.PROFILE_REMOVED");
        intentFilter.addAction("android.intent.action.PROFILE_AVAILABLE");
        intentFilter.addAction("android.intent.action.PROFILE_UNAVAILABLE");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_AVAILABLE");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_ADDED");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_REMOVED");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNLOCKED");
        context.registerReceiverForAllUsers(userTrackerImpl, intentFilter, null, handler);
        iActivityManager.registerUserSwitchObserver(new UserSwitchObserver() { // from class: com.android.systemui.settings.UserTrackerImpl$registerUserSwitchObserver$1
            public final void onBeforeUserSwitching(int i, IRemoteCallback iRemoteCallback) throws InterruptedException {
                List<DataItem> list;
                UserTrackerImpl userTrackerImpl2 = userTrackerImpl;
                userTrackerImpl2.setUserIdInternal(i);
                synchronized (userTrackerImpl2.callbacks) {
                    list = CollectionsKt.toList(userTrackerImpl2.callbacks);
                }
                CountDownLatch countDownLatch = new CountDownLatch(list.size());
                for (DataItem dataItem : list) {
                    UserTracker.Callback callback = (UserTracker.Callback) dataItem.callback.get();
                    if (callback != null) {
                        Executor executor = dataItem.executor;
                        UserTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1 userTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1 = new UserTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1(1);
                        userTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1.$callback = callback;
                        userTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1.this$0 = countDownLatch;
                        userTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1.$newUserId$inlined = i;
                        VarHandle.storeStoreFence();
                        executor.execute(userTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1);
                    } else {
                        countDownLatch.countDown();
                    }
                }
                countDownLatch.await();
                if (iRemoteCallback != null) {
                    iRemoteCallback.sendResult((Bundle) null);
                }
            }

            public final void onUserSwitchComplete(int i) {
                UserTrackerImpl userTrackerImpl2 = userTrackerImpl;
                userTrackerImpl2.isUserSwitching = false;
                if (!((FeatureFlagsClassicDebug) userTrackerImpl2.featureFlagsProvider.get()).isEnabledInternal(Flags.USER_TRACKER_BACKGROUND_CALLBACKS)) {
                    userTrackerImpl.handleUserSwitchComplete(i);
                    return;
                }
                Job job = userTrackerImpl.afterUserSwitchingJob;
                if (job != null) {
                    job.cancel(null);
                }
                UserTrackerImpl userTrackerImpl3 = userTrackerImpl;
                userTrackerImpl3.afterUserSwitchingJob = CoroutineTracingKt.launchTraced$default(userTrackerImpl3.appScope, null, userTrackerImpl3.backgroundContext, null, new UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitchComplete$1(userTrackerImpl3, i, null), 5);
            }

            public final void onUserSwitching(int i, IRemoteCallback iRemoteCallback) throws InterruptedException {
                List<DataItem> list;
                UserTrackerImpl userTrackerImpl2 = userTrackerImpl;
                userTrackerImpl2.isUserSwitching = true;
                if (((FeatureFlagsClassicDebug) userTrackerImpl2.featureFlagsProvider.get()).isEnabledInternal(Flags.USER_TRACKER_BACKGROUND_CALLBACKS)) {
                    Job job = userTrackerImpl.userSwitchingJob;
                    if (job != null) {
                        job.cancel(null);
                    }
                    UserTrackerImpl userTrackerImpl3 = userTrackerImpl;
                    userTrackerImpl3.userSwitchingJob = CoroutineTracingKt.launchTraced$default(userTrackerImpl3.appScope, null, userTrackerImpl3.backgroundContext, null, new UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1(userTrackerImpl3, i, iRemoteCallback, null), 5);
                    return;
                }
                UserTrackerImpl userTrackerImpl4 = userTrackerImpl;
                Assert.isNotMainThread();
                Log.i("UserTrackerImpl", "Switching to user " + i);
                synchronized (userTrackerImpl4.callbacks) {
                    list = CollectionsKt.toList(userTrackerImpl4.callbacks);
                }
                CountDownLatch countDownLatch = new CountDownLatch(list.size());
                for (DataItem dataItem : list) {
                    UserTracker.Callback callback = (UserTracker.Callback) dataItem.callback.get();
                    if (callback != null) {
                        Executor executor = dataItem.executor;
                        UserTrackerImpl$handleUserSwitching$$inlined$notifySubscribers$1 userTrackerImpl$handleUserSwitching$$inlined$notifySubscribers$1 = new UserTrackerImpl$handleUserSwitching$$inlined$notifySubscribers$1();
                        userTrackerImpl$handleUserSwitching$$inlined$notifySubscribers$1.$callback = callback;
                        userTrackerImpl$handleUserSwitching$$inlined$notifySubscribers$1.$latch = countDownLatch;
                        userTrackerImpl$handleUserSwitching$$inlined$notifySubscribers$1.$newUserId$inlined = i;
                        userTrackerImpl$handleUserSwitching$$inlined$notifySubscribers$1.this$0 = userTrackerImpl4;
                        VarHandle.storeStoreFence();
                        executor.execute(userTrackerImpl$handleUserSwitching$$inlined$notifySubscribers$1);
                    } else {
                        countDownLatch.countDown();
                    }
                }
                countDownLatch.await();
                if (iRemoteCallback != null) {
                    iRemoteCallback.sendResult((Bundle) null);
                }
            }
        }, "UserTrackerImpl");
        dumpManager.registerNormalDumpable("UserTrackerImpl", userTrackerImpl);
        return userTrackerImpl;
    }
}
