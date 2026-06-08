package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Iterators$SingletonIterator extends UnmodifiableIterator {
    public boolean done;
    public Object value;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.done;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.done) {
            throw new NoSuchElementException();
        }
        this.done = true;
        return this.value;
    }
}
