package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackedMobileIconViewModelKairos$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ StackedMobileIconViewModelKairos$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List<MobileIconViewModelKairos> list = (List) obj2;
        switch (this.$r8$classId) {
            case 0:
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (MobileIconViewModelKairos mobileIconViewModelKairos : list) {
                    StateInit stateInit = mobileIconViewModelKairos.icon;
                    StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 = new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2(3);
                    stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2.f$0 = mobileIconViewModelKairos;
                    VarHandle.storeStoreFence();
                    arrayList.add(StateKt.map(stateInit, stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2));
                }
                break;
            case 1:
                break;
            case 2:
                MobileIconViewModelKairos mobileIconViewModelKairos2 = (MobileIconViewModelKairos) CollectionsKt.firstOrNull(list);
                if (mobileIconViewModelKairos2 == null || (r3 = mobileIconViewModelKairos2.networkTypeIcon) == null) {
                }
                break;
            case 3:
                MobileIconViewModelKairos mobileIconViewModelKairos3 = (MobileIconViewModelKairos) CollectionsKt.firstOrNull(list);
                if (mobileIconViewModelKairos3 == null || (r3 = mobileIconViewModelKairos3.activityInVisible) == null) {
                }
                break;
            case 4:
                MobileIconViewModelKairos mobileIconViewModelKairos4 = (MobileIconViewModelKairos) CollectionsKt.firstOrNull(list);
                if (mobileIconViewModelKairos4 == null || (r3 = mobileIconViewModelKairos4.activityOutVisible) == null) {
                }
                break;
            case 5:
                MobileIconViewModelKairos mobileIconViewModelKairos5 = (MobileIconViewModelKairos) CollectionsKt.firstOrNull(list);
                if (mobileIconViewModelKairos5 == null || (r3 = mobileIconViewModelKairos5.activityContainerVisible) == null) {
                }
                break;
            default:
                MobileIconViewModelKairos mobileIconViewModelKairos6 = (MobileIconViewModelKairos) CollectionsKt.firstOrNull(list);
                if (mobileIconViewModelKairos6 == null || (r3 = mobileIconViewModelKairos6.roaming) == null) {
                }
                break;
        }
        return StateKt.stateOf(Boolean.FALSE);
    }
}
