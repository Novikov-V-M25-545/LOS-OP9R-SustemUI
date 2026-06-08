package kotlinx.atomicfu;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AtomicInt {
    public static final AtomicIntegerFieldUpdater FU = AtomicIntegerFieldUpdater.newUpdater(AtomicInt.class, "value");
    public volatile int value;

    public final int decrementAndGet() {
        return FU.decrementAndGet(this);
    }

    public final int incrementAndGet() {
        return FU.incrementAndGet(this);
    }

    public final String toString() {
        return String.valueOf(this.value);
    }
}
