package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SystemStatusAnimationSchedulerImpl this$0;

    public /* synthetic */ SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationEnd$1(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                StateFlowImpl stateFlowImpl = this.this$0._animationState;
                SystemEventAnimationState systemEventAnimationState = SystemEventAnimationState.RunningChipAnim;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, systemEventAnimationState);
                break;
            default:
                SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = this.this$0;
                StateFlowImpl stateFlowImpl2 = systemStatusAnimationSchedulerImpl._animationState;
                SystemEventAnimationState systemEventAnimationState2 = systemStatusAnimationSchedulerImpl.hasPersistentDot ? SystemEventAnimationState.ShowingPersistentDot : systemStatusAnimationSchedulerImpl.scheduledEvent.getValue() != null ? SystemEventAnimationState.AnimationQueued : SystemEventAnimationState.Idle;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, systemEventAnimationState2);
                ((StatusBarWindowControllerImpl) ((StatusBarWindowController) systemStatusAnimationSchedulerImpl.statusBarWindowControllerStore.getDefaultDisplay())).setForceStatusBarVisible("SystemStatusAnimSchedule#runChipDisappearAnimation", false);
                break;
        }
    }
}
