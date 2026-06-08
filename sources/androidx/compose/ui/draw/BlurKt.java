package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.BlurEffect;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BlurKt {
    /* JADX INFO: renamed from: blur-1fqS-gw, reason: not valid java name */
    public static final Modifier m346blur1fqSgw(Modifier modifier, final float f, final float f2, final Shape shape) {
        final boolean z;
        final int i;
        if (shape != null) {
            i = 0;
            z = true;
        } else {
            z = false;
            i = 3;
        }
        float f3 = 0;
        return ((Float.compare(f, Dp.m739constructorimpl(f3)) <= 0 || Float.compare(f2, Dp.m739constructorimpl(f3)) <= 0) && !z) ? modifier : GraphicsLayerModifierKt.graphicsLayer(modifier, new Function1() { // from class: androidx.compose.ui.draw.BlurKt$blur$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                BlurEffect blurEffect;
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                float density = reusableGraphicsLayerScope.graphicsDensity.getDensity() * f;
                float density2 = reusableGraphicsLayerScope.graphicsDensity.getDensity() * f2;
                if (density <= 0.0f || density2 <= 0.0f) {
                    blurEffect = null;
                } else {
                    int i2 = i;
                    blurEffect = new BlurEffect();
                    blurEffect.radiusX = density;
                    blurEffect.radiusY = density2;
                    blurEffect.edgeTreatment = i2;
                    VarHandle.storeStoreFence();
                }
                reusableGraphicsLayerScope.setRenderEffect(blurEffect);
                Shape shape2 = shape;
                if (shape2 == null) {
                    shape2 = RectangleShapeKt.RectangleShape;
                }
                reusableGraphicsLayerScope.setShape(shape2);
                reusableGraphicsLayerScope.setClip(z);
                return Unit.INSTANCE;
            }
        });
    }
}
