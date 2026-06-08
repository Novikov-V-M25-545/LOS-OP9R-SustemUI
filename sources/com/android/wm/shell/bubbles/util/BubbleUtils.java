package com.android.wm.shell.bubbles.util;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.splitscreen.SplitScreenController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BubbleUtils {

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.util.BubbleUtils$isBubbleToSplit$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function {
        public /* synthetic */ ActivityManager.RunningTaskInfo $this_isBubbleToSplit;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return Boolean.valueOf(((SplitScreenController) obj).isTaskRootOrStageRoot(this.$this_isBubbleToSplit.parentTaskId));
        }
    }

    public static WindowContainerTransaction getBubbleTransaction(WindowContainerToken windowContainerToken, boolean z, boolean z2, boolean z3) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (z3) {
            windowContainerTransaction.reparent(windowContainerToken, (WindowContainerToken) null, true);
        }
        windowContainerTransaction.setWindowingMode(windowContainerToken, z ? 6 : 0);
        windowContainerTransaction.setInterceptBackPressedOnTaskRoot(windowContainerToken, z);
        windowContainerTransaction.setTaskForceExcludedFromRecents(windowContainerToken, z);
        windowContainerTransaction.setDisablePip(windowContainerToken, z);
        windowContainerTransaction.setAlwaysOnTop(windowContainerToken, z);
        if (z && !z2) {
            return windowContainerTransaction;
        }
        windowContainerTransaction.setLaunchNextToBubble(windowContainerToken, z);
        return windowContainerTransaction;
    }

    public static final WindowContainerTransaction getExitBubbleTransaction(WindowContainerToken windowContainerToken) {
        new Rect();
        return getBubbleTransaction(windowContainerToken, false, true, false);
    }

    public static final boolean isBubbleToSplit(ActivityManager.RunningTaskInfo runningTaskInfo, Lazy lazy) {
        if (runningTaskInfo == null || !runningTaskInfo.hasParentTask()) {
            return false;
        }
        Optional optional = (Optional) lazy.get();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_isBubbleToSplit = runningTaskInfo;
        VarHandle.storeStoreFence();
        return ((Boolean) optional.map(anonymousClass1).orElse(Boolean.FALSE)).booleanValue();
    }
}
