package com.android.systemui.statusbar.notification.row;

import android.text.PrecomputedText;
import com.android.internal.widget.ImageFloatingTextView;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrecomputedImageFloatingTextView extends ImageFloatingTextView implements TextPrecomputer {
    /* JADX WARN: Multi-variable type inference failed */
    public final Runnable setTextAsync(CharSequence charSequence) {
        PrecomputedText precomputedTextCreate = charSequence != null ? PrecomputedText.create(charSequence, getTextMetricsParams()) : null;
        TextPrecomputer$precompute$1 textPrecomputer$precompute$1 = new TextPrecomputer$precompute$1();
        textPrecomputer$precompute$1.$textView = this;
        textPrecomputer$precompute$1.$precomputedText = precomputedTextCreate;
        textPrecomputer$precompute$1.$text = charSequence;
        VarHandle.storeStoreFence();
        return textPrecomputer$precompute$1;
    }
}
