package com.android.systemui.screenshot.appclips;

import com.android.internal.infra.AndroidFuture;
import com.android.internal.infra.ServiceConnector;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsTrampolineActivity$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AppClipsTrampolineActivity f$0;

    @Override // java.lang.Runnable
    public final void run() {
        AppClipsTrampolineActivity appClipsTrampolineActivity = this.f$0;
        ServiceConnector serviceConnector = appClipsTrampolineActivity.mAppClipsServiceConnector;
        AppClipsTrampolineActivity$$ExternalSyntheticLambda2 appClipsTrampolineActivity$$ExternalSyntheticLambda2 = new AppClipsTrampolineActivity$$ExternalSyntheticLambda2();
        appClipsTrampolineActivity$$ExternalSyntheticLambda2.f$0 = appClipsTrampolineActivity;
        VarHandle.storeStoreFence();
        AndroidFuture androidFuturePostForResult = serviceConnector.postForResult(appClipsTrampolineActivity$$ExternalSyntheticLambda2);
        AppClipsTrampolineActivity$$ExternalSyntheticLambda3 appClipsTrampolineActivity$$ExternalSyntheticLambda3 = new AppClipsTrampolineActivity$$ExternalSyntheticLambda3();
        appClipsTrampolineActivity$$ExternalSyntheticLambda3.f$0 = appClipsTrampolineActivity;
        VarHandle.storeStoreFence();
        androidFuturePostForResult.whenCompleteAsync(appClipsTrampolineActivity$$ExternalSyntheticLambda3, appClipsTrampolineActivity.mMainExecutor);
    }
}
