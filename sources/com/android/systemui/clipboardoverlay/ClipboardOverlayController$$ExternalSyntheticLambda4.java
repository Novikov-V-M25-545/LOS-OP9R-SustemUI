package com.android.systemui.clipboardoverlay;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.screenshot.FloatingWindowUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ ClipboardOverlayController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ClipboardOverlayController clipboardOverlayController = this.f$0;
        InputEvent inputEvent = (InputEvent) obj;
        if (clipboardOverlayController.mShowingUi && (inputEvent instanceof MotionEvent)) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            if (motionEvent.getActionMasked() == 0) {
                ClipboardOverlayView clipboardOverlayView = clipboardOverlayController.mView;
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                clipboardOverlayView.getClass();
                Region region = new Region();
                Rect rect = new Rect();
                clipboardOverlayView.mPreviewBorder.getBoundsOnScreen(rect);
                rect.inset((int) FloatingWindowUtil.dpToPx(clipboardOverlayView.mDisplayMetrics, -12.0f), (int) FloatingWindowUtil.dpToPx(clipboardOverlayView.mDisplayMetrics, -12.0f));
                Region.Op op = Region.Op.UNION;
                region.op(rect, op);
                clipboardOverlayView.mActionContainerBackground.getBoundsOnScreen(rect);
                rect.inset((int) FloatingWindowUtil.dpToPx(clipboardOverlayView.mDisplayMetrics, -12.0f), (int) FloatingWindowUtil.dpToPx(clipboardOverlayView.mDisplayMetrics, -12.0f));
                region.op(rect, op);
                clipboardOverlayView.mMinimizedPreview.getBoundsOnScreen(rect);
                rect.inset((int) FloatingWindowUtil.dpToPx(clipboardOverlayView.mDisplayMetrics, -12.0f), (int) FloatingWindowUtil.dpToPx(clipboardOverlayView.mDisplayMetrics, -12.0f));
                region.op(rect, op);
                region.op(rect, op);
                if (!region.contains(rawX, rawY)) {
                    clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_TAP_OUTSIDE, null);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
