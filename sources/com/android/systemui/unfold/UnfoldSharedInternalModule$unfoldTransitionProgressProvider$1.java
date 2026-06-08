package com.android.systemui.unfold;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldSharedInternalModule$unfoldTransitionProgressProvider$1 implements Consumer {
    public /* synthetic */ DaggerReferenceGlobalRootComponent.ReferenceGlobalRootComponentImpl.SwitchingProvider.AnonymousClass2 $tracingListener;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((UnfoldTransitionProgressProvider) obj).addCallback(this.$tracingListener.create("MainThreadFromBgProgress"));
    }
}
