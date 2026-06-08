package com.android.wm.shell.dagger;

import android.view.Choreographer;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellConcurrencyModule_ProvideShellMainChoreographerFactory implements Provider {
    public static Choreographer provideShellMainChoreographer(ShellExecutor shellExecutor) {
        try {
            Choreographer[] choreographerArr = new Choreographer[1];
            WMShellConcurrencyModule$$ExternalSyntheticLambda0 wMShellConcurrencyModule$$ExternalSyntheticLambda0 = new WMShellConcurrencyModule$$ExternalSyntheticLambda0();
            wMShellConcurrencyModule$$ExternalSyntheticLambda0.f$0 = choreographerArr;
            VarHandle.storeStoreFence();
            shellExecutor.executeBlocking(wMShellConcurrencyModule$$ExternalSyntheticLambda0);
            Choreographer choreographer = choreographerArr[0];
            choreographer.getClass();
            return choreographer;
        } catch (InterruptedException e) {
            throw new RuntimeException("Failed to obtain main Choreographer.", e);
        }
    }
}
