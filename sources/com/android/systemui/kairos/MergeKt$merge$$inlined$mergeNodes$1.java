package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.MuxDeferredKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MergeKt$merge$$inlined$mergeNodes$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Iterable $this_merge$inlined;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                EvalScope evalScope = (EvalScope) obj;
                Iterable iterable = this.$this_merge$inlined;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add((EventsImpl) EventsKt.getInit((Events) it.next()).connect(evalScope));
                }
                return MuxDeferredKt.asIterableWithIndex(arrayList);
            default:
                EvalScope evalScope2 = (EvalScope) obj;
                Iterable iterable2 = this.$this_merge$inlined;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable2, 10));
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((EventsImpl) EventsKt.getInit((Events) it2.next()).connect(evalScope2));
                }
                return MuxDeferredKt.asIterableWithIndex(arrayList2);
        }
    }
}
