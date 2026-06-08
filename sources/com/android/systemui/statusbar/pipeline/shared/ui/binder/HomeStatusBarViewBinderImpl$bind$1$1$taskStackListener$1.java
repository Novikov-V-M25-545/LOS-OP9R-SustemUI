package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.res.Configuration;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1 implements TaskStackChangeListener {
    public /* synthetic */ StateFlowImpl $clockState;
    public /* synthetic */ HomeStatusBarViewBinderImpl this$0;

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onTaskStackChanged() {
        Object value;
        Configuration configuration;
        WindowConfiguration windowConfiguration;
        this.this$0.getClass();
        ActivityManager.RunningTaskInfo runningTask = ActivityManagerWrapper.sInstance.getRunningTask();
        boolean z = (runningTask == null || (configuration = runningTask.configuration) == null || (windowConfiguration = configuration.windowConfiguration) == null || windowConfiguration.getActivityType() != 2) ? false : true;
        StateFlowImpl stateFlowImpl = this.$clockState;
        if (((HomeStatusBarViewBinderImpl.ClockState) stateFlowImpl.getValue()).autoHide != z) {
            do {
                value = stateFlowImpl.getValue();
            } while (!stateFlowImpl.compareAndSet(value, HomeStatusBarViewBinderImpl.ClockState.copy$default((HomeStatusBarViewBinderImpl.ClockState) value, z, false, false, 0, null, 30)));
        }
    }
}
