package com.android.wm.shell.bubbles;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Rect;
import android.os.Binder;
import android.view.View;
import android.view.ViewGroup;
import android.window.WindowContainerToken;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewTaskController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleTaskViewListener implements TaskView.Listener {
    public Bubble mBubble;
    public final Callback mCallback;
    public final Context mContext;
    public final BubbleExpandedViewManager mExpandedViewManager;
    public final View mParentView;
    public PendingIntent mPendingIntent;
    public int mTaskId;
    public TaskView mTaskView;
    public boolean mInitialized = false;
    public boolean mDestroyed = false;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onBackPressed();

        void onContentVisibilityChanged(boolean z);

        void onTaskCreated();
    }

    public BubbleTaskViewListener(Context context, BubbleTaskView bubbleTaskView, View view, BubbleExpandedViewManager bubbleExpandedViewManager, Callback callback) {
        this.mTaskId = -1;
        this.mContext = context;
        this.mTaskView = bubbleTaskView.taskView;
        this.mParentView = view;
        this.mExpandedViewManager = bubbleExpandedViewManager;
        this.mCallback = callback;
        bubbleTaskView.delegateListener = this;
        if (bubbleTaskView.isCreated) {
            this.mTaskId = bubbleTaskView.taskId;
            callback.onTaskCreated();
        }
    }

    public final String getBubbleKey() {
        Bubble bubble = this.mBubble;
        return bubble != null ? bubble.mKey : "";
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onBackPressedOnTaskRoot(int i) {
        if (this.mTaskId == i && ((BubbleExpandedViewManager$Companion$fromBubbleController$1) this.mExpandedViewManager).$controller.mBubbleData.mExpanded) {
            this.mCallback.onBackPressed();
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onInitialized() {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            boolean z = this.mDestroyed;
            boolean z2 = this.mInitialized;
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 668755647009536824L, 15, Boolean.valueOf(z), Boolean.valueOf(z2), String.valueOf(getBubbleKey()));
        }
        if (this.mDestroyed || this.mInitialized) {
            return;
        }
        ActivityOptions activityOptionsMakeCustomAnimation = ActivityOptions.makeCustomAnimation(this.mContext, 0, 0);
        Rect rect = new Rect();
        this.mTaskView.getBoundsOnScreen(rect);
        View view = this.mParentView;
        BubbleTaskViewListener$$ExternalSyntheticLambda0 bubbleTaskViewListener$$ExternalSyntheticLambda0 = new BubbleTaskViewListener$$ExternalSyntheticLambda0();
        bubbleTaskViewListener$$ExternalSyntheticLambda0.f$0 = this;
        bubbleTaskViewListener$$ExternalSyntheticLambda0.f$1 = activityOptionsMakeCustomAnimation;
        bubbleTaskViewListener$$ExternalSyntheticLambda0.f$2 = rect;
        VarHandle.storeStoreFence();
        view.post(bubbleTaskViewListener$$ExternalSyntheticLambda0);
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onReleased() {
        this.mDestroyed = true;
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onSurfaceAlreadyCreated() {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 5681098428108452336L, 0, String.valueOf(getBubbleKey()));
        }
        BubbleTransitions.BubbleTransition bubbleTransition = this.mBubble.mPreparingTransition;
        if (bubbleTransition != null) {
            bubbleTransition.surfaceCreated();
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onTaskCreated(int i, ComponentName componentName) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -7720174569596046123L, 1, Long.valueOf(i), String.valueOf(getBubbleKey()));
        }
        this.mTaskId = i;
        Bubble bubble = this.mBubble;
        if (bubble != null && bubble.mType == Bubble.BubbleType.TYPE_NOTE) {
            BubbleExpandedViewManager bubbleExpandedViewManager = this.mExpandedViewManager;
            String str = bubble.mKey;
            BubbleController.BubblesImpl.CachedState cachedState = ((BubbleExpandedViewManager$Companion$fromBubbleController$1) bubbleExpandedViewManager).$controller.mImpl.mCachedState;
            synchronized (cachedState) {
                cachedState.mNoteBubbleTaskIds.put(str, Integer.valueOf(i));
            }
        }
        TaskViewTaskController taskViewTaskController = this.mTaskView.mTaskViewTaskController;
        Bubble bubble2 = this.mBubble;
        boolean z = bubble2 != null && (bubble2.isApp() || this.mBubble.isShortcut());
        this.mTaskView.getBoundsOnScreen(new Rect());
        WindowContainerToken windowContainerToken = taskViewTaskController.mTaskToken;
        BubbleController bubbleController = ((BubbleExpandedViewManager$Companion$fromBubbleController$1) this.mExpandedViewManager).$controller;
        taskViewTaskController.mTaskOrganizer.applyTransaction(BubbleUtils.getBubbleTransaction(windowContainerToken, true, z, false));
        this.mCallback.onTaskCreated();
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onTaskRemovalStarted(int i) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -4366049516418813198L, 1, Long.valueOf(i), String.valueOf(getBubbleKey()));
        }
        Bubble bubble = this.mBubble;
        BubbleExpandedViewManager bubbleExpandedViewManager = this.mExpandedViewManager;
        if (bubble != null) {
            ((BubbleExpandedViewManager$Companion$fromBubbleController$1) bubbleExpandedViewManager).$controller.removeBubble(3, bubble.mKey);
        }
        TaskView taskView = this.mTaskView;
        if (taskView != null) {
            TaskViewTaskController taskViewTaskController = taskView.mTaskViewTaskController;
            ActivityManager.RunningTaskInfo runningTaskInfo = taskViewTaskController.mTaskInfo;
            if (runningTaskInfo != null && runningTaskInfo.isRunning && ((BubbleExpandedViewManager$Companion$fromBubbleController$1) bubbleExpandedViewManager).$controller.shouldBeAppBubble(runningTaskInfo)) {
                WindowContainerToken windowContainerToken = runningTaskInfo.token;
                Binder binder = this.mTaskView.mTaskViewTaskController.mCaptionInsetsOwner;
                taskViewTaskController.mTaskOrganizer.applyTransaction(BubbleUtils.getExitBubbleTransaction(windowContainerToken));
            }
            this.mTaskView.release();
            ((ViewGroup) this.mParentView).removeView(this.mTaskView);
            this.mTaskView = null;
        }
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onTaskVisibilityChanged(int i, boolean z) {
        this.mCallback.onContentVisibilityChanged(z);
    }

    public final boolean setBubble(Bubble bubble) {
        Bubble bubble2 = this.mBubble;
        boolean z = true;
        if (bubble2 != null) {
            if (((bubble2 == null || this.mPendingIntent == null) ? false : true) == (bubble.mPendingIntent != null)) {
                z = false;
            }
        }
        this.mBubble = bubble;
        if (z) {
            this.mPendingIntent = bubble.mPendingIntent;
        }
        return z;
    }
}
