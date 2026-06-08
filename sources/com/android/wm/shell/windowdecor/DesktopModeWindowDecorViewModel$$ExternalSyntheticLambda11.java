package com.android.wm.shell.windowdecor;

import android.view.View;
import com.android.wm.shell.R;
import com.android.wm.shell.windowdecor.caption.AppHandleController;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda11 implements Runnable {
    public /* synthetic */ DesktopModeWindowDecorViewModel f$0;
    public /* synthetic */ WindowDecorationWrapper f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.f$0;
        WindowDecorationWrapper windowDecorationWrapper = this.f$1;
        Runnable runnable = this.f$2;
        desktopModeWindowDecorViewModel.mTransitionDragActive = false;
        desktopModeWindowDecorViewModel.mMoveToDesktopAnimator = null;
        if (windowDecorationWrapper.defaultWindowDecor != null) {
            CaptionController captionController = windowDecorationWrapper.requireDefaultWindowDecor().captionController;
            AppHandleController appHandleController = captionController instanceof AppHandleController ? (AppHandleController) captionController : null;
            if (appHandleController != null) {
                AppHandleViewHolder appHandleViewHolder = appHandleController.viewHolder;
                if (appHandleViewHolder == null) {
                    appHandleViewHolder = null;
                }
                appHandleViewHolder.captionHandle.setHovered(false);
                AppHandleViewHolder appHandleViewHolder2 = appHandleController.viewHolder;
                (appHandleViewHolder2 != null ? appHandleViewHolder2 : null).captionHandle.setPressed(false);
            }
        } else {
            if (windowDecorationWrapper.desktopWindowDecor == null) {
                throw new IllegalStateException("Expected Non-null default or desktop window decoration");
            }
            View view = windowDecorationWrapper.requireDesktopWindowDecor().mResult.mRootView;
            if (view != null) {
                View viewFindViewById = ((WindowDecorLinearLayout) view).findViewById(R.id.caption_handle);
                viewFindViewById.setHovered(false);
                viewFindViewById.setPressed(false);
            }
        }
        runnable.run();
    }
}
