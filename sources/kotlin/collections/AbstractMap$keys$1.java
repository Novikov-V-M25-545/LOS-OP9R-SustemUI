package kotlin.collections;

import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AbstractMap$keys$1 extends AbstractSet {
    public /* synthetic */ AbstractMap this$0;

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.this$0.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return this.this$0.getSize();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Iterator it = this.this$0.getEntries().iterator();
        AbstractMap$keys$1$iterator$1 abstractMap$keys$1$iterator$1 = new AbstractMap$keys$1$iterator$1(0);
        abstractMap$keys$1$iterator$1.$entryIterator = it;
        VarHandle.storeStoreFence();
        return abstractMap$keys$1$iterator$1;
    }
}
