package androidx.compose.ui.graphics;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.OverscrollConfiguration$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.NodeCoordinator;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class GraphicsLayerElement extends ModifierNodeElement {
    public float alpha;
    public long ambientShadowColor;
    public int blendMode;
    public float cameraDistance;
    public boolean clip;
    public int compositingStrategy;
    public float rotationZ;
    public float scaleX;
    public float scaleY;
    public float shadowElevation;
    public Shape shape;
    public long spotShadowColor;
    public long transformOrigin;
    public float translationX;
    public float translationY;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        float f = this.scaleX;
        float f2 = this.scaleY;
        float f3 = this.alpha;
        float f4 = this.translationX;
        float f5 = this.translationY;
        float f6 = this.shadowElevation;
        float f7 = this.rotationZ;
        float f8 = this.cameraDistance;
        long j = this.transformOrigin;
        Shape shape = this.shape;
        boolean z = this.clip;
        long j2 = this.ambientShadowColor;
        long j3 = this.spotShadowColor;
        int i = this.compositingStrategy;
        int i2 = this.blendMode;
        final SimpleGraphicsLayerModifier simpleGraphicsLayerModifier = new SimpleGraphicsLayerModifier();
        simpleGraphicsLayerModifier.scaleX = f;
        simpleGraphicsLayerModifier.scaleY = f2;
        simpleGraphicsLayerModifier.alpha = f3;
        simpleGraphicsLayerModifier.translationX = f4;
        simpleGraphicsLayerModifier.translationY = f5;
        simpleGraphicsLayerModifier.shadowElevation = f6;
        simpleGraphicsLayerModifier.rotationZ = f7;
        simpleGraphicsLayerModifier.cameraDistance = f8;
        simpleGraphicsLayerModifier.transformOrigin = j;
        simpleGraphicsLayerModifier.shape = shape;
        simpleGraphicsLayerModifier.clip = z;
        simpleGraphicsLayerModifier.ambientShadowColor = j2;
        simpleGraphicsLayerModifier.spotShadowColor = j3;
        simpleGraphicsLayerModifier.compositingStrategy = i;
        simpleGraphicsLayerModifier.blendMode = i2;
        simpleGraphicsLayerModifier.layerBlock = new Function1() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$layerBlock$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                reusableGraphicsLayerScope.setScaleX(simpleGraphicsLayerModifier.scaleX);
                reusableGraphicsLayerScope.setScaleY(simpleGraphicsLayerModifier.scaleY);
                reusableGraphicsLayerScope.setAlpha(simpleGraphicsLayerModifier.alpha);
                reusableGraphicsLayerScope.setTranslationX(simpleGraphicsLayerModifier.translationX);
                reusableGraphicsLayerScope.setTranslationY(simpleGraphicsLayerModifier.translationY);
                reusableGraphicsLayerScope.setShadowElevation(simpleGraphicsLayerModifier.shadowElevation);
                simpleGraphicsLayerModifier.getClass();
                simpleGraphicsLayerModifier.getClass();
                reusableGraphicsLayerScope.setRotationZ(simpleGraphicsLayerModifier.rotationZ);
                SimpleGraphicsLayerModifier simpleGraphicsLayerModifier2 = simpleGraphicsLayerModifier;
                float f9 = simpleGraphicsLayerModifier2.cameraDistance;
                if (reusableGraphicsLayerScope.cameraDistance != f9) {
                    reusableGraphicsLayerScope.mutatedFields |= LineageHardwareManager.FEATURE_TOUCH_HOVERING;
                    reusableGraphicsLayerScope.cameraDistance = f9;
                }
                reusableGraphicsLayerScope.m461setTransformOrigin__ExYCQ(simpleGraphicsLayerModifier2.transformOrigin);
                reusableGraphicsLayerScope.setShape(simpleGraphicsLayerModifier.shape);
                reusableGraphicsLayerScope.setClip(simpleGraphicsLayerModifier.clip);
                simpleGraphicsLayerModifier.getClass();
                reusableGraphicsLayerScope.setRenderEffect(null);
                reusableGraphicsLayerScope.m458setAmbientShadowColor8_81llA(simpleGraphicsLayerModifier.ambientShadowColor);
                reusableGraphicsLayerScope.m460setSpotShadowColor8_81llA(simpleGraphicsLayerModifier.spotShadowColor);
                reusableGraphicsLayerScope.m459setCompositingStrategyaDBOjCE(simpleGraphicsLayerModifier.compositingStrategy);
                SimpleGraphicsLayerModifier simpleGraphicsLayerModifier3 = simpleGraphicsLayerModifier;
                int i3 = simpleGraphicsLayerModifier3.blendMode;
                if (reusableGraphicsLayerScope.blendMode != i3) {
                    reusableGraphicsLayerScope.mutatedFields |= LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
                    reusableGraphicsLayerScope.blendMode = i3;
                }
                simpleGraphicsLayerModifier3.getClass();
                return Unit.INSTANCE;
            }
        };
        return simpleGraphicsLayerModifier;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        if (Float.compare(this.scaleX, graphicsLayerElement.scaleX) != 0 || Float.compare(this.scaleY, graphicsLayerElement.scaleY) != 0 || Float.compare(this.alpha, graphicsLayerElement.alpha) != 0 || Float.compare(this.translationX, graphicsLayerElement.translationX) != 0 || Float.compare(this.translationY, graphicsLayerElement.translationY) != 0 || Float.compare(this.shadowElevation, graphicsLayerElement.shadowElevation) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(this.rotationZ, graphicsLayerElement.rotationZ) != 0 || Float.compare(this.cameraDistance, graphicsLayerElement.cameraDistance) != 0 || !TransformOrigin.m464equalsimpl0(this.transformOrigin, graphicsLayerElement.transformOrigin) || !Intrinsics.areEqual(this.shape, graphicsLayerElement.shape) || this.clip != graphicsLayerElement.clip) {
            return false;
        }
        long j = this.ambientShadowColor;
        long j2 = graphicsLayerElement.ambientShadowColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && ULong.m2651equalsimpl0(this.spotShadowColor, graphicsLayerElement.spotShadowColor) && this.compositingStrategy == graphicsLayerElement.compositingStrategy && this.blendMode == graphicsLayerElement.blendMode;
    }

    public final int hashCode() {
        int iM = FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.scaleX) * 31, this.scaleY, 31), this.alpha, 31), this.translationX, 31), this.translationY, 31), this.shadowElevation, 31), 0.0f, 31), 0.0f, 31), this.rotationZ, 31), this.cameraDistance, 31);
        long j = this.transformOrigin;
        int i = TransformOrigin.$r8$clinit;
        int iM2 = TransitionData$$ExternalSyntheticOutline0.m((this.shape.hashCode() + Scale$$ExternalSyntheticOutline0.m(iM, 31, j)) * 31, 961, this.clip);
        long j2 = this.ambientShadowColor;
        int i2 = Color.$r8$clinit;
        return KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.blendMode, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.compositingStrategy, Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(iM2, 31, j2), 31, this.spotShadowColor), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb.append(this.scaleX);
        sb.append(", scaleY=");
        sb.append(this.scaleY);
        sb.append(", alpha=");
        sb.append(this.alpha);
        sb.append(", translationX=");
        sb.append(this.translationX);
        sb.append(", translationY=");
        sb.append(this.translationY);
        sb.append(", shadowElevation=");
        sb.append(this.shadowElevation);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb.append(this.rotationZ);
        sb.append(", cameraDistance=");
        sb.append(this.cameraDistance);
        sb.append(", transformOrigin=");
        sb.append((Object) TransformOrigin.m465toStringimpl(this.transformOrigin));
        sb.append(", shape=");
        sb.append(this.shape);
        sb.append(", clip=");
        sb.append(this.clip);
        sb.append(", renderEffect=null, ambientShadowColor=");
        OverscrollConfiguration$$ExternalSyntheticOutline0.m(this.ambientShadowColor, ", spotShadowColor=", sb);
        OverscrollConfiguration$$ExternalSyntheticOutline0.m(this.spotShadowColor, ", compositingStrategy=", sb);
        sb.append((Object) ("CompositingStrategy(value=" + this.compositingStrategy + ')'));
        sb.append(", blendMode=");
        sb.append((Object) BlendMode.m429toStringimpl(this.blendMode));
        sb.append(", colorFilter=null)");
        return sb.toString();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        NodeCoordinator nodeCoordinator;
        SimpleGraphicsLayerModifier simpleGraphicsLayerModifier = (SimpleGraphicsLayerModifier) node;
        simpleGraphicsLayerModifier.scaleX = this.scaleX;
        simpleGraphicsLayerModifier.scaleY = this.scaleY;
        simpleGraphicsLayerModifier.alpha = this.alpha;
        simpleGraphicsLayerModifier.translationX = this.translationX;
        simpleGraphicsLayerModifier.translationY = this.translationY;
        simpleGraphicsLayerModifier.shadowElevation = this.shadowElevation;
        simpleGraphicsLayerModifier.rotationZ = this.rotationZ;
        simpleGraphicsLayerModifier.cameraDistance = this.cameraDistance;
        simpleGraphicsLayerModifier.transformOrigin = this.transformOrigin;
        simpleGraphicsLayerModifier.shape = this.shape;
        simpleGraphicsLayerModifier.clip = this.clip;
        simpleGraphicsLayerModifier.ambientShadowColor = this.ambientShadowColor;
        simpleGraphicsLayerModifier.spotShadowColor = this.spotShadowColor;
        simpleGraphicsLayerModifier.compositingStrategy = this.compositingStrategy;
        simpleGraphicsLayerModifier.blendMode = this.blendMode;
        Function1 function1 = simpleGraphicsLayerModifier.layerBlock;
        if (simpleGraphicsLayerModifier.node.isAttached && (nodeCoordinator = DelegatableNodeKt.m576requireCoordinator64DMado(simpleGraphicsLayerModifier, 2).wrapped) != null) {
            nodeCoordinator.updateLayerBlock(function1, true);
        }
    }
}
