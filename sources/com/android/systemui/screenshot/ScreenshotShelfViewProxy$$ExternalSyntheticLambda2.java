package com.android.systemui.screenshot;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenshotShelfViewProxy$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenshotShelfViewProxy f$0;

    public /* synthetic */ ScreenshotShelfViewProxy$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ScreenshotShelfViewProxy screenshotShelfViewProxy = this.f$0;
        switch (i) {
            case 0:
                screenshotShelfViewProxy.requestDismissal(ScreenshotEvent.SCREENSHOT_DISMISSED_OTHER, null);
                break;
            default:
                screenshotShelfViewProxy.requestDismissal(ScreenshotEvent.SCREENSHOT_DISMISSED_OTHER, null);
                break;
        }
        return Unit.INSTANCE;
    }
}
