package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.InlineClassHelperKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class GraphicsLayerKt {
    public static final void drawLayer(DrawScope drawScope, GraphicsLayer graphicsLayer) {
        AndroidCanvas androidCanvas;
        boolean z;
        boolean z2;
        Canvas canvas;
        boolean z3;
        androidx.compose.ui.graphics.Canvas canvas2 = drawScope.getDrawContext().getCanvas();
        GraphicsLayer graphicsLayer2 = drawScope.getDrawContext().graphicsLayer;
        GraphicsLayerV29 graphicsLayerV29 = graphicsLayer.impl;
        GraphicsLayerV29 graphicsLayerV292 = graphicsLayer.impl;
        if (graphicsLayer.isReleased) {
            return;
        }
        graphicsLayer.configureOutlineAndClip();
        if (!graphicsLayerV29.renderNode.hasDisplayList()) {
            try {
                graphicsLayer.recordInternal();
            } catch (Throwable unused) {
            }
        }
        boolean z4 = graphicsLayerV292.shadowElevation > 0.0f;
        if (z4) {
            canvas2.enableZ();
        }
        Canvas canvas3 = AndroidCanvas_androidKt.EmptyCanvas;
        AndroidCanvas androidCanvas2 = (AndroidCanvas) canvas2;
        Canvas canvas4 = androidCanvas2.internalCanvas;
        boolean zIsHardwareAccelerated = canvas4.isHardwareAccelerated();
        if (zIsHardwareAccelerated) {
            androidCanvas = androidCanvas2;
        } else {
            long j = graphicsLayer.topLeft;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            long j2 = graphicsLayer.size;
            androidCanvas = androidCanvas2;
            float f3 = ((int) (j2 >> 32)) + f;
            float f4 = f2 + ((int) (j2 & 4294967295L));
            float f5 = graphicsLayerV292.alpha;
            BlendModeColorFilter blendModeColorFilter = graphicsLayerV29.colorFilter;
            int i = graphicsLayerV29.blendMode;
            if (f5 < 1.0f || i != 3 || blendModeColorFilter != null || graphicsLayerV29.compositingStrategy == 1) {
                AndroidPaint androidPaintPaint = graphicsLayer.softwareLayerPaint;
                if (androidPaintPaint == null) {
                    androidPaintPaint = AndroidPaint_androidKt.Paint();
                    graphicsLayer.softwareLayerPaint = androidPaintPaint;
                }
                androidPaintPaint.setAlpha(f5);
                androidPaintPaint.m419setBlendModes9anfk8(i);
                androidPaintPaint.setColorFilter(blendModeColorFilter);
                canvas4.saveLayer(f, f2, f3, f4, androidPaintPaint.internalPaint);
            } else {
                canvas4.save();
            }
            canvas4.translate(f, f2);
            Matrix matrix = graphicsLayerV29.matrix;
            if (matrix == null) {
                matrix = new Matrix();
                graphicsLayerV29.matrix = matrix;
            }
            graphicsLayerV29.renderNode.getMatrix(matrix);
            canvas4.concat(matrix);
        }
        boolean z5 = !zIsHardwareAccelerated && graphicsLayer.clip;
        if (z5) {
            canvas2.save();
            Outline outline = graphicsLayer.getOutline();
            if (outline instanceof Outline.Rectangle) {
                androidx.compose.ui.graphics.Canvas.m433clipRectmtrdDE$default(canvas2, ((Outline.Rectangle) outline).rect);
            } else if (outline instanceof Outline.Rounded) {
                AndroidPath androidPathPath = graphicsLayer.roundRectClipPath;
                if (androidPathPath != null) {
                    androidPathPath.internalPath.rewind();
                } else {
                    androidPathPath = AndroidPath_androidKt.Path();
                    graphicsLayer.roundRectClipPath = androidPathPath;
                }
                AndroidPath.addRoundRect$default(androidPathPath, ((Outline.Rounded) outline).roundRect);
                canvas2.mo407clipPathmtrdDE(androidPathPath);
            } else {
                if (!(outline instanceof Outline.Generic)) {
                    throw new NoWhenBranchMatchedException();
                }
                canvas2.mo407clipPathmtrdDE(((Outline.Generic) outline).path);
            }
        }
        if (graphicsLayer2 != null) {
            ChildLayerDependenciesTracker childLayerDependenciesTracker = graphicsLayer2.childDependenciesTracker;
            if (!childLayerDependenciesTracker.trackingInProgress) {
                InlineClassHelperKt.throwIllegalArgumentException("Only add dependencies during a tracking");
            }
            MutableScatterSet mutableScatterSet = childLayerDependenciesTracker.dependenciesSet;
            if (mutableScatterSet != null) {
                mutableScatterSet.add(graphicsLayer);
            } else if (childLayerDependenciesTracker.dependency != null) {
                MutableScatterSet mutableScatterSet2 = ScatterSetKt.EmptyScatterSet;
                MutableScatterSet mutableScatterSet3 = new MutableScatterSet();
                GraphicsLayer graphicsLayer3 = childLayerDependenciesTracker.dependency;
                graphicsLayer3.getClass();
                mutableScatterSet3.add(graphicsLayer3);
                mutableScatterSet3.add(graphicsLayer);
                childLayerDependenciesTracker.dependenciesSet = mutableScatterSet3;
                childLayerDependenciesTracker.dependency = null;
            } else {
                childLayerDependenciesTracker.dependency = graphicsLayer;
            }
            MutableScatterSet mutableScatterSet4 = childLayerDependenciesTracker.oldDependenciesSet;
            if (mutableScatterSet4 != null) {
                z3 = !mutableScatterSet4.remove(graphicsLayer);
            } else if (childLayerDependenciesTracker.oldDependency != graphicsLayer) {
                z3 = true;
            } else {
                childLayerDependenciesTracker.oldDependency = null;
                z3 = false;
            }
            if (z3) {
                graphicsLayer.parentLayerUsages++;
            }
        }
        AndroidCanvas androidCanvas3 = androidCanvas;
        if (androidCanvas3.internalCanvas.isHardwareAccelerated()) {
            z = z5;
            z2 = z4;
            canvas = canvas4;
            androidCanvas3.internalCanvas.drawRenderNode(graphicsLayerV29.renderNode);
        } else {
            CanvasDrawScope canvasDrawScope = graphicsLayer.softwareDrawScope;
            if (canvasDrawScope == null) {
                canvasDrawScope = new CanvasDrawScope();
                graphicsLayer.softwareDrawScope = canvasDrawScope;
            }
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.drawContext;
            Density density = graphicsLayer.density;
            LayoutDirection layoutDirection = graphicsLayer.layoutDirection;
            long jM764toSizeozmzZPI = IntSizeKt.m764toSizeozmzZPI(graphicsLayer.size);
            Density density2 = canvasDrawScope$drawContext$1.getDensity();
            LayoutDirection layoutDirection2 = canvasDrawScope$drawContext$1.getLayoutDirection();
            androidx.compose.ui.graphics.Canvas canvas5 = canvasDrawScope$drawContext$1.getCanvas();
            z = z5;
            z2 = z4;
            long jM485getSizeNHjbRc = canvasDrawScope$drawContext$1.m485getSizeNHjbRc();
            canvas = canvas4;
            GraphicsLayer graphicsLayer4 = canvasDrawScope$drawContext$1.graphicsLayer;
            canvasDrawScope$drawContext$1.setDensity(density);
            canvasDrawScope$drawContext$1.setLayoutDirection(layoutDirection);
            canvasDrawScope$drawContext$1.setCanvas(canvas2);
            canvasDrawScope$drawContext$1.m486setSizeuvyYCjk(jM764toSizeozmzZPI);
            canvasDrawScope$drawContext$1.graphicsLayer = graphicsLayer;
            canvas2.save();
            try {
                graphicsLayer.drawWithChildTracking(canvasDrawScope);
            } finally {
                canvas2.restore();
                canvasDrawScope$drawContext$1.setDensity(density2);
                canvasDrawScope$drawContext$1.setLayoutDirection(layoutDirection2);
                canvasDrawScope$drawContext$1.setCanvas(canvas5);
                canvasDrawScope$drawContext$1.m486setSizeuvyYCjk(jM485getSizeNHjbRc);
                canvasDrawScope$drawContext$1.graphicsLayer = graphicsLayer4;
            }
        }
        if (z) {
            canvas2.restore();
        }
        if (z2) {
            canvas2.disableZ();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvas.restore();
    }
}
