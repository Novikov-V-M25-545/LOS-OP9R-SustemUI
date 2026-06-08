package com.android.wm.shell.bubbles;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda11 implements ViewTreeObserver.OnDrawListener {
    public /* synthetic */ BubbleStackView f$0;

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        BubbleStackView bubbleStackView = this.f$0;
        Rect rect = (Rect) bubbleStackView.mSystemGestureExclusionRects.get(0);
        if (bubbleStackView.getBubbleCount() <= 0) {
            rect.setEmpty();
            bubbleStackView.mBubbleContainer.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
        } else {
            View childAt = bubbleStackView.mBubbleContainer.getChildAt(0);
            rect.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
            rect.offset((int) (childAt.getTranslationX() + 0.5f), (int) (childAt.getTranslationY() + 0.5f));
            bubbleStackView.mBubbleContainer.setSystemGestureExclusionRects(bubbleStackView.mSystemGestureExclusionRects);
        }
    }
}
