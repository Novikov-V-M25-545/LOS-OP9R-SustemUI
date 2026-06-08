package androidx.compose.animation.core;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.Dp;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class VisibilityThresholdsKt {
    public static final Rect RectVisibilityThreshold = null;
    public static final Map VisibilityThresholdMap;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        new Rect(0.5f, 0.5f, 0.5f, 0.5f);
        TwoWayConverterImpl twoWayConverterImpl = VectorConvertersKt.IntToVector;
        Float fValueOf2 = Float.valueOf(1.0f);
        Pair pair = new Pair(twoWayConverterImpl, fValueOf2);
        Pair pair2 = new Pair(VectorConvertersKt.IntSizeToVector, fValueOf2);
        Pair pair3 = new Pair(VectorConvertersKt.IntOffsetToVector, fValueOf2);
        Pair pair4 = new Pair(VectorConvertersKt.FloatToVector, Float.valueOf(0.01f));
        Pair pair5 = new Pair(VectorConvertersKt.RectToVector, fValueOf);
        Pair pair6 = new Pair(VectorConvertersKt.SizeToVector, fValueOf);
        Pair pair7 = new Pair(VectorConvertersKt.OffsetToVector, fValueOf);
        float f = Dp.Hairline;
        TwoWayConverterImpl twoWayConverterImpl2 = VectorConvertersKt.DpToVector;
        Float fValueOf3 = Float.valueOf(0.1f);
        VisibilityThresholdMap = MapsKt.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair(twoWayConverterImpl2, fValueOf3), new Pair(VectorConvertersKt.DpOffsetToVector, fValueOf3));
    }
}
