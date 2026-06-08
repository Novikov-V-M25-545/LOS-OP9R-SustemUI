package com.android.systemui.communal.domain.interactor;

import com.android.systemui.communal.data.repository.CarProjectionRepositoryImpl;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CarProjectionInteractor {
    public final Flow projectionActive;

    public CarProjectionInteractor(CarProjectionRepositoryImpl carProjectionRepositoryImpl) {
        this.projectionActive = carProjectionRepositoryImpl.projectionActive;
    }
}
