package com.android.systemui.biometrics.domain.interactor;

import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FacePropertyInteractor {
    public final ReadonlyStateFlow sensorInfo;

    public FacePropertyInteractor(FacePropertyRepositoryImpl facePropertyRepositoryImpl) {
        this.sensorInfo = facePropertyRepositoryImpl.sensorInfo;
    }
}
