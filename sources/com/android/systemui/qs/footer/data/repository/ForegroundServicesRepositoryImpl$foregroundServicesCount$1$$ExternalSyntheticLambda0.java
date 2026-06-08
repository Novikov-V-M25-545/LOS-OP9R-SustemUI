package com.android.systemui.qs.footer.data.repository;

import com.android.systemui.qs.FgsManagerController;
import com.android.systemui.qs.FgsManagerControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ForegroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ FgsManagerController f$0;
    public /* synthetic */ ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FgsManagerController fgsManagerController = this.f$0;
        ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1 foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1 = this.f$1;
        FgsManagerControllerImpl fgsManagerControllerImpl = (FgsManagerControllerImpl) fgsManagerController;
        synchronized (fgsManagerControllerImpl.lock) {
            fgsManagerControllerImpl.onNumberOfPackagesChangedListeners.remove(foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1);
        }
        return Unit.INSTANCE;
    }
}
