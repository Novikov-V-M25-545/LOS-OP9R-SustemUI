package com.android.systemui.dreams.homecontrols.service;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RemoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DaggerReferenceGlobalRootComponent.HomeControlsRemoteServiceComponentFactory f$0;
    public /* synthetic */ RemoteHomeControlsDataSourceDelegator f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((DaggerReferenceGlobalRootComponent.HomeControlsRemoteServiceComponentImpl) this.f$0.create(this.f$1.callback)).getConnectionManager();
    }
}
