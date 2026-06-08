package com.android.wm.shell.bubbles;

import android.graphics.PointF;
import com.android.wm.shell.bubbles.Bubble;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleFlyoutView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleFlyoutView f$0;
    public /* synthetic */ PointF f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ BubbleFlyoutView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubbleFlyoutView bubbleFlyoutView = this.f$0;
                PointF pointF = this.f$1;
                boolean z = this.f$2;
                BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = (BubbleStackView$$ExternalSyntheticLambda0) this.f$3;
                bubbleFlyoutView.getClass();
                float height = ((bubbleFlyoutView.mBubbleSize - bubbleFlyoutView.mFlyoutTextContainer.getHeight()) / 2.0f) + pointF.y;
                bubbleFlyoutView.mFlyoutY = height;
                bubbleFlyoutView.setTranslationY(height);
                bubbleFlyoutView.updateFlyoutX(pointF.x);
                bubbleFlyoutView.updateDot(pointF, z);
                bubbleStackView$$ExternalSyntheticLambda0.run();
                break;
            default:
                BubbleFlyoutView bubbleFlyoutView2 = this.f$0;
                Bubble.FlyoutMessage flyoutMessage = (Bubble.FlyoutMessage) this.f$3;
                PointF pointF2 = this.f$1;
                boolean z2 = this.f$2;
                bubbleFlyoutView2.updateFlyoutMessage(flyoutMessage);
                BubbleFlyoutView$$ExternalSyntheticLambda2 bubbleFlyoutView$$ExternalSyntheticLambda2 = new BubbleFlyoutView$$ExternalSyntheticLambda2();
                bubbleFlyoutView$$ExternalSyntheticLambda2.f$0 = bubbleFlyoutView2;
                bubbleFlyoutView$$ExternalSyntheticLambda2.f$1 = pointF2;
                bubbleFlyoutView$$ExternalSyntheticLambda2.f$2 = z2;
                VarHandle.storeStoreFence();
                bubbleFlyoutView2.post(bubbleFlyoutView$$ExternalSyntheticLambda2);
                break;
        }
    }
}
