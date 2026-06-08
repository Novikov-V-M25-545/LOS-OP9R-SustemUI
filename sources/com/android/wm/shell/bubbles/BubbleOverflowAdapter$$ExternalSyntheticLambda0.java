package com.android.wm.shell.bubbles;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleOverflowAdapter$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ BubbleOverflowAdapter f$0;
    public /* synthetic */ Bubble f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        BubbleOverflowAdapter bubbleOverflowAdapter = this.f$0;
        Bubble bubble = this.f$1;
        bubbleOverflowAdapter.mBubbles.remove(bubble);
        bubbleOverflowAdapter.notifyDataSetChanged();
        bubbleOverflowAdapter.mPromoteBubbleFromOverflow.accept(bubble);
    }
}
