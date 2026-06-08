package com.android.systemui.qs.tiles;

import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractorImpl;
import com.android.systemui.statusbar.policy.LocationControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LocationTile$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ LocationTile f$0;

    @Override // java.lang.Runnable
    public final void run() {
        LocationTile locationTile = this.f$0;
        boolean z = ((QSTile.BooleanState) locationTile.mState).value;
        ((PanelInteractorImpl) locationTile.mPanelInteractor).shadeController.postAnimateExpandQs();
        ((LocationControllerImpl) locationTile.mController).setLocationEnabled(!z);
    }
}
