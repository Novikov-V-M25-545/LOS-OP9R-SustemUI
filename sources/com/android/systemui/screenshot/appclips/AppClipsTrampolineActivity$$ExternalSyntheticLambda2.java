package com.android.systemui.screenshot.appclips;

import com.android.internal.infra.ServiceConnector;
import com.android.internal.statusbar.IAppClipsService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsTrampolineActivity$$ExternalSyntheticLambda2 implements ServiceConnector.Job {
    public /* synthetic */ AppClipsTrampolineActivity f$0;

    public final Object run(Object obj) {
        AppClipsTrampolineActivity appClipsTrampolineActivity = this.f$0;
        String str = AppClipsTrampolineActivity.EXTRA_SCREENSHOT_URI;
        return Integer.valueOf(((IAppClipsService) obj).canLaunchCaptureContentActivityForNoteInternal(appClipsTrampolineActivity.getTaskId()));
    }
}
