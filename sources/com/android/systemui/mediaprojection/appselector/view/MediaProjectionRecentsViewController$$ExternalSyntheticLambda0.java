package com.android.systemui.mediaprojection.appselector.view;

import android.app.ActivityOptions;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaProjectionRecentsViewController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MediaProjectionRecentsViewController f$0;
    public /* synthetic */ ActivityOptions.LaunchCookie f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaProjectionRecentsViewController mediaProjectionRecentsViewController = this.f$0;
        ((MediaProjectionAppSelectorActivity) mediaProjectionRecentsViewController.resultHandler).returnSelectedApp(this.f$1, this.f$2);
        return Unit.INSTANCE;
    }
}
