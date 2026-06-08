package com.android.systemui.qs;

import android.view.View;
import com.android.systemui.qs.FgsManagerControllerImpl;
import com.android.systemui.qs.FgsManagerControllerImpl.UserPackage;
import com.android.wm.shell.R;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FgsManagerControllerImpl$AppListAdapter$onBindViewHolder$2$1 implements View.OnClickListener {
    public /* synthetic */ Ref$ObjectRef $runningApp;
    public /* synthetic */ FgsManagerControllerImpl.AppItemViewHolder $this_with;
    public /* synthetic */ FgsManagerControllerImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.$this_with.stopButton.setText(R.string.fgs_manager_app_item_stop_button_stopped_label);
        FgsManagerControllerImpl fgsManagerControllerImpl = this.this$0;
        Object obj = this.$runningApp.element;
        int i = ((FgsManagerControllerImpl.RunningApp) obj).userId;
        String str = ((FgsManagerControllerImpl.RunningApp) obj).packageName;
        fgsManagerControllerImpl.logEvent(true, str, i, ((FgsManagerControllerImpl.RunningApp) obj).timeStarted);
        fgsManagerControllerImpl.new UserPackage(i, str);
        if (fgsManagerControllerImpl.showUserVisibleJobs || fgsManagerControllerImpl.informJobSchedulerOfPendingAppStop) {
            fgsManagerControllerImpl.jobScheduler.notePendingUserRequestedAppStop(str, i, "task manager");
        }
        fgsManagerControllerImpl.activityManager.stopAppForUser(str, i);
    }
}
