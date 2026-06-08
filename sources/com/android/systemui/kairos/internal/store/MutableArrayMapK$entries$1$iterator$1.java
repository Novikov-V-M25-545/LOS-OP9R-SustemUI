package com.android.systemui.kairos.internal.store;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MutableArrayMapK$entries$1$iterator$1 implements Iterator, KMappedMarker {
    public int cursor;
    public int nextIndex;
    public /* synthetic */ MutableArrayMapK this$0;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int length = this.this$0.storage.length;
        int i2 = this.nextIndex;
        if (i2 >= length) {
            return false;
        }
        if (i2 != this.cursor) {
            return true;
        }
        do {
            i = this.nextIndex + 1;
            this.nextIndex = i;
            if (i >= length) {
                return false;
            }
        } while (this.this$0.storage[i] == null);
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.nextIndex;
        this.cursor = i;
        Map.Entry entry = this.this$0.storage[i];
        entry.getClass();
        return entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.cursor;
        if (i >= 0) {
            Map.Entry[] entryArr = this.this$0.storage;
            if (i < entryArr.length) {
                Map.Entry entry = entryArr[i];
                entryArr[i] = null;
                if (entry != null) {
                    return;
                }
            }
        }
        throw new IllegalStateException("Check failed.");
    }
}
