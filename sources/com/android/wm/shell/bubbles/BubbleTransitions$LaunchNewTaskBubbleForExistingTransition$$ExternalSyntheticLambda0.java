package com.android.wm.shell.bubbles;

import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.taskview.TaskViewRepository;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleTransitions.LaunchNewTaskBubbleForExistingTransition f$0;

    public /* synthetic */ BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        BubbleTransitions.LaunchNewTaskBubbleForExistingTransition launchNewTaskBubbleForExistingTransition = this.f$0;
        switch (i) {
            case 0:
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -3079810389919515347L, 0, null);
                }
                launchNewTaskBubbleForExistingTransition.mFinishCb.onTransitionFinished(launchNewTaskBubbleForExistingTransition.mFinishWct);
                launchNewTaskBubbleForExistingTransition.mFinishCb = null;
                launchNewTaskBubbleForExistingTransition.mBubble.setPreparingTransition(null);
                break;
            default:
                BubbleTransitions.TransitionProgress transitionProgress = launchNewTaskBubbleForExistingTransition.mTransitionProgress;
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7872451114259988228L, 12, String.valueOf(launchNewTaskBubbleForExistingTransition.mTaskLeash), Boolean.valueOf(transitionProgress.isReadyToAnimate()));
                }
                TaskViewRepository.TaskViewState taskViewStateByTaskView = launchNewTaskBubbleForExistingTransition.this$0.mRepository.byTaskView(launchNewTaskBubbleForExistingTransition.mBubble.mBubbleTaskView.taskView.mTaskViewTaskController);
                if (taskViewStateByTaskView != null) {
                    taskViewStateByTaskView.mVisible = true;
                    if (transitionProgress.isReadyToAnimate()) {
                        launchNewTaskBubbleForExistingTransition.playAnimation();
                    }
                    break;
                }
                break;
        }
    }
}
