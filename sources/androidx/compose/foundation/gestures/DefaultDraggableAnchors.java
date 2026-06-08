package androidx.compose.foundation.gestures;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultDraggableAnchors {
    public final float[] anchors;
    public final List keys;
    public final int size;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v5, types: [kotlin.collections.EmptyList] */
    public DefaultDraggableAnchors(List list, float[] fArr) {
        Object objSingletonList;
        this.keys = list;
        this.anchors = fArr;
        if (!(list.size() == fArr.length)) {
            StringBuilder sb = new StringBuilder("DraggableAnchors were constructed with inconsistent key-value sizes. Keys: ");
            sb.append(list);
            sb.append(" | Anchors: ");
            int length = fArr.length;
            if (length == 0) {
                objSingletonList = EmptyList.INSTANCE;
            } else if (length != 1) {
                objSingletonList = new ArrayList(fArr.length);
                for (float f : fArr) {
                    objSingletonList.add(Float.valueOf(f));
                }
            } else {
                objSingletonList = Collections.singletonList(Float.valueOf(fArr[0]));
            }
            sb.append(objSingletonList);
            InlineClassHelperKt.throwIllegalArgumentException(sb.toString());
        }
        this.size = this.anchors.length;
    }

    public final Object closestAnchor(float f) {
        float[] fArr = this.anchors;
        int length = fArr.length;
        int i = -1;
        float f2 = Float.POSITIVE_INFINITY;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i3 + 1;
            float fAbs = Math.abs(f - fArr[i2]);
            if (fAbs <= f2) {
                i = i3;
                f2 = fAbs;
            }
            i2++;
            i3 = i4;
        }
        return this.keys.get(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefaultDraggableAnchors)) {
            return false;
        }
        DefaultDraggableAnchors defaultDraggableAnchors = (DefaultDraggableAnchors) obj;
        return Intrinsics.areEqual(this.keys, defaultDraggableAnchors.keys) && Arrays.equals(this.anchors, defaultDraggableAnchors.anchors) && this.size == defaultDraggableAnchors.size;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.anchors) + (this.keys.hashCode() * 31)) * 31) + this.size;
    }

    public final float maxPosition() {
        Float fValueOf;
        float[] fArr = this.anchors;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float fMax = fArr[0];
            int i = 1;
            int length = fArr.length - 1;
            if (1 <= length) {
                while (true) {
                    fMax = Math.max(fMax, fArr[i]);
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
            fValueOf = Float.valueOf(fMax);
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        return Float.NaN;
    }

    public final float minPosition() {
        Float fValueOf;
        float[] fArr = this.anchors;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float fMin = fArr[0];
            int i = 1;
            int length = fArr.length - 1;
            if (1 <= length) {
                while (true) {
                    fMin = Math.min(fMin, fArr[i]);
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
            fValueOf = Float.valueOf(fMin);
        }
        if (fValueOf != null) {
            return fValueOf.floatValue();
        }
        return Float.NaN;
    }

    public final float positionOf(Object obj) {
        int iIndexOf = this.keys.indexOf(obj);
        AnchoredDraggableKt$$ExternalSyntheticLambda0 anchoredDraggableKt$$ExternalSyntheticLambda0 = AnchoredDraggableKt.GetOrNan;
        if (iIndexOf >= 0) {
            float[] fArr = this.anchors;
            if (iIndexOf < fArr.length) {
                return fArr[iIndexOf];
            }
        }
        anchoredDraggableKt$$ExternalSyntheticLambda0.invoke(Integer.valueOf(iIndexOf));
        return Float.valueOf(Float.NaN).floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DraggableAnchors(anchors={"
            r0.<init>(r1)
            r1 = 0
        L8:
            int r2 = r7.size
            if (r1 >= r2) goto L4a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.util.List r4 = r7.keys
            java.lang.Object r4 = kotlin.collections.CollectionsKt.getOrNull(r1, r4)
            r3.append(r4)
            r4 = 61
            r3.append(r4)
            androidx.compose.foundation.gestures.AnchoredDraggableKt$$ExternalSyntheticLambda0 r4 = androidx.compose.foundation.gestures.AnchoredDraggableKt.GetOrNan
            if (r1 < 0) goto L2b
            float[] r5 = r7.anchors
            int r6 = r5.length
            if (r1 >= r6) goto L2b
            r4 = r5[r1]
            goto L34
        L2b:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r4.invoke(r5)
            r4 = 2143289344(0x7fc00000, float:NaN)
        L34:
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            int r2 = r2 + (-1)
            if (r1 >= r2) goto L47
            java.lang.String r2 = ", "
            r0.append(r2)
        L47:
            int r1 = r1 + 1
            goto L8
        L4a:
            java.lang.String r7 = "})"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DefaultDraggableAnchors.toString():java.lang.String");
    }

    public final Object closestAnchor(float f, boolean z) {
        float[] fArr = this.anchors;
        int length = fArr.length;
        int i = -1;
        int i2 = 0;
        float f2 = Float.POSITIVE_INFINITY;
        int i3 = 0;
        while (i2 < length) {
            float f3 = fArr[i2];
            int i4 = i3 + 1;
            float f4 = z ? f3 - f : f - f3;
            if (f4 < 0.0f) {
                f4 = Float.POSITIVE_INFINITY;
            }
            if (f4 <= f2) {
                i = i3;
                f2 = f4;
            }
            i2++;
            i3 = i4;
        }
        return this.keys.get(i);
    }
}
