package com.android.wm.shell.bubbles;

import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleData$$ExternalSyntheticLambda9 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BubbleData$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                BubbleData bubbleData = (BubbleData) obj2;
                bubbleData.getClass();
                bubbleData.doRemove(2, ((Bubble) obj).mKey);
                break;
            case 1:
                BubbleData bubbleData2 = (BubbleData) obj2;
                bubbleData2.getClass();
                bubbleData2.dismissBubbleWithKey(13, ((Bubble) obj).mKey);
                break;
            case 2:
                BubbleData bubbleData3 = (BubbleData) obj2;
                bubbleData3.getClass();
                bubbleData3.dismissBubbleWithKey(12, ((Bubble) obj).mKey);
                break;
            default:
                ((List) obj2).add((Bubble) obj);
                break;
        }
    }
}
