package androidx.graphics.shapes;

import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RoundedPolygon {
    public static final Companion Companion = null;
    public final long center;
    public final ListBuilder cubics;
    public final List features;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoundedPolygon(long j, List list) {
        List listMutableListOf;
        List listMutableListOf2;
        char c;
        char c2;
        Cubic cubic;
        List list2;
        char c3;
        this.features = list;
        this.center = j;
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        char c4 = 3;
        char c5 = 2;
        Cubic cubic2 = null;
        if (list.size() <= 0 || ((Feature) list.get(0)).cubics.size() != 3) {
            listMutableListOf = null;
            listMutableListOf2 = null;
        } else {
            Pair pairSplit = ((Cubic) ((Feature) list.get(0)).cubics.get(1)).split(0.5f);
            Cubic cubic3 = (Cubic) pairSplit.component1();
            Cubic cubic4 = (Cubic) pairSplit.component2();
            listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(((Feature) list.get(0)).cubics.get(0), cubic3);
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(cubic4, ((Feature) list.get(0)).cubics.get(2));
        }
        int size = list.size();
        if (size >= 0) {
            int i = 0;
            Cubic cubic5 = null;
            while (true) {
                if (i == 0 && listMutableListOf != null) {
                    list2 = listMutableListOf;
                } else if (i != this.features.size()) {
                    list2 = ((Feature) this.features.get(i)).cubics;
                } else {
                    if (listMutableListOf2 == null) {
                        c = c4;
                        c2 = c5;
                        break;
                    }
                    list2 = listMutableListOf2;
                }
                int size2 = list2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Cubic cubic6 = (Cubic) list2.get(i2);
                    char c6 = c4;
                    float[] fArr = cubic6.points;
                    boolean z = false;
                    if (Math.abs(fArr[0] - cubic6.getAnchor1X()) < 1.0E-4f && Math.abs(fArr[1] - cubic6.getAnchor1Y()) < 1.0E-4f) {
                        z = true;
                    }
                    if (!z) {
                        if (cubic5 != null) {
                            listBuilderCreateListBuilder.add(cubic5);
                        }
                        c3 = c5;
                        if (cubic2 == null) {
                            cubic2 = cubic6;
                            cubic5 = cubic2;
                        } else {
                            cubic5 = cubic6;
                        }
                    } else if (cubic5 != null) {
                        float[] fArr2 = cubic5.points;
                        c3 = c5;
                        float[] fArrCopyOf = Arrays.copyOf(fArr2, fArr2.length);
                        Cubic cubic7 = new Cubic(fArrCopyOf);
                        fArrCopyOf[6] = cubic6.getAnchor1X();
                        fArrCopyOf[7] = cubic6.getAnchor1Y();
                        cubic5 = cubic7;
                    } else {
                        c3 = c5;
                    }
                    i2++;
                    c4 = c6;
                    c5 = c3;
                }
                c = c4;
                c2 = c5;
                if (i == size) {
                    break;
                }
                i++;
                c4 = c;
                c5 = c2;
            }
            cubic = cubic2;
            cubic2 = cubic5;
        } else {
            c = 3;
            c2 = 2;
            cubic = null;
        }
        if (cubic2 == null || cubic == null) {
            listBuilderCreateListBuilder.add(CubicKt.Cubic(PointKt.m807getXDnnuFBc(this.center), PointKt.m808getYDnnuFBc(this.center), PointKt.m807getXDnnuFBc(this.center), PointKt.m808getYDnnuFBc(this.center), PointKt.m807getXDnnuFBc(this.center), PointKt.m808getYDnnuFBc(this.center), PointKt.m807getXDnnuFBc(this.center), PointKt.m808getYDnnuFBc(this.center)));
        } else {
            float[] fArr3 = cubic2.points;
            float f = fArr3[0];
            float f2 = fArr3[1];
            float f3 = fArr3[c2];
            float f4 = fArr3[c];
            float f5 = fArr3[4];
            float f6 = fArr3[5];
            float[] fArr4 = cubic.points;
            listBuilderCreateListBuilder.add(CubicKt.Cubic(f, f2, f3, f4, f5, f6, fArr4[0], fArr4[1]));
        }
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        this.cubics = listBuilderBuild;
        Object obj = listBuilderBuild.get(listBuilderBuild.getSize() - 1);
        int size3 = listBuilderBuild.getSize();
        int i3 = 0;
        while (i3 < size3) {
            Cubic cubic8 = (Cubic) this.cubics.get(i3);
            Cubic cubic9 = (Cubic) obj;
            if (Math.abs(cubic8.points[0] - cubic9.getAnchor1X()) > 1.0E-4f || Math.abs(cubic8.points[1] - cubic9.getAnchor1Y()) > 1.0E-4f) {
                throw new IllegalArgumentException("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
            }
            i3++;
            obj = cubic8;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RoundedPolygon) {
            return Intrinsics.areEqual(this.features, ((RoundedPolygon) obj).features);
        }
        return false;
    }

    public final int hashCode() {
        return this.features.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[RoundedPolygon. Cubics = ");
        sb.append(CollectionsKt.joinToString$default(this.cubics, null, null, null, null, 63));
        sb.append(" || Features = ");
        sb.append(CollectionsKt.joinToString$default(this.features, null, null, null, null, 63));
        sb.append(" || Center = (");
        long j = this.center;
        sb.append(PointKt.m807getXDnnuFBc(j));
        sb.append(", ");
        sb.append(PointKt.m808getYDnnuFBc(j));
        sb.append(")]");
        return sb.toString();
    }
}
