package androidx.compose.runtime.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotThreadLocal {
    public Object mainThreadValue;
    public final AtomicReference map = new AtomicReference(SnapshotThreadLocalKt.emptyThreadMap);
    public final Object writeMutex = new Object();

    public final Object get() {
        long jCurrentThreadId = Thread_jvmKt.currentThreadId();
        if (jCurrentThreadId == Thread_androidKt.MainThreadId) {
            return this.mainThreadValue;
        }
        ThreadMap threadMap = (ThreadMap) this.map.get();
        int iFind = threadMap.find(jCurrentThreadId);
        if (iFind >= 0) {
            return threadMap.values[iFind];
        }
        return null;
    }

    public final void set(Object obj) {
        long jCurrentThreadId = Thread_jvmKt.currentThreadId();
        if (jCurrentThreadId == Thread_androidKt.MainThreadId) {
            this.mainThreadValue = obj;
            return;
        }
        synchronized (this.writeMutex) {
            ThreadMap threadMap = (ThreadMap) this.map.get();
            int iFind = threadMap.find(jCurrentThreadId);
            if (iFind < 0) {
                this.map.set(threadMap.newWith(jCurrentThreadId, obj));
            } else {
                threadMap.values[iFind] = obj;
            }
        }
    }
}
