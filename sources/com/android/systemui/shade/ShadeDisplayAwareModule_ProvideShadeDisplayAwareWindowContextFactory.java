package com.android.systemui.shade;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.window.WindowContext;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareModule_ProvideShadeDisplayAwareWindowContextFactory implements Provider {
    public static WindowContext provideShadeDisplayAwareWindowContext(Context context) {
        if (!ShadeWindowGoesAround.FLAG.isTrue()) {
            if (Log.isLoggable("RefactorFlagAssert", 7)) {
                Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.shade_window_goes_around to be enabled.") : null);
            } else if (Log.isLoggable("RefactorFlag", 5)) {
                Log.w("RefactorFlag", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.");
            }
        }
        WindowContext windowContext = context instanceof WindowContext ? (WindowContext) context : null;
        if (windowContext != null) {
            return windowContext;
        }
        throw new IllegalStateException("ShadeDisplayAware context must be a window context to allow window reparenting.");
    }
}
