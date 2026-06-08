package com.android.systemui.dreams.homecontrols;

import androidx.lifecycle.LifecycleKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HomeControlsDreamServiceImpl$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ HomeControlsDreamServiceImpl f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        HomeControlsDreamServiceImpl homeControlsDreamServiceImpl = this.f$0;
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(homeControlsDreamServiceImpl.$$delegate_0.getLifecycle()), null, null, new HomeControlsDreamServiceImpl$launchActivity$1(homeControlsDreamServiceImpl, null), 3);
        return Unit.INSTANCE;
    }
}
