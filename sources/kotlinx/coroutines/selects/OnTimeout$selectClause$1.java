package kotlinx.coroutines.selects;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class OnTimeout$selectClause$1 extends FunctionReferenceImpl implements Function3 {
    public static final OnTimeout$selectClause$1 INSTANCE = new OnTimeout$selectClause$1();

    public OnTimeout$selectClause$1() {
        super(3, OnTimeout.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OnTimeout onTimeout = (OnTimeout) obj;
        SelectImplementation selectImplementation = (SelectImplementation) obj2;
        long j = onTimeout.timeMillis;
        Unit unit = Unit.INSTANCE;
        if (j <= 0) {
            selectImplementation.internalResult = unit;
            return unit;
        }
        OnTimeout$register$action$1 onTimeout$register$action$1 = new OnTimeout$register$action$1();
        onTimeout$register$action$1.$select = selectImplementation;
        onTimeout$register$action$1.this$0 = onTimeout;
        VarHandle.storeStoreFence();
        CoroutineContext coroutineContext = selectImplementation.context;
        selectImplementation.disposableHandleOrSegment = DelayKt.getDelay(coroutineContext).invokeOnTimeout(j, onTimeout$register$action$1, coroutineContext);
        return unit;
    }
}
