package com.android.wm.shell.bubbles;

import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleData$$ExternalSyntheticLambda8 implements Consumer {
    public /* synthetic */ ArrayList f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ArrayList arrayList = this.f$0;
        Bubble bubble = (Bubble) obj;
        if (arrayList.size() < this.f$1) {
            arrayList.add(bubble);
        }
    }
}
