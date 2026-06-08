package com.airbnb.lottie;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieCompositionFactory$$ExternalSyntheticLambda6 implements LottieListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ AtomicBoolean f$1;

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                String str = this.f$0;
                AtomicBoolean atomicBoolean = this.f$1;
                Map map = LottieCompositionFactory.taskCache;
                map.remove(str);
                atomicBoolean.set(true);
                if (map.size() == 0) {
                    LottieCompositionFactory.notifyTaskCacheIdleListeners();
                }
                break;
            default:
                String str2 = this.f$0;
                AtomicBoolean atomicBoolean2 = this.f$1;
                Map map2 = LottieCompositionFactory.taskCache;
                map2.remove(str2);
                atomicBoolean2.set(true);
                if (map2.size() == 0) {
                    LottieCompositionFactory.notifyTaskCacheIdleListeners();
                }
                break;
        }
    }
}
