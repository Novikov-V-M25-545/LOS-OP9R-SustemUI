package com.android.systemui.statusbar.events;

import android.content.Context;
import com.android.systemui.privacy.OngoingPrivacyChip;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PrivacyEvent$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ PrivacyEvent f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PrivacyEvent privacyEvent = this.f$0;
        OngoingPrivacyChip ongoingPrivacyChip = new OngoingPrivacyChip((Context) obj, null, 0, 0, 14, null);
        ongoingPrivacyChip.setPrivacyList(privacyEvent.privacyItems);
        ongoingPrivacyChip.setContentDescription(privacyEvent.contentDescription);
        privacyEvent.privacyChip = ongoingPrivacyChip;
        return ongoingPrivacyChip;
    }
}
