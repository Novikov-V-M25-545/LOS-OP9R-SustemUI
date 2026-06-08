package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function3;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackedMobileIconViewModelKairos$$ExternalSyntheticLambda0 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MobileIconViewModelKairos mobileIconViewModelKairos;
        Map map = (Map) obj2;
        Integer num = (Integer) obj3;
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        if (num != null && (mobileIconViewModelKairos = (MobileIconViewModelKairos) map.get(num)) != null) {
            listBuilderCreateListBuilder.add(mobileIconViewModelKairos);
        }
        CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(map.values());
        StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10 stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10 = new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10(0);
        stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10.f$0 = num;
        VarHandle.storeStoreFence();
        CollectionsKt__MutableCollectionsKt.addAll(listBuilderCreateListBuilder, SequencesKt.filter(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence, stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10));
        return listBuilderCreateListBuilder.build();
    }
}
