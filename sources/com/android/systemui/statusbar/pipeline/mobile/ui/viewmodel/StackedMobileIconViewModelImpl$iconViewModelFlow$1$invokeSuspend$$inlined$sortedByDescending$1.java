package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackedMobileIconViewModelImpl$iconViewModelFlow$1$invokeSuspend$$inlined$sortedByDescending$1 implements Comparator {
    public /* synthetic */ Integer $activeSubId$inlined;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int subscriptionId = ((MobileIconViewModelCommon) obj2).getSubscriptionId();
        Integer num = this.$activeSubId$inlined;
        boolean z = false;
        Boolean boolValueOf = Boolean.valueOf(num != null && subscriptionId == num.intValue());
        int subscriptionId2 = ((MobileIconViewModelCommon) obj).getSubscriptionId();
        Integer num2 = this.$activeSubId$inlined;
        if (num2 != null && subscriptionId2 == num2.intValue()) {
            z = true;
        }
        return ComparisonsKt___ComparisonsJvmKt.compareValues(boolValueOf, Boolean.valueOf(z));
    }
}
