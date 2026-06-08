package com.android.systemui.dreams.homecontrols.system.domain.interactor;

import com.android.systemui.controls.management.ControlsListingControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class HomeControlsComponentInteractor$allAvailableServices$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ HomeControlsComponentInteractor f$0;
    public /* synthetic */ HomeControlsComponentInteractor$allAvailableServices$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HomeControlsComponentInteractor homeControlsComponentInteractor = this.f$0;
        ((ControlsListingControllerImpl) homeControlsComponentInteractor.controlsListingController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
