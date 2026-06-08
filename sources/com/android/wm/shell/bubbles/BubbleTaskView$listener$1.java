package com.android.wm.shell.bubbles;

import android.content.ComponentName;
import com.android.wm.shell.taskview.TaskView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleTaskView$listener$1 implements TaskView.Listener {
    public /* synthetic */ BubbleTaskView this$0;

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onBackPressedOnTaskRoot(int i) {
        BubbleTaskViewListener bubbleTaskViewListener = this.this$0.delegateListener;
        if (bubbleTaskViewListener != null) {
            bubbleTaskViewListener.onBackPressedOnTaskRoot(i);
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onInitialized() {
        BubbleTaskViewListener bubbleTaskViewListener = this.this$0.delegateListener;
        if (bubbleTaskViewListener != null) {
            bubbleTaskViewListener.onInitialized();
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onReleased() {
        BubbleTaskViewListener bubbleTaskViewListener = this.this$0.delegateListener;
        if (bubbleTaskViewListener != null) {
            bubbleTaskViewListener.mDestroyed = true;
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onSurfaceAlreadyCreated() {
        BubbleTaskViewListener bubbleTaskViewListener = this.this$0.delegateListener;
        if (bubbleTaskViewListener != null) {
            bubbleTaskViewListener.onSurfaceAlreadyCreated();
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onTaskCreated(int i, ComponentName componentName) {
        BubbleTaskView bubbleTaskView = this.this$0;
        BubbleTaskViewListener bubbleTaskViewListener = bubbleTaskView.delegateListener;
        if (bubbleTaskViewListener != null) {
            bubbleTaskViewListener.onTaskCreated(i, componentName);
        }
        bubbleTaskView.taskId = i;
        bubbleTaskView.isCreated = true;
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onTaskRemovalStarted(int i) {
        BubbleTaskViewListener bubbleTaskViewListener = this.this$0.delegateListener;
        if (bubbleTaskViewListener != null) {
            bubbleTaskViewListener.onTaskRemovalStarted(i);
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onTaskVisibilityChanged(int i, boolean z) {
        BubbleTaskViewListener bubbleTaskViewListener = this.this$0.delegateListener;
        if (bubbleTaskViewListener != null) {
            bubbleTaskViewListener.onTaskVisibilityChanged(i, z);
        }
    }
}
