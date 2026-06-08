package com.android.systemui.util.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CompletableDeferredImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AnimatedValueKt$toAnimatedValueFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ CompletableDeferredImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CompletableDeferredImpl completableDeferredImpl = this.f$0;
        Unit unit = Unit.INSTANCE;
        completableDeferredImpl.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
        return unit;
    }
}
