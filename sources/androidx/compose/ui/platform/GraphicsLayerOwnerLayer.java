package androidx.compose.ui.platform;

import android.view.ViewParent;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidGraphicsContext;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.MatrixKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerV29;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GraphicsLayerOwnerLayer implements OwnedLayer {
    public final GraphicsContext context;
    public Function2 drawBlock;
    public boolean drawnWithEnabledZ;
    public GraphicsLayer graphicsLayer;
    public Function0 invalidateParentLayer;
    public float[] inverseMatrixCache;
    public boolean isDestroyed;
    public boolean isDirty;
    public boolean isInverseMatrixDirty;
    public boolean isMatrixDirty;
    public int mutatedFields;
    public Outline outline;
    public final AndroidComposeView ownerView;
    public long size;
    public final float[] matrixCache = Matrix.m450constructorimpl$default();
    public Density density = DensityKt.Density(1.0f, 1.0f);
    public LayoutDirection layoutDirection = LayoutDirection.Ltr;
    public final CanvasDrawScope scope = new CanvasDrawScope();
    public long transformOrigin = TransformOrigin.Center;
    public boolean isIdentity = true;
    public final Function1 recordLambda = new Function1() { // from class: androidx.compose.ui.platform.GraphicsLayerOwnerLayer$recordLambda$1
        {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            DrawScope drawScope = (DrawScope) obj;
            GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = this.this$0;
            Canvas canvas = drawScope.getDrawContext().getCanvas();
            Function2 function2 = graphicsLayerOwnerLayer.drawBlock;
            if (function2 != null) {
                function2.invoke(canvas, drawScope.getDrawContext().graphicsLayer);
            }
            return Unit.INSTANCE;
        }
    };

    public GraphicsLayerOwnerLayer(GraphicsLayer graphicsLayer, AndroidGraphicsContext androidGraphicsContext, AndroidComposeView androidComposeView, Function2 function2, Function0 function0) {
        this.graphicsLayer = graphicsLayer;
        this.context = androidGraphicsContext;
        this.ownerView = androidComposeView;
        this.drawBlock = function2;
        this.invalidateParentLayer = function0;
        long j = Integer.MAX_VALUE;
        this.size = (j & 4294967295L) | (j << 32);
    }

    /* JADX INFO: renamed from: getInverseMatrix-3i98HWw, reason: not valid java name */
    public final float[] m636getInverseMatrix3i98HWw() {
        float[] fArrM450constructorimpl$default = this.inverseMatrixCache;
        if (fArrM450constructorimpl$default == null) {
            fArrM450constructorimpl$default = Matrix.m450constructorimpl$default();
            this.inverseMatrixCache = fArrM450constructorimpl$default;
        }
        if (this.isInverseMatrixDirty) {
            this.isInverseMatrixDirty = false;
            float[] fArrM637getMatrixsQKQjiQ = m637getMatrixsQKQjiQ();
            if (this.isIdentity) {
                return fArrM637getMatrixsQKQjiQ;
            }
            if (!InvertMatrixKt.m640invertToJiSxe2E(fArrM637getMatrixsQKQjiQ, fArrM450constructorimpl$default)) {
                fArrM450constructorimpl$default[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrM450constructorimpl$default[0])) {
            return null;
        }
        return fArrM450constructorimpl$default;
    }

    /* JADX INFO: renamed from: getMatrix-sQKQjiQ, reason: not valid java name */
    public final float[] m637getMatrixsQKQjiQ() {
        boolean z = this.isMatrixDirty;
        float[] fArr = this.matrixCache;
        if (z) {
            GraphicsLayer graphicsLayer = this.graphicsLayer;
            long jM405getCenteruvyYCjk = graphicsLayer.pivotOffset;
            if ((9223372034707292159L & jM405getCenteruvyYCjk) == 9205357640488583168L) {
                jM405getCenteruvyYCjk = SizeKt.m405getCenteruvyYCjk(IntSizeKt.m764toSizeozmzZPI(this.size));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jM405getCenteruvyYCjk >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM405getCenteruvyYCjk & 4294967295L));
            GraphicsLayerV29 graphicsLayerV29 = graphicsLayer.impl;
            float f = graphicsLayerV29.translationX;
            float f2 = graphicsLayerV29.translationY;
            float f3 = graphicsLayerV29.rotationZ;
            float f4 = graphicsLayerV29.scaleX;
            float f5 = graphicsLayerV29.scaleY;
            double d = ((double) 0.0f) * 0.017453292519943295d;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            float f6 = -fSin;
            float f7 = (f2 * fCos) - (1.0f * fSin);
            float f8 = (1.0f * fCos) + (f2 * fSin);
            float fSin2 = (float) Math.sin(d);
            float fCos2 = (float) Math.cos(d);
            float f9 = -fSin2;
            float f10 = fSin * fSin2;
            float f11 = fSin * fCos2;
            float f12 = fCos * fSin2;
            float f13 = fCos * fCos2;
            float f14 = (f8 * fSin2) + (f * fCos2);
            float f15 = (f8 * fCos2) + ((-f) * fSin2);
            double d2 = ((double) f3) * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d2);
            float fCos3 = (float) Math.cos(d2);
            float f16 = -fSin3;
            float f17 = (fCos3 * f10) + (f16 * fCos2);
            float f18 = (f10 * fSin3) + (fCos2 * fCos3);
            float f19 = fSin3 * fCos;
            float f20 = f18 * f4;
            float f21 = f19 * f4;
            float f22 = ((fSin3 * f11) + (fCos3 * f9)) * f4;
            float f23 = f17 * f5;
            float f24 = fCos * fCos3 * f5;
            float f25 = ((fCos3 * f11) + (f16 * f9)) * f5;
            float f26 = f12 * 1.0f;
            float f27 = f6 * 1.0f;
            float f28 = f13 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f20;
                fArr[1] = f21;
                fArr[2] = f22;
                fArr[3] = 0.0f;
                fArr[4] = f23;
                fArr[5] = f24;
                fArr[6] = f25;
                fArr[7] = 0.0f;
                fArr[8] = f26;
                fArr[9] = f27;
                fArr[10] = f28;
                fArr[11] = 0.0f;
                float f29 = -fIntBitsToFloat;
                fArr[12] = ((f20 * f29) - (fIntBitsToFloat2 * f23)) + f14 + fIntBitsToFloat;
                fArr[13] = ((f21 * f29) - (fIntBitsToFloat2 * f24)) + f7 + fIntBitsToFloat2;
                fArr[14] = ((f29 * f22) - (fIntBitsToFloat2 * f25)) + f15;
                fArr[15] = 1.0f;
            }
            this.isMatrixDirty = false;
            this.isIdentity = MatrixKt.m456isIdentity58bKbWc(fArr);
        }
        return fArr;
    }

    public final void invalidate() {
        if (this.isDirty || this.isDestroyed) {
            return;
        }
        this.ownerView.invalidate();
        setDirty(true);
    }

    /* JADX INFO: renamed from: move--gyyYBs, reason: not valid java name */
    public final void m638movegyyYBs(long j) {
        AndroidComposeView androidComposeView = this.ownerView;
        if (androidComposeView.isArrEnabled) {
            androidComposeView.voteFrameRate(-4.0f);
        }
        GraphicsLayer graphicsLayer = this.graphicsLayer;
        if (!IntOffset.m750equalsimpl0(graphicsLayer.topLeft, j)) {
            graphicsLayer.topLeft = j;
            graphicsLayer.m507setPositionVbeCjmY(j, graphicsLayer.size);
        }
        ViewParent parent = androidComposeView.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(androidComposeView, androidComposeView);
        }
    }

    /* JADX INFO: renamed from: resize-ozmzZPI, reason: not valid java name */
    public final void m639resizeozmzZPI(long j) {
        if (IntSize.m762equalsimpl0(j, this.size)) {
            return;
        }
        AndroidComposeView androidComposeView = this.ownerView;
        if (androidComposeView.isArrEnabled) {
            androidComposeView.voteFrameRate(-4.0f);
        }
        this.size = j;
        invalidate();
    }

    public final void setDirty(boolean z) {
        if (z != this.isDirty) {
            this.isDirty = z;
            AndroidComposeView androidComposeView = this.ownerView;
            if (!z) {
                if (androidComposeView.isDrawingContent) {
                    return;
                }
                androidComposeView.dirtyLayers.remove(this);
                List list = androidComposeView.postponedDirtyLayers;
                if (list != null) {
                    list.remove(this);
                    return;
                }
                return;
            }
            if (!androidComposeView.isDrawingContent) {
                androidComposeView.dirtyLayers.add(this);
                return;
            }
            List arrayList = androidComposeView.postponedDirtyLayers;
            if (arrayList == null) {
                arrayList = new ArrayList();
                androidComposeView.postponedDirtyLayers = arrayList;
            }
            arrayList.add(this);
        }
    }

    public final void updateDisplayList() {
        if (this.isDirty) {
            if (!TransformOrigin.m464equalsimpl0(this.transformOrigin, TransformOrigin.Center) && !IntSize.m762equalsimpl0(this.graphicsLayer.size, this.size)) {
                GraphicsLayer graphicsLayer = this.graphicsLayer;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.transformOrigin >> 32)) * ((int) (this.size >> 32));
                graphicsLayer.m506setPivotOffsetk4lQ0M((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (this.transformOrigin & 4294967295L)) * ((int) (this.size & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
            }
            this.graphicsLayer.m505recordmLhObY(this.density, this.layoutDirection, this.size, this.recordLambda);
            setDirty(false);
        }
    }
}
