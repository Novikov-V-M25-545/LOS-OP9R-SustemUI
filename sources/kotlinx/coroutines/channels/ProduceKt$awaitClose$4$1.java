package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProduceKt$awaitClose$4$1 implements Function1 {
    public /* synthetic */ CancellableContinuationImpl $cont;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CancellableContinuationImpl cancellableContinuationImpl = this.$cont;
        Unit unit = Unit.INSTANCE;
        cancellableContinuationImpl.resumeWith(unit);
        return unit;
    }
}
