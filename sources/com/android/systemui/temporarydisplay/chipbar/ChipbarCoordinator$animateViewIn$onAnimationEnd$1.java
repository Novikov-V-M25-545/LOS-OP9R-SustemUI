package com.android.systemui.temporarydisplay.chipbar;

import android.view.ViewGroup;
import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;
import com.android.systemui.temporarydisplay.chipbar.ChipbarCoordinator;
import com.android.systemui.temporarydisplay.chipbar.ChipbarEndItem;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ChipbarCoordinator$animateViewIn$onAnimationEnd$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $view;
    public /* synthetic */ ChipbarCoordinator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (((ViewGroup) this.$view).isAttachedToWindow()) {
                    ChipbarInfo chipbarInfo = (ChipbarInfo) ((ViewGroup) this.$view).getTag(R.id.tag_chipbar_info);
                    ViewGroup viewGroup = (ViewGroup) this.$view;
                    if (!((chipbarInfo != null ? chipbarInfo.endItem : null) instanceof ChipbarEndItem.Button)) {
                        ((ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner)).clearAccessibilityFocus();
                    } else {
                        ((ViewGroup) viewGroup.requireViewById(R.id.chipbar_inner)).requestAccessibilityFocus();
                    }
                }
                break;
            default:
                ChipbarCoordinator chipbarCoordinator = this.this$0;
                ChipbarCoordinator.LoadingDetails loadingDetails = chipbarCoordinator.loadingDetails;
                if (loadingDetails != null) {
                    loadingDetails.animator.cancel();
                }
                chipbarCoordinator.loadingDetails = null;
                ((TemporaryViewDisplayController.AnonymousClass1) this.$view).run();
                break;
        }
    }
}
