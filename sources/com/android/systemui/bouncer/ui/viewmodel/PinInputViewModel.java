package com.android.systemui.bouncer.ui.viewmodel;

import com.android.systemui.bouncer.ui.viewmodel.EntryToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PinInputViewModel {
    public final List input;

    public PinInputViewModel(List list) {
        Collection<Pair> collection;
        this.input = list;
        if (!(CollectionsKt.firstOrNull(list) instanceof EntryToken.ClearAll)) {
            throw new IllegalArgumentException("input does not begin with a ClearAll token");
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ArrayList arrayList = new ArrayList();
            Object next = it.next();
            while (it.hasNext()) {
                Object next2 = it.next();
                arrayList.add(new Pair(next, next2));
                next = next2;
            }
            collection = arrayList;
        } else {
            collection = EmptyList.INSTANCE;
        }
        if (collection == null || !collection.isEmpty()) {
            for (Pair pair : collection) {
                if (ComparisonsKt___ComparisonsJvmKt.compareValues(Integer.valueOf(((EntryToken) pair.getFirst()).getSequenceNumber()), Integer.valueOf(((EntryToken) pair.getSecond()).getSequenceNumber())) >= 0) {
                    throw new IllegalArgumentException("EntryTokens are not sorted by their sequenceNumber");
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PinInputViewModel) && Intrinsics.areEqual(this.input, ((PinInputViewModel) obj).input);
    }

    public final List getInput() {
        return this.input;
    }

    public final int hashCode() {
        return this.input.hashCode();
    }

    public final String toString() {
        return "PinInputViewModel(input=" + this.input + ")";
    }
}
