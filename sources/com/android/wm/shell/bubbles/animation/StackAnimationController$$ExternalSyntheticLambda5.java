package com.android.wm.shell.bubbles.animation;

import android.view.View;
import com.android.wm.shell.bubbles.BubbleStackView$$ExternalSyntheticLambda3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackAnimationController$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ StackAnimationController f$0;
    public /* synthetic */ StackAnimationController$$ExternalSyntheticLambda2 f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda3 f$3;

    @Override // java.lang.Runnable
    public final void run() {
        StackAnimationController stackAnimationController = this.f$0;
        StackAnimationController$$ExternalSyntheticLambda2 stackAnimationController$$ExternalSyntheticLambda2 = this.f$1;
        View view = this.f$2;
        BubbleStackView$$ExternalSyntheticLambda3 bubbleStackView$$ExternalSyntheticLambda3 = this.f$3;
        stackAnimationController.getClass();
        stackAnimationController$$ExternalSyntheticLambda2.run();
        stackAnimationController.moveToFinalIndex(view, 0, bubbleStackView$$ExternalSyntheticLambda3);
    }
}
