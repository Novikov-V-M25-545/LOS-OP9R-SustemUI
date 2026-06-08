package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda31 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ MutableState f$3;

    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r11) {
        /*
            r10 = this;
            androidx.compose.runtime.MutableState r0 = r10.f$0
            androidx.compose.runtime.MutableState r1 = r10.f$1
            androidx.compose.runtime.State r2 = r10.f$2
            androidx.compose.runtime.MutableState r10 = r10.f$3
            androidx.compose.ui.unit.IntRect r11 = (androidx.compose.ui.unit.IntRect) r11
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            r3 = 0
            if (r0 == 0) goto L1e
            r4 = 0
            long r4 = r0.mo556localToWindowMKHz9U(r4)
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m379boximpl(r4)
            goto L1f
        L1e:
            r0 = r3
        L1f:
            java.lang.Object r1 = r1.getValue()
            androidx.compose.ui.layout.LayoutCoordinates r1 = (androidx.compose.ui.layout.LayoutCoordinates) r1
            if (r1 == 0) goto L33
            androidx.compose.ui.geometry.Rect r1 = androidx.compose.ui.layout.LayoutCoordinatesKt.boundsInWindow(r1)
            long r3 = r1.m391getCenterF1C5BW0()
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m379boximpl(r3)
        L33:
            java.lang.Object r1 = r2.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L7f
            if (r0 == 0) goto L7f
            if (r3 == 0) goto L7f
            long r0 = r0.packedValue
            long r4 = com.android.systemui.communal.ui.compose.CommunalHubKt.CommunalHub$lambda$11(r10)
            long r0 = androidx.compose.ui.geometry.Offset.m384plusMKHz9U(r0, r4)
            long r0 = androidx.compose.ui.unit.IntOffsetKt.m755roundk4lQ0M(r0)
            int r10 = r11.left
            r2 = 32
            long r4 = r0 >> r2
            int r4 = (int) r4
            int r10 = r10 + r4
            int r5 = r11.top
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r6
            int r0 = (int) r0
            int r5 = r5 + r0
            int r1 = r11.right
            int r1 = r1 + r4
            int r11 = r11.bottom
            int r11 = r11 + r0
            long r3 = r3.packedValue
            long r3 = androidx.compose.ui.unit.IntOffsetKt.m755roundk4lQ0M(r3)
            long r8 = r3 >> r2
            int r0 = (int) r8
            if (r0 < r10) goto L7f
            if (r0 >= r1) goto L7f
            long r0 = r3 & r6
            int r10 = (int) r0
            if (r10 < r5) goto L7f
            if (r10 >= r11) goto L7f
            r10 = 1
            goto L80
        L7f:
            r10 = 0
        L80:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda31.invoke(java.lang.Object):java.lang.Object");
    }
}
