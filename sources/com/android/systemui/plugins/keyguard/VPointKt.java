package com.android.systemui.plugins.keyguard;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VPointKt {
    private static final long X_MASK = -4294967296L;
    private static final long Y_MASK = 4294967295L;

    /* JADX INFO: Access modifiers changed from: private */
    public static final long pack(int i, int i2) {
        return (((long) i2) & Y_MASK) | ((((long) i) << 32) & X_MASK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: unpackX-VKZWuLQ, reason: not valid java name */
    public static final int m2452unpackXVKZWuLQ(long j) {
        return (int) ((j & X_MASK) >>> 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: unpackY-VKZWuLQ, reason: not valid java name */
    public static final int m2453unpackYVKZWuLQ(long j) {
        return (int) (j & Y_MASK);
    }
}
