package androidx.compose.ui.graphics;

import android.graphics.PathMeasure;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidPathMeasure {
    public PathMeasure internalPathMeasure;

    public final void getSegment(float f, float f2, AndroidPath androidPath) {
        PathMeasure pathMeasure = this.internalPathMeasure;
        if (androidPath == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        pathMeasure.getSegment(f, f2, androidPath.internalPath, true);
    }
}
