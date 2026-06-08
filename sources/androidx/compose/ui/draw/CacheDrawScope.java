package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CacheDrawScope implements Density {
    public BuildDrawCacheParams cacheParams = EmptyBuildDrawCacheParams.INSTANCE;
    public LayoutNodeDrawScope contentDrawScope;
    public DrawResult drawResult;
    public Function0 graphicsContextProvider;

    /* JADX INFO: renamed from: record-TdoYBX4$default, reason: not valid java name */
    public static void m348recordTdoYBX4$default(final CacheDrawScope cacheDrawScope, GraphicsLayer graphicsLayer, final Function1 function1) {
        final LayoutDirection layoutDirection = cacheDrawScope.cacheParams.getLayoutDirection();
        long jMo347getSizeNHjbRc = cacheDrawScope.cacheParams.mo347getSizeNHjbRc();
        long jIntBitsToFloat = (((long) ((int) Float.intBitsToFloat((int) (jMo347getSizeNHjbRc >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (jMo347getSizeNHjbRc & 4294967295L)))) & 4294967295L);
        final LayoutNodeDrawScope layoutNodeDrawScope = cacheDrawScope.contentDrawScope;
        layoutNodeDrawScope.getClass();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = layoutNodeDrawScope.canvasDrawScope.drawContext;
        final Density density = canvasDrawScope$drawContext$1.getDensity();
        final LayoutDirection layoutDirection2 = canvasDrawScope$drawContext$1.getLayoutDirection();
        layoutNodeDrawScope.m588recordJVtK1S4(jIntBitsToFloat, graphicsLayer, new Function1() { // from class: androidx.compose.ui.draw.CacheDrawScope$record$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DrawScope drawScope = (DrawScope) obj;
                CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
                Density density2 = cacheDrawScope;
                LayoutDirection layoutDirection3 = layoutDirection;
                drawContext.setDensity(density2);
                drawContext.setLayoutDirection(layoutDirection3);
                try {
                    function1.invoke(layoutNodeDrawScope);
                    CanvasDrawScope$drawContext$1 drawContext2 = drawScope.getDrawContext();
                    Density density3 = density;
                    LayoutDirection layoutDirection4 = layoutDirection2;
                    drawContext2.setDensity(density3);
                    drawContext2.setLayoutDirection(layoutDirection4);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    CanvasDrawScope$drawContext$1 drawContext3 = drawScope.getDrawContext();
                    Density density4 = density;
                    LayoutDirection layoutDirection5 = layoutDirection2;
                    drawContext3.setDensity(density4);
                    drawContext3.setLayoutDirection(layoutDirection5);
                    throw th;
                }
            }
        });
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getDensity() {
        return this.cacheParams.getDensity().getDensity();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float getFontScale() {
        return this.cacheParams.getDensity().getFontScale();
    }

    public final GraphicsLayer obtainGraphicsLayer() {
        Function0 function0 = this.graphicsContextProvider;
        function0.getClass();
        return ((GraphicsContext) function0.invoke()).createGraphicsLayer();
    }

    public final DrawResult onDrawBehind(final Function1 function1) {
        return onDrawWithContent(new Function1() { // from class: androidx.compose.ui.draw.CacheDrawScope.onDrawBehind.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
                function1.invoke(contentDrawScope);
                ((LayoutNodeDrawScope) contentDrawScope).drawContent();
                return Unit.INSTANCE;
            }
        });
    }

    public final DrawResult onDrawWithContent(Function1 function1) {
        DrawResult drawResult = new DrawResult();
        drawResult.block = function1;
        this.drawResult = drawResult;
        return drawResult;
    }
}
