package com.android.systemui.screenshot;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.UserHandle;
import android.window.DesktopExperienceFlags;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotController$executeBatchScrollCapture$1 implements Runnable {
    public /* synthetic */ UserHandle $owner;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenshotController this$0;

    public /* synthetic */ ScreenshotController$executeBatchScrollCapture$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Intent intentCreateLongScreenshotIntent = this.this$0.actionIntentCreator.createLongScreenshotIntent(this.$owner);
                DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = ScreenshotController.SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE;
                if (!ScreenshotController.SCREENSHOT_MULTIDISPLAY_FOCUS_CHANGE.isTrue()) {
                    this.this$0.context.startActivity(intentCreateLongScreenshotIntent);
                } else {
                    ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                    activityOptionsMakeBasic.setLaunchDisplayId(this.this$0.context.getDisplayId());
                    this.this$0.context.startActivity(intentCreateLongScreenshotIntent, activityOptionsMakeBasic.toBundle());
                }
                break;
            default:
                this.this$0.context.startActivity(this.this$0.actionIntentCreator.createLongScreenshotIntent(this.$owner));
                this.this$0.statusBarManager.collapsePanels();
                break;
        }
    }
}
