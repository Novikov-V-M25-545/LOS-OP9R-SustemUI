package com.android.systemui.mediaprojection.appselector;

import android.app.ActivityOptions;
import com.android.internal.app.chooser.TargetInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TargetInfo f$0;
    public /* synthetic */ MediaProjectionAppSelectorActivity f$1;
    public /* synthetic */ ActivityOptions.LaunchCookie f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TargetInfo targetInfo = this.f$0;
        MediaProjectionAppSelectorActivity mediaProjectionAppSelectorActivity = this.f$1;
        ActivityOptions.LaunchCookie launchCookie = this.f$2;
        int i = MediaProjectionAppSelectorActivity.$r8$clinit;
        if (Intrinsics.areEqual(targetInfo.getResolvedComponentName(), mediaProjectionAppSelectorActivity.getCallingActivity())) {
            mediaProjectionAppSelectorActivity.returnSelectedApp(launchCookie, mediaProjectionAppSelectorActivity.activityManager.getRunningTask().taskId);
        } else {
            mediaProjectionAppSelectorActivity.returnSelectedApp(launchCookie, -1);
        }
        return Unit.INSTANCE;
    }
}
