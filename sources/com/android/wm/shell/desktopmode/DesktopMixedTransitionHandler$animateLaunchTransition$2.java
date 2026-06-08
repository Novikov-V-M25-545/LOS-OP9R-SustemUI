package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import java.util.function.Consumer;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopMixedTransitionHandler$animateLaunchTransition$2 implements Consumer {
    public /* synthetic */ TransitionInfo.Change $closeTopTransparentFullscreenTaskChange;
    public /* synthetic */ Transitions.TransitionFinishCallback $finishCb;
    public /* synthetic */ SurfaceControl.Transaction $finishTransaction;
    public /* synthetic */ TransitionInfo $info;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SurfaceControl.Transaction $startTransaction;
    public /* synthetic */ Ref$IntRef $topTransparentAnimationCount;
    public /* synthetic */ DesktopMixedTransitionHandler this$0;

    public /* synthetic */ DesktopMixedTransitionHandler$animateLaunchTransition$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SystemModalsTransitionHandler systemModalsTransitionHandler = (SystemModalsTransitionHandler) obj;
                ActivityManager.RunningTaskInfo taskInfo = this.$closeTopTransparentFullscreenTaskChange.getTaskInfo();
                DesktopMixedTransitionHandler.logV$7("Animating system modal close: taskId=%d", taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null);
                this.$topTransparentAnimationCount.element = 1;
                this.$info.getChanges().remove(this.$closeTopTransparentFullscreenTaskChange);
                systemModalsTransitionHandler.animateSystemModal(this.$closeTopTransparentFullscreenTaskChange.getLeash(), this.$startTransaction, this.$finishTransaction, (DesktopMixedTransitionHandler$animateLaunchTransition$finishCb$1) this.$finishCb, false);
                break;
            default:
                SystemModalsTransitionHandler systemModalsTransitionHandler2 = (SystemModalsTransitionHandler) obj;
                ActivityManager.RunningTaskInfo taskInfo2 = this.$closeTopTransparentFullscreenTaskChange.getTaskInfo();
                DesktopMixedTransitionHandler.logV$7("Animating system modal close: taskId=%d", taskInfo2 != null ? Integer.valueOf(taskInfo2.taskId) : null);
                this.$topTransparentAnimationCount.element = 1;
                this.$info.getChanges().remove(this.$closeTopTransparentFullscreenTaskChange);
                systemModalsTransitionHandler2.animateSystemModal(this.$closeTopTransparentFullscreenTaskChange.getLeash(), this.$startTransaction, this.$finishTransaction, (DesktopMixedTransitionHandler$animateLaunchTransition$finishCb$1) this.$finishCb, false);
                break;
        }
    }
}
