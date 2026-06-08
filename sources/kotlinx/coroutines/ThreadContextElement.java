package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ThreadContextElement extends CoroutineContext.Element {
    void restoreThreadContext(Object obj);

    Object updateThreadContext(CoroutineContext coroutineContext);
}
