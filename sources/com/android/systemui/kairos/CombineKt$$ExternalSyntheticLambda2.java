package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.StateImplKt;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CombineKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Iterable f$0;
    public /* synthetic */ NameData f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Iterable iterable = this.f$0;
        NameData nameData = this.f$1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((State) it.next()).getInit$frameworks__base__packages__SystemUI__utils__kairos__android_common__kairos());
        }
        int size = arrayList.size();
        CombineKt$$ExternalSyntheticLambda5 combineKt$$ExternalSyntheticLambda5 = new CombineKt$$ExternalSyntheticLambda5();
        combineKt$$ExternalSyntheticLambda5.f$0 = arrayList;
        VarHandle.storeStoreFence();
        return size <= 0 ? StateImplKt.constState(nameData, EmptyList.INSTANCE) : StateImplKt.zipStateList(nameData, size, new Init(nameData, combineKt$$ExternalSyntheticLambda5));
    }
}
