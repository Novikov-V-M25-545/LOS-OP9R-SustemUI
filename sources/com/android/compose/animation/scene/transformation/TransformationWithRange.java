package com.android.compose.animation.scene.transformation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransformationWithRange {
    public final TransformationRange range;
    public final Transformation transformation;

    public TransformationWithRange(Transformation transformation, TransformationRange transformationRange) {
        this.transformation = transformation;
        this.range = transformationRange;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformationWithRange)) {
            return false;
        }
        TransformationWithRange transformationWithRange = (TransformationWithRange) obj;
        return Intrinsics.areEqual(this.transformation, transformationWithRange.transformation) && Intrinsics.areEqual(this.range, transformationWithRange.range);
    }

    public final int hashCode() {
        int iHashCode = this.transformation.hashCode() * 31;
        TransformationRange transformationRange = this.range;
        return iHashCode + (transformationRange == null ? 0 : transformationRange.hashCode());
    }

    public final String toString() {
        return "TransformationWithRange(transformation=" + this.transformation + ", range=" + this.range + ")";
    }
}
