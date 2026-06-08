package com.android.systemui.statusbar.policy.dagger;

import android.content.Context;
import android.os.UserManager;
import androidx.lifecycle.LifecycleRegistry;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.connectivity.WifiPickerTrackerFactory;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarPolicyModule_ProvideAccessPointControllerImplFactory implements Provider {
    public static AccessPointControllerImpl provideAccessPointControllerImpl(Context context, UserManager userManager, UserTracker userTracker, Executor executor, WifiPickerTrackerFactory wifiPickerTrackerFactory) {
        AccessPointControllerImpl accessPointControllerImpl = new AccessPointControllerImpl();
        accessPointControllerImpl.mCallbacks = new ArrayList();
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(accessPointControllerImpl, true);
        accessPointControllerImpl.mLifecycle = lifecycleRegistry;
        accessPointControllerImpl.mUserManager = userManager;
        accessPointControllerImpl.mUserTracker = userTracker;
        accessPointControllerImpl.mCurrentUser = ((UserTrackerImpl) userTracker).getUserId();
        accessPointControllerImpl.mMainExecutor = executor;
        accessPointControllerImpl.mWifiPickerTrackerFactory = wifiPickerTrackerFactory;
        AccessPointControllerImpl$$ExternalSyntheticLambda0 accessPointControllerImpl$$ExternalSyntheticLambda0 = new AccessPointControllerImpl$$ExternalSyntheticLambda0(0);
        accessPointControllerImpl$$ExternalSyntheticLambda0.f$0 = accessPointControllerImpl;
        VarHandle.storeStoreFence();
        executor.execute(accessPointControllerImpl$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        if (accessPointControllerImpl.mWifiPickerTracker == null) {
            accessPointControllerImpl.mWifiPickerTracker = wifiPickerTrackerFactory.create(lifecycleRegistry, accessPointControllerImpl, "AccessPointController");
        }
        return accessPointControllerImpl;
    }
}
