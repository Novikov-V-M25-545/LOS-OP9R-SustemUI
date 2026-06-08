package androidx.concurrent.futures;

import com.google.common.util.concurrent.AbstractFuture;
import java.util.concurrent.ExecutionException;
import kotlin.ResultKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ToContinuation implements Runnable {
    public CancellableContinuationImpl continuation;
    public AbstractFuture futureToObserve;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.futureToObserve.isCancelled()) {
            this.continuation.cancel(null);
            return;
        }
        try {
            this.continuation.resumeWith(AbstractResolvableFuture.getUninterruptibly(this.futureToObserve));
        } catch (ExecutionException e) {
            CancellableContinuationImpl cancellableContinuationImpl = this.continuation;
            Throwable cause = e.getCause();
            cause.getClass();
            cancellableContinuationImpl.resumeWith(ResultKt.createFailure(cause));
        }
    }
}
