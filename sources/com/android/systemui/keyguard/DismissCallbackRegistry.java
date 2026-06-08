package com.android.systemui.keyguard;

import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DismissCallbackRegistry {
    public final ArrayList mDismissCallbacks = new ArrayList();
    public final Executor mUiBgExecutor;

    public DismissCallbackRegistry(Executor executor) {
        this.mUiBgExecutor = executor;
    }

    public final void notifyDismissCancelled() {
        Log.d("DismissCallbackRegistry", "notifyDismissCancelled(" + this.mDismissCallbacks.size() + ")");
        for (int size = this.mDismissCallbacks.size() + (-1); size >= 0; size--) {
            DismissCallbackWrapper dismissCallbackWrapper = (DismissCallbackWrapper) this.mDismissCallbacks.get(size);
            Executor executor = this.mUiBgExecutor;
            Objects.requireNonNull(dismissCallbackWrapper);
            DismissCallbackRegistry$$ExternalSyntheticLambda0 dismissCallbackRegistry$$ExternalSyntheticLambda0 = new DismissCallbackRegistry$$ExternalSyntheticLambda0(0);
            dismissCallbackRegistry$$ExternalSyntheticLambda0.f$0 = dismissCallbackWrapper;
            VarHandle.storeStoreFence();
            executor.execute(dismissCallbackRegistry$$ExternalSyntheticLambda0);
        }
        this.mDismissCallbacks.clear();
    }
}
