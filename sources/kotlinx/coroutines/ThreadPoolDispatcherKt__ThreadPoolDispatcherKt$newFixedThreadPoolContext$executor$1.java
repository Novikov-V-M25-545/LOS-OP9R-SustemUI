package kotlinx.coroutines;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ThreadPoolDispatcherKt__ThreadPoolDispatcherKt$newFixedThreadPoolContext$executor$1 implements ThreadFactory {
    public /* synthetic */ int $nThreads;
    public /* synthetic */ AtomicInteger $threadNo;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.$nThreads == 1 ? "SystemUIBg" : SubMenuBuilder$$ExternalSyntheticOutline0.m(this.$threadNo.incrementAndGet(), "SystemUIBg-"));
        thread.setDaemon(true);
        return thread;
    }
}
