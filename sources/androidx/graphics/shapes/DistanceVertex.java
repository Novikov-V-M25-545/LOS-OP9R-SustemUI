package androidx.graphics.shapes;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DistanceVertex {
    public float distance;
    public ProgressableFeature f1;
    public ProgressableFeature f2;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DistanceVertex)) {
            return false;
        }
        DistanceVertex distanceVertex = (DistanceVertex) obj;
        return Float.compare(this.distance, distanceVertex.distance) == 0 && Intrinsics.areEqual(this.f1, distanceVertex.f1) && Intrinsics.areEqual(this.f2, distanceVertex.f2);
    }

    public final int hashCode() {
        return this.f2.hashCode() + ((this.f1.hashCode() + (Float.hashCode(this.distance) * 31)) * 31);
    }

    public final String toString() {
        return "DistanceVertex(distance=" + this.distance + ", f1=" + this.f1 + ", f2=" + this.f2 + ')';
    }
}
