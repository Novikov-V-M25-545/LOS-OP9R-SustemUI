package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StateFlowKt {
    public static final Symbol NONE = new Symbol("NONE");
    public static final Symbol PENDING = new Symbol("PENDING");

    public static final StateFlowImpl MutableStateFlow(Object obj) {
        if (obj == null) {
            obj = NullSurrogateKt.NULL;
        }
        StateFlowImpl stateFlowImpl = new StateFlowImpl();
        stateFlowImpl._state = AtomicFU.atomic(obj);
        VarHandle.storeStoreFence();
        return stateFlowImpl;
    }
}
