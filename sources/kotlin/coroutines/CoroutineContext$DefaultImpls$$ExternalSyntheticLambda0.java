package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CoroutineContext$DefaultImpls$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineContext.Element element = (CoroutineContext.Element) obj2;
        CoroutineContext coroutineContextMinusKey = ((CoroutineContext) obj).minusKey(element.getKey());
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if (coroutineContextMinusKey == emptyCoroutineContext) {
            return element;
        }
        ContinuationInterceptor$Key continuationInterceptor$Key = ContinuationInterceptor$Key.$$INSTANCE;
        CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) coroutineContextMinusKey.get(continuationInterceptor$Key);
        if (coroutineDispatcher == null) {
            return new CombinedContext(coroutineContextMinusKey, element);
        }
        CoroutineContext coroutineContextMinusKey2 = coroutineContextMinusKey.minusKey(continuationInterceptor$Key);
        return coroutineContextMinusKey2 == emptyCoroutineContext ? new CombinedContext(element, coroutineDispatcher) : new CombinedContext(new CombinedContext(coroutineContextMinusKey2, element), coroutineDispatcher);
    }
}
