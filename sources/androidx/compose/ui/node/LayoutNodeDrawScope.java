package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutNodeDrawScope implements DrawScope, ContentDrawScope {
    public CanvasDrawScope canvasDrawScope;
    public DrawModifierNode drawNode;

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawArc-yD3GUKo */
    public final void mo473drawArcyD3GUKo(long j, float f, float f2, long j2, long j3, Stroke stroke) {
        this.canvasDrawScope.mo473drawArcyD3GUKo(j, f, f2, j2, j3, stroke);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawCircle-V9BoPsw */
    public final void mo474drawCircleV9BoPsw(Brush brush, float f, long j, float f2, int i) {
        this.canvasDrawScope.mo474drawCircleV9BoPsw(brush, f, j, f2, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawCircle-VaOC9Bg */
    public final void mo475drawCircleVaOC9Bg(long j, float f, long j2, float f2, DrawStyle drawStyle, int i) {
        this.canvasDrawScope.mo475drawCircleVaOC9Bg(j, f, j2, f2, drawStyle, i);
    }

    public final void drawContent() {
        CanvasDrawScope canvasDrawScope = this.canvasDrawScope;
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.drawContext;
        Canvas canvas = canvasDrawScope.drawContext.getCanvas();
        DelegatableNode delegatableNode = this.drawNode;
        if (delegatableNode == null) {
            throw AndroidContentCaptureManager$$ExternalSyntheticOutline0.m("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        Modifier.Node node = (Modifier.Node) delegatableNode;
        Modifier.Node nodeAccess$pop = node.node.child;
        if (nodeAccess$pop == null || (nodeAccess$pop.aggregateChildKindSet & 4) == 0) {
            nodeAccess$pop = null;
        } else {
            while (nodeAccess$pop != null) {
                int i = nodeAccess$pop.kindSet;
                if ((i & 2) != 0) {
                    break;
                } else if ((i & 4) != 0) {
                    break;
                } else {
                    nodeAccess$pop = nodeAccess$pop.child;
                }
            }
            nodeAccess$pop = null;
        }
        if (nodeAccess$pop == null) {
            NodeCoordinator nodeCoordinatorM576requireCoordinator64DMado = DelegatableNodeKt.m576requireCoordinator64DMado(delegatableNode, 4);
            if (nodeCoordinatorM576requireCoordinator64DMado.getTail() == node.node) {
                nodeCoordinatorM576requireCoordinator64DMado = nodeCoordinatorM576requireCoordinator64DMado.wrapped;
                nodeCoordinatorM576requireCoordinator64DMado.getClass();
            }
            nodeCoordinatorM576requireCoordinator64DMado.performDraw(canvas, canvasDrawScope$drawContext$1.graphicsLayer);
            return;
        }
        MutableVector mutableVector = null;
        while (nodeAccess$pop != null) {
            if (nodeAccess$pop instanceof DrawModifierNode) {
                DrawModifierNode drawModifierNode = (DrawModifierNode) nodeAccess$pop;
                GraphicsLayer graphicsLayer = canvasDrawScope$drawContext$1.graphicsLayer;
                NodeCoordinator nodeCoordinatorM576requireCoordinator64DMado2 = DelegatableNodeKt.m576requireCoordinator64DMado(drawModifierNode, 4);
                long jM764toSizeozmzZPI = IntSizeKt.m764toSizeozmzZPI(nodeCoordinatorM576requireCoordinator64DMado2.measuredSize);
                LayoutNode layoutNode = nodeCoordinatorM576requireCoordinator64DMado2.layoutNode;
                layoutNode.getClass();
                ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).sharedDrawScope.m587drawDirecteZhPAX0$ui_release(canvas, jM764toSizeozmzZPI, nodeCoordinatorM576requireCoordinator64DMado2, drawModifierNode, graphicsLayer);
            } else if ((nodeAccess$pop.kindSet & 4) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                int i2 = 0;
                for (Modifier.Node node2 = ((DelegatingNode) nodeAccess$pop).delegate; node2 != null; node2 = node2.child) {
                    if ((node2.kindSet & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            nodeAccess$pop = node2;
                        } else {
                            if (mutableVector == null) {
                                mutableVector = new MutableVector(0, new Modifier.Node[16]);
                            }
                            if (nodeAccess$pop != null) {
                                mutableVector.add(nodeAccess$pop);
                                nodeAccess$pop = null;
                            }
                            mutableVector.add(node2);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
        }
    }

    /* JADX INFO: renamed from: drawDirect-eZhPAX0$ui_release, reason: not valid java name */
    public final void m587drawDirecteZhPAX0$ui_release(Canvas canvas, long j, NodeCoordinator nodeCoordinator, DrawModifierNode drawModifierNode, GraphicsLayer graphicsLayer) {
        DrawModifierNode drawModifierNode2 = this.drawNode;
        this.drawNode = drawModifierNode;
        CanvasDrawScope canvasDrawScope = this.canvasDrawScope;
        LayoutDirection layoutDirection = nodeCoordinator.layoutNode.layoutDirection;
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = canvasDrawScope.drawContext;
        Density density = canvasDrawScope$drawContext$1.getDensity();
        LayoutDirection layoutDirection2 = canvasDrawScope$drawContext$1.getLayoutDirection();
        Canvas canvas2 = canvasDrawScope$drawContext$1.getCanvas();
        long jM485getSizeNHjbRc = canvasDrawScope$drawContext$1.m485getSizeNHjbRc();
        GraphicsLayer graphicsLayer2 = canvasDrawScope$drawContext$1.graphicsLayer;
        canvasDrawScope$drawContext$1.setDensity(nodeCoordinator);
        canvasDrawScope$drawContext$1.setLayoutDirection(layoutDirection);
        canvasDrawScope$drawContext$1.setCanvas(canvas);
        canvasDrawScope$drawContext$1.m486setSizeuvyYCjk(j);
        canvasDrawScope$drawContext$1.graphicsLayer = graphicsLayer;
        canvas.save();
        try {
            drawModifierNode.draw(this);
            canvas.restore();
            canvasDrawScope$drawContext$1.setDensity(density);
            canvasDrawScope$drawContext$1.setLayoutDirection(layoutDirection2);
            canvasDrawScope$drawContext$1.setCanvas(canvas2);
            canvasDrawScope$drawContext$1.m486setSizeuvyYCjk(jM485getSizeNHjbRc);
            canvasDrawScope$drawContext$1.graphicsLayer = graphicsLayer2;
            this.drawNode = drawModifierNode2;
        } catch (Throwable th) {
            canvas.restore();
            canvasDrawScope$drawContext$1.setDensity(density);
            canvasDrawScope$drawContext$1.setLayoutDirection(layoutDirection2);
            canvasDrawScope$drawContext$1.setCanvas(canvas2);
            canvasDrawScope$drawContext$1.m486setSizeuvyYCjk(jM485getSizeNHjbRc);
            canvasDrawScope$drawContext$1.graphicsLayer = graphicsLayer2;
            throw th;
        }
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawImage-AZ2fEMs */
    public final void mo476drawImageAZ2fEMs(AndroidImageBitmap androidImageBitmap, long j, long j2, long j3, float f, BlendModeColorFilter blendModeColorFilter, int i) {
        this.canvasDrawScope.mo476drawImageAZ2fEMs(androidImageBitmap, j, j2, j3, f, blendModeColorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawLine-NGM6Ib0 */
    public final void mo478drawLineNGM6Ib0(long j, long j2, long j3, float f, int i, float f2) {
        this.canvasDrawScope.mo478drawLineNGM6Ib0(j, j2, j3, f, i, f2);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPath-GBMwjPU */
    public final void mo479drawPathGBMwjPU(AndroidPath androidPath, Brush brush, float f, DrawStyle drawStyle, int i) {
        this.canvasDrawScope.mo479drawPathGBMwjPU(androidPath, brush, f, drawStyle, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPath-LG529CI */
    public final void mo480drawPathLG529CI(AndroidPath androidPath, long j, float f, DrawStyle drawStyle, int i) {
        this.canvasDrawScope.mo480drawPathLG529CI(androidPath, j, f, drawStyle, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRect-AsUm42w */
    public final void mo481drawRectAsUm42w(Brush brush, long j, long j2, float f, DrawStyle drawStyle, int i) {
        this.canvasDrawScope.mo481drawRectAsUm42w(brush, j, j2, f, drawStyle, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRect-n-J9OG0 */
    public final void mo482drawRectnJ9OG0(long j, long j2, long j3, float f, BlendModeColorFilter blendModeColorFilter, int i) {
        this.canvasDrawScope.mo482drawRectnJ9OG0(j, j2, j3, f, blendModeColorFilter, i);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ */
    public final void mo483drawRoundRectZuiqVtQ(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle) {
        this.canvasDrawScope.mo483drawRoundRectZuiqVtQ(brush, j, j2, j3, f, drawStyle);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA */
    public final void mo484drawRoundRectuAw5IA(long j, long j2, long j3, long j4, DrawStyle drawStyle, float f) {
        this.canvasDrawScope.mo484drawRoundRectuAw5IA(j, j2, j3, j4, drawStyle, f);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: getCenter-F1C5BW0 */
    public final long mo503getCenterF1C5BW0() {
        return this.canvasDrawScope.mo503getCenterF1C5BW0();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.canvasDrawScope.getDensity();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final CanvasDrawScope$drawContext$1 getDrawContext() {
        return this.canvasDrawScope.drawContext;
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.canvasDrawScope.getFontScale();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public final LayoutDirection getLayoutDirection() {
        return this.canvasDrawScope.drawParams.layoutDirection;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    public final long mo504getSizeNHjbRc() {
        return this.canvasDrawScope.mo504getSizeNHjbRc();
    }

    /* JADX INFO: renamed from: record-JVtK1S4, reason: not valid java name */
    public final void m588recordJVtK1S4(long j, GraphicsLayer graphicsLayer, final Function1 function1) {
        final DrawModifierNode drawModifierNode = this.drawNode;
        graphicsLayer.m505recordmLhObY(this, getLayoutDirection(), j, new Function1() { // from class: androidx.compose.ui.node.LayoutNodeDrawScope$record$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [androidx.compose.ui.node.DrawModifierNode] */
            /* JADX WARN: Type inference failed for: r3v1 */
            /* JADX WARN: Type inference failed for: r3v2, types: [androidx.compose.ui.node.DrawModifierNode] */
            /* JADX WARN: Type inference failed for: r3v3 */
            /* JADX WARN: Type inference failed for: r3v4, types: [androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1] */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Throwable {
                DrawScope drawScope = (DrawScope) obj;
                LayoutNodeDrawScope layoutNodeDrawScope = this.this$0;
                ?? drawContext = layoutNodeDrawScope.drawNode;
                layoutNodeDrawScope.drawNode = drawModifierNode;
                try {
                    Density density = drawScope.getDrawContext().getDensity();
                    LayoutDirection layoutDirection = drawScope.getDrawContext().getLayoutDirection();
                    Canvas canvas = drawScope.getDrawContext().getCanvas();
                    long jM485getSizeNHjbRc = drawScope.getDrawContext().m485getSizeNHjbRc();
                    GraphicsLayer graphicsLayer2 = drawScope.getDrawContext().graphicsLayer;
                    Function1 function12 = function1;
                    Density density2 = layoutNodeDrawScope.getDrawContext().getDensity();
                    LayoutDirection layoutDirection2 = layoutNodeDrawScope.getDrawContext().getLayoutDirection();
                    Canvas canvas2 = layoutNodeDrawScope.getDrawContext().getCanvas();
                    long jM485getSizeNHjbRc2 = layoutNodeDrawScope.getDrawContext().m485getSizeNHjbRc();
                    GraphicsLayer graphicsLayer3 = layoutNodeDrawScope.getDrawContext().graphicsLayer;
                    try {
                        drawContext = layoutNodeDrawScope.getDrawContext();
                        drawContext.setDensity(density);
                        drawContext.setLayoutDirection(layoutDirection);
                        drawContext.setCanvas(canvas);
                        drawContext.m486setSizeuvyYCjk(jM485getSizeNHjbRc);
                        drawContext.graphicsLayer = graphicsLayer2;
                        canvas.save();
                        try {
                            function12.invoke(layoutNodeDrawScope);
                            canvas.restore();
                            CanvasDrawScope$drawContext$1 drawContext2 = layoutNodeDrawScope.getDrawContext();
                            drawContext2.setDensity(density2);
                            drawContext2.setLayoutDirection(layoutDirection2);
                            drawContext2.setCanvas(canvas2);
                            drawContext2.m486setSizeuvyYCjk(jM485getSizeNHjbRc2);
                            drawContext2.graphicsLayer = graphicsLayer3;
                            this.this$0.drawNode = drawContext;
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            canvas.restore();
                            CanvasDrawScope$drawContext$1 drawContext3 = layoutNodeDrawScope.getDrawContext();
                            drawContext3.setDensity(density2);
                            drawContext3.setLayoutDirection(layoutDirection2);
                            drawContext3.setCanvas(canvas2);
                            drawContext3.m486setSizeuvyYCjk(jM485getSizeNHjbRc2);
                            drawContext3.graphicsLayer = graphicsLayer3;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        drawContext = drawContext;
                        this.this$0.drawNode = drawContext;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        });
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
    public final int mo589roundToPxR2X_6o(long j) {
        return this.canvasDrawScope.mo589roundToPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public final int mo52roundToPx0680j_4(float f) {
        return this.canvasDrawScope.mo52roundToPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public final float mo53toDpGaN1DYA(long j) {
        return this.canvasDrawScope.mo53toDpGaN1DYA(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo54toDpu2uoSUM(float f) {
        return this.canvasDrawScope.mo54toDpu2uoSUM(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public final long mo56toDpSizekrfVVM(long j) {
        return this.canvasDrawScope.mo56toDpSizekrfVVM(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public final float mo57toPxR2X_6o(long j) {
        return this.canvasDrawScope.mo57toPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public final float mo58toPx0680j_4(float f) {
        return this.canvasDrawScope.getDensity() * f;
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public final long mo59toSizeXkaWNTQ(long j) {
        return this.canvasDrawScope.mo59toSizeXkaWNTQ(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public final long mo60toSp0xMU5do(float f) {
        return this.canvasDrawScope.mo60toSp0xMU5do(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public final long mo61toSpkPz2Gy4(float f) {
        return this.canvasDrawScope.mo61toSpkPz2Gy4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public final float mo55toDpu2uoSUM(int i) {
        return this.canvasDrawScope.mo55toDpu2uoSUM(i);
    }
}
