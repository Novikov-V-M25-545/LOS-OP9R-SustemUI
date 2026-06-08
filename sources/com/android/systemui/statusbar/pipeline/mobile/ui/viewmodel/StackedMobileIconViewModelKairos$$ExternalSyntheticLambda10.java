package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription$Cellular;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StackedMobileIconViewModelKairos$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strLoadContentDescription;
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                Integer num = (Integer) obj2;
                return Boolean.valueOf(num == null || ((MobileIconViewModelKairos) obj).subscriptionId != num.intValue());
            default:
                MobileContentDescription$Cellular mobileContentDescription$Cellular = (MobileContentDescription$Cellular) obj;
                return (mobileContentDescription$Cellular == null || (strLoadContentDescription = mobileContentDescription$Cellular.loadContentDescription(((StackedMobileIconViewModelKairos) obj2).context)) == null) ? "" : strLoadContentDescription;
        }
    }
}
