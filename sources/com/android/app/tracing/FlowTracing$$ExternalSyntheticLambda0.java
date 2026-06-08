package com.android.app.tracing;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FlowTracing$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ String f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return AbstractResolvableFuture$$ExternalSyntheticOutline0.m(this.f$0, "#emissionCount", this.f$1 ? SubMenuBuilder$$ExternalSyntheticOutline0.m(FlowTracing.counter.addAndGet(1), "$") : "");
    }
}
