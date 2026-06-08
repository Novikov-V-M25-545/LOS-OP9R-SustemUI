package kotlinx.coroutines;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ThreadLocalEventLoop {
    public static final ThreadLocal ref = new ThreadLocal();

    public static EventLoopImplBase getEventLoop$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        ThreadLocal threadLocal = ref;
        EventLoopImplBase eventLoopImplBase = (EventLoopImplBase) threadLocal.get();
        if (eventLoopImplBase != null) {
            return eventLoopImplBase;
        }
        Thread threadCurrentThread = Thread.currentThread();
        BlockingEventLoop blockingEventLoop = new BlockingEventLoop();
        blockingEventLoop.thread = threadCurrentThread;
        VarHandle.storeStoreFence();
        threadLocal.set(blockingEventLoop);
        return blockingEventLoop;
    }
}
