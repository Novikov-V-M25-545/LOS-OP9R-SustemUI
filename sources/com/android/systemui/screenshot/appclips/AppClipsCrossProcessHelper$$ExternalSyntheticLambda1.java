package com.android.systemui.screenshot.appclips;

import com.android.internal.infra.ServiceConnector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsCrossProcessHelper$$ExternalSyntheticLambda1 implements ServiceConnector.Job {
    public /* synthetic */ int f$0;

    public final Object run(Object obj) {
        return ((IAppClipsScreenshotHelperService) obj).takeScreenshot(this.f$0);
    }
}
