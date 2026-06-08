package com.android.systemui.unfold;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldSharedInternalModule$unfoldTransitionProgressProvider$mainThreadProvider$1 implements Function {
    public /* synthetic */ DaggerReferenceGlobalRootComponent.ReferenceGlobalRootComponentImpl.SwitchingProvider.AnonymousClass8 $mainThreadUnfoldTransitionProgressProviderFactory;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        UnfoldTransitionProgressProvider unfoldTransitionProgressProvider = (UnfoldTransitionProgressProvider) obj;
        DaggerReferenceGlobalRootComponent.ReferenceGlobalRootComponentImpl.SwitchingProvider.AnonymousClass8 anonymousClass8 = this.$mainThreadUnfoldTransitionProgressProviderFactory;
        unfoldTransitionProgressProvider.getClass();
        return anonymousClass8.create(unfoldTransitionProgressProvider);
    }
}
