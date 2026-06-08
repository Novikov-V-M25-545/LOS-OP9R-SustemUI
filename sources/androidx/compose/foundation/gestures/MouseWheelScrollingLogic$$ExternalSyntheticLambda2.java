package androidx.compose.foundation.gestures;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MouseWheelScrollingLogic$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ MouseWheelScrollingLogic f$1;
    public /* synthetic */ ScrollingLogic$nestedScrollScope$1 f$2;
    public /* synthetic */ MouseWheelScrollingLogic$dispatchMouseWheelScroll$3$$ExternalSyntheticLambda0 f$3;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.jvm.internal.Ref$FloatRef r0 = r5.f$0
            androidx.compose.foundation.gestures.MouseWheelScrollingLogic r1 = r5.f$1
            androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1 r2 = r5.f$2
            androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3$$ExternalSyntheticLambda0 r5 = r5.f$3
            androidx.compose.animation.core.AnimationScope r6 = (androidx.compose.animation.core.AnimationScope) r6
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = r6.value$delegate
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r4 = r0.element
            float r3 = r3 - r4
            boolean r4 = androidx.compose.foundation.gestures.MouseWheelScrollableKt.access$isLowScrollingDelta(r3)
            if (r4 != 0) goto L34
            float r1 = r1.dispatchMouseWheelScroll(r2, r3)
            float r1 = r3 - r1
            boolean r1 = androidx.compose.foundation.gestures.MouseWheelScrollableKt.access$isLowScrollingDelta(r1)
            if (r1 != 0) goto L2f
            r6.cancelAnimation()
            goto L49
        L2f:
            float r1 = r0.element
            float r1 = r1 + r3
            r0.element = r1
        L34:
            float r0 = r0.element
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r5 = r5.invoke(r0)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L49
            r6.cancelAnimation()
        L49:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticLambda2.invoke(java.lang.Object):java.lang.Object");
    }
}
