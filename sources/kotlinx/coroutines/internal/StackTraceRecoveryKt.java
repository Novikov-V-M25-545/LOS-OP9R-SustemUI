package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StackTraceRecoveryKt {
    public static final /* synthetic */ int $r8$clinit = 0;

    static {
        Object objCreateFailure;
        Object objCreateFailure2;
        StackTraceElement stackTraceElement = new Exception().getStackTrace()[0];
        new StackTraceElement("_COROUTINE._BOUNDARY", "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objCreateFailure = Class.forName("kotlin.coroutines.jvm.internal.BaseContinuationImpl").getCanonicalName();
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
        }
        try {
            objCreateFailure2 = StackTraceRecoveryKt.class.getCanonicalName();
        } catch (Throwable th2) {
            objCreateFailure2 = ResultKt.createFailure(th2);
        }
        if (Result.m2649exceptionOrNullimpl(objCreateFailure2) != null) {
            objCreateFailure2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}
