package com.android.systemui.shade;

import android.content.Context;
import android.os.Bundle;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareModule_ProvideShadeDisplayAwareContextFactory implements Provider {
    public static Context provideShadeDisplayAwareContext(Context context, Bundle bundle) {
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            context = context.createWindowContext(context.getDisplay(), 2040, bundle);
            context.setTheme(R.style.Theme_SystemUI);
        }
        context.getClass();
        return context;
    }
}
