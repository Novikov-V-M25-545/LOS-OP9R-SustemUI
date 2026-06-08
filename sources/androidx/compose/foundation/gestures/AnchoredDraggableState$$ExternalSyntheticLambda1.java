package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnchoredDraggableState$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AnchoredDraggableState f$0;

    public /* synthetic */ AnchoredDraggableState$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke() {
        /*
            r4 = this;
            int r0 = r4.$r8$classId
            androidx.compose.foundation.gestures.AnchoredDraggableState r4 = r4.f$0
            switch(r0) {
                case 0: goto L64;
                case 1: goto L1c;
                case 2: goto L17;
                default: goto L7;
            }
        L7:
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r0 = r4.getAnchors()
            androidx.compose.runtime.DerivedSnapshotState r4 = r4.targetValue$delegate
            java.lang.Object r4 = r4.getValue()
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r4)
            return r1
        L17:
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r4 = r4.getAnchors()
            return r4
        L1c:
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r0 = r4.getAnchors()
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r4.settledValue$delegate
            java.lang.Object r1 = r1.getValue()
            float r0 = r0.positionOf(r1)
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r1 = r4.getAnchors()
            androidx.compose.runtime.DerivedSnapshotState r2 = r4.targetValue$delegate
            java.lang.Object r2 = r2.getValue()
            float r1 = r1.positionOf(r2)
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 != 0) goto L5d
            r3 = 897988541(0x358637bd, float:1.0E-6)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L5d
            float r4 = r4.requireOffset()
            float r4 = r4 - r0
            float r4 = r4 / r1
            int r0 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r0 >= 0) goto L56
            r4 = 0
            goto L5f
        L56:
            r0 = 1065353199(0x3f7fffef, float:0.999999)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L5f
        L5d:
            r4 = 1065353216(0x3f800000, float:1.0)
        L5f:
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            return r4
        L64:
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r4.dragTarget$delegate
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r4.currentValue$delegate
            androidx.compose.runtime.ParcelableSnapshotMutableFloatState r2 = r4.offset$delegate
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto L91
            float r0 = r2.getFloatValue()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L8d
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r4 = r4.getAnchors()
            float r0 = r2.getFloatValue()
            java.lang.Object r0 = r4.closestAnchor(r0)
            if (r0 != 0) goto L91
            java.lang.Object r0 = r1.getValue()
            goto L91
        L8d:
            java.lang.Object r0 = r1.getValue()
        L91:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableState$$ExternalSyntheticLambda1.invoke():java.lang.Object");
    }
}
