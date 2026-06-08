package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.animation.view.LaunchableLinearLayout;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSettingsMenuViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultSettingsPopupMenuSection extends KeyguardSection {
    public ActivityStarter activityStarter;
    public KeyguardRootViewModel keyguardRootViewModel;
    public KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel;
    public KeyguardTouchHandlingViewModel.Factory keyguardTouchHandlingViewModelFactory;
    public Resources resources;
    public RepeatWhenAttachedKt$repeatWhenAttached$1 settingsPopupMenuHandle;
    public VibratorHelper vibratorHelper;

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        View viewInflate = LayoutInflater.from(constraintLayout.getContext()).inflate(R.layout.keyguard_settings_popup_menu, (ViewGroup) constraintLayout, false);
        viewInflate.setId(R.id.keyguard_settings_button);
        viewInflate.setVisibility(8);
        viewInflate.setAlpha(0.0f);
        constraintLayout.addView((LaunchableLinearLayout) viewInflate);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        int dimensionPixelSize = this.resources.getDimensionPixelSize(R.dimen.keyguard_affordance_horizontal_offset);
        constraintSet.constrainWidth(R.id.keyguard_settings_button, -2);
        constraintSet.constrainHeight(R.id.keyguard_settings_button, -2);
        constraintSet.constrainMinHeight(R.id.keyguard_settings_button, this.resources.getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_height));
        constraintSet.connect(R.id.keyguard_settings_button, 6, 0, 6, dimensionPixelSize);
        constraintSet.connect(R.id.keyguard_settings_button, 7, 0, 7, dimensionPixelSize);
        constraintSet.connect(R.id.keyguard_settings_button, 4, 0, 4, this.resources.getDimensionPixelSize(R.dimen.keyguard_affordance_vertical_offset));
        constraintSet.setVisibilityMode(R.id.keyguard_settings_button, 1);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        this.settingsPopupMenuHandle = KeyguardSettingsViewBinder.bind(constraintLayout.requireViewById(R.id.keyguard_settings_button), this.keyguardSettingsMenuViewModel, this.keyguardTouchHandlingViewModelFactory, this.keyguardRootViewModel, this.vibratorHelper, this.activityStarter);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.settingsPopupMenuHandle;
        if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
            repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
        }
        ExtensionsKt.removeView(constraintLayout, R.id.keyguard_settings_button);
    }
}
