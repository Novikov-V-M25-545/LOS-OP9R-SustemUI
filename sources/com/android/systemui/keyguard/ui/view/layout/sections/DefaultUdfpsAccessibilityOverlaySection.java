package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.deviceentry.ui.binder.UdfpsAccessibilityOverlayBinder;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlay;
import com.android.systemui.deviceentry.ui.viewmodel.DeviceEntryUdfpsAccessibilityOverlayViewModel;
import com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.wm.shell.R;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultUdfpsAccessibilityOverlaySection extends KeyguardSection {
    public ConstraintLayout cachedConstraintLayout;
    public Context context;
    public KeyguardTouchHandlingInteractor keyguardTouchHandlingInteractor;
    public DeviceEntryUdfpsAccessibilityOverlayViewModel viewModel;

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        this.cachedConstraintLayout = constraintLayout;
        UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = new UdfpsAccessibilityOverlay(this.context, null, 2, 0 == true ? 1 : 0);
        udfpsAccessibilityOverlay.setId(R.id.udfps_accessibility_overlay);
        constraintLayout.addView(udfpsAccessibilityOverlay);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        constraintSet.connect(R.id.udfps_accessibility_overlay, 6, 0, 6);
        constraintSet.connect(R.id.udfps_accessibility_overlay, 7, 0, 7);
        constraintSet.create(R.id.udfps_accessibility_overlay_top_guideline, 0);
        constraintSet.setGuidelinePercent(R.id.udfps_accessibility_overlay_top_guideline, 0.5f);
        constraintSet.connect(R.id.udfps_accessibility_overlay, 3, R.id.udfps_accessibility_overlay_top_guideline, 4);
        constraintSet.connect(R.id.udfps_accessibility_overlay, 4, R.id.keyguard_indication_area, 3);
        ConstraintLayout constraintLayout = this.cachedConstraintLayout;
        UdfpsAccessibilityOverlay udfpsAccessibilityOverlay = constraintLayout != null ? (UdfpsAccessibilityOverlay) constraintLayout.findViewById(R.id.udfps_accessibility_overlay) : null;
        Rect boundsOnScreen = udfpsAccessibilityOverlay != null ? ConvenienceExtensionsKt.getBoundsOnScreen(udfpsAccessibilityOverlay) : null;
        if (boundsOnScreen != null) {
            StateFlowImpl stateFlowImpl = this.keyguardTouchHandlingInteractor._udfpsAccessibilityOverlayBounds;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, boundsOnScreen);
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        View viewFindViewById = constraintLayout.findViewById(R.id.udfps_accessibility_overlay);
        viewFindViewById.getClass();
        UdfpsAccessibilityOverlayBinder.bind((UdfpsAccessibilityOverlay) viewFindViewById, this.viewModel);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        ExtensionsKt.removeView(constraintLayout, R.id.udfps_accessibility_overlay);
    }
}
