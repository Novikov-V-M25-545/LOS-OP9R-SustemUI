package com.android.systemui.biometrics.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FacePropertyRepositoryImpl$cameraInfo$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ FacePropertyRepositoryImpl f$0;
    public /* synthetic */ FacePropertyRepositoryImpl$cameraInfo$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FacePropertyRepositoryImpl facePropertyRepositoryImpl = this.f$0;
        facePropertyRepositoryImpl.cameraManager.unregisterAvailabilityCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
