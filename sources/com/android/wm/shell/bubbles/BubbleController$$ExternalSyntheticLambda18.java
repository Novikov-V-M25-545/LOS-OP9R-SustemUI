package com.android.wm.shell.bubbles;

import android.util.SparseArray;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda17;
import com.android.systemui.wmshell.BubblesManager;
import com.android.wm.shell.bubbles.BubbleController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda18 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda18(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((BubbleController) this.f$0).removeBubble(10, (String) this.f$1);
                break;
            case 1:
                ((BubbleStackView$$ExternalSyntheticLambda28) this.f$0).accept((Boolean) this.f$1);
                break;
            case 2:
                BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) this.f$0;
                bubblesImpl.this$0.setExpandListener((CentralSurfacesImpl$$ExternalSyntheticLambda17) this.f$1);
                break;
            case 3:
                ((BubbleController.BubblesImpl) this.f$0).this$0.mCurrentProfiles = (SparseArray) this.f$1;
                break;
            case 4:
                ((BubbleController.BubblesImpl) this.f$0).this$0.mSysuiProxy = (BubblesManager.AnonymousClass5) this.f$1;
                break;
            case 5:
                BubbleController.BubblesImpl bubblesImpl2 = (BubbleController.BubblesImpl) this.f$0;
                Bubble bubble = (Bubble) this.f$1;
                BubbleController bubbleController = bubblesImpl2.this$0;
                BubbleData bubbleData = bubbleController.mBubbleData;
                if (bubble != null) {
                    String str = bubble.mKey;
                    if (bubbleData.hasBubbleInStackWithKey(str)) {
                        bubbleData.setSelectedBubbleAndExpandStack(bubble);
                    } else if (bubbleData.hasOverflowBubbleWithKey(str)) {
                        bubbleController.promoteBubbleFromOverflow(bubble);
                    }
                    break;
                }
                break;
            default:
                BubbleController.IBubblesImpl iBubblesImpl = (BubbleController.IBubblesImpl) this.f$0;
                iBubblesImpl.mListener.register((IBubblesListener$Stub$Proxy) this.f$1);
                break;
        }
    }
}
