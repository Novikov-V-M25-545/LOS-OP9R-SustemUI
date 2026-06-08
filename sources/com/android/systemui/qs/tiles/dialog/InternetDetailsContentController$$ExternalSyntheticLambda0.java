package com.android.systemui.qs.tiles.dialog;

import android.telephony.SubscriptionInfo;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ InternetDetailsContentController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        InternetDetailsContentController internetDetailsContentController = this.f$0;
        Stream<SubscriptionInfo> streamFilter = internetDetailsContentController.mSubscriptionManager.getActiveSubscriptionInfoList().stream().filter(new InternetDetailsContentController$$ExternalSyntheticLambda11());
        InternetDetailsContentController$$ExternalSyntheticLambda5 internetDetailsContentController$$ExternalSyntheticLambda5 = new InternetDetailsContentController$$ExternalSyntheticLambda5(1);
        internetDetailsContentController$$ExternalSyntheticLambda5.f$0 = internetDetailsContentController;
        VarHandle.storeStoreFence();
        return streamFilter.map(internetDetailsContentController$$ExternalSyntheticLambda5);
    }
}
