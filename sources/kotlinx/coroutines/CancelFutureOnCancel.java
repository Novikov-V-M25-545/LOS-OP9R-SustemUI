package kotlinx.coroutines;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CancelFutureOnCancel implements CancelHandler {
    public Future future;

    @Override // kotlinx.coroutines.CancelHandler
    public final void invoke(Throwable th) {
        this.future.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.future + "]";
    }
}
