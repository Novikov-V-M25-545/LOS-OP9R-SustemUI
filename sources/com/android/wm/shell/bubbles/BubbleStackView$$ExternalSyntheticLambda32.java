package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleStackView;
import com.android.wm.shell.bubbles.logging.BubbleSessionTracker$SessionEvent;
import com.android.wm.shell.bubbles.logging.BubbleSessionTrackerImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda32 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ BubbleViewProvider f$1;
    public /* synthetic */ BubbleViewProvider f$2;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda32(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                BubbleStackView bubbleStackView = this.f$0;
                BubbleViewProvider bubbleViewProvider = this.f$1;
                BubbleViewProvider bubbleViewProvider2 = this.f$2;
                bubbleStackView.mExpandedViewContainer.setAlpha(0.0f);
                BubbleStackView.AnonymousClass1 anonymousClass1 = bubbleStackView.mSurfaceSynchronizer;
                BubbleStackView$$ExternalSyntheticLambda32 bubbleStackView$$ExternalSyntheticLambda32 = new BubbleStackView$$ExternalSyntheticLambda32(i);
                bubbleStackView$$ExternalSyntheticLambda32.f$0 = bubbleStackView;
                bubbleStackView$$ExternalSyntheticLambda32.f$1 = bubbleViewProvider;
                bubbleStackView$$ExternalSyntheticLambda32.f$2 = bubbleViewProvider2;
                VarHandle.storeStoreFence();
                anonymousClass1.getClass();
                BubbleStackView.AnonymousClass1.syncSurfaceAndRun(bubbleStackView$$ExternalSyntheticLambda32);
                break;
            default:
                BubbleStackView bubbleStackView2 = this.f$0;
                BubbleViewProvider bubbleViewProvider3 = this.f$1;
                BubbleViewProvider bubbleViewProvider4 = this.f$2;
                if (bubbleViewProvider3 != null) {
                    bubbleViewProvider3.setTaskViewVisibility();
                }
                bubbleStackView2.updateExpandedBubble();
                bubbleStackView2.requestUpdate();
                bubbleStackView2.logBubbleEvent(bubbleViewProvider3, 4);
                bubbleStackView2.logBubbleEvent(bubbleViewProvider4, 3);
                bubbleStackView2.mSessionTracker.log(new BubbleSessionTracker$SessionEvent.SwitchedBubble(BubbleSessionTrackerImpl.getBubblePackageForLogging(bubbleViewProvider4), false));
                BubbleController$$ExternalSyntheticLambda3 bubbleController$$ExternalSyntheticLambda3 = bubbleStackView2.mExpandListener;
                if (bubbleController$$ExternalSyntheticLambda3 != null && bubbleViewProvider3 != null) {
                    bubbleController$$ExternalSyntheticLambda3.onBubbleExpandChanged(bubbleViewProvider3.getKey(), false);
                }
                BubbleController$$ExternalSyntheticLambda3 bubbleController$$ExternalSyntheticLambda32 = bubbleStackView2.mExpandListener;
                if (bubbleController$$ExternalSyntheticLambda32 != null && bubbleViewProvider4 != null) {
                    bubbleController$$ExternalSyntheticLambda32.onBubbleExpandChanged(bubbleViewProvider4.getKey(), true);
                    break;
                }
                break;
        }
    }
}
