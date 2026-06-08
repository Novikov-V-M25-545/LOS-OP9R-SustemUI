package com.android.systemui.clipboardoverlay;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayView$$ExternalSyntheticLambda10 implements View.OnLayoutChangeListener {
    public /* synthetic */ CharSequence f$0;
    public /* synthetic */ TextView f$1;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        CharSequence charSequence = this.f$0;
        TextView textView = this.f$1;
        if (i3 - i != i7 - i5) {
            ClipboardOverlayView.updateTextSize(textView, charSequence);
        } else {
            int i9 = ClipboardOverlayView.$r8$clinit;
        }
    }
}
