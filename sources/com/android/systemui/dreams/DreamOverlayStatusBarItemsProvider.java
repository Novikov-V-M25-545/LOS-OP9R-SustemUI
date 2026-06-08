package com.android.systemui.dreams;

import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController$$ExternalSyntheticLambda7;
import com.android.systemui.statusbar.policy.CallbackController;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamOverlayStatusBarItemsProvider implements CallbackController {
    public List mCallbacks;
    public Executor mExecutor;
    public List mItems;

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        Executor executor = this.mExecutor;
        DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 = new DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0(0);
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$0 = this;
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$1 = (AmbientStatusBarViewController$$ExternalSyntheticLambda7) obj;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        Executor executor = this.mExecutor;
        DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0 = new DreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0(1);
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$0 = this;
        dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0.f$1 = (AmbientStatusBarViewController$$ExternalSyntheticLambda7) obj;
        VarHandle.storeStoreFence();
        executor.execute(dreamOverlayStatusBarItemsProvider$$ExternalSyntheticLambda0);
    }
}
