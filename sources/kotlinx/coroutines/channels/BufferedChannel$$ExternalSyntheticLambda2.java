package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BufferedChannel$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ Object f$0;
    public /* synthetic */ BufferedChannel f$1;
    public /* synthetic */ SelectImplementation f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f$0;
        BufferedChannel bufferedChannel = this.f$1;
        SelectImplementation selectImplementation = this.f$2;
        if (obj4 != BufferedChannelKt.CHANNEL_CLOSED) {
            OnUndeliveredElementKt.callUndeliveredElement(bufferedChannel.onUndeliveredElement, obj4, selectImplementation.context);
        }
        return Unit.INSTANCE;
    }
}
