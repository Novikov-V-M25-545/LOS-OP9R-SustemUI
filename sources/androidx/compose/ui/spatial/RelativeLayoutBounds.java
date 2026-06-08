package androidx.compose.ui.spatial;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.OnLayoutRectChangedNode;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RelativeLayoutBounds {
    public final long bottomRight;
    public final OnLayoutRectChangedNode node;
    public final long screenOffset;
    public final long topLeft;
    public final float[] viewToWindowMatrix;
    public final long windowOffset;
    public final long windowSize;

    public RelativeLayoutBounds(long j, long j2, long j3, long j4, long j5, float[] fArr, OnLayoutRectChangedNode onLayoutRectChangedNode) {
        this.topLeft = j;
        this.bottomRight = j2;
        this.windowOffset = j3;
        this.screenOffset = j4;
        this.windowSize = j5;
        this.viewToWindowMatrix = fArr;
        this.node = onLayoutRectChangedNode;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L5
            goto L65
        L5:
            r1 = 0
            if (r7 == 0) goto L66
            java.lang.Class<androidx.compose.ui.spatial.RelativeLayoutBounds> r2 = androidx.compose.ui.spatial.RelativeLayoutBounds.class
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L11
            goto L66
        L11:
            androidx.compose.ui.spatial.RelativeLayoutBounds r7 = (androidx.compose.ui.spatial.RelativeLayoutBounds) r7
            long r2 = r6.topLeft
            long r4 = r7.topLeft
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L1c
            goto L66
        L1c:
            long r2 = r6.bottomRight
            long r4 = r7.bottomRight
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L25
            goto L66
        L25:
            long r2 = r6.windowSize
            long r4 = r7.windowSize
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L2e
            goto L66
        L2e:
            long r2 = r6.windowOffset
            long r4 = r7.windowOffset
            boolean r2 = androidx.compose.ui.unit.IntOffset.m750equalsimpl0(r2, r4)
            if (r2 != 0) goto L39
            goto L66
        L39:
            long r2 = r6.screenOffset
            long r4 = r7.screenOffset
            boolean r2 = androidx.compose.ui.unit.IntOffset.m750equalsimpl0(r2, r4)
            if (r2 != 0) goto L44
            goto L66
        L44:
            float[] r2 = r7.viewToWindowMatrix
            float[] r3 = r6.viewToWindowMatrix
            if (r3 != 0) goto L50
            if (r2 != 0) goto L4e
            r2 = r0
            goto L57
        L4e:
            r2 = r1
            goto L57
        L50:
            if (r2 != 0) goto L53
            goto L4e
        L53:
            boolean r2 = r3.equals(r2)
        L57:
            if (r2 != 0) goto L5a
            goto L66
        L5a:
            androidx.compose.ui.layout.OnLayoutRectChangedNode r6 = r6.node
            androidx.compose.ui.layout.OnLayoutRectChangedNode r7 = r7.node
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L65
            goto L66
        L65:
            return r0
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.spatial.RelativeLayoutBounds.equals(java.lang.Object):boolean");
    }

    public final IntRect getBoundsInScreen() {
        char c;
        long j;
        IntRect intRect;
        long j2 = this.screenOffset;
        long j3 = this.bottomRight;
        long j4 = this.topLeft;
        float[] fArr = this.viewToWindowMatrix;
        if (fArr == null) {
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            return new IntRect(((int) (j4 >> 32)) + i, ((int) j4) + i2, ((int) (j3 >> 32)) + i, ((int) j3) + i2);
        }
        int i3 = (int) (j4 >> 32);
        int i4 = (int) j4;
        int i5 = (int) (j3 >> 32);
        int i6 = (int) j3;
        long j5 = this.windowOffset;
        if (fArr != null) {
            float f = i3;
            float f2 = i4;
            float f3 = i5;
            float f4 = i6;
            Rect rect = new Rect(f, f2, f3, f4);
            if (fArr.length < 16) {
                c = ' ';
                j = 4294967295L;
            } else {
                float f5 = fArr[0];
                float f6 = fArr[1];
                float f7 = fArr[3];
                float f8 = fArr[4];
                float f9 = fArr[5];
                float f10 = fArr[7];
                float f11 = fArr[12];
                float f12 = fArr[13];
                float f13 = fArr[15];
                float f14 = f7 * f;
                float f15 = f10 * f2;
                float f16 = 1.0f / ((f14 + f15) + f13);
                j = 4294967295L;
                if ((Float.floatToRawIntBits(f16) & Integer.MAX_VALUE) >= 2139095040) {
                    f16 = 0.0f;
                }
                float f17 = f5 * f;
                float f18 = f8 * f2;
                c = ' ';
                float f19 = (f17 + f18 + f11) * f16;
                float f20 = f * f6;
                float f21 = f2 * f9;
                float f22 = (f20 + f21 + f12) * f16;
                float f23 = f10 * f4;
                float f24 = 1.0f / ((f14 + f23) + f13);
                if ((Float.floatToRawIntBits(f24) & Integer.MAX_VALUE) >= 2139095040) {
                    f24 = 0.0f;
                }
                float f25 = f8 * f4;
                float f26 = (f17 + f25 + f11) * f24;
                float f27 = f9 * f4;
                float f28 = (f20 + f27 + f12) * f24;
                float f29 = f7 * f3;
                float f30 = 1.0f / ((f29 + f15) + f13);
                float f31 = f5 * f3;
                float f32 = (Float.floatToRawIntBits(f30) & Integer.MAX_VALUE) < 2139095040 ? f30 : 0.0f;
                float f33 = (f31 + f18 + f11) * f32;
                float f34 = f6 * f3;
                float f35 = (f21 + f34 + f12) * f32;
                float f36 = 1.0f / ((f29 + f23) + f13);
                if ((Float.floatToRawIntBits(f36) & Integer.MAX_VALUE) >= 2139095040) {
                    f36 = 0.0f;
                }
                float f37 = (f31 + f25 + f11) * f36;
                float f38 = (f34 + f27 + f12) * f36;
                rect = new Rect(Math.min(f19, Math.min(f26, Math.min(f33, f37))), Math.min(f22, Math.min(f28, Math.min(f35, f38))), Math.max(f19, Math.max(f26, Math.max(f33, f37))), Math.max(f22, Math.max(f28, Math.max(f35, f38))));
            }
            intRect = IntRectKt.roundToIntRect(rect);
        } else {
            c = ' ';
            j = 4294967295L;
            int i7 = ((int) (j2 >> 32)) - ((int) (j5 >> 32));
            int i8 = ((int) (j2 & 4294967295L)) - ((int) (j5 & 4294967295L));
            intRect = new IntRect(i3 + i7, i4 + i8, i5 + i7, i6 + i8);
        }
        int i9 = (int) (j5 >> c);
        int i10 = (int) (j5 & j);
        return new IntRect(intRect.left + i9, intRect.top + i10, intRect.right + i9, intRect.bottom + i10);
    }

    public final int hashCode() {
        int iM = Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Scale$$ExternalSyntheticOutline0.m(Long.hashCode(this.topLeft) * 31, 31, this.bottomRight), 31, this.windowSize), 31, this.windowOffset), 31, this.screenOffset);
        float[] fArr = this.viewToWindowMatrix;
        return this.node.hashCode() + ((iM + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}
