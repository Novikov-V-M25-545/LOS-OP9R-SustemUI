package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyLayoutScrollScopeKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Ref$FloatRef f$1;
    public /* synthetic */ LazyLayoutScrollScope f$2;

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[PHI: r2
  0x001e: PHI (r2v7 float) = (r2v4 float), (r2v11 float) binds: [B:12:0x0033, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r5) {
        /*
            r4 = this;
            float r0 = r4.f$0
            kotlin.jvm.internal.Ref$FloatRef r1 = r4.f$1
            androidx.compose.foundation.lazy.layout.LazyLayoutScrollScope r4 = r4.f$2
            androidx.compose.animation.core.AnimationScope r5 = (androidx.compose.animation.core.AnimationScope) r5
            r2 = 0
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto L21
            androidx.compose.runtime.ParcelableSnapshotMutableState r2 = r5.value$delegate
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r3 <= 0) goto L1e
            goto L1f
        L1e:
            r0 = r2
        L1f:
            r2 = r0
            goto L36
        L21:
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 >= 0) goto L36
            androidx.compose.runtime.ParcelableSnapshotMutableState r2 = r5.value$delegate
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r3 >= 0) goto L1e
            goto L1f
        L36:
            float r0 = r1.element
            float r0 = r2 - r0
            float r4 = r4.scrollBy(r0)
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L53
            androidx.compose.runtime.ParcelableSnapshotMutableState r4 = r5.value$delegate
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L53
            goto L56
        L53:
            r5.cancelAnimation()
        L56:
            float r4 = r1.element
            float r4 = r4 + r0
            r1.element = r4
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutScrollScopeKt$$ExternalSyntheticLambda1.invoke(java.lang.Object):java.lang.Object");
    }
}
