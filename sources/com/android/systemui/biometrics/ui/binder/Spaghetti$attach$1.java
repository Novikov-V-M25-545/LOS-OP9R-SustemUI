package com.android.systemui.biometrics.ui.binder;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Spaghetti$attach$1 implements DefaultLifecycleObserver {
    public /* synthetic */ Spaghetti this$0;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        Spaghetti spaghetti = this.this$0;
        LifecycleKt.getCoroutineScope(lifecycleOwner.getLifecycle());
        spaghetti.getClass();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy$1() {
        this.this$0.getClass();
    }
}
