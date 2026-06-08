package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleController.BubblesImpl f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ BubbleController$BubblesImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubbleController.BubblesImpl bubblesImpl = this.f$0;
                boolean z = this.f$1;
                BubbleController bubbleController = bubblesImpl.this$0;
                BubbleStackView bubbleStackView = bubbleController.mStackView;
                if (bubbleStackView != null && bubbleStackView.mIsExpanded) {
                    BubbleLog.d$default(4, "BubbleController.onNotificationPanelExpandedChanged() expanded=%b", new Object[]{Boolean.valueOf(z)});
                    if (!z) {
                        bubbleController.mStackView.startMonitoringSwipeUpGesture();
                    } else {
                        bubbleController.mStackView.stopMonitoringSwipeUpGesture();
                    }
                    break;
                }
                break;
            case 1:
                BubbleController.BubblesImpl bubblesImpl2 = this.f$0;
                boolean z2 = this.f$1;
                BubbleController bubbleController2 = bubblesImpl2.this$0;
                BubbleData bubbleData = bubbleController2.mBubbleData;
                if (bubbleController2.mStackView != null) {
                    Boolean bool = (Boolean) ((Optional) bubbleController2.mSplitScreenController.get()).map(new BubbleController$$ExternalSyntheticLambda21(1)).orElse(Boolean.FALSE);
                    boolean zBooleanValue = bool.booleanValue();
                    BubbleStackView bubbleStackView2 = bubbleController2.mStackView;
                    boolean z3 = (z2 || bubbleData.mExpanded || zBooleanValue) ? false : true;
                    bubbleStackView2.mTemporarilyInvisible = z3;
                    bubbleStackView2.updateTemporarilyInvisibleAnimation(z3);
                    BubbleLog.d$default(4, "BubbleController.onStatusBarVisibilityChanged() visible=%b stackExpanded=%b isSplitStatusBarImmersive=%b", new Object[]{Boolean.valueOf(z2), Boolean.valueOf(bubbleData.mExpanded), bool});
                }
                break;
            case 2:
                BubbleController.BubblesImpl bubblesImpl3 = this.f$0;
                boolean z4 = this.f$1;
                BubbleStackView bubbleStackView3 = bubblesImpl3.this$0.mStackView;
                if (bubbleStackView3 != null) {
                    bubbleStackView3.mSensitiveNotificationProtectionActive = z4;
                    BubbleLog.d$default(4, "BubbleController.onSensitiveNotificationProtectionStateChanged() active=%b", new Object[]{Boolean.valueOf(z4)});
                }
                break;
            default:
                this.f$0.this$0.onStatusBarStateChanged(this.f$1);
                break;
        }
    }
}
