package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSmartspaceViewModel;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SplitShadeMediaSection extends KeyguardSection {
    public Context context;
    public KeyguardMediaController keyguardMediaController;
    public KeyguardSmartspaceViewModel smartspaceViewModel;

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        FrameLayout frameLayout = new FrameLayout(this.context, null);
        frameLayout.setId(R.id.status_view_media_container);
        int dimensionPixelSize = frameLayout.getContext().getResources().getDimensionPixelSize(R.dimen.qs_media_padding);
        int dimensionPixelSize2 = frameLayout.getContext().getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal) + dimensionPixelSize;
        frameLayout.setPaddingRelative(dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize);
        constraintLayout.addView(frameLayout);
        KeyguardMediaController keyguardMediaController = this.keyguardMediaController;
        keyguardMediaController.splitShadeContainer = frameLayout;
        keyguardMediaController.reattachHostView();
        keyguardMediaController.refreshMediaPosition("attachSplitShadeContainer");
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        constraintSet.constrainWidth(R.id.status_view_media_container, 0);
        constraintSet.constrainHeight(R.id.status_view_media_container, -2);
        if (this.smartspaceViewModel.isSmartspaceEnabled) {
            constraintSet.connect(R.id.status_view_media_container, 3, R.id.smart_space_barrier_bottom, 4);
        } else {
            constraintSet.connect(R.id.status_view_media_container, 3, R.id.keyguard_slice_view, 4);
        }
        constraintSet.connect(R.id.status_view_media_container, 6, 0, 6);
        constraintSet.connect(R.id.status_view_media_container, 7, R.id.split_shade_guideline, 7);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        ExtensionsKt.removeView(constraintLayout, R.id.status_view_media_container);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
    }
}
