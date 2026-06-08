package com.android.systemui.statusbar.phone;

import android.view.RemoteAnimationAdapter;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$runnable$1$$ExternalSyntheticLambda0 f$0;
    public /* synthetic */ LegacyActivityStarterInternalImpl f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Integer.valueOf(((Number) this.f$0.invoke(CentralSurfaces.getActivityOptions(this.f$1.getCurrentShadeDisplayId$1(), (RemoteAnimationAdapter) obj))).intValue());
    }
}
