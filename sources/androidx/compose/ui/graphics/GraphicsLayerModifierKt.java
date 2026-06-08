package androidx.compose.ui.graphics;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class GraphicsLayerModifierKt {
    public static final Modifier graphicsLayer(Modifier modifier, Function1 function1) {
        BlockGraphicsLayerElement blockGraphicsLayerElement = new BlockGraphicsLayerElement();
        blockGraphicsLayerElement.block = function1;
        VarHandle.storeStoreFence();
        return modifier.then(blockGraphicsLayerElement);
    }

    /* JADX INFO: renamed from: graphicsLayer-Ap8cVGQ$default, reason: not valid java name */
    public static Modifier m446graphicsLayerAp8cVGQ$default(Modifier modifier, float f, float f2, float f3, float f4, Shape shape, int i) {
        float f5 = (i & 1) != 0 ? 1.0f : f;
        float f6 = (i & 2) != 0 ? 1.0f : f2;
        float f7 = (i & 4) != 0 ? 1.0f : f3;
        float f8 = (i & 32) != 0 ? 0.0f : f4;
        long j = TransformOrigin.Center;
        Shape shape2 = (i & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0 ? RectangleShapeKt.RectangleShape : shape;
        long j2 = GraphicsLayerScopeKt.DefaultShadowColor;
        return m447graphicsLayer_6ThJ44(modifier, f5, f6, f7, 0.0f, 0.0f, f8, 0.0f, j, shape2, false, j2, j2, 0);
    }

    /* JADX INFO: renamed from: graphicsLayer-_6ThJ44, reason: not valid java name */
    public static final Modifier m447graphicsLayer_6ThJ44(Modifier modifier, float f, float f2, float f3, float f4, float f5, float f6, float f7, long j, Shape shape, boolean z, long j2, long j3, int i) {
        GraphicsLayerElement graphicsLayerElement = new GraphicsLayerElement();
        graphicsLayerElement.scaleX = f;
        graphicsLayerElement.scaleY = f2;
        graphicsLayerElement.alpha = f3;
        graphicsLayerElement.translationX = f4;
        graphicsLayerElement.translationY = f5;
        graphicsLayerElement.shadowElevation = f6;
        graphicsLayerElement.rotationZ = f7;
        graphicsLayerElement.cameraDistance = 8.0f;
        graphicsLayerElement.transformOrigin = j;
        graphicsLayerElement.shape = shape;
        graphicsLayerElement.clip = z;
        graphicsLayerElement.ambientShadowColor = j2;
        graphicsLayerElement.spotShadowColor = j3;
        graphicsLayerElement.compositingStrategy = i;
        graphicsLayerElement.blendMode = 3;
        VarHandle.storeStoreFence();
        return modifier.then(graphicsLayerElement);
    }

    /* JADX INFO: renamed from: graphicsLayer-_6ThJ44$default, reason: not valid java name */
    public static Modifier m448graphicsLayer_6ThJ44$default(Modifier modifier, float f, float f2, float f3, float f4, float f5, float f6, Shape shape, boolean z, int i) {
        float f7 = (i & 1) != 0 ? 1.0f : f;
        float f8 = (i & 2) != 0 ? 1.0f : f2;
        float f9 = (i & 4) != 0 ? 1.0f : f3;
        float f10 = (i & 8) != 0 ? 0.0f : f4;
        float f11 = (i & 16) != 0 ? 0.0f : f5;
        float f12 = (i & 32) != 0 ? 0.0f : f6;
        float f13 = (i & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) == 0 ? 270.0f : 0.0f;
        long j = TransformOrigin.Center;
        Shape shape2 = (i & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0 ? RectangleShapeKt.RectangleShape : shape;
        boolean z2 = (i & LineageHardwareManager.FEATURE_AUTO_CONTRAST) != 0 ? false : z;
        long j2 = GraphicsLayerScopeKt.DefaultShadowColor;
        return m447graphicsLayer_6ThJ44(modifier, f7, f8, f9, f10, f11, f12, f13, j, shape2, z2, j2, j2, (i & 65536) == 0 ? 1 : 0);
    }
}
