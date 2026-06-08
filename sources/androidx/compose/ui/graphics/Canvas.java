package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Rect;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface Canvas {
    /* JADX INFO: renamed from: clipRect-mtrdD-E$default, reason: not valid java name */
    static void m433clipRectmtrdDE$default(Canvas canvas, Rect rect) {
        canvas.getClass();
        canvas.mo408clipRectN_I0leg(rect.left, rect.top, rect.right, rect.bottom, 1);
    }

    /* JADX INFO: renamed from: clipPath-mtrdD-E */
    void mo407clipPathmtrdDE(AndroidPath androidPath);

    /* JADX INFO: renamed from: clipRect-N_I0leg */
    void mo408clipRectN_I0leg(float f, float f2, float f3, float f4, int i);

    /* JADX INFO: renamed from: concat-58bKbWc */
    void mo409concat58bKbWc(float[] fArr);

    void disableZ();

    void drawArc(float f, float f2, float f3, float f4, float f5, float f6, AndroidPaint androidPaint);

    /* JADX INFO: renamed from: drawCircle-9KIMszo */
    void mo410drawCircle9KIMszo(float f, long j, AndroidPaint androidPaint);

    /* JADX INFO: renamed from: drawImage-d-4ec7I */
    void mo411drawImaged4ec7I(AndroidImageBitmap androidImageBitmap, AndroidPaint androidPaint);

    /* JADX INFO: renamed from: drawImageRect-HPBpro0 */
    void mo412drawImageRectHPBpro0(AndroidImageBitmap androidImageBitmap, long j, long j2, long j3, AndroidPaint androidPaint);

    /* JADX INFO: renamed from: drawLine-Wko1d7g */
    void mo413drawLineWko1d7g(long j, long j2, AndroidPaint androidPaint);

    void drawPath(AndroidPath androidPath, AndroidPaint androidPaint);

    void drawRect(float f, float f2, float f3, float f4, AndroidPaint androidPaint);

    void drawRoundRect(float f, float f2, float f3, float f4, float f5, float f6, AndroidPaint androidPaint);

    void enableZ();

    void restore();

    void rotate(float f);

    void save();

    void saveLayer(Rect rect, AndroidPaint androidPaint);

    void scale(float f, float f2);

    void translate(float f, float f2);
}
