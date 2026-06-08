package com.android.systemui.clipboardoverlay;

import android.view.ViewTreeObserver;
import android.widget.TextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayView$$ExternalSyntheticLambda0 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ ClipboardOverlayView f$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClipboardOverlayView clipboardOverlayView = this.f$0;
        int height = clipboardOverlayView.mTextPreview.getHeight() - (clipboardOverlayView.mTextPreview.getPaddingBottom() + clipboardOverlayView.mTextPreview.getPaddingTop());
        TextView textView = clipboardOverlayView.mTextPreview;
        textView.setMaxLines(Math.max(height / textView.getLineHeight(), 1));
        return true;
    }
}
