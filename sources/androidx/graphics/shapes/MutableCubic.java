package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import androidx.graphics.shapes.Shapes_androidKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MutableCubic extends Cubic {
    public final void transformOnePoint(Shapes_androidKt.AnonymousClass1 anonymousClass1, int i) {
        float[] fArr = this.points;
        float f = fArr[i];
        int i2 = i + 1;
        float f2 = fArr[i2];
        float[] fArr2 = anonymousClass1.$tempArray;
        fArr2[0] = f;
        fArr2[1] = f2;
        anonymousClass1.$matrix.mapPoints(fArr2);
        long jM2constructorimpl = FloatFloatPair.m2constructorimpl(fArr2[0], fArr2[1]);
        fArr[i] = Float.intBitsToFloat((int) (jM2constructorimpl >> 32));
        fArr[i2] = Float.intBitsToFloat((int) (4294967295L & jM2constructorimpl));
    }
}
