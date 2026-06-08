package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CanvasDrawScope$drawContext$1 {
    public GraphicsLayer graphicsLayer;
    public /* synthetic */ CanvasDrawScope this$0;
    public CanvasDrawScopeKt$asDrawTransform$1 transform;

    public final Canvas getCanvas() {
        return this.this$0.drawParams.canvas;
    }

    public final Density getDensity() {
        return this.this$0.drawParams.density;
    }

    public final LayoutDirection getLayoutDirection() {
        return this.this$0.drawParams.layoutDirection;
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m485getSizeNHjbRc() {
        return this.this$0.drawParams.size;
    }

    public final void setCanvas(Canvas canvas) {
        this.this$0.drawParams.canvas = canvas;
    }

    public final void setDensity(Density density) {
        this.this$0.drawParams.density = density;
    }

    public final void setLayoutDirection(LayoutDirection layoutDirection) {
        this.this$0.drawParams.layoutDirection = layoutDirection;
    }

    /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
    public final void m486setSizeuvyYCjk(long j) {
        this.this$0.drawParams.size = j;
    }
}
