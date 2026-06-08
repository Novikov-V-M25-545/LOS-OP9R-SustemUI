package com.android.systemui.statusbar.notification.row;

import android.text.Spannable;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TextPrecomputer$precompute$1 implements Runnable {
    public /* synthetic */ Spannable $precomputedText;
    public /* synthetic */ CharSequence $text;
    public /* synthetic */ PrecomputedImageFloatingTextView $textView;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.$textView.setText(this.$precomputedText);
        } catch (IllegalArgumentException e) {
            Log.wtf("TextPrecomputer", "PrecomputedText setText failed for TextView:" + this.$textView, e);
            this.$textView.setText(this.$text);
        }
    }
}
