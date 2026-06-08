package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleStackView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda56 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda56(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((BubbleStackView$$ExternalSyntheticLambda1) obj).accept(Boolean.TRUE);
                break;
            default:
                BubbleStackView bubbleStackView = ((BubbleStackView.AnonymousClass4) obj).this$0;
                bubbleStackView.mBubbleData.dismissAll(1);
                BubbleStackView.m2608$$Nest$mresetDismissAnimator(bubbleStackView);
                break;
        }
    }
}
