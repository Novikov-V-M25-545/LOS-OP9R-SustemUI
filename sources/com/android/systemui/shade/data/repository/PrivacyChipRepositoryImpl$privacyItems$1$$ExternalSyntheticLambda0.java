package com.android.systemui.shade.data.repository;

import com.android.systemui.privacy.PrivacyConfig;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PrivacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrivacyChipRepositoryImpl f$0;
    public /* synthetic */ PrivacyConfig.Callback f$1;

    public /* synthetic */ PrivacyChipRepositoryImpl$privacyItems$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                PrivacyChipRepositoryImpl privacyChipRepositoryImpl = this.f$0;
                privacyChipRepositoryImpl.privacyItemController.removeCallback((PrivacyChipRepositoryImpl$privacyItems$1$callback$1) this.f$1);
                break;
            case 1:
                PrivacyChipRepositoryImpl privacyChipRepositoryImpl2 = this.f$0;
                PrivacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1 privacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1 = (PrivacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1) this.f$1;
                PrivacyConfig privacyConfig = privacyChipRepositoryImpl2.privacyConfig;
                privacyConfig.getClass();
                WeakReference weakReference = new WeakReference(privacyChipRepositoryImpl$isLocationIndicationEnabled$1$callback$1);
                DelayableExecutor delayableExecutor = privacyConfig.uiExecutor;
                PrivacyConfig.AnonymousClass1 anonymousClass1 = new PrivacyConfig.AnonymousClass1(1);
                anonymousClass1.this$0 = privacyConfig;
                anonymousClass1.$callback = weakReference;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
                break;
            default:
                PrivacyChipRepositoryImpl privacyChipRepositoryImpl3 = this.f$0;
                PrivacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1 privacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1 = (PrivacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1) this.f$1;
                PrivacyConfig privacyConfig2 = privacyChipRepositoryImpl3.privacyConfig;
                privacyConfig2.getClass();
                WeakReference weakReference2 = new WeakReference(privacyChipRepositoryImpl$isMicCameraIndicationEnabled$1$callback$1);
                DelayableExecutor delayableExecutor2 = privacyConfig2.uiExecutor;
                PrivacyConfig.AnonymousClass1 anonymousClass12 = new PrivacyConfig.AnonymousClass1(1);
                anonymousClass12.this$0 = privacyConfig2;
                anonymousClass12.$callback = weakReference2;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor2).execute(anonymousClass12);
                break;
        }
        return unit;
    }
}
