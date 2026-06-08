package com.android.systemui.screenshot;

import android.view.KeyEvent;
import android.view.View;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotShelfViewProxy$setOnKeyListener$1 implements View.OnKeyListener {
    public /* synthetic */ ScreenshotShelfViewProxy$$ExternalSyntheticLambda2 $onDismissRequested;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (i != 4 && i != 111) {
            return false;
        }
        Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy$setOnKeyListener$1.class).getSimpleName();
        this.$onDismissRequested.invoke(ScreenshotEvent.SCREENSHOT_DISMISSED_OTHER);
        return true;
    }
}
