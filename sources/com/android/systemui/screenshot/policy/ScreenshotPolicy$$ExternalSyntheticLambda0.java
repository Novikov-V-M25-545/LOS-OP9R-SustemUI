package com.android.systemui.screenshot.policy;

import android.content.ComponentName;
import android.graphics.Rect;
import android.os.UserHandle;
import com.android.systemui.screenshot.data.model.DisplayContentModel;
import com.android.systemui.screenshot.policy.CaptureType;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenshotPolicy$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DisplayContentModel f$0;
    public /* synthetic */ ComponentName f$1;
    public /* synthetic */ UserHandle f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DisplayContentModel displayContentModel = this.f$0;
        ComponentName componentName = this.f$1;
        UserHandle userHandle = this.f$2;
        return new CaptureParameters(new CaptureType.FullScreen(displayContentModel.displayId), userHandle, new TaskReference(-1, componentName, userHandle, new Rect()));
    }
}
