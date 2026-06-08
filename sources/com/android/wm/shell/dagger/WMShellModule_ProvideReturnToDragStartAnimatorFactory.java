package com.android.wm.shell.dagger;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.desktopmode.ReturnToDragStartAnimator;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideReturnToDragStartAnimatorFactory implements Provider {
    public static ReturnToDragStartAnimator provideReturnToDragStartAnimator(InteractionJankMonitor interactionJankMonitor) {
        ReturnToDragStartAnimator.AnonymousClass1 anonymousClass1 = ReturnToDragStartAnimator.AnonymousClass1.INSTANCE;
        ReturnToDragStartAnimator returnToDragStartAnimator = new ReturnToDragStartAnimator();
        returnToDragStartAnimator.interactionJankMonitor = interactionJankMonitor;
        VarHandle.storeStoreFence();
        return returnToDragStartAnimator;
    }
}
