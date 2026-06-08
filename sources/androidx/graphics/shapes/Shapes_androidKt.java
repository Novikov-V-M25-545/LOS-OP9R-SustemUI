package androidx.graphics.shapes;

import android.graphics.Matrix;
import androidx.collection.FloatFloatPair;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Shapes_androidKt {

    /* JADX INFO: renamed from: androidx.graphics.shapes.Shapes_androidKt$transformed$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ Matrix $matrix;
        public /* synthetic */ float[] $tempArray;
    }

    public static final RoundedPolygon transformed(RoundedPolygon roundedPolygon, Matrix matrix) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        float[] fArr = {fM807getXDnnuFBc, fM808getYDnnuFBc};
        anonymousClass1.$tempArray = fArr;
        anonymousClass1.$matrix = matrix;
        VarHandle.storeStoreFence();
        long j = roundedPolygon.center;
        float fM807getXDnnuFBc = PointKt.m807getXDnnuFBc(j);
        float fM808getYDnnuFBc = PointKt.m808getYDnnuFBc(j);
        matrix.mapPoints(fArr);
        long jM2constructorimpl = FloatFloatPair.m2constructorimpl(fArr[0], fArr[1]);
        long jM2constructorimpl2 = FloatFloatPair.m2constructorimpl(Float.intBitsToFloat((int) (jM2constructorimpl >> 32)), Float.intBitsToFloat((int) (jM2constructorimpl & 4294967295L)));
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size = roundedPolygon.features.size();
        for (int i = 0; i < size; i++) {
            listBuilderCreateListBuilder.add(((Feature) roundedPolygon.features.get(i)).transformed(anonymousClass1));
        }
        return new RoundedPolygon(jM2constructorimpl2, listBuilderCreateListBuilder.build());
    }
}
