package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LegacyActivityStarterInternalImpl$startPendingIntentDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Bundle f$0;
    public /* synthetic */ PendingIntent f$1;
    public /* synthetic */ LegacyActivityStarterInternalImpl f$2;
    public /* synthetic */ Intent f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Bundle bundle = this.f$0;
        PendingIntent pendingIntent = this.f$1;
        LegacyActivityStarterInternalImpl legacyActivityStarterInternalImpl = this.f$2;
        Intent intent = this.f$3;
        Bundle bundle2 = (Bundle) obj;
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        ActivityOptions activityOptions = new ActivityOptions(bundle2);
        activityOptions.setEligibleForLegacyPermissionPrompt(true);
        activityOptions.setPendingIntentBackgroundActivityStartMode(1);
        return Integer.valueOf(pendingIntent.sendAndReturnResult(legacyActivityStarterInternalImpl.contextInteractor.getContext(), 0, intent, null, null, null, activityOptions.toBundle()));
    }
}
