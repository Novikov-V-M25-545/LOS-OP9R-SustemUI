package com.android.wm.shell.bubbles.animation;

import android.view.View;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BadgedImageView;
import com.android.wm.shell.bubbles.BubbleStackView$$ExternalSyntheticLambda3;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackAnimationController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ StackAnimationController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StackAnimationController stackAnimationController = (StackAnimationController) this.f$0;
                List list = (List) this.f$1;
                stackAnimationController.getClass();
                int i = 0;
                while (i < list.size()) {
                    View view = (View) list.get(i);
                    if (view != null) {
                        view.setZ(i < 2 ? (stackAnimationController.mMaxBubbles * stackAnimationController.mElevation) - i : 0.0f);
                        BadgedImageView badgedImageView = (BadgedImageView) view;
                        if (i == 0) {
                            badgedImageView.showDotAndBadge(!stackAnimationController.isStackOnLeftSide());
                        } else {
                            badgedImageView.hideDotAndBadge(!stackAnimationController.isStackOnLeftSide());
                        }
                    }
                    i++;
                }
                break;
            default:
                View view2 = (View) this.f$0;
                BubbleStackView$$ExternalSyntheticLambda3 bubbleStackView$$ExternalSyntheticLambda3 = (BubbleStackView$$ExternalSyntheticLambda3) this.f$1;
                view2.setTag(R.id.reorder_animator_tag, null);
                bubbleStackView$$ExternalSyntheticLambda3.run();
                break;
        }
    }
}
