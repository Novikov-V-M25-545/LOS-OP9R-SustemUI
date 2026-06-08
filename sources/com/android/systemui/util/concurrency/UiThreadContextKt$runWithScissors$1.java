package com.android.systemui.util.concurrency;

import android.view.Choreographer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UiThreadContextKt$runWithScissors$1 implements Runnable {
    public /* synthetic */ SysUIConcurrencyModule$$ExternalSyntheticLambda0 $block;
    public /* synthetic */ AtomicReference $returnedValue;

    @Override // java.lang.Runnable
    public final void run() {
        this.$returnedValue.set(Choreographer.getInstance());
    }
}
