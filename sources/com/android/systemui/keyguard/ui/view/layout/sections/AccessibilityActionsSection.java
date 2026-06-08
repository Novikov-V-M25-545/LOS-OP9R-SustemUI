package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingView;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.AccessibilityActionsViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.AccessibilityActionsViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.util.Utils;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityActionsSection extends KeyguardSection {
    public RepeatWhenAttachedKt$repeatWhenAttached$1 accessibilityActionsViewHandle;
    public AccessibilityActionsViewModel accessibilityActionsViewModel;
    public CommunalSettingsInteractor communalSettingsInteractor;
    public Context context;

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        if (this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            UdfpsAccessibilityOverlayOverlappingView udfpsAccessibilityOverlayOverlappingView = new UdfpsAccessibilityOverlayOverlappingView(constraintLayout.getContext(), null);
            udfpsAccessibilityOverlayOverlappingView.setId(R.id.accessibility_actions_view);
            constraintLayout.addView(udfpsAccessibilityOverlayOverlappingView);
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        constraintSet.connect(R.id.accessibility_actions_view, 3, 0, 3, Utils.getStatusBarHeaderHeightKeyguard(this.context));
        constraintSet.connect(R.id.accessibility_actions_view, 4, 0, 4);
        constraintSet.connect(R.id.accessibility_actions_view, 6, 0, 6);
        constraintSet.connect(R.id.accessibility_actions_view, 7, 0, 7);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        if (this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            this.accessibilityActionsViewHandle = AccessibilityActionsViewBinder.bind((UdfpsAccessibilityOverlayOverlappingView) constraintLayout.requireViewById(R.id.accessibility_actions_view), this.accessibilityActionsViewModel);
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.accessibilityActionsViewHandle;
        if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
            repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
        }
        this.accessibilityActionsViewHandle = null;
        ExtensionsKt.removeView(constraintLayout, R.id.accessibility_actions_view);
    }
}
