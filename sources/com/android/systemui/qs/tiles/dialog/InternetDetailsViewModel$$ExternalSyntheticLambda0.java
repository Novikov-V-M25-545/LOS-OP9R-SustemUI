package com.android.systemui.qs.tiles.dialog;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDetailsViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ InternetDetailsViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InternetDetailsViewModel internetDetailsViewModel = this.f$0;
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass48 anonymousClass48 = internetDetailsViewModel.contentManagerFactory;
        AccessPointControllerImpl accessPointControllerImpl = internetDetailsViewModel.accessPointController;
        return anonymousClass48.create(accessPointControllerImpl.canConfigMobileData(), accessPointControllerImpl.canConfigWifi());
    }
}
