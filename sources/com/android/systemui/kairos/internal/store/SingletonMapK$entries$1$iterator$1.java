package com.android.systemui.kairos.internal.store;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SingletonMapK$entries$1$iterator$1 implements Iterator, KMappedMarker {
    public boolean done;
    public /* synthetic */ SingletonMapK this$0;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return (this.this$0.value == NoValue.INSTANCE || this.done) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.done = true;
        return TypeIntrinsics.asMutableMapEntry(this.this$0.value);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.done) {
            SingletonMapK singletonMapK = this.this$0;
            Object obj = singletonMapK.value;
            NoValue noValue = NoValue.INSTANCE;
            if (obj != noValue) {
                singletonMapK.value = noValue;
                return;
            }
        }
        throw new IllegalStateException();
    }
}
