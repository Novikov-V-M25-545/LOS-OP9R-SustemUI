package androidx.compose.ui.text.android;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HorizontalPositionCache {
    public int cachedKey;
    public float cachedValue;
    public TextLayout layout;

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float get(int r6, boolean r7, boolean r8, boolean r9) {
        /*
            r5 = this;
            androidx.compose.ui.text.android.TextLayout r0 = r5.layout
            r1 = 1
            r2 = 0
            if (r7 == 0) goto L1b
            android.text.Layout r3 = r0.layout
            int r3 = androidx.compose.ui.text.android.LayoutCompat_androidKt.getLineForOffset(r3, r6, r7)
            android.text.Layout r4 = r0.layout
            int r4 = r4.getLineStart(r3)
            int r3 = r0.getLineEnd(r3)
            if (r6 == r4) goto L1d
            if (r6 != r3) goto L1b
            goto L1d
        L1b:
            r3 = r2
            goto L1e
        L1d:
            r3 = r1
        L1e:
            int r4 = r6 * 4
            if (r9 == 0) goto L26
            if (r3 == 0) goto L2b
            r1 = r2
            goto L2b
        L26:
            if (r3 == 0) goto L2a
            r1 = 2
            goto L2b
        L2a:
            r1 = 3
        L2b:
            int r4 = r4 + r1
            int r1 = r5.cachedKey
            if (r1 != r4) goto L33
            float r5 = r5.cachedValue
            return r5
        L33:
            if (r9 == 0) goto L3a
            float r6 = r0.getPrimaryHorizontal(r6, r7)
            goto L3e
        L3a:
            float r6 = r0.getSecondaryHorizontal(r6, r7)
        L3e:
            if (r8 == 0) goto L44
            r5.cachedKey = r4
            r5.cachedValue = r6
        L44:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.android.HorizontalPositionCache.get(int, boolean, boolean, boolean):float");
    }
}
