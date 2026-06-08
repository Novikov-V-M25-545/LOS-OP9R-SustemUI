package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BorderKt {
    /* JADX INFO: renamed from: border-xT4_qwU, reason: not valid java name */
    public static final Modifier m34borderxT4_qwU(Modifier modifier, float f, long j, Shape shape) {
        return m35borderziNgDLE(modifier, f, new SolidColor(j), shape);
    }

    /* JADX INFO: renamed from: border-ziNgDLE, reason: not valid java name */
    public static final Modifier m35borderziNgDLE(Modifier modifier, float f, SolidColor solidColor, Shape shape) {
        BorderModifierNodeElement borderModifierNodeElement = new BorderModifierNodeElement();
        borderModifierNodeElement.width = f;
        borderModifierNodeElement.brush = solidColor;
        borderModifierNodeElement.shape = shape;
        VarHandle.storeStoreFence();
        return modifier.then(borderModifierNodeElement);
    }

    /* JADX INFO: renamed from: shrink-Kibmq7A, reason: not valid java name */
    public static final long m36shrinkKibmq7A(float f, long j) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j >> 32)) - f);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) - f);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }
}
