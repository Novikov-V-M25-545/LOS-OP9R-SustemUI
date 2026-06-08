package com.android.systemui.clipboardoverlay;

import com.android.systemui.clipboardoverlay.ClipboardOverlayController.AnonymousClass5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardOverlayController f$0;

    public /* synthetic */ ClipboardOverlayController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ClipboardOverlayController clipboardOverlayController = this.f$0;
        switch (i) {
            case 0:
                clipboardOverlayController.mClipboardLogger.logSessionComplete(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_DISMISSED_OTHER);
                clipboardOverlayController.hideImmediate();
                break;
            case 1:
                clipboardOverlayController.getClass();
                clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_ACTION_TAPPED, null);
                break;
            case 2:
                ClipboardOverlayWindow clipboardOverlayWindow = clipboardOverlayController.mWindow;
                ClipboardOverlayView clipboardOverlayView = clipboardOverlayController.mView;
                clipboardOverlayWindow.setContentView(clipboardOverlayView);
                clipboardOverlayView.setInsets(clipboardOverlayWindow.mWindowManager.getCurrentWindowMetrics().getWindowInsets(), clipboardOverlayController.mContext.getResources().getConfiguration().orientation);
                break;
            case 3:
                clipboardOverlayController.getClass();
                clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_TIMED_OUT, null);
                break;
            case 4:
                clipboardOverlayController.animateIn().addListener(clipboardOverlayController.new AnonymousClass5(clipboardOverlayController.mClipboardModel.type));
                break;
            default:
                clipboardOverlayController.hideImmediate();
                break;
        }
    }
}
