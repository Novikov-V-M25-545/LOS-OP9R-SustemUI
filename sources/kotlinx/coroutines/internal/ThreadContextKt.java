package kotlinx.coroutines.internal;

import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ThreadContextElement;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ThreadContextKt {
    public static final Symbol NO_THREAD_ELEMENTS = new Symbol("NO_THREAD_ELEMENTS");
    public static final ThreadContextKt$$ExternalSyntheticLambda0 countAll;
    public static final ThreadContextKt$$ExternalSyntheticLambda0 findOne;
    public static final ThreadContextKt$$ExternalSyntheticLambda0 updateState;

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlinx.coroutines.internal.ThreadContextKt$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlinx.coroutines.internal.ThreadContextKt$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r0v3, types: [kotlinx.coroutines.internal.ThreadContextKt$$ExternalSyntheticLambda0] */
    static {
        final int i = 0;
        countAll = new Function2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                        if (!(element instanceof ThreadContextElement)) {
                            return obj;
                        }
                        Integer num = obj instanceof Integer ? (Integer) obj : null;
                        int iIntValue = num != null ? num.intValue() : 1;
                        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
                    case 1:
                        ThreadContextElement threadContextElement = (ThreadContextElement) obj;
                        CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                        if (threadContextElement != null) {
                            return threadContextElement;
                        }
                        if (element2 instanceof ThreadContextElement) {
                            return (ThreadContextElement) element2;
                        }
                        return null;
                    default:
                        ThreadState threadState = (ThreadState) obj;
                        CoroutineContext.Element element3 = (CoroutineContext.Element) obj2;
                        if (element3 instanceof ThreadContextElement) {
                            ThreadContextElement threadContextElement2 = (ThreadContextElement) element3;
                            Object objUpdateThreadContext = threadContextElement2.updateThreadContext(threadState.context);
                            Object[] objArr = threadState.values;
                            int i2 = threadState.i;
                            objArr[i2] = objUpdateThreadContext;
                            ThreadContextElement[] threadContextElementArr = threadState.elements;
                            threadState.i = i2 + 1;
                            threadContextElementArr[i2] = threadContextElement2;
                        }
                        return threadState;
                }
            }
        };
        final int i2 = 1;
        findOne = new Function2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                        if (!(element instanceof ThreadContextElement)) {
                            return obj;
                        }
                        Integer num = obj instanceof Integer ? (Integer) obj : null;
                        int iIntValue = num != null ? num.intValue() : 1;
                        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
                    case 1:
                        ThreadContextElement threadContextElement = (ThreadContextElement) obj;
                        CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                        if (threadContextElement != null) {
                            return threadContextElement;
                        }
                        if (element2 instanceof ThreadContextElement) {
                            return (ThreadContextElement) element2;
                        }
                        return null;
                    default:
                        ThreadState threadState = (ThreadState) obj;
                        CoroutineContext.Element element3 = (CoroutineContext.Element) obj2;
                        if (element3 instanceof ThreadContextElement) {
                            ThreadContextElement threadContextElement2 = (ThreadContextElement) element3;
                            Object objUpdateThreadContext = threadContextElement2.updateThreadContext(threadState.context);
                            Object[] objArr = threadState.values;
                            int i22 = threadState.i;
                            objArr[i22] = objUpdateThreadContext;
                            ThreadContextElement[] threadContextElementArr = threadState.elements;
                            threadState.i = i22 + 1;
                            threadContextElementArr[i22] = threadContextElement2;
                        }
                        return threadState;
                }
            }
        };
        final int i3 = 2;
        updateState = new Function2() { // from class: kotlinx.coroutines.internal.ThreadContextKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i3) {
                    case 0:
                        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                        if (!(element instanceof ThreadContextElement)) {
                            return obj;
                        }
                        Integer num = obj instanceof Integer ? (Integer) obj : null;
                        int iIntValue = num != null ? num.intValue() : 1;
                        return iIntValue == 0 ? element : Integer.valueOf(iIntValue + 1);
                    case 1:
                        ThreadContextElement threadContextElement = (ThreadContextElement) obj;
                        CoroutineContext.Element element2 = (CoroutineContext.Element) obj2;
                        if (threadContextElement != null) {
                            return threadContextElement;
                        }
                        if (element2 instanceof ThreadContextElement) {
                            return (ThreadContextElement) element2;
                        }
                        return null;
                    default:
                        ThreadState threadState = (ThreadState) obj;
                        CoroutineContext.Element element3 = (CoroutineContext.Element) obj2;
                        if (element3 instanceof ThreadContextElement) {
                            ThreadContextElement threadContextElement2 = (ThreadContextElement) element3;
                            Object objUpdateThreadContext = threadContextElement2.updateThreadContext(threadState.context);
                            Object[] objArr = threadState.values;
                            int i22 = threadState.i;
                            objArr[i22] = objUpdateThreadContext;
                            ThreadContextElement[] threadContextElementArr = threadState.elements;
                            threadState.i = i22 + 1;
                            threadContextElementArr[i22] = threadContextElement2;
                        }
                        return threadState;
                }
            }
        };
    }

    public static final void restoreThreadContext(CoroutineContext coroutineContext, Object obj) {
        if (obj == NO_THREAD_ELEMENTS) {
            return;
        }
        if (!(obj instanceof ThreadState)) {
            ((ThreadContextElement) coroutineContext.fold(null, findOne)).restoreThreadContext(obj);
            return;
        }
        ThreadState threadState = (ThreadState) obj;
        ThreadContextElement[] threadContextElementArr = threadState.elements;
        int length = threadContextElementArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            ThreadContextElement threadContextElement = threadContextElementArr[length];
            threadContextElement.getClass();
            threadContextElement.restoreThreadContext(threadState.values[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }

    public static final Object threadContextElements(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, countAll);
        objFold.getClass();
        return objFold;
    }

    public static final Object updateThreadContext(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = threadContextElements(coroutineContext);
        }
        if (obj == 0) {
            return NO_THREAD_ELEMENTS;
        }
        if (!(obj instanceof Integer)) {
            return ((ThreadContextElement) obj).updateThreadContext(coroutineContext);
        }
        int iIntValue = ((Number) obj).intValue();
        ThreadState threadState = new ThreadState();
        threadState.context = coroutineContext;
        threadState.values = new Object[iIntValue];
        threadState.elements = new ThreadContextElement[iIntValue];
        VarHandle.storeStoreFence();
        return coroutineContext.fold(threadState, updateState);
    }
}
