package com.android.wm.shell.bubbles;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleOverflowContainerView$$ExternalSyntheticLambda0 implements View.OnKeyListener {
    public /* synthetic */ BubbleOverflowContainerView f$0;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        BubbleOverflowContainerView bubbleOverflowContainerView = this.f$0;
        int i2 = BubbleOverflowContainerView.$r8$clinit;
        if (keyEvent.getAction() != 1 || keyEvent.getKeyCode() != 4) {
            return false;
        }
        ((BubbleExpandedViewManager$Companion$fromBubbleController$1) bubbleOverflowContainerView.mExpandedViewManager).$controller.collapseStack();
        return true;
    }
}
