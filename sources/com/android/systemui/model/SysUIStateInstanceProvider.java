package com.android.systemui.model;

import com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SysUIStateInstanceProvider implements PerDisplayInstanceProviderWithTeardown {
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass7 factory;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass80 overrideFactory;

    public SysUIStateInstanceProvider(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass7 anonymousClass7, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass80 anonymousClass80) {
        this.factory = anonymousClass7;
        this.overrideFactory = anonymousClass80;
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProvider
    public final Object createInstance(int i) {
        SysUiStateImpl sysUiStateImplCreate = i == 0 ? this.factory.create(i) : this.overrideFactory.create(i);
        sysUiStateImplCreate.start();
        return sysUiStateImplCreate;
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProviderWithTeardown
    public final void destroyInstance(Object obj) {
        ((SysUiState) obj).destroy();
    }
}
