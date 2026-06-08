package com.android.wm.shell.bubbles;

import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda22 implements Function1 {
    public /* synthetic */ BubbleController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BubbleController bubbleController = this.f$0;
        bubbleController.getClass();
        BubbleController$$ExternalSyntheticLambda11 bubbleController$$ExternalSyntheticLambda11 = new BubbleController$$ExternalSyntheticLambda11(1);
        bubbleController$$ExternalSyntheticLambda11.f$0 = bubbleController;
        VarHandle.storeStoreFence();
        ((List) obj).forEach(bubbleController$$ExternalSyntheticLambda11);
        return null;
    }
}
