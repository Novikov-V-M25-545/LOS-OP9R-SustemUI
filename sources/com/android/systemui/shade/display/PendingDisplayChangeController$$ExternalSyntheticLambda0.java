package com.android.systemui.shade.display;

import android.os.Build;
import android.util.Log;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PendingDisplayChangeController$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (Log.isLoggable("RefactorFlagAssert", 7)) {
            Log.wtf("RefactorFlagAssert", "New code path expects com.android.window.flags.ensure_wallpaper_drawn_on_display_switch to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.window.flags.ensure_wallpaper_drawn_on_display_switch to be enabled.") : null);
        } else if (Log.isLoggable("RefactorFlag", 5)) {
            Log.w("RefactorFlag", "New code path expects com.android.window.flags.ensure_wallpaper_drawn_on_display_switch to be enabled.");
        }
        return SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);
    }
}
