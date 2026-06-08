package com.android.systemui.shade;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationsQSContainerController$delayedInsetSetter$1 implements Runnable, Consumer {
    public ExecutorImpl.ExecutionToken canceller;
    public int cutoutInsets;
    public int stableInsets;
    public /* synthetic */ NotificationsQSContainerController this$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        WindowInsets windowInsets = (WindowInsets) obj;
        this.stableInsets = windowInsets.getStableInsetBottom();
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        this.cutoutInsets = displayCutout != null ? displayCutout.getSafeInsetBottom() : 0;
        ExecutorImpl.ExecutionToken executionToken = this.canceller;
        if (executionToken != null) {
            executionToken.run();
        }
        this.canceller = this.this$0.delayableExecutor.executeDelayed(this, 500L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        NotificationsQSContainerController notificationsQSContainerController = this.this$0;
        notificationsQSContainerController.bottomStableInsets = this.stableInsets;
        notificationsQSContainerController.bottomCutoutInsets = this.cutoutInsets;
        notificationsQSContainerController.updateBottomSpacing();
    }
}
