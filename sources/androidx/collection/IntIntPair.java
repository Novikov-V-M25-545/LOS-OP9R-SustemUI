package androidx.collection;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IntIntPair {
    public long packedValue;

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ IntIntPair m3boximpl(long j) {
        IntIntPair intIntPair = new IntIntPair();
        intIntPair.packedValue = j;
        VarHandle.storeStoreFence();
        return intIntPair;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4constructorimpl(int i, int i2) {
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof IntIntPair) && this.packedValue == ((IntIntPair) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        long j = this.packedValue;
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        return IntIntPair$$ExternalSyntheticOutline0.m(sb, (int) (j & 4294967295L), ')');
    }
}
