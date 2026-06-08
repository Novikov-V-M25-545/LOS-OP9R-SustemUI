package com.google.android.material.internal;

import android.graphics.Typeface;
import android.text.TextPaint;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TextAppearanceFontCallback;
import com.google.android.material.tooltip.TooltipDrawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TextDrawableHelper {
    public WeakReference delegate;
    public AnonymousClass1 fontCallback;
    public TextAppearance textAppearance;
    public TextPaint textPaint;
    public boolean textSizeDirty;
    public float textWidth;

    /* JADX INFO: renamed from: com.google.android.material.internal.TextDrawableHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends TextAppearanceFontCallback {
        public /* synthetic */ TextDrawableHelper this$0;

        @Override // com.google.android.material.resources.TextAppearanceFontCallback
        public final void onFontRetrievalFailed(int i) {
            TextDrawableHelper textDrawableHelper = this.this$0;
            textDrawableHelper.textSizeDirty = true;
            TooltipDrawable tooltipDrawable = (TooltipDrawable) textDrawableHelper.delegate.get();
            if (tooltipDrawable != null) {
                tooltipDrawable.invalidateSelf();
            }
        }

        @Override // com.google.android.material.resources.TextAppearanceFontCallback
        public final void onFontRetrieved(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            TextDrawableHelper textDrawableHelper = this.this$0;
            textDrawableHelper.textSizeDirty = true;
            TooltipDrawable tooltipDrawable = (TooltipDrawable) textDrawableHelper.delegate.get();
            if (tooltipDrawable != null) {
                tooltipDrawable.invalidateSelf();
            }
        }
    }
}
