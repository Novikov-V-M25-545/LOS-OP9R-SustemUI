package com.android.app.tracing.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class CoroutineTraceName implements CoroutineContext.Element {
    public static final Key Key = new Key();
    public final String name;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Key implements CoroutineContext.Key {
    }

    public CoroutineTraceName(String str) {
        this.name = str;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(CoroutineContext.Key key) {
        CoroutineContext.Element element;
        boolean z = key instanceof CoroutineDispatcher.Key;
        Key key2 = Key;
        if (z) {
            CoroutineDispatcher.Key key3 = (CoroutineDispatcher.Key) key;
            if ((key2 == key3 || key3.topmostKey == key2) && (element = (CoroutineContext.Element) key3.safeCast.invoke(this)) != null) {
                return element;
            }
        } else if (key2 == key) {
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key getKey() {
        return Key;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key key) {
        boolean z = key instanceof CoroutineDispatcher.Key;
        Key key2 = Key;
        if (!z) {
            return key2 == key ? EmptyCoroutineContext.INSTANCE : this;
        }
        CoroutineDispatcher.Key key3 = (CoroutineDispatcher.Key) key;
        return ((key2 == key3 || key3.topmostKey == key2) && ((CoroutineContext.Element) key3.safeCast.invoke(this)) != null) ? EmptyCoroutineContext.INSTANCE : this;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.DefaultImpls.plus(this, coroutineContext);
    }
}
