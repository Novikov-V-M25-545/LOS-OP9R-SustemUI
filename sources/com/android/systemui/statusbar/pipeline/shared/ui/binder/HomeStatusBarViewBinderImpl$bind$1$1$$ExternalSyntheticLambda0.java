package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.content.Context;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HomeStatusBarViewBinderImpl$bind$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Context f$1;
    public /* synthetic */ HomeStatusBarViewBinderImpl$bind$1$1$contentObserver$1 f$2;
    public /* synthetic */ HomeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$1;
        HomeStatusBarViewBinderImpl$bind$1$1$contentObserver$1 homeStatusBarViewBinderImpl$bind$1$1$contentObserver$1 = this.f$2;
        HomeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1 homeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1 = this.f$3;
        try {
            context.getContentResolver().unregisterContentObserver(homeStatusBarViewBinderImpl$bind$1$1$contentObserver$1);
            TaskStackChangeListeners.INSTANCE.unregisterTaskStackListener(homeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1);
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        return Unit.INSTANCE;
    }
}
