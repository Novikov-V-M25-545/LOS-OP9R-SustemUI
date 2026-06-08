package com.android.systemui.screenshot;

import android.R;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.WindowInsets;
import com.android.systemui.screenshot.ui.ScreenshotShelfView;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotShelfViewProxy$startInputListening$1$1 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ ScreenshotShelfViewProxy this$0;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$1;
        ScreenshotShelfViewProxy screenshotShelfViewProxy = this.this$0;
        if (inputEvent instanceof MotionEvent) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            if (motionEvent.getActionMasked() == 0) {
                ScreenshotShelfView screenshotShelfView = screenshotShelfViewProxy.view;
                WindowInsets windowInsets = screenshotShelfViewProxy.windowManager.getCurrentWindowMetrics().getWindowInsets();
                Region touchRegion = screenshotShelfView.getTouchRegion(windowInsets);
                if (screenshotShelfView.getResources().getInteger(R.integer.config_notificationsBatteryMediumARGB) != 2) {
                    List boundingRects = windowInsets.getBoundingRects(WindowInsets.Type.navigationBars());
                    if (!boundingRects.isEmpty()) {
                        touchRegion.op((Rect) CollectionsKt.first(boundingRects), Region.Op.UNION);
                    }
                }
                if (touchRegion.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) || (screenshotController$reloadAssets$1 = screenshotShelfViewProxy.callbacks) == null) {
                    return;
                }
                screenshotController$reloadAssets$1.this$0.window.setFocusable(false);
            }
        }
    }
}
