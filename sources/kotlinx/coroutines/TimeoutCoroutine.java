package kotlinx.coroutines;

import kotlinx.coroutines.internal.ScopeCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TimeoutCoroutine extends ScopeCoroutine implements Runnable {
    public long time;

    @Override // kotlinx.coroutines.JobSupport
    public final String nameString$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() {
        return super.nameString$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() + "(timeMillis=" + this.time + ")";
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.time;
        DelayKt.getDelay(this.context);
        cancelImpl$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(new TimeoutCancellationException("Timed out waiting for " + j + " ms", this));
    }
}
