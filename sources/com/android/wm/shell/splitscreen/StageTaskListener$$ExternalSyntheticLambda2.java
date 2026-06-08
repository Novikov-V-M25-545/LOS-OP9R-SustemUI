package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageTaskListener$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$0;
        WindowDecorViewModel windowDecorViewModel = (WindowDecorViewModel) obj;
        switch (i) {
            case 0:
                windowDecorViewModel.onTaskInfoChanged(runningTaskInfo);
                break;
            default:
                windowDecorViewModel.onTaskVanished(runningTaskInfo);
                break;
        }
    }
}
