package androidx.compose.material3;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ModalBottomSheetKt$$ExternalSyntheticLambda12 implements Function2 {
    public /* synthetic */ SheetState f$0;

    /* JADX WARN: Removed duplicated region for block: B:23:0x008a A[PHI: r9
  0x008a: PHI (r9v9 androidx.compose.material3.SheetValue) = 
  (r9v8 androidx.compose.material3.SheetValue)
  (r9v11 androidx.compose.material3.SheetValue)
  (r9v12 androidx.compose.material3.SheetValue)
 binds: [B:22:0x0088, B:14:0x0070, B:17:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
        /*
            r9 = this;
            androidx.compose.material3.SheetState r9 = r9.f$0
            androidx.compose.ui.unit.IntSize r10 = (androidx.compose.ui.unit.IntSize) r10
            androidx.compose.ui.unit.Constraints r11 = (androidx.compose.ui.unit.Constraints) r11
            long r0 = r11.value
            int r11 = androidx.compose.ui.unit.Constraints.m725getMaxHeightimpl(r0)
            float r11 = (float) r11
            androidx.compose.material3.internal.MapDraggableAnchors r0 = new androidx.compose.material3.internal.MapDraggableAnchors
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            androidx.compose.material3.SheetValue r2 = androidx.compose.material3.SheetValue.Hidden
            java.lang.Float r3 = java.lang.Float.valueOf(r11)
            r1.put(r2, r3)
            long r3 = r10.packedValue
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r3 = (int) r3
            float r3 = (float) r3
            r4 = 2
            float r7 = (float) r4
            float r7 = r11 / r7
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 <= 0) goto L3c
            androidx.compose.material3.SheetValue r3 = androidx.compose.material3.SheetValue.PartiallyExpanded
            r7 = 1073741824(0x40000000, float:2.0)
            float r7 = r11 / r7
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r1.put(r3, r7)
        L3c:
            long r7 = r10.packedValue
            long r5 = r5 & r7
            int r10 = (int) r5
            if (r10 == 0) goto L52
            androidx.compose.material3.SheetValue r3 = androidx.compose.material3.SheetValue.Expanded
            float r10 = (float) r10
            float r11 = r11 - r10
            r10 = 0
            float r10 = java.lang.Math.max(r10, r11)
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            r1.put(r3, r10)
        L52:
            r0.<init>(r1)
            androidx.compose.material3.internal.AnchoredDraggableState r9 = r9.anchoredDraggableState
            androidx.compose.runtime.DerivedSnapshotState r9 = r9.targetValue$delegate
            java.lang.Object r9 = r9.getValue()
            androidx.compose.material3.SheetValue r9 = (androidx.compose.material3.SheetValue) r9
            int r9 = r9.ordinal()
            if (r9 == 0) goto L8b
            r10 = 1
            if (r9 == r10) goto L82
            if (r9 != r4) goto L7c
            androidx.compose.material3.SheetValue r9 = androidx.compose.material3.SheetValue.PartiallyExpanded
            boolean r10 = r1.containsKey(r9)
            if (r10 == 0) goto L73
            goto L8a
        L73:
            androidx.compose.material3.SheetValue r9 = androidx.compose.material3.SheetValue.Expanded
            boolean r10 = r1.containsKey(r9)
            if (r10 == 0) goto L8b
            goto L8a
        L7c:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        L82:
            androidx.compose.material3.SheetValue r9 = androidx.compose.material3.SheetValue.Expanded
            boolean r10 = r1.containsKey(r9)
            if (r10 == 0) goto L8b
        L8a:
            r2 = r9
        L8b:
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r0, r2)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ModalBottomSheetKt$$ExternalSyntheticLambda12.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
