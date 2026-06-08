package kotlinx.coroutines.sync;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MutexImpl$CancellableContinuationWithOwner$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ MutexImpl f$0;
    public /* synthetic */ MutexImpl.CancellableContinuationWithOwner f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MutexImpl mutexImpl = this.f$0;
        mutexImpl.owner.value = null;
        mutexImpl.unlock(null);
        return Unit.INSTANCE;
    }
}
