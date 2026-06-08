package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Latch$await$2$2 implements Function1 {
    public /* synthetic */ CancellableContinuationImpl $co;
    public /* synthetic */ Latch this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Latch latch = this.this$0;
        Object obj2 = latch.lock;
        CancellableContinuationImpl cancellableContinuationImpl = this.$co;
        synchronized (obj2) {
            latch.awaiters.remove(cancellableContinuationImpl);
        }
        return Unit.INSTANCE;
    }
}
