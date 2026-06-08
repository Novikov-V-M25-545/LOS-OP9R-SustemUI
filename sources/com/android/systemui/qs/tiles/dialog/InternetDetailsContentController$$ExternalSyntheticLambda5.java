package com.android.systemui.qs.tiles.dialog;

import android.telephony.SubscriptionInfo;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import java.util.Set;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda5 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
                if (((Set) obj2).contains(c1DisplayInfo.uniqueName)) {
                    c1DisplayInfo.uniqueName = ((Object) c1DisplayInfo.originalName) + " " + c1DisplayInfo.subscriptionInfo.getSubscriptionId();
                }
                return c1DisplayInfo;
            default:
                SubscriptionInfo subscriptionInfo = (SubscriptionInfo) obj;
                ((InternetDetailsContentController) obj2).getClass();
                String strTrim = subscriptionInfo.getDisplayName().toString().trim();
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo2 = new InternetDetailsContentController.C1DisplayInfo();
                c1DisplayInfo2.subscriptionInfo = subscriptionInfo;
                c1DisplayInfo2.originalName = strTrim;
                return c1DisplayInfo2;
        }
    }
}
