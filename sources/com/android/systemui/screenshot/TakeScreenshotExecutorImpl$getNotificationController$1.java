package com.android.systemui.screenshot;

import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TakeScreenshotExecutorImpl$getNotificationController$1 implements Function {
    public /* synthetic */ int $id;
    public /* synthetic */ TakeScreenshotExecutorImpl this$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return this.this$0.screenshotNotificationControllerFactory.create(this.$id);
    }
}
