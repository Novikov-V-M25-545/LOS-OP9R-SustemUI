package com.android.systemui.plugins.keyguard;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VRectKt {
    private static final long BOTTOM_MASK = 65535;
    private static final long LEFT_MASK = -281474976710656L;
    private static final long RIGHT_MASK = 4294901760L;
    private static final long TOP_MASK = 281470681743360L;

    /* JADX INFO: Access modifiers changed from: private */
    public static final long pack(short s, short s2, short s3, short s4) {
        return ((((long) s2) << 32) & TOP_MASK) | ((((long) s) << 48) & LEFT_MASK) | ((((long) s3) << 16) & RIGHT_MASK) | (((long) s4) & BOTTOM_MASK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: unpackBottom-VKZWuLQ, reason: not valid java name */
    public static final short m2513unpackBottomVKZWuLQ(long j) {
        return (short) (j & BOTTOM_MASK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: unpackLeft-VKZWuLQ, reason: not valid java name */
    public static final short m2514unpackLeftVKZWuLQ(long j) {
        return (short) ((j & LEFT_MASK) >>> 48);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: unpackRight-VKZWuLQ, reason: not valid java name */
    public static final short m2515unpackRightVKZWuLQ(long j) {
        return (short) ((j & RIGHT_MASK) >>> 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: unpackTop-VKZWuLQ, reason: not valid java name */
    public static final short m2516unpackTopVKZWuLQ(long j) {
        return (short) ((j & TOP_MASK) >>> 32);
    }
}
