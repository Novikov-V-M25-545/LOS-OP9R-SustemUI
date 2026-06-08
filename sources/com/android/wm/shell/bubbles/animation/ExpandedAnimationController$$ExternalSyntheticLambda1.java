package com.android.wm.shell.bubbles.animation;

import com.android.wm.shell.bubbles.BubbleStackView$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandedAnimationController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandedAnimationController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ExpandedAnimationController expandedAnimationController = this.f$0;
                expandedAnimationController.mAnimatingExpand = false;
                Runnable runnable = expandedAnimationController.mAfterExpand;
                if (runnable != null) {
                    runnable.run();
                }
                expandedAnimationController.mAfterExpand = null;
                expandedAnimationController.updateBubblePositions();
                break;
            case 1:
                ExpandedAnimationController expandedAnimationController2 = this.f$0;
                expandedAnimationController2.mAnimatingCollapse = false;
                BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = expandedAnimationController2.mAfterCollapse;
                if (bubbleStackView$$ExternalSyntheticLambda0 != null) {
                    bubbleStackView$$ExternalSyntheticLambda0.run();
                }
                expandedAnimationController2.mAfterCollapse = null;
                expandedAnimationController2.mFadeBubblesDuringCollapse = false;
                break;
        }
    }

    private final void run$com$android$wm$shell$bubbles$animation$ExpandedAnimationController$$ExternalSyntheticLambda4() {
    }
}
