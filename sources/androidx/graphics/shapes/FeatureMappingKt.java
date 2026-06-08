package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FeatureMappingKt {
    public static final List IdentityMapping;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        Pair pair = new Pair(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(0.5f);
        IdentityMapping = Arrays.asList(pair, new Pair(fValueOf2, fValueOf2));
    }

    public static final long featureRepresentativePoint(Feature feature) {
        return FloatFloatPair.m2constructorimpl((((Cubic) CollectionsKt.last(feature.cubics)).getAnchor1X() + ((Cubic) CollectionsKt.first(feature.cubics)).points[0]) / 2.0f, (((Cubic) CollectionsKt.last(feature.cubics)).getAnchor1Y() + ((Cubic) CollectionsKt.first(feature.cubics)).points[1]) / 2.0f);
    }
}
