package com.android.wm.shell.bubbles.bar;

import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleBarMenuViewController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleBarMenuViewController f$0;

    public /* synthetic */ BubbleBarMenuViewController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        BubbleBarMenuViewController bubbleBarMenuViewController = this.f$0;
        switch (i) {
            case 0:
                BubbleBarHandleView bubbleBarHandleView = bubbleBarMenuViewController.mHandleView;
                float f = bubbleBarHandleView.mHandleWidth;
                float f2 = bubbleBarHandleView.mHandleHeight;
                int i2 = bubbleBarHandleView.mHandleColor;
                bubbleBarHandleView.mCurrentHandleHeight = f2;
                bubbleBarHandleView.mCurrentHandleWidth = f;
                bubbleBarHandleView.mHandlePaint.setColor(i2);
                bubbleBarHandleView.invalidate();
                bubbleBarHandleView.setTranslationY(0.0f);
                bubbleBarMenuViewController.mMenuView.setVisibility(8);
                bubbleBarMenuViewController.mScrimView.setVisibility(8);
                bubbleBarHandleView.setVisibility(0);
                BubbleBarExpandedView.AnonymousClass4 anonymousClass4 = bubbleBarMenuViewController.mListener;
                if (anonymousClass4 != null) {
                    anonymousClass4.onMenuVisibilityChanged(false);
                }
                break;
            case 1:
                bubbleBarMenuViewController.mMenuView.setVisibility(0);
                bubbleBarMenuViewController.mScrimView.setVisibility(0);
                BubbleBarExpandedView.AnonymousClass4 anonymousClass42 = bubbleBarMenuViewController.mListener;
                if (anonymousClass42 != null) {
                    anonymousClass42.onMenuVisibilityChanged(true);
                }
                BubbleBarMenuViewController$$ExternalSyntheticLambda3 bubbleBarMenuViewController$$ExternalSyntheticLambda3 = new BubbleBarMenuViewController$$ExternalSyntheticLambda3(2);
                bubbleBarMenuViewController$$ExternalSyntheticLambda3.f$0 = bubbleBarMenuViewController;
                VarHandle.storeStoreFence();
                bubbleBarMenuViewController.animateTransition(bubbleBarMenuViewController$$ExternalSyntheticLambda3, true);
                break;
            case 2:
                bubbleBarMenuViewController.mMenuView.getChildAt(0).requestAccessibilityFocus();
                break;
            default:
                bubbleBarMenuViewController.hideMenu(true);
                break;
        }
    }
}
