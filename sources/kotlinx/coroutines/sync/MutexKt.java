package kotlinx.coroutines.sync;

import java.lang.invoke.VarHandle;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MutexKt {
    public static final Symbol NO_OWNER = new Symbol("NO_OWNER");

    public static final MutexImpl Mutex(boolean z) {
        MutexImpl mutexImpl = new MutexImpl(1, z ? 1 : 0);
        mutexImpl.owner = AtomicFU.atomic(z ? null : NO_OWNER);
        VarHandle.storeStoreFence();
        return mutexImpl;
    }
}
