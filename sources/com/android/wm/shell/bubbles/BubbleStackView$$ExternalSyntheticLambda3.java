package com.android.wm.shell.bubbles;

import android.graphics.PointF;
import android.view.View;
import com.android.wm.shell.bubbles.BubbleStackView;
import com.android.wm.shell.bubbles.animation.ExpandedAnimationController;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubbleStackView bubbleStackView = (BubbleStackView) this.f$0;
                List list = (List) this.f$1;
                for (int i = 0; i < list.size(); i++) {
                    bubbleStackView.mBubbleContainer.reorderView(((Bubble) list.get(i)).mIconView, i);
                }
                break;
            case 1:
                BubbleStackView bubbleStackView2 = (BubbleStackView) this.f$0;
                PointF pointF = (PointF) this.f$1;
                ExpandedAnimationController expandedAnimationController = bubbleStackView2.mExpandedAnimationController;
                boolean z = bubbleStackView2.mRemovingLastBubbleWhileExpanded;
                BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(18);
                bubbleStackView$$ExternalSyntheticLambda0.f$0 = bubbleStackView2;
                VarHandle.storeStoreFence();
                expandedAnimationController.mAnimatingExpand = false;
                expandedAnimationController.mPreparingToCollapse = false;
                expandedAnimationController.mAnimatingCollapse = true;
                expandedAnimationController.mAfterCollapse = bubbleStackView$$ExternalSyntheticLambda0;
                expandedAnimationController.mCollapsePoint = pointF;
                expandedAnimationController.mFadeBubblesDuringCollapse = z;
                expandedAnimationController.startOrUpdatePathAnimation(false);
                break;
            default:
                BubbleStackView.AnonymousClass4 anonymousClass4 = (BubbleStackView.AnonymousClass4) this.f$0;
                View view = (View) this.f$1;
                BubbleStackView bubbleStackView3 = anonymousClass4.this$0;
                List list2 = bubbleStackView3.mBubbleData.mBubbles;
                BubbleData$$ExternalSyntheticLambda7 bubbleData$$ExternalSyntheticLambda7 = new BubbleData$$ExternalSyntheticLambda7(2);
                bubbleData$$ExternalSyntheticLambda7.f$0 = view;
                VarHandle.storeStoreFence();
                bubbleStackView3.dismissBubbleIfExists(BubbleData.getBubbleWithPredicate(list2, bubbleData$$ExternalSyntheticLambda7));
                break;
        }
    }
}
