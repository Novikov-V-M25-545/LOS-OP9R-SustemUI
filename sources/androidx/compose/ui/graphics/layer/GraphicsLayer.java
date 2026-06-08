package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.os.Build;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawContextKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GraphicsLayer {
    public Outline androidOutline;
    public boolean clip;
    public final GraphicsLayerV29 impl;
    public androidx.compose.ui.graphics.Outline internalOutline;
    public boolean isReleased;
    public AndroidPath outlinePath;
    public int parentLayerUsages;
    public RectF pathBounds;
    public long pivotOffset;
    public AndroidPath roundRectClipPath;
    public float roundRectCornerRadius;
    public long size;
    public CanvasDrawScope softwareDrawScope;
    public AndroidPaint softwareLayerPaint;
    public long topLeft;
    public boolean usePathForClip;
    public Density density = DrawContextKt.DefaultDensity;
    public LayoutDirection layoutDirection = LayoutDirection.Ltr;
    public Function1 drawBlock = new Function1() { // from class: androidx.compose.ui.graphics.layer.GraphicsLayer$drawBlock$1
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Unit.INSTANCE;
        }
    };
    public final Function1 clipDrawBlock = new GraphicsLayer$clipDrawBlock$1(this);
    public boolean outlineDirty = true;
    public long roundRectOutlineTopLeft = 0;
    public long roundRectOutlineSize = 9205357640488583168L;
    public final ChildLayerDependenciesTracker childDependenciesTracker = new ChildLayerDependenciesTracker();

    static {
        Intrinsics.areEqual(Build.FINGERPRINT.toLowerCase(Locale.ROOT), "robolectric");
    }

    public GraphicsLayer(GraphicsLayerV29 graphicsLayerV29) {
        this.impl = graphicsLayerV29;
        graphicsLayerV29.clip = false;
        graphicsLayerV29.applyClip();
        this.topLeft = 0L;
        this.size = 0L;
        this.pivotOffset = 9205357640488583168L;
    }

    public final void configureOutlineAndClip() {
        if (this.outlineDirty) {
            boolean z = this.clip;
            GraphicsLayerV29 graphicsLayerV29 = this.impl;
            if (z || graphicsLayerV29.shadowElevation > 0.0f) {
                AndroidPath androidPath = this.outlinePath;
                if (androidPath != null) {
                    RectF rectF = this.pathBounds;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.pathBounds = rectF;
                    }
                    boolean z2 = androidPath instanceof AndroidPath;
                    if (!z2) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    androidPath.internalPath.computeBounds(rectF, false);
                    Outline outline = this.androidOutline;
                    if (outline == null) {
                        outline = new Outline();
                        this.androidOutline = outline;
                    }
                    if (!z2) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    outline.setPath(androidPath.internalPath);
                    this.usePathForClip = !outline.canClip();
                    this.outlinePath = androidPath;
                    outline.setAlpha(graphicsLayerV29.alpha);
                    Math.round(rectF.width());
                    Math.round(rectF.height());
                    graphicsLayerV29.renderNode.setOutline(outline);
                    graphicsLayerV29.outlineIsProvided = true;
                    graphicsLayerV29.applyClip();
                    if (this.usePathForClip && this.clip) {
                        graphicsLayerV29.clip = false;
                        graphicsLayerV29.applyClip();
                        graphicsLayerV29.renderNode.discardDisplayList();
                    } else {
                        graphicsLayerV29.clip = this.clip;
                        graphicsLayerV29.applyClip();
                    }
                } else {
                    graphicsLayerV29.clip = z;
                    graphicsLayerV29.applyClip();
                    Outline outline2 = this.androidOutline;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.androidOutline = outline2;
                    }
                    Outline outline3 = outline2;
                    long jM764toSizeozmzZPI = IntSizeKt.m764toSizeozmzZPI(this.size);
                    long j = this.roundRectOutlineTopLeft;
                    long j2 = this.roundRectOutlineSize;
                    long j3 = j2 == 9205357640488583168L ? jM764toSizeozmzZPI : j2;
                    int i = (int) (j >> 32);
                    int i2 = (int) (j & 4294967295L);
                    outline3.setRoundRect(Math.round(Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2)), this.roundRectCornerRadius);
                    outline3.setAlpha(graphicsLayerV29.alpha);
                    Math.round(Float.intBitsToFloat((int) (j3 >> 32)));
                    Math.round(Float.intBitsToFloat((int) (4294967295L & j3)));
                    graphicsLayerV29.renderNode.setOutline(outline3);
                    graphicsLayerV29.outlineIsProvided = true;
                    graphicsLayerV29.applyClip();
                }
            } else {
                graphicsLayerV29.clip = false;
                graphicsLayerV29.applyClip();
                graphicsLayerV29.renderNode.setOutline(null);
                graphicsLayerV29.outlineIsProvided = false;
                graphicsLayerV29.applyClip();
            }
        }
        this.outlineDirty = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void discardContentIfReleasedAndHaveNoParentLayerUsages() {
        /*
            r15 = this;
            boolean r0 = r15.isReleased
            if (r0 == 0) goto L73
            int r0 = r15.parentLayerUsages
            if (r0 != 0) goto L73
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker r0 = r15.childDependenciesTracker
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r0.dependency
            if (r1 == 0) goto L1a
            int r2 = r1.parentLayerUsages
            int r2 = r2 + (-1)
            r1.parentLayerUsages = r2
            r1.discardContentIfReleasedAndHaveNoParentLayerUsages()
            r1 = 0
            r0.dependency = r1
        L1a:
            androidx.collection.MutableScatterSet r0 = r0.dependenciesSet
            if (r0 == 0) goto L6c
            java.lang.Object[] r1 = r0.elements
            long[] r2 = r0.metadata
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L69
            r4 = 0
            r5 = r4
        L29:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L64
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L43:
            if (r10 >= r8) goto L62
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L5e
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            androidx.compose.ui.graphics.layer.GraphicsLayer r11 = (androidx.compose.ui.graphics.layer.GraphicsLayer) r11
            int r12 = r11.parentLayerUsages
            int r12 = r12 + (-1)
            r11.parentLayerUsages = r12
            r11.discardContentIfReleasedAndHaveNoParentLayerUsages()
        L5e:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L43
        L62:
            if (r8 != r9) goto L69
        L64:
            if (r5 == r3) goto L69
            int r5 = r5 + 1
            goto L29
        L69:
            r0.clear()
        L6c:
            androidx.compose.ui.graphics.layer.GraphicsLayerV29 r15 = r15.impl
            android.graphics.RenderNode r15 = r15.renderNode
            r15.discardDisplayList()
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.layer.GraphicsLayer.discardContentIfReleasedAndHaveNoParentLayerUsages():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void drawWithChildTracking(androidx.compose.ui.graphics.drawscope.DrawScope r14) {
        /*
            r13 = this;
            androidx.compose.ui.graphics.layer.ChildLayerDependenciesTracker r0 = r13.childDependenciesTracker
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r0.dependency
            r0.oldDependency = r1
            androidx.collection.MutableScatterSet r1 = r0.dependenciesSet
            if (r1 == 0) goto L23
            boolean r2 = r1.isNotEmpty()
            if (r2 == 0) goto L23
            androidx.collection.MutableScatterSet r2 = r0.oldDependenciesSet
            if (r2 != 0) goto L1d
            androidx.collection.MutableScatterSet r2 = androidx.collection.ScatterSetKt.EmptyScatterSet
            androidx.collection.MutableScatterSet r2 = new androidx.collection.MutableScatterSet
            r2.<init>()
            r0.oldDependenciesSet = r2
        L1d:
            r2.plusAssign(r1)
            r1.clear()
        L23:
            r1 = 1
            r0.trackingInProgress = r1
            kotlin.jvm.functions.Function1 r13 = r13.drawBlock
            r13.invoke(r14)
            r13 = 0
            r0.trackingInProgress = r13
            androidx.compose.ui.graphics.layer.GraphicsLayer r14 = r0.oldDependency
            if (r14 == 0) goto L3b
            int r1 = r14.parentLayerUsages
            int r1 = r1 + (-1)
            r14.parentLayerUsages = r1
            r14.discardContentIfReleasedAndHaveNoParentLayerUsages()
        L3b:
            androidx.collection.MutableScatterSet r14 = r0.oldDependenciesSet
            if (r14 == 0) goto L92
            boolean r0 = r14.isNotEmpty()
            if (r0 == 0) goto L92
            java.lang.Object[] r0 = r14.elements
            long[] r1 = r14.metadata
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L8f
            r3 = r13
        L4f:
            r4 = r1[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L8a
            int r6 = r3 - r2
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r13
        L69:
            if (r8 >= r6) goto L88
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L84
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            androidx.compose.ui.graphics.layer.GraphicsLayer r9 = (androidx.compose.ui.graphics.layer.GraphicsLayer) r9
            int r10 = r9.parentLayerUsages
            int r10 = r10 + (-1)
            r9.parentLayerUsages = r10
            r9.discardContentIfReleasedAndHaveNoParentLayerUsages()
        L84:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L69
        L88:
            if (r6 != r7) goto L8f
        L8a:
            if (r3 == r2) goto L8f
            int r3 = r3 + 1
            goto L4f
        L8f:
            r14.clear()
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.graphics.layer.GraphicsLayer.drawWithChildTracking(androidx.compose.ui.graphics.drawscope.DrawScope):void");
    }

    public final androidx.compose.ui.graphics.Outline getOutline() {
        androidx.compose.ui.graphics.Outline rectangle;
        androidx.compose.ui.graphics.Outline outline = this.internalOutline;
        AndroidPath androidPath = this.outlinePath;
        if (outline != null) {
            return outline;
        }
        if (androidPath != null) {
            Outline.Generic generic = new Outline.Generic(androidPath);
            this.internalOutline = generic;
            return generic;
        }
        long jM764toSizeozmzZPI = IntSizeKt.m764toSizeozmzZPI(this.size);
        long j = this.roundRectOutlineTopLeft;
        long j2 = this.roundRectOutlineSize;
        if (j2 != 9205357640488583168L) {
            jM764toSizeozmzZPI = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jM764toSizeozmzZPI >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jM764toSizeozmzZPI & 4294967295L)) + fIntBitsToFloat2;
        float f = this.roundRectCornerRadius;
        if (f > 0.0f) {
            rectangle = new Outline.Rounded(RoundRectKt.m396RoundRectgG7oq9Y(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f)))));
        } else {
            rectangle = new Outline.Rectangle(new Rect(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.internalOutline = rectangle;
        return rectangle;
    }

    /* JADX INFO: renamed from: record-mL-hObY, reason: not valid java name */
    public final void m505recordmLhObY(Density density, LayoutDirection layoutDirection, long j, Function1 function1) {
        if (!IntSize.m762equalsimpl0(this.size, j)) {
            this.size = j;
            m507setPositionVbeCjmY(this.topLeft, j);
            if (this.roundRectOutlineSize == 9205357640488583168L) {
                this.outlineDirty = true;
                configureOutlineAndClip();
            }
        }
        this.density = density;
        this.layoutDirection = layoutDirection;
        this.drawBlock = function1;
        recordInternal();
    }

    public final void recordInternal() {
        Density density = this.density;
        LayoutDirection layoutDirection = this.layoutDirection;
        Function1 function1 = this.clipDrawBlock;
        GraphicsLayerV29 graphicsLayerV29 = this.impl;
        CanvasDrawScope canvasDrawScope = graphicsLayerV29.canvasDrawScope;
        RecordingCanvas recordingCanvasBeginRecording = graphicsLayerV29.renderNode.beginRecording();
        try {
            CanvasHolder canvasHolder = graphicsLayerV29.canvasHolder;
            AndroidCanvas androidCanvas = canvasHolder.androidCanvas;
            Canvas canvas = androidCanvas.internalCanvas;
            androidCanvas.internalCanvas = recordingCanvasBeginRecording;
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.drawContext;
            canvasDrawScope$drawContext$1.setDensity(density);
            canvasDrawScope$drawContext$1.setLayoutDirection(layoutDirection);
            canvasDrawScope$drawContext$1.graphicsLayer = this;
            canvasDrawScope$drawContext$1.m486setSizeuvyYCjk(graphicsLayerV29.size);
            canvasDrawScope$drawContext$1.setCanvas(androidCanvas);
            ((GraphicsLayer$clipDrawBlock$1) function1).invoke(canvasDrawScope);
            canvasHolder.androidCanvas.internalCanvas = canvas;
        } finally {
            graphicsLayerV29.renderNode.endRecording();
        }
    }

    public final void setAlpha(float f) {
        GraphicsLayerV29 graphicsLayerV29 = this.impl;
        if (graphicsLayerV29.alpha == f) {
            return;
        }
        graphicsLayerV29.alpha = f;
        graphicsLayerV29.renderNode.setAlpha(f);
    }

    public final void setColorFilter(BlendModeColorFilter blendModeColorFilter) {
        GraphicsLayerV29 graphicsLayerV29 = this.impl;
        if (Intrinsics.areEqual(graphicsLayerV29.colorFilter, blendModeColorFilter)) {
            return;
        }
        graphicsLayerV29.colorFilter = blendModeColorFilter;
        Paint paint = graphicsLayerV29.layerPaint;
        if (paint == null) {
            paint = new Paint();
            graphicsLayerV29.layerPaint = paint;
        }
        paint.setColorFilter(blendModeColorFilter != null ? blendModeColorFilter.nativeColorFilter : null);
        graphicsLayerV29.updateLayerProperties();
    }

    /* JADX INFO: renamed from: setPivotOffset-k-4lQ0M, reason: not valid java name */
    public final void m506setPivotOffsetk4lQ0M(long j) {
        if (Offset.m381equalsimpl0(this.pivotOffset, j)) {
            return;
        }
        this.pivotOffset = j;
        long j2 = 9223372034707292159L & j;
        GraphicsLayerV29 graphicsLayerV29 = this.impl;
        if (j2 == 9205357640488583168L) {
            graphicsLayerV29.renderNode.resetPivot();
        } else {
            graphicsLayerV29.renderNode.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            graphicsLayerV29.renderNode.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    /* JADX INFO: renamed from: setPosition-VbeCjmY, reason: not valid java name */
    public final void m507setPositionVbeCjmY(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        GraphicsLayerV29 graphicsLayerV29 = this.impl;
        graphicsLayerV29.renderNode.setPosition(i, i2, ((int) (j2 >> 32)) + i, ((int) (4294967295L & j2)) + i2);
        graphicsLayerV29.size = IntSizeKt.m764toSizeozmzZPI(j2);
    }

    /* JADX INFO: renamed from: setRoundRectOutline-TNW_H78, reason: not valid java name */
    public final void m508setRoundRectOutlineTNW_H78(float f, long j, long j2) {
        if (Offset.m381equalsimpl0(this.roundRectOutlineTopLeft, j) && Size.m399equalsimpl0(this.roundRectOutlineSize, j2) && this.roundRectCornerRadius == f && this.outlinePath == null) {
            return;
        }
        this.internalOutline = null;
        this.outlinePath = null;
        this.outlineDirty = true;
        this.usePathForClip = false;
        this.roundRectOutlineTopLeft = j;
        this.roundRectOutlineSize = j2;
        this.roundRectCornerRadius = f;
        configureOutlineAndClip();
    }
}
