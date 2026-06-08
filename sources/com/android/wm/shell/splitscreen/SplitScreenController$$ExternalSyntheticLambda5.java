package com.android.wm.shell.splitscreen;

import android.window.WindowContainerToken;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$$ExternalSyntheticLambda5 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowContainerToken f$0;

    public /* synthetic */ SplitScreenController$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        WindowContainerToken windowContainerToken = this.f$0;
        RecentTasksController recentTasksController = (RecentTasksController) obj;
        switch (i) {
        }
        return recentTasksController.getTopRunningTask(windowContainerToken);
    }
}
