package com.android.compose.ui.graphics.painter;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import androidx.compose.ui.geometry.Size;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DrawablePainter$callback$2$1 implements Drawable.Callback {
    public /* synthetic */ DrawablePainter this$0;

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.this$0.drawInvalidateTick$delegate.setValue(Integer.valueOf(((Number) this.this$0.drawInvalidateTick$delegate.getValue()).intValue() + 1));
        DrawablePainter drawablePainter = this.this$0;
        drawablePainter.drawableIntrinsicSize$delegate.setValue(Size.m398boximpl(DrawablePainterKt.access$getIntrinsicSize(drawablePainter.drawable)));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        ((Handler) DrawablePainterKt.MAIN_HANDLER$delegate.getValue()).postAtTime(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        ((Handler) DrawablePainterKt.MAIN_HANDLER$delegate.getValue()).removeCallbacks(runnable);
    }
}
