package kotlinx.coroutines;

import android.os.Trace;
import com.android.app.tracing.coroutines.CoroutineTraceName;
import com.android.app.tracing.coroutines.TraceContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CoroutineContextKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Ref$ObjectRef f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        boolean z = this.f$1;
        CoroutineContext coroutineContext = (CoroutineContext) obj;
        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
        if (!(element instanceof TraceContextElement)) {
            return coroutineContext.plus(element);
        }
        CoroutineContext coroutineContext2 = (CoroutineContext) ref$ObjectRef.element;
        CoroutineTraceName.Key key = CoroutineTraceName.Key;
        CoroutineContext.Element element2 = coroutineContext2.get(key);
        if (element2 == null) {
            return coroutineContext.plus(z ? ((TraceContextElement) element).copyForChild() : (TraceContextElement) element);
        }
        ref$ObjectRef.element = ((CoroutineContext) ref$ObjectRef.element).minusKey(key);
        TraceContextElement traceContextElement = (TraceContextElement) element;
        try {
            Trace.traceBegin(4096L, traceContextElement.mergeForChildTraceMessage);
            CoroutineTraceName coroutineTraceName = (CoroutineTraceName) element2.get(key);
            TraceContextElement traceContextElementCreateChildContext = traceContextElement.createChildContext(coroutineTraceName != null ? coroutineTraceName.name : null);
            Trace.traceEnd(4096L);
            return coroutineContext.plus(traceContextElementCreateChildContext);
        } catch (Throwable th) {
            Trace.traceEnd(4096L);
            throw th;
        }
    }
}
