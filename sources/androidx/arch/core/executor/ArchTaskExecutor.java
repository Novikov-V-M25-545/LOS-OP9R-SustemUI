package androidx.arch.core.executor;

import androidx.arch.core.executor.DefaultTaskExecutor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ArchTaskExecutor extends TaskExecutor {
    public static final ArchTaskExecutor$$ExternalSyntheticLambda0 sIOThreadExecutor = new ArchTaskExecutor$$ExternalSyntheticLambda0();
    public static volatile ArchTaskExecutor sInstance;
    public final DefaultTaskExecutor mDefaultTaskExecutor;
    public final DefaultTaskExecutor mDelegate;

    public ArchTaskExecutor() {
        DefaultTaskExecutor defaultTaskExecutor = new DefaultTaskExecutor();
        defaultTaskExecutor.mLock = new Object();
        DefaultTaskExecutor.AnonymousClass1 anonymousClass1 = new DefaultTaskExecutor.AnonymousClass1();
        anonymousClass1.mThreadId = new AtomicInteger(0);
        VarHandle.storeStoreFence();
        defaultTaskExecutor.mDiskIO = Executors.newFixedThreadPool(4, anonymousClass1);
        VarHandle.storeStoreFence();
        this.mDefaultTaskExecutor = defaultTaskExecutor;
        this.mDelegate = defaultTaskExecutor;
    }

    public static ArchTaskExecutor getInstance() {
        if (sInstance != null) {
            return sInstance;
        }
        synchronized (ArchTaskExecutor.class) {
            try {
                if (sInstance == null) {
                    sInstance = new ArchTaskExecutor();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sInstance;
    }
}
