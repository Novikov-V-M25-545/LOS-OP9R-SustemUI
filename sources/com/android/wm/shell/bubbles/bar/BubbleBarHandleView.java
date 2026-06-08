package com.android.wm.shell.bubbles.bar;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleBarHandleView extends View {
    public static final AnonymousClass1 HANDLE_COLOR = new AnonymousClass1(Integer.class, "handleColor");
    public ArgbEvaluator mArgbEvaluator;
    public ObjectAnimator mColorChangeAnim;
    public float mCurrentHandleHeight;
    public float mCurrentHandleWidth;
    public int mHandleColor;
    public int mHandleDarkColor;
    public float mHandleHeight;
    public int mHandleLightColor;
    Paint mHandlePaint;
    public float mHandleWidth;

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.bar.BubbleBarHandleView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends Property {
        public static void setValue(Object obj, int i) {
            BubbleBarHandleView bubbleBarHandleView = (BubbleBarHandleView) obj;
            bubbleBarHandleView.mHandlePaint.setColor(i);
            bubbleBarHandleView.invalidate();
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Integer.valueOf(((BubbleBarHandleView) obj).mHandlePaint.getColor());
        }

        @Override // android.util.Property
        public final void set(Object obj, Object obj2) {
            BubbleBarHandleView bubbleBarHandleView = (BubbleBarHandleView) obj;
            bubbleBarHandleView.mHandlePaint.setColor(((Integer) obj2).intValue());
            bubbleBarHandleView.invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth();
        float f = this.mCurrentHandleWidth;
        float f2 = (width - f) / 2.0f;
        float f3 = f2 + f;
        float f4 = this.mCurrentHandleHeight;
        float height = (int) ((getHeight() / 2.0f) - (f4 / 2.0f));
        float f5 = f4 / 2.0f;
        canvas.drawRoundRect(f2, height, f3, height + f4, f5, f5, this.mHandlePaint);
    }
}
