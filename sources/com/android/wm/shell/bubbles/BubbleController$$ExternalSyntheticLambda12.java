package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleController.IBubblesImpl;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda12 implements Supplier {
    public /* synthetic */ BubbleController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        BubbleController bubbleController = this.f$0;
        return bubbleController.new IBubblesImpl(bubbleController);
    }
}
