package com.android.systemui.statusbar.window.data.repository;

import com.android.systemui.statusbar.CommandQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarWindowStatePerDisplayRepositoryImpl$windowState$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ StatusBarWindowStatePerDisplayRepositoryImpl f$0;
    public /* synthetic */ StatusBarWindowStatePerDisplayRepositoryImpl$windowState$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StatusBarWindowStatePerDisplayRepositoryImpl statusBarWindowStatePerDisplayRepositoryImpl = this.f$0;
        statusBarWindowStatePerDisplayRepositoryImpl.commandQueue.removeCallback((CommandQueue.Callbacks) this.f$1);
        return Unit.INSTANCE;
    }
}
