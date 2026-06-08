package com.android.systemui.screenshot.appclips;

import android.content.Context;
import android.content.Intent;
import com.android.internal.infra.ServiceConnector;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AppClipsCrossProcessHelper_Factory implements Provider {
    public static AppClipsCrossProcessHelper newInstance(Context context) {
        AppClipsCrossProcessHelper appClipsCrossProcessHelper = new AppClipsCrossProcessHelper();
        appClipsCrossProcessHelper.mProxyConnector = new ServiceConnector.Impl(context, new Intent(context, (Class<?>) AppClipsScreenshotHelperService.class), 1073741857, 0, new AppClipsCrossProcessHelper$$ExternalSyntheticLambda0());
        VarHandle.storeStoreFence();
        return appClipsCrossProcessHelper;
    }
}
