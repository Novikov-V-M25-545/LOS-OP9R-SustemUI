package com.android.systemui.display.data.repository;

import com.android.systemui.statusbar.CommandQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DisplaysWithDecorationsRepositoryImpl f$0;
    public /* synthetic */ DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DisplaysWithDecorationsRepositoryImpl displaysWithDecorationsRepositoryImpl = this.f$0;
        displaysWithDecorationsRepositoryImpl.commandQueue.removeCallback((CommandQueue.Callbacks) this.f$1);
        return Unit.INSTANCE;
    }
}
