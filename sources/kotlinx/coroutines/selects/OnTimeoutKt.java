package kotlinx.coroutines.selects;

import java.lang.invoke.VarHandle;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.selects.SelectImplementation.ClauseData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class OnTimeoutKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onTimeout(SelectImplementation selectImplementation, long j, Function1 function1) {
        OnTimeout onTimeout = new OnTimeout();
        onTimeout.timeMillis = j;
        VarHandle.storeStoreFence();
        OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.INSTANCE;
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, onTimeout$selectClause$1);
        selectImplementation.register(selectImplementation.new ClauseData(onTimeout, onTimeout$selectClause$1, SelectKt$DUMMY_PROCESS_RESULT_FUNCTION$1.INSTANCE, SelectKt.PARAM_CLAUSE_0, (SuspendLambda) function1, null), false);
    }
}
