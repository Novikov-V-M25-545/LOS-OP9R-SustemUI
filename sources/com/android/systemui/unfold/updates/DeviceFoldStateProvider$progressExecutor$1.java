package com.android.systemui.unfold.updates;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceFoldStateProvider$progressExecutor$1 implements Executor {
    public /* synthetic */ DeviceFoldStateProvider this$0;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.this$0.progressHandler.post(runnable);
    }
}
