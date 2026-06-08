package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.KairosActivatable;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KairosActivatable f$0;

    public /* synthetic */ StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        int i2 = 2;
        KairosActivatable kairosActivatable = this.f$0;
        switch (i) {
            case 0:
                StackedMobileIconViewModelKairos stackedMobileIconViewModelKairos = (StackedMobileIconViewModelKairos) kairosActivatable;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MobileIconViewModelKairos) it.next()).contentDescription);
                }
                StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 = new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2(i2);
                stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2.f$0 = stackedMobileIconViewModelKairos;
                VarHandle.storeStoreFence();
                return CombineKt.combine(arrayList, stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2);
            case 1:
                StackedMobileIconViewModelKairos stackedMobileIconViewModelKairos2 = (StackedMobileIconViewModelKairos) kairosActivatable;
                MobileIconViewModelKairos mobileIconViewModelKairos = (MobileIconViewModelKairos) CollectionsKt.firstOrNull((List) obj2);
                if (mobileIconViewModelKairos != null) {
                    return stackedMobileIconViewModelKairos2.mobileContextProvider.getMobileContextForSub(mobileIconViewModelKairos.subscriptionId, stackedMobileIconViewModelKairos2.context);
                }
                return null;
            case 2:
                StackedMobileIconViewModelKairos stackedMobileIconViewModelKairos3 = (StackedMobileIconViewModelKairos) kairosActivatable;
                List list2 = (List) obj2;
                if (list2.size() != 2 || list2.contains(null)) {
                    return null;
                }
                StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10 stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10 = new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10(1);
                stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10.f$0 = stackedMobileIconViewModelKairos3;
                VarHandle.storeStoreFence();
                return CollectionsKt.joinToString$default(list2, " ", null, null, stackedMobileIconViewModelKairos$$ExternalSyntheticLambda10, 30);
            default:
                return new Pair(Integer.valueOf(((MobileIconViewModelKairos) kairosActivatable).subscriptionId), (SignalIconModel) obj2);
        }
    }
}
