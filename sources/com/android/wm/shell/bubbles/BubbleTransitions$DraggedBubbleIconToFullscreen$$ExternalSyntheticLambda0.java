package com.android.wm.shell.bubbles;

import android.os.IBinder;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.DefaultMixedTransition$$ExternalSyntheticLambda4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0 implements BubbleViewInfoTask.Callback, TaskViewTransitions.ExternalTransition {
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // com.android.wm.shell.bubbles.BubbleViewInfoTask.Callback
    public void onBubbleViewsReady(Bubble bubble) {
        BubbleTransitions.LaunchNewTaskBubbleForExistingTransition launchNewTaskBubbleForExistingTransition = (BubbleTransitions.LaunchNewTaskBubbleForExistingTransition) this.f$0;
        DefaultMixedTransition$$ExternalSyntheticLambda4 defaultMixedTransition$$ExternalSyntheticLambda4 = (DefaultMixedTransition$$ExternalSyntheticLambda4) this.f$1;
        launchNewTaskBubbleForExistingTransition.onInflated(bubble);
        defaultMixedTransition$$ExternalSyntheticLambda4.accept(launchNewTaskBubbleForExistingTransition);
    }

    @Override // com.android.wm.shell.taskview.TaskViewTransitions.ExternalTransition
    public IBinder start() {
        BubbleTransitions.DraggedBubbleIconToFullscreen draggedBubbleIconToFullscreen = (BubbleTransitions.DraggedBubbleIconToFullscreen) this.f$0;
        IBinder iBinderStartTransition = BubbleTransitions.this.mTransitions.startTransition(3, (WindowContainerTransaction) this.f$1, draggedBubbleIconToFullscreen);
        draggedBubbleIconToFullscreen.mTransition = iBinderStartTransition;
        return iBinderStartTransition;
    }
}
