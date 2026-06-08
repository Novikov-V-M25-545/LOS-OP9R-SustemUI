package com.airbnb.lottie.compose;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieAnimatableImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LottieAnimatableImpl f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zOnFrame;
        switch (this.$r8$classId) {
            case 0:
                zOnFrame = this.f$0.onFrame(this.f$1, ((Long) obj).longValue());
                break;
            default:
                zOnFrame = this.f$0.onFrame(this.f$1, ((Long) obj).longValue());
                break;
        }
        return Boolean.valueOf(zOnFrame);
    }
}
