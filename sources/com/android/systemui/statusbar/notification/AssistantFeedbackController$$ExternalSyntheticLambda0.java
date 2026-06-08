package com.android.systemui.statusbar.notification;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AssistantFeedbackController$$ExternalSyntheticLambda0 implements Executor {
    public /* synthetic */ AssistantFeedbackController f$0;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f$0.mHandler.post(runnable);
    }
}
