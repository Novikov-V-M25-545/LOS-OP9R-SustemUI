package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$IBubblesImpl$$ExternalSyntheticLambda14 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ BubbleController$IBubblesImpl$$ExternalSyntheticLambda14(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                BubbleController.IBubblesImpl iBubblesImpl = (BubbleController.IBubblesImpl) this.f$0;
                int i = this.f$1;
                BubbleController bubbleController = BubbleController.this;
                BubblePositioner bubblePositioner = bubbleController.mBubblePositioner;
                bubblePositioner.mBubbleBarTopOnScreen = bubblePositioner.mScreenRect.bottom - i;
                BubbleViewProvider bubbleViewProvider = bubbleController.mBubbleData.mSelectedBubble;
                if (bubbleViewProvider instanceof Bubble ? ((Bubble) bubbleViewProvider).isConvertingToBar() : false) {
                    ((Bubble) BubbleController.this.mBubbleData.mSelectedBubble).mPreparingTransition.continueConvert();
                }
                break;
            case 1:
                BubbleBarLocation bubbleBarLocation = (BubbleBarLocation) this.f$0;
                int i2 = this.f$1;
                BubbleController bubbleController2 = (BubbleController) obj;
                BubblePositioner bubblePositioner2 = bubbleController2.mBubblePositioner;
                bubblePositioner2.mBubbleBarLocation = bubbleBarLocation;
                bubblePositioner2.mBubbleBarTopOnScreen = bubblePositioner2.mScreenRect.bottom - i2;
                if (bubbleController2.mBubbleData.mSelectedBubble != null) {
                    bubbleController2.showExpandedViewForBubbleBar();
                }
                break;
            default:
                ((BubbleController) obj).expandStackAndSelectBubbleFromLauncher((String) this.f$0, this.f$1);
                break;
        }
    }
}
