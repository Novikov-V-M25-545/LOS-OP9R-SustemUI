package com.android.compose.ui.util;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MathHelpersKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.android.compose.animation.scene.Scale lerp(com.android.compose.animation.scene.Scale r10, com.android.compose.animation.scene.Scale r11, float r12) {
        /*
            long r0 = r10.pivot
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r4 = r0 & r2
            r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L1e
            long r8 = r11.pivot
            long r2 = r2 & r8
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 == 0) goto L1e
            long r0 = androidx.compose.ui.geometry.OffsetKt.m387lerpWko1d7g(r12, r0, r8)
            goto L23
        L1e:
            if (r4 == 0) goto L21
            goto L23
        L21:
            long r0 = r11.pivot
        L23:
            com.android.compose.animation.scene.Scale r2 = new com.android.compose.animation.scene.Scale
            float r3 = r10.scaleX
            float r4 = r11.scaleX
            float r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r3, r4, r12)
            float r10 = r10.scaleY
            float r11 = r11.scaleY
            float r10 = androidx.compose.ui.util.MathHelpersKt.lerp(r10, r11, r12)
            r2.<init>(r3, r10, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.ui.util.MathHelpersKt.lerp(com.android.compose.animation.scene.Scale, com.android.compose.animation.scene.Scale, float):com.android.compose.animation.scene.Scale");
    }

    /* JADX INFO: renamed from: lerp-e0twbBA, reason: not valid java name */
    public static final long m856lerpe0twbBA(float f, long j, long j2) {
        return (((long) androidx.compose.ui.util.MathHelpersKt.lerp((int) (j >> 32), f, (int) (j2 >> 32))) << 32) | (((long) androidx.compose.ui.util.MathHelpersKt.lerp((int) (j & 4294967295L), f, (int) (j2 & 4294967295L))) & 4294967295L);
    }
}
