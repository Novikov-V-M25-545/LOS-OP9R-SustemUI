package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1 implements SnapLayoutInfoProvider {
    public /* synthetic */ Function1 $positionalThreshold;
    public /* synthetic */ AnchoredDraggableState $state;
    public /* synthetic */ AnchoredDraggableKt$$ExternalSyntheticLambda2 $velocityThreshold;

    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    public final float calculateApproachOffset(float f, float f2) {
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float calculateSnapOffset(float r10) {
        /*
            r9 = this;
            androidx.compose.foundation.gestures.AnchoredDraggableState r0 = r9.$state
            float r1 = r0.requireOffset()
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r2 = r0.getAnchors()
            kotlin.jvm.functions.Function1 r3 = r9.$positionalThreshold
            androidx.compose.foundation.gestures.AnchoredDraggableKt$$ExternalSyntheticLambda2 r9 = r9.$velocityThreshold
            boolean r4 = java.lang.Float.isNaN(r1)
            if (r4 != 0) goto Laa
            float r4 = java.lang.Math.abs(r10)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            r6 = 0
            r7 = 1
            if (r4 <= 0) goto L21
            r4 = r7
            goto L22
        L21:
            r4 = r6
        L22:
            if (r4 == 0) goto L2a
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 <= 0) goto L2a
            r5 = r7
            goto L2b
        L2a:
            r5 = r6
        L2b:
            if (r4 != 0) goto L35
            java.lang.Object r9 = r2.closestAnchor(r1)
            r9.getClass()
            goto L9a
        L35:
            float r10 = java.lang.Math.abs(r10)
            java.lang.Object r9 = r9.invoke()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            float r9 = java.lang.Math.abs(r9)
            int r9 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
            if (r9 < 0) goto L53
            java.lang.Object r9 = r2.closestAnchor(r1, r5)
            r9.getClass()
            goto L9a
        L53:
            java.lang.Object r9 = r2.closestAnchor(r1, r6)
            r9.getClass()
            float r10 = r2.positionOf(r9)
            java.lang.Object r4 = r2.closestAnchor(r1, r7)
            r4.getClass()
            float r2 = r2.positionOf(r4)
            float r8 = r10 - r2
            float r8 = java.lang.Math.abs(r8)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            java.lang.Object r3 = r3.invoke(r8)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r3 = java.lang.Math.abs(r3)
            if (r5 == 0) goto L84
            goto L85
        L84:
            r10 = r2
        L85:
            float r10 = r10 - r1
            float r10 = java.lang.Math.abs(r10)
            int r10 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r10 < 0) goto L8f
            r6 = r7
        L8f:
            if (r6 != r7) goto L94
            if (r5 == 0) goto L9a
            goto L99
        L94:
            if (r6 != 0) goto La4
            if (r5 == 0) goto L99
            goto L9a
        L99:
            r9 = r4
        L9a:
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r10 = r0.getAnchors()
            float r9 = r10.positionOf(r9)
            float r9 = r9 - r1
            return r9
        La4:
            kotlin.NoWhenBranchMatchedException r9 = new kotlin.NoWhenBranchMatchedException
            r9.<init>()
            throw r9
        Laa:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "The offset provided to computeTarget must not be NaN."
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableKt$AnchoredDraggableLayoutInfoProvider$1.calculateSnapOffset(float):float");
    }
}
