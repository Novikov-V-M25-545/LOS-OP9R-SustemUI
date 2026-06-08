package com.android.systemui.screenshot;

import android.view.ViewTreeObserver;
import com.android.systemui.screenshot.ScreenshotController;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotShelfViewProxy$prepareEntranceAnimation$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ ScreenshotController.AnonymousClass4 $runnable;
    public /* synthetic */ ScreenshotShelfViewProxy this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy$prepareEntranceAnimation$1.class).getSimpleName();
        this.this$0.view.getViewTreeObserver().removeOnPreDrawListener(this);
        this.$runnable.run();
        return true;
    }
}
