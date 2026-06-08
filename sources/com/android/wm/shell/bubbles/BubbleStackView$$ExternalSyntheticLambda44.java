package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda44 implements Runnable {
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ float f$2;

    @Override // java.lang.Runnable
    public final void run() {
        BubbleStackView bubbleStackView = this.f$0;
        boolean z = this.f$1;
        float f = this.f$2;
        bubbleStackView.mExpandedViewAlphaAnimator.start();
        PhysicsAnimator.Companion.getInstance(bubbleStackView.mExpandedViewContainerMatrix).cancel();
        PhysicsAnimator companion = PhysicsAnimator.Companion.getInstance(bubbleStackView.mExpandedViewContainerMatrix);
        companion.spring(AnimatableScaleMatrix.SCALE_X, 499.99997f, 0.0f, bubbleStackView.mScaleInSpringConfig);
        companion.spring(AnimatableScaleMatrix.SCALE_Y, 499.99997f, 0.0f, bubbleStackView.mScaleInSpringConfig);
        BubbleStackView$$ExternalSyntheticLambda50 bubbleStackView$$ExternalSyntheticLambda50 = new BubbleStackView$$ExternalSyntheticLambda50();
        bubbleStackView$$ExternalSyntheticLambda50.f$0 = bubbleStackView;
        bubbleStackView$$ExternalSyntheticLambda50.f$1 = z;
        bubbleStackView$$ExternalSyntheticLambda50.f$2 = f;
        VarHandle.storeStoreFence();
        companion.updateListeners.add(bubbleStackView$$ExternalSyntheticLambda50);
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(16);
        bubbleStackView$$ExternalSyntheticLambda0.f$0 = bubbleStackView;
        VarHandle.storeStoreFence();
        companion.withEndActions(bubbleStackView$$ExternalSyntheticLambda0);
        BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda02 = new BubbleStackView$$ExternalSyntheticLambda0(17);
        bubbleStackView$$ExternalSyntheticLambda02.f$0 = bubbleStackView;
        VarHandle.storeStoreFence();
        companion.withEndOrCancelActions(bubbleStackView$$ExternalSyntheticLambda02);
        companion.start();
    }
}
