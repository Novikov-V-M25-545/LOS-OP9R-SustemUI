package androidx.compose.material3;

import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TopAppBarMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ Placeable f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ MeasureScope f$5;
    public /* synthetic */ TopAppBarMeasurePolicy f$6;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            androidx.compose.ui.layout.Placeable r1 = r0.f$0
            int r7 = r0.f$1
            androidx.compose.ui.layout.Placeable r9 = r0.f$2
            androidx.compose.ui.layout.Placeable r15 = r0.f$3
            long r10 = r0.f$4
            androidx.compose.ui.layout.MeasureScope r8 = r0.f$5
            androidx.compose.material3.TopAppBarMeasurePolicy r12 = r0.f$6
            r0 = r20
            androidx.compose.ui.layout.Placeable$PlacementScope r0 = (androidx.compose.ui.layout.Placeable.PlacementScope) r0
            int r2 = r1.height
            int r2 = r7 - r2
            int r3 = r2 / 2
            r5 = 4
            r6 = 0
            r2 = 0
            r4 = 0
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r0, r1, r2, r3, r4, r5, r6)
            float r2 = androidx.compose.material3.AppBarKt.TopAppBarTitleInset
            int r2 = r8.mo52roundToPx0680j_4(r2)
            int r1 = r1.width
            int r1 = java.lang.Math.max(r2, r1)
            int r2 = r15.width
            androidx.compose.ui.Alignment$Horizontal r3 = r12.titleHorizontalAlignment
            int r4 = r9.width
            int r5 = androidx.compose.ui.unit.Constraints.m726getMaxWidthimpl(r10)
            androidx.compose.ui.unit.LayoutDirection r6 = androidx.compose.ui.unit.LayoutDirection.Ltr
            int r3 = r3.align(r4, r5, r6)
            if (r3 >= r1) goto L42
            int r1 = r1 - r3
        L40:
            int r3 = r3 + r1
            goto L56
        L42:
            int r1 = r9.width
            int r1 = r1 + r3
            int r4 = androidx.compose.ui.unit.Constraints.m726getMaxWidthimpl(r10)
            int r4 = r4 - r2
            if (r1 <= r4) goto L56
            int r1 = androidx.compose.ui.unit.Constraints.m726getMaxWidthimpl(r10)
            int r1 = r1 - r2
            int r2 = r9.width
            int r2 = r2 + r3
            int r1 = r1 - r2
            goto L40
        L56:
            androidx.compose.foundation.layout.Arrangement$Vertical r1 = r12.titleVerticalArrangement
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r4 = r2.getCenter()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 == 0) goto L6b
            int r1 = r9.height
            int r1 = r7 - r1
            int r1 = r1 / 2
            goto L7b
        L6b:
            androidx.compose.foundation.layout.Arrangement$Vertical r2 = r2.getBottom()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L7a
            int r1 = r9.height
            int r1 = r7 - r1
            goto L7b
        L7a:
            r1 = 0
        L7b:
            r13 = 4
            r14 = 0
            r12 = 0
            r8 = r0
            r17 = r10
            r11 = r1
            r10 = r3
            r0 = r17
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r8, r9, r10, r11, r12, r13, r14)
            int r0 = androidx.compose.ui.unit.Constraints.m726getMaxWidthimpl(r0)
            int r1 = r15.width
            int r12 = r0 - r1
            int r0 = r15.height
            int r7 = r7 - r0
            int r13 = r7 / 2
            r11 = r15
            r15 = 4
            r16 = 0
            r14 = 0
            r10 = r8
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r10, r11, r12, r13, r14, r15, r16)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TopAppBarMeasurePolicy$$ExternalSyntheticLambda0.invoke(java.lang.Object):java.lang.Object");
    }
}
