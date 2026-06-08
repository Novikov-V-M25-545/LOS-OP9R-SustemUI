package androidx.compose.ui.draw;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShadowKt {
    /* JADX INFO: renamed from: shadow-s4CzXII$default, reason: not valid java name */
    public static Modifier m352shadows4CzXII$default(Modifier modifier, float f, RoundedCornerShape roundedCornerShape, long j, long j2, int i) {
        boolean z = Float.compare(f, Dp.m739constructorimpl((float) 0)) > 0;
        if ((i & 8) != 0) {
            j = GraphicsLayerScopeKt.DefaultShadowColor;
        }
        if ((i & 16) != 0) {
            j2 = GraphicsLayerScopeKt.DefaultShadowColor;
        }
        if (Float.compare(f, Dp.m739constructorimpl(0)) <= 0 && !z) {
            return modifier;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = new ShadowGraphicsLayerElement();
        shadowGraphicsLayerElement.elevation = f;
        shadowGraphicsLayerElement.shape = roundedCornerShape;
        shadowGraphicsLayerElement.clip = z;
        shadowGraphicsLayerElement.ambientColor = j;
        shadowGraphicsLayerElement.spotColor = j2;
        VarHandle.storeStoreFence();
        return modifier.then(shadowGraphicsLayerElement);
    }
}
