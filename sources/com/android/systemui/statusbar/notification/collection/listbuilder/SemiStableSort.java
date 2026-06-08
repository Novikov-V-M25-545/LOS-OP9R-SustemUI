package com.android.systemui.statusbar.notification.collection.listbuilder;

import com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SemiStableSort {
    public static final Companion Companion = new Companion();
    public Lazy preallocatedAdditions$delegate;
    public Lazy preallocatedMapToIndex$delegate;
    public Lazy preallocatedMapToIndexComparator$delegate;
    public Lazy preallocatedWorkspace$delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final void access$insertPreSortedElementsWithFewestMisOrderings(List list, Iterable iterable, Comparator comparator) {
            int i = 0;
            for (Object obj : iterable) {
                int size = list.size();
                int iSignum = 0;
                int i2 = 0;
                int i3 = i;
                while (i < size) {
                    iSignum += Integer.signum(comparator.compare(obj, list.get(i)));
                    if (iSignum > i2) {
                        i3 = i + 1;
                        i2 = iSignum;
                    }
                    i++;
                }
                list.add(i3, obj);
                i = i3 + 1;
            }
        }

        public final boolean isSorted(List list, Comparator comparator) {
            if (list.size() <= 1) {
                return true;
            }
            Iterator it = list.iterator();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                if (comparator.compare(next, next2) > 0) {
                    return false;
                }
                next = next2;
            }
            return true;
        }
    }

    public final ArrayList getPreallocatedAdditions() {
        return (ArrayList) this.preallocatedAdditions$delegate.getValue();
    }

    public final boolean sort(List list, ShadeListBuilder$$ExternalSyntheticLambda0 shadeListBuilder$$ExternalSyntheticLambda0, Comparator comparator) {
        Lazy lazy = this.preallocatedWorkspace$delegate;
        ((ArrayList) lazy.getValue()).clear();
        ArrayList arrayList = (ArrayList) lazy.getValue();
        List listSubList = arrayList.isEmpty() ? arrayList : null;
        if (listSubList == null) {
            listSubList = arrayList.subList(arrayList.size(), arrayList.size());
        }
        for (Object obj : list) {
            if (shadeListBuilder$$ExternalSyntheticLambda0.getRank(obj) != null) {
                listSubList.add(obj);
            }
        }
        if (listSubList.size() > 1) {
            SemiStableSort$sortTo$$inlined$sortBy$1 semiStableSort$sortTo$$inlined$sortBy$1 = new SemiStableSort$sortTo$$inlined$sortBy$1(0);
            semiStableSort$sortTo$$inlined$sortBy$1.$stableOrder$inlined = shadeListBuilder$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            CollectionsKt__MutableCollectionsJVMKt.sortWith(listSubList, semiStableSort$sortTo$$inlined$sortBy$1);
        }
        boolean zIsSorted = Companion.isSorted(listSubList, comparator);
        getPreallocatedAdditions().clear();
        ArrayList preallocatedAdditions = getPreallocatedAdditions();
        for (Object obj2 : list) {
            if (shadeListBuilder$$ExternalSyntheticLambda0.getRank(obj2) == null) {
                preallocatedAdditions.add(obj2);
            }
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(preallocatedAdditions, comparator);
        Companion.access$insertPreSortedElementsWithFewestMisOrderings(listSubList, preallocatedAdditions, comparator);
        getPreallocatedAdditions().clear();
        list.clear();
        list.addAll(arrayList);
        return zIsSorted;
    }
}
