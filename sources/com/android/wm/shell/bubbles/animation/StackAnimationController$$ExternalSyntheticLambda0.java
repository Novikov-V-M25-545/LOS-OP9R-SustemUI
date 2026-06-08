package com.android.wm.shell.bubbles.animation;

import android.view.View;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.animation.StackAnimationController;
import com.android.wm.shell.common.FloatingContentCoordinator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackAnimationController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StackAnimationController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                StackAnimationController stackAnimationController = (StackAnimationController) obj;
                stackAnimationController.setStackPosition(stackAnimationController.mPositioner.getRestingPosition());
                stackAnimationController.mStackMovedToStartPosition = true;
                stackAnimationController.mLayout.setVisibility(0);
                if (stackAnimationController.mLayout.getChildCount() > 0) {
                    FloatingContentCoordinator floatingContentCoordinator = stackAnimationController.mFloatingContentCoordinator;
                    StackAnimationController.AnonymousClass1 anonymousClass1 = stackAnimationController.mStackFloatingContent;
                    floatingContentCoordinator.updateContentBounds();
                    floatingContentCoordinator.allContentBounds.put(anonymousClass1, anonymousClass1.getFloatingBoundsOnScreen());
                    floatingContentCoordinator.maybeMoveConflictingContent(anonymousClass1);
                    stackAnimationController.animateInBubble(stackAnimationController.mLayout.getChildAt(0), 0);
                }
                break;
            default:
                ((View) obj).setTag(R.id.reorder_animator_tag, null);
                break;
        }
    }
}
