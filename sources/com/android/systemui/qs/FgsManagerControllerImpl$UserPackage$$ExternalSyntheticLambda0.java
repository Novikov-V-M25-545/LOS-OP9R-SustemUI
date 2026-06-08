package com.android.systemui.qs;

import com.android.systemui.qs.FgsManagerControllerImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FgsManagerControllerImpl$UserPackage$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ FgsManagerControllerImpl f$0;
    public /* synthetic */ FgsManagerControllerImpl.UserPackage f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FgsManagerControllerImpl fgsManagerControllerImpl = this.f$0;
        FgsManagerControllerImpl.UserPackage userPackage = this.f$1;
        return Integer.valueOf(fgsManagerControllerImpl.packageManager.getPackageUidAsUser(userPackage.packageName, userPackage.userId));
    }
}
