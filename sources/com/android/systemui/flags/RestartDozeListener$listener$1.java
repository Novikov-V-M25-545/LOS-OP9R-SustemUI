package com.android.systemui.flags;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RestartDozeListener$listener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ RestartDozeListener this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        RestartDozeListener restartDozeListener = this.this$0;
        DelayableExecutor delayableExecutor = restartDozeListener.bgExecutor;
        RestartDozeListener$storeSleepState$1 restartDozeListener$storeSleepState$1 = new RestartDozeListener$storeSleepState$1();
        restartDozeListener$storeSleepState$1.this$0 = restartDozeListener;
        restartDozeListener$storeSleepState$1.$sleeping = z;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(restartDozeListener$storeSleepState$1);
    }
}
