package kotlinx.atomicfu;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AtomicFU {
    public static final AtomicRef atomic(Object obj) {
        AtomicRef atomicRef = new AtomicRef();
        atomicRef.value = obj;
        VarHandle.storeStoreFence();
        return atomicRef;
    }

    public static final AtomicInt atomic(int i) {
        AtomicInt atomicInt = new AtomicInt();
        atomicInt.value = i;
        VarHandle.storeStoreFence();
        return atomicInt;
    }

    public static final AtomicLong atomic(long j) {
        AtomicLong atomicLong = new AtomicLong();
        atomicLong.value = j;
        VarHandle.storeStoreFence();
        return atomicLong;
    }

    public static final AtomicBoolean atomic(boolean z) {
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        atomicBoolean._value = z ? 1 : 0;
        VarHandle.storeStoreFence();
        return atomicBoolean;
    }
}
