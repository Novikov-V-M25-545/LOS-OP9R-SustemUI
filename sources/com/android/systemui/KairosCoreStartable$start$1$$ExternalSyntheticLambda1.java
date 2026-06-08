package com.android.systemui;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferredImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KairosCoreStartable$start$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ KairosCoreStartable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CompletableDeferredImpl completableDeferredImpl = this.f$0.started;
        Unit unit = Unit.INSTANCE;
        completableDeferredImpl.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
        return unit;
    }
}
