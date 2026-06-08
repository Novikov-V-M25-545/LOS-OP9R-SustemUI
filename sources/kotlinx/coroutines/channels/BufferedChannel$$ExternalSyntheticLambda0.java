package kotlinx.coroutines.channels;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BufferedChannel$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ BufferedChannel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BufferedChannel bufferedChannel = this.f$0;
        BufferedChannel$$ExternalSyntheticLambda2 bufferedChannel$$ExternalSyntheticLambda2 = new BufferedChannel$$ExternalSyntheticLambda2();
        bufferedChannel$$ExternalSyntheticLambda2.f$0 = obj3;
        bufferedChannel$$ExternalSyntheticLambda2.f$1 = bufferedChannel;
        bufferedChannel$$ExternalSyntheticLambda2.f$2 = (SelectImplementation) obj;
        VarHandle.storeStoreFence();
        return bufferedChannel$$ExternalSyntheticLambda2;
    }
}
