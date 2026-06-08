package com.android.wm.shell.shared.bubbles;

import android.view.View;
import com.android.wm.shell.bubbles.BubbleStackView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RelativeTouchListener$onTouch$1 implements Runnable {
    public /* synthetic */ View $v;
    public /* synthetic */ BubbleStackView.AnonymousClass7 this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$v.isLongClickable()) {
            this.this$0.performedLongClick = this.$v.performLongClick();
        }
    }
}
