package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.bubbles.BubbleEducationController;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideBubbleEducationProviderFactory implements Provider {
    public static BubbleEducationController provideBubbleEducationProvider(Context context) {
        BubbleEducationController bubbleEducationController = new BubbleEducationController();
        bubbleEducationController.context = context;
        bubbleEducationController.prefs = context.getSharedPreferences(context.getPackageName(), 0);
        VarHandle.storeStoreFence();
        return bubbleEducationController;
    }
}
