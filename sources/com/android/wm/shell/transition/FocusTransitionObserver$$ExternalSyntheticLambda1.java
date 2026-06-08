package com.android.wm.shell.transition;

import android.app.ActivityManager;
import android.util.IndentingPrintWriter;
import com.android.wm.shell.shared.FocusTransitionListener;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FocusTransitionObserver$$ExternalSyntheticLambda1 implements BiConsumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FocusTransitionObserver f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i = this.$r8$classId;
        FocusTransitionObserver focusTransitionObserver = this.f$0;
        switch (i) {
            case 0:
                focusTransitionObserver.getClass();
                IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter((PrintWriter) obj, "    ", (String) obj2);
                indentingPrintWriter.println("FocusTransitionObserver:");
                indentingPrintWriter.increaseIndent();
                indentingPrintWriter.printf("currentFocusedDisplayId=%d\n", new Object[]{Integer.valueOf(focusTransitionObserver.mFocusedDisplayId)});
                indentingPrintWriter.println("currentFocusedTaskOnDisplay:");
                indentingPrintWriter.increaseIndent();
                for (int i2 = 0; i2 < focusTransitionObserver.mFocusedTaskOnDisplay.size(); i2++) {
                    indentingPrintWriter.printf("Display #%d: taskId=%d topActivity=%s\n", new Object[]{Integer.valueOf(focusTransitionObserver.mFocusedTaskOnDisplay.keyAt(i2)), Integer.valueOf(((ActivityManager.RunningTaskInfo) focusTransitionObserver.mFocusedTaskOnDisplay.valueAt(i2)).taskId), ((ActivityManager.RunningTaskInfo) focusTransitionObserver.mFocusedTaskOnDisplay.valueAt(i2)).topActivity});
                }
                break;
            default:
                focusTransitionObserver.getClass();
                FocusTransitionObserver$$ExternalSyntheticLambda2 focusTransitionObserver$$ExternalSyntheticLambda2 = new FocusTransitionObserver$$ExternalSyntheticLambda2(1);
                focusTransitionObserver$$ExternalSyntheticLambda2.f$0 = focusTransitionObserver;
                focusTransitionObserver$$ExternalSyntheticLambda2.f$1 = (FocusTransitionListener) obj;
                VarHandle.storeStoreFence();
                ((Executor) obj2).execute(focusTransitionObserver$$ExternalSyntheticLambda2);
                break;
        }
    }
}
