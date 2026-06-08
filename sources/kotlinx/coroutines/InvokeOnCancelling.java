package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;
import kotlinx.atomicfu.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class InvokeOnCancelling extends JobNode {
    public AtomicBoolean _invoked;
    public Function1 handler;

    @Override // kotlinx.coroutines.JobNode
    public final boolean getOnCancelling() {
        return true;
    }

    @Override // kotlinx.coroutines.JobNode
    public final void invoke(Throwable th) {
        if (this._invoked.compareAndSet()) {
            ((JobKt__JobKt$invokeOnCompletion$1) this.handler).invoke(th);
        }
    }
}
