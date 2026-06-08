package kotlinx.coroutines.android;

import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HandlerContext$scheduleResumeAfterDelay$block$1 implements Runnable {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ HandlerContext this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$continuation.resumeUndispatched(this.this$0);
    }
}
