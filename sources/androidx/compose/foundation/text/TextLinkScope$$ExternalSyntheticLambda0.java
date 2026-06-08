package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextLinkScope$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ TextLinkScope$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r11) {
        /*
            r10 = this;
            int r0 = r10.$r8$classId
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            androidx.compose.foundation.text.TextLinkScope r0 = r10.f$0
            java.lang.Object r10 = r10.f$1
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            androidx.compose.runtime.DisposableEffectScope r11 = (androidx.compose.runtime.DisposableEffectScope) r11
            androidx.compose.runtime.snapshots.SnapshotStateList r11 = r0.annotators
            r11.add(r10)
            androidx.compose.foundation.text.TextLinkScope$StyleAnnotation$lambda$24$lambda$23$$inlined$onDispose$1 r11 = new androidx.compose.foundation.text.TextLinkScope$StyleAnnotation$lambda$24$lambda$23$$inlined$onDispose$1
            r11.<init>()
            r11.this$0 = r0
            r11.$block$inlined = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            return r11
        L1f:
            androidx.compose.foundation.text.TextLinkScope r0 = r10.f$0
            java.lang.Object r10 = r10.f$1
            androidx.compose.ui.text.AnnotatedString$Range r10 = (androidx.compose.ui.text.AnnotatedString.Range) r10
            androidx.compose.ui.graphics.ReusableGraphicsLayerScope r11 = (androidx.compose.ui.graphics.ReusableGraphicsLayerScope) r11
            androidx.compose.ui.text.AnnotatedString r1 = r0.text
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r0.textLayoutResult$delegate
            java.lang.Object r2 = r0.getValue()
            androidx.compose.ui.text.TextLayoutResult r2 = (androidx.compose.ui.text.TextLayoutResult) r2
            r3 = 0
            if (r2 == 0) goto L39
            androidx.compose.ui.text.TextLayoutInput r2 = r2.layoutInput
            androidx.compose.ui.text.AnnotatedString r2 = r2.text
            goto L3a
        L39:
            r2 = r3
        L3a:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 1
            if (r1 != 0) goto L43
        L41:
            r5 = r3
            goto L98
        L43:
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            if (r0 == 0) goto L41
            androidx.compose.ui.text.MultiParagraph r1 = r0.multiParagraph
            androidx.compose.ui.text.AnnotatedString$Range r10 = androidx.compose.foundation.text.TextLinkScope.calculateVisibleLinkRange(r10, r0)
            if (r10 != 0) goto L54
            goto L41
        L54:
            int r4 = r10.end
            int r10 = r10.start
            androidx.compose.ui.graphics.AndroidPath r5 = r0.getPathForRange(r10, r4)
            androidx.compose.ui.geometry.Rect r6 = r0.getBoundingBox(r10)
            int r4 = r4 - r2
            androidx.compose.ui.geometry.Rect r0 = r0.getBoundingBox(r4)
            int r10 = r1.getLineForOffset(r10)
            int r1 = r1.getLineForOffset(r4)
            if (r10 != r1) goto L78
            float r10 = r0.left
            float r0 = r6.left
            float r10 = java.lang.Math.min(r10, r0)
            goto L79
        L78:
            r10 = 0
        L79:
            float r0 = r6.top
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r6 = (long) r10
            int r10 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r10
            r10 = 32
            long r6 = r6 << r10
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r8
            long r0 = r0 | r6
            r6 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r0 = r0 ^ r6
            r5.m427translatek4lQ0M(r0)
        L98:
            if (r5 == 0) goto La4
            androidx.compose.foundation.text.TextLinkScope$shapeForRange$1$1 r3 = new androidx.compose.foundation.text.TextLinkScope$shapeForRange$1$1
            r3.<init>()
            r3.$it = r5
            java.lang.invoke.VarHandle.storeStoreFence()
        La4:
            if (r3 == 0) goto Lac
            r11.setShape(r3)
            r11.setClip(r2)
        Lac:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda0.invoke(java.lang.Object):java.lang.Object");
    }
}
