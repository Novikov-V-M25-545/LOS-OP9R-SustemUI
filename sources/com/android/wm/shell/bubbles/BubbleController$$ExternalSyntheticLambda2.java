package com.android.wm.shell.bubbles;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((Bubble) obj).cleanupViews(false);
                break;
            case 1:
                BubbleViewProvider bubbleViewProvider = ((BubbleController) obj).mBubbleData.mSelectedBubble;
                break;
            case 2:
                ((BubbleController) obj).getClass();
                break;
            case 3:
                ((BubbleController) obj).getClass();
                break;
            case 4:
                ((BubbleController) obj).removeAllBubbles(1);
                break;
            case 5:
                ((BubbleController) obj).getClass();
                break;
            default:
                ((BubbleController) obj).unregisterBubbleStateListener();
                break;
        }
    }
}
