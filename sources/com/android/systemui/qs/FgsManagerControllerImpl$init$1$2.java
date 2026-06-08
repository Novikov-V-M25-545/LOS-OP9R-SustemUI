package com.android.systemui.qs;

import android.provider.DeviceConfig;
import com.android.systemui.qs.FgsManagerControllerImpl;
import java.util.Map;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FgsManagerControllerImpl$init$1$2 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ FgsManagerControllerImpl this$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        StateFlowImpl stateFlowImpl = this.this$0._showFooterDot;
        Boolean boolValueOf = Boolean.valueOf(properties.getBoolean("task_manager_show_footer_dot", ((Boolean) stateFlowImpl.getValue()).booleanValue()));
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, boolValueOf);
        FgsManagerControllerImpl fgsManagerControllerImpl = this.this$0;
        fgsManagerControllerImpl.showStopBtnForUserAllowlistedApps = properties.getBoolean("show_stop_button_for_user_allowlisted_apps", fgsManagerControllerImpl.showStopBtnForUserAllowlistedApps);
        FgsManagerControllerImpl fgsManagerControllerImpl2 = this.this$0;
        boolean z = fgsManagerControllerImpl2.showUserVisibleJobs;
        fgsManagerControllerImpl2.showUserVisibleJobs = properties.getBoolean("task_manager_show_user_visible_jobs", z);
        FgsManagerControllerImpl fgsManagerControllerImpl3 = this.this$0;
        boolean z2 = fgsManagerControllerImpl3.showUserVisibleJobs;
        if (z2 != z) {
            if (z2) {
                fgsManagerControllerImpl3.jobScheduler.registerUserVisibleJobObserver(fgsManagerControllerImpl3.userVisibleJobObserver);
            } else {
                fgsManagerControllerImpl3.jobScheduler.unregisterUserVisibleJobObserver(fgsManagerControllerImpl3.userVisibleJobObserver);
                synchronized (fgsManagerControllerImpl3.lock) {
                    try {
                        for (Map.Entry entry : fgsManagerControllerImpl3.runningTaskIdentifiers.entrySet()) {
                            FgsManagerControllerImpl.UserPackage userPackage = (FgsManagerControllerImpl.UserPackage) entry.getKey();
                            FgsManagerControllerImpl.StartTimeAndIdentifiers startTimeAndIdentifiers = (FgsManagerControllerImpl.StartTimeAndIdentifiers) entry.getValue();
                            if (startTimeAndIdentifiers.fgsTokens.isEmpty()) {
                                fgsManagerControllerImpl3.runningTaskIdentifiers.remove(userPackage);
                            } else {
                                startTimeAndIdentifiers.jobSummaries.clear();
                            }
                        }
                        fgsManagerControllerImpl3.updateNumberOfVisibleRunningPackagesLocked();
                        fgsManagerControllerImpl3.updateAppItemsLocked(false);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        FgsManagerControllerImpl fgsManagerControllerImpl4 = this.this$0;
        fgsManagerControllerImpl4.informJobSchedulerOfPendingAppStop = properties.getBoolean("show_stop_button_for_user_allowlisted_apps", fgsManagerControllerImpl4.informJobSchedulerOfPendingAppStop);
    }
}
