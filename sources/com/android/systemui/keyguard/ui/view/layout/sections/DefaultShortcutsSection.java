package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.res.Resources;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.res.ResourcesCompat;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.animation.view.LaunchableImageView;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardQuickAffordancesCombinedViewModel;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultShortcutsSection extends KeyguardSection {
    public KeyguardIndicationController indicationController;
    public Lazy keyguardBlueprintInteractor;
    public KeyguardInteractor keyguardInteractor;
    public KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder;
    public KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel;
    public KeyguardQuickAffordanceViewBinder.AnonymousClass1 leftShortcutHandle;
    public Resources resources;
    public KeyguardQuickAffordanceViewBinder.AnonymousClass1 rightShortcutHandle;
    public int safeInsetBottom;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.view.layout.sections.DefaultShortcutsSection$addViews$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnApplyWindowInsetsListener {
        public /* synthetic */ DefaultShortcutsSection this$0;

        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            DisplayCutout displayCutout = windowInsets.getDisplayCutout();
            int safeInsetBottom = displayCutout != null ? displayCutout.getSafeInsetBottom() : 0;
            DefaultShortcutsSection defaultShortcutsSection = this.this$0;
            if (defaultShortcutsSection.safeInsetBottom != safeInsetBottom) {
                defaultShortcutsSection.safeInsetBottom = safeInsetBottom;
                ((KeyguardBlueprintInteractor) defaultShortcutsSection.keyguardBlueprintInteractor.get()).refreshBlueprint(IntraBlueprintTransition.Type.DefaultTransition);
            }
            return WindowInsets.CONSUMED;
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        int dimensionPixelSize = constraintLayout.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_padding);
        LaunchableImageView launchableImageView = new LaunchableImageView(constraintLayout.getContext(), null);
        launchableImageView.setId(R.id.start_button);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        launchableImageView.setScaleType(scaleType);
        Resources resources = launchableImageView.getContext().getResources();
        Resources.Theme theme = launchableImageView.getContext().getTheme();
        ThreadLocal threadLocal = ResourcesCompat.sTempTypedValue;
        launchableImageView.setBackground(resources.getDrawable(R.drawable.keyguard_bottom_affordance_bg, theme));
        launchableImageView.setForeground(launchableImageView.getContext().getResources().getDrawable(R.drawable.keyguard_bottom_affordance_selected_border, launchableImageView.getContext().getTheme()));
        launchableImageView.setVisibility(4);
        launchableImageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        constraintLayout.addView(launchableImageView);
        if (constraintLayout.findViewById(R.id.end_button) == null) {
            int dimensionPixelSize2 = constraintLayout.getResources().getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_padding);
            LaunchableImageView launchableImageView2 = new LaunchableImageView(constraintLayout.getContext(), null);
            launchableImageView2.setId(R.id.end_button);
            launchableImageView2.setScaleType(scaleType);
            launchableImageView2.setBackground(launchableImageView2.getContext().getResources().getDrawable(R.drawable.keyguard_bottom_affordance_bg, launchableImageView2.getContext().getTheme()));
            launchableImageView2.setForeground(launchableImageView2.getContext().getResources().getDrawable(R.drawable.keyguard_bottom_affordance_selected_border, launchableImageView2.getContext().getTheme()));
            launchableImageView2.setVisibility(4);
            launchableImageView2.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
            constraintLayout.addView(launchableImageView2);
        }
        LaunchableImageView launchableImageView3 = (LaunchableImageView) constraintLayout.requireViewById(R.id.start_button);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        launchableImageView3.setOnApplyWindowInsetsListener(anonymousClass1);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        int dimensionPixelSize = this.resources.getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_width);
        int dimensionPixelSize2 = this.resources.getDimensionPixelSize(R.dimen.keyguard_affordance_fixed_height);
        int dimensionPixelSize3 = this.resources.getDimensionPixelSize(R.dimen.keyguard_affordance_horizontal_offset);
        int dimensionPixelSize4 = this.resources.getDimensionPixelSize(R.dimen.keyguard_affordance_vertical_offset);
        constraintSet.constrainWidth(R.id.start_button, dimensionPixelSize);
        constraintSet.constrainHeight(R.id.start_button, dimensionPixelSize2);
        constraintSet.connect(R.id.start_button, 1, 0, 1, dimensionPixelSize3);
        constraintSet.connect(R.id.start_button, 4, 0, 4, dimensionPixelSize4 + this.safeInsetBottom);
        constraintSet.constrainWidth(R.id.end_button, dimensionPixelSize);
        constraintSet.constrainHeight(R.id.end_button, dimensionPixelSize2);
        constraintSet.connect(R.id.end_button, 2, 0, 2, dimensionPixelSize3);
        constraintSet.connect(R.id.end_button, 4, 0, 4, dimensionPixelSize4 + this.safeInsetBottom);
        constraintSet.setVisibilityMode(R.id.start_button, 1);
        constraintSet.setVisibilityMode(R.id.end_button, 1);
        ClockEventController$$ExternalSyntheticOutline0.m((this.resources.getDisplayMetrics().heightPixels - (dimensionPixelSize4 + this.safeInsetBottom)) - dimensionPixelSize2, this.keyguardInteractor.wallpaperFocalAreaInteractor.wallpaperFocalAreaRepository.shortcutAbsoluteTop, (Object) null);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel = this.keyguardQuickAffordancesCombinedViewModel;
        KeyguardQuickAffordanceViewBinder keyguardQuickAffordanceViewBinder = this.keyguardQuickAffordanceViewBinder;
        KeyguardQuickAffordanceViewBinder.AnonymousClass1 anonymousClass1 = this.leftShortcutHandle;
        if (anonymousClass1 != null) {
            anonymousClass1.destroy();
        }
        LaunchableImageView launchableImageView = (LaunchableImageView) constraintLayout.requireViewById(R.id.start_button);
        Flow flow = keyguardQuickAffordancesCombinedViewModel.startButton;
        ReadonlyStateFlow readonlyStateFlow = keyguardQuickAffordancesCombinedViewModel.transitionAlpha;
        DefaultShortcutsSection$$ExternalSyntheticLambda0 defaultShortcutsSection$$ExternalSyntheticLambda0 = new DefaultShortcutsSection$$ExternalSyntheticLambda0(0);
        defaultShortcutsSection$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.leftShortcutHandle = keyguardQuickAffordanceViewBinder.bind(launchableImageView, flow, readonlyStateFlow, defaultShortcutsSection$$ExternalSyntheticLambda0);
        KeyguardQuickAffordanceViewBinder.AnonymousClass1 anonymousClass12 = this.rightShortcutHandle;
        if (anonymousClass12 != null) {
            anonymousClass12.destroy();
        }
        LaunchableImageView launchableImageView2 = (LaunchableImageView) constraintLayout.requireViewById(R.id.end_button);
        Flow flow2 = keyguardQuickAffordancesCombinedViewModel.endButton;
        DefaultShortcutsSection$$ExternalSyntheticLambda0 defaultShortcutsSection$$ExternalSyntheticLambda02 = new DefaultShortcutsSection$$ExternalSyntheticLambda0(1);
        defaultShortcutsSection$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.rightShortcutHandle = keyguardQuickAffordanceViewBinder.bind(launchableImageView2, flow2, readonlyStateFlow, defaultShortcutsSection$$ExternalSyntheticLambda02);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final boolean equals(Object obj) {
        return obj instanceof DefaultShortcutsSection;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final int hashCode() {
        return "shortcuts".hashCode();
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        KeyguardQuickAffordanceViewBinder.AnonymousClass1 anonymousClass1 = this.leftShortcutHandle;
        if (anonymousClass1 != null) {
            anonymousClass1.destroy();
        }
        this.leftShortcutHandle = null;
        KeyguardQuickAffordanceViewBinder.AnonymousClass1 anonymousClass12 = this.rightShortcutHandle;
        if (anonymousClass12 != null) {
            anonymousClass12.destroy();
        }
        this.rightShortcutHandle = null;
        ExtensionsKt.removeView(constraintLayout, R.id.start_button);
        View viewFindViewById = constraintLayout.findViewById(R.id.end_button);
        if (viewFindViewById != null) {
            constraintLayout.removeView(viewFindViewById);
        }
    }
}
