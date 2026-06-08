package com.android.systemui.screenshot;

import android.view.View;
import com.android.systemui.screenshot.ImageExporter;
import com.android.systemui.screenshot.ScreenshotController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotController$saveScreenshotAndToast$1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenshotController this$0;

    public /* synthetic */ ScreenshotController$saveScreenshotAndToast$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                if (((ImageExporter.Result) obj).uri != null) {
                    ScreenshotController screenshotController = this.this$0;
                    TimeoutHandler timeoutHandler = screenshotController.screenshotHandler;
                    ScreenshotController.AnonymousClass1 anonymousClass1 = new ScreenshotController.AnonymousClass1(2);
                    anonymousClass1.this$0 = screenshotController;
                    VarHandle.storeStoreFence();
                    timeoutHandler.post(anonymousClass1);
                }
                break;
            default:
                View viewFindViewById = this.this$0.viewProxy.view.findViewById(R.id.screenshot_saving_live_region);
                viewFindViewById.setContentDescription("");
                viewFindViewById.setContentDescription((String) obj);
                break;
        }
    }
}
