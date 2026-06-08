package com.android.systemui;

import java.lang.Thread;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SystemUIService$$ExternalSyntheticLambda0 implements Thread.UncaughtExceptionHandler {
    public /* synthetic */ SystemUIService f$0;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        this.f$0.mLogBufferEulogizer.record(th);
    }
}
