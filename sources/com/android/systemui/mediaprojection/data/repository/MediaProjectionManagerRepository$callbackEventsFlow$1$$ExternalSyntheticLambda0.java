package com.android.systemui.mediaprojection.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaProjectionManagerRepository$callbackEventsFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MediaProjectionManagerRepository f$0;
    public /* synthetic */ MediaProjectionManagerRepository$callbackEventsFlow$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaProjectionManagerRepository mediaProjectionManagerRepository = this.f$0;
        mediaProjectionManagerRepository.mediaProjectionManager.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
