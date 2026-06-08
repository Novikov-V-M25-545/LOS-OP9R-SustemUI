package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.NetworkScope;
import com.android.systemui.kairos.internal.StateImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CombineKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ List f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = this.f$0;
        NetworkScope networkScope = (NetworkScope) obj;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((StateImpl) ((Init) it.next()).connect(networkScope));
        }
        return arrayList;
    }
}
