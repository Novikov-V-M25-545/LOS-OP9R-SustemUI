package dagger.internal;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SetBuilder {
    public List contributions;

    public static SetBuilder newSetBuilder(int i) {
        SetBuilder setBuilder = new SetBuilder();
        setBuilder.contributions = new ArrayList(i);
        VarHandle.storeStoreFence();
        return setBuilder;
    }

    public final void add(Object obj) {
        List list = this.contributions;
        obj.getClass();
        list.add(obj);
    }

    public final void addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        this.contributions.addAll(collection);
    }

    public final Set build() {
        return this.contributions.isEmpty() ? Collections.EMPTY_SET : ((ArrayList) this.contributions).size() == 1 ? Collections.singleton(((ArrayList) this.contributions).get(0)) : Collections.unmodifiableSet(new HashSet(this.contributions));
    }
}
