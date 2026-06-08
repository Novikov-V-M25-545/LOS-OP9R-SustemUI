package androidx.graphics.shapes;

import androidx.collection.MutableFloatList;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DoubleMapper {
    public final MutableFloatList sourceValues;
    public final MutableFloatList targetValues;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        Pair pair = new Pair(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(0.5f);
        new DoubleMapper(pair, new Pair(fValueOf2, fValueOf2));
    }

    public DoubleMapper(Pair... pairArr) {
        this.sourceValues = new MutableFloatList(pairArr.length);
        this.targetValues = new MutableFloatList(pairArr.length);
        int length = pairArr.length;
        for (int i = 0; i < length; i++) {
            this.sourceValues.add(((Number) pairArr[i].getFirst()).floatValue());
            this.targetValues.add(((Number) pairArr[i].getSecond()).floatValue());
        }
        FloatMappingKt.validateProgress(this.sourceValues);
        FloatMappingKt.validateProgress(this.targetValues);
    }
}
