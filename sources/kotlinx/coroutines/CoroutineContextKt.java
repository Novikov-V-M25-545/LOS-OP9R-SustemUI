package kotlinx.coroutines;

import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor$Key;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CoroutineContextKt {
    public static final CoroutineContext foldCopies(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, boolean z) {
        Object obj = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) coroutineContext.fold(obj, new CoroutineContextKt$$ExternalSyntheticLambda0(0))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) coroutineContext2.fold(obj, new CoroutineContextKt$$ExternalSyntheticLambda0(0))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return coroutineContext.plus(coroutineContext2);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = coroutineContext2;
        Object obj2 = EmptyCoroutineContext.INSTANCE;
        CoroutineContextKt$$ExternalSyntheticLambda1 coroutineContextKt$$ExternalSyntheticLambda1 = new CoroutineContextKt$$ExternalSyntheticLambda1();
        coroutineContextKt$$ExternalSyntheticLambda1.f$0 = ref$ObjectRef;
        coroutineContextKt$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        CoroutineContext coroutineContext3 = (CoroutineContext) coroutineContext.fold(obj2, coroutineContextKt$$ExternalSyntheticLambda1);
        if (zBooleanValue2) {
            ref$ObjectRef.element = ((CoroutineContext) ref$ObjectRef.element).fold(obj2, new CoroutineContextKt$$ExternalSyntheticLambda0(1));
        }
        return coroutineContext3.plus((CoroutineContext) ref$ObjectRef.element);
    }

    public static final CoroutineContext newCoroutineContext(CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        CoroutineContext coroutineContextFoldCopies = foldCopies(coroutineScope.getCoroutineContext(), coroutineContext, true);
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        return (coroutineContextFoldCopies == defaultScheduler || coroutineContextFoldCopies.get(ContinuationInterceptor$Key.$$INSTANCE) != null) ? coroutineContextFoldCopies : coroutineContextFoldCopies.plus(defaultScheduler);
    }

    public static final UndispatchedCoroutine updateUndispatchedCompletion(Continuation continuation, CoroutineContext coroutineContext, Object obj) {
        UndispatchedCoroutine undispatchedCoroutine = null;
        if ((continuation instanceof CoroutineStackFrame) && coroutineContext.get(UndispatchedMarker.INSTANCE) != null) {
            CoroutineStackFrame callerFrame = (CoroutineStackFrame) continuation;
            while (true) {
                if ((callerFrame instanceof DispatchedCoroutine) || (callerFrame = callerFrame.getCallerFrame()) == null) {
                    break;
                }
                if (callerFrame instanceof UndispatchedCoroutine) {
                    undispatchedCoroutine = (UndispatchedCoroutine) callerFrame;
                    break;
                }
            }
            if (undispatchedCoroutine != null) {
                undispatchedCoroutine.saveThreadContext(coroutineContext, obj);
            }
        }
        return undispatchedCoroutine;
    }
}
