package androidx.compose.runtime.tooling;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.changelist.OperationErrorContext;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CompositionErrorContextImpl implements OperationErrorContext, CoroutineContext.Element {
    public static final Key Key = new Key();
    public ComposerImpl composer;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Key implements CoroutineContext.Key {
        public final String toString() {
            return "CompositionErrorContext";
        }
    }

    public final void attachComposeStackTrace(Throwable th, Object obj) {
        CompositionErrorContextImpl$$ExternalSyntheticLambda0 compositionErrorContextImpl$$ExternalSyntheticLambda0 = new CompositionErrorContextImpl$$ExternalSyntheticLambda0();
        compositionErrorContextImpl$$ExternalSyntheticLambda0.f$0 = this;
        compositionErrorContextImpl$$ExternalSyntheticLambda0.f$1 = obj;
        VarHandle.storeStoreFence();
        ComposeStackTraceKt.tryAttachComposeStackTrace(th, compositionErrorContextImpl$$ExternalSyntheticLambda0);
    }

    @Override // androidx.compose.runtime.changelist.OperationErrorContext
    public final List buildStackTrace(Integer num) {
        return this.composer.parentStackTrace();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(CoroutineContext.Key key) {
        return CoroutineContext.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key getKey() {
        return Key;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key key) {
        return CoroutineContext.DefaultImpls.minusKey(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.DefaultImpls.plus(this, coroutineContext);
    }
}
