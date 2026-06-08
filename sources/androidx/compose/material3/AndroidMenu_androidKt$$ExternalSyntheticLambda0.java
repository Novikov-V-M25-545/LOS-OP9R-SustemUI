package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidMenu_androidKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ MutableState f$0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001d  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
        /*
            r10 = this;
            androidx.compose.runtime.MutableState r10 = r10.f$0
            androidx.compose.ui.unit.IntRect r11 = (androidx.compose.ui.unit.IntRect) r11
            androidx.compose.ui.unit.IntRect r12 = (androidx.compose.ui.unit.IntRect) r12
            float r0 = androidx.compose.material3.MenuKt.MenuVerticalMargin
            int r0 = r12.left
            int r1 = r12.bottom
            int r2 = r12.right
            int r3 = r12.top
            int r4 = r11.right
            int r5 = r11.top
            int r6 = r11.bottom
            int r7 = r11.left
            r8 = 1065353216(0x3f800000, float:1.0)
            r9 = 0
            if (r0 < r4) goto L1f
        L1d:
            r11 = r9
            goto L3f
        L1f:
            if (r2 > r7) goto L23
            r11 = r8
            goto L3f
        L23:
            int r4 = r12.getWidth()
            if (r4 != 0) goto L2a
            goto L1d
        L2a:
            int r4 = java.lang.Math.max(r7, r0)
            int r11 = r11.right
            int r11 = java.lang.Math.min(r11, r2)
            int r11 = r11 + r4
            int r11 = r11 / 2
            int r11 = r11 - r0
            float r11 = (float) r11
            int r0 = r12.getWidth()
            float r0 = (float) r0
            float r11 = r11 / r0
        L3f:
            if (r3 < r6) goto L43
        L41:
            r8 = r9
            goto L61
        L43:
            if (r1 > r5) goto L46
            goto L61
        L46:
            int r0 = r12.getHeight()
            if (r0 != 0) goto L4d
            goto L41
        L4d:
            int r0 = java.lang.Math.max(r5, r3)
            int r1 = java.lang.Math.min(r6, r1)
            int r1 = r1 + r0
            int r1 = r1 / 2
            int r1 = r1 - r3
            float r0 = (float) r1
            int r12 = r12.getHeight()
            float r12 = (float) r12
            float r8 = r0 / r12
        L61:
            long r11 = androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(r11, r8)
            androidx.compose.ui.graphics.TransformOrigin r11 = androidx.compose.ui.graphics.TransformOrigin.m463boximpl(r11)
            r10.setValue(r11)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.AndroidMenu_androidKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
