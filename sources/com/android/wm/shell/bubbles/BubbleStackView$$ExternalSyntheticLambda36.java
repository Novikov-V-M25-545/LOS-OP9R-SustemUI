package com.android.wm.shell.bubbles;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda36 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        BubbleExpandedView bubbleExpandedView = ((Bubble) obj).mExpandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.applyThemeAttrs();
        }
    }
}
