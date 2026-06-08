package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AtomicLong {
    public static final AtomicLongFieldUpdater FU = AtomicLongFieldUpdater.newUpdater(AtomicLong.class, "value");
    public volatile long value;

    public final long addAndGet(long j) {
        return FU.addAndGet(this, j);
    }

    public final boolean compareAndSet(long j, long j2) {
        return FU.compareAndSet(this, j, j2);
    }

    public final String toString() {
        return String.valueOf(this.value);
    }
}
