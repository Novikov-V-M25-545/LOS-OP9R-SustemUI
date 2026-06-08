package kotlin;

import java.lang.invoke.VarHandle;
import kotlin.Result;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ResultKt {
    public static final Result.Failure createFailure(Throwable th) {
        Result.Failure failure = new Result.Failure();
        failure.exception = th;
        VarHandle.storeStoreFence();
        return failure;
    }

    public static final void throwOnFailure(Object obj) {
        if (obj instanceof Result.Failure) {
            throw ((Result.Failure) obj).exception;
        }
    }
}
