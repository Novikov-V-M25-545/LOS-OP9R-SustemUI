package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.policy.SystemBarUtils;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.domain.interactor.KeyguardBlueprintInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.KeyguardClockViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceLayout;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.shade.LargeScreenHeaderHelper;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.android.systemui.util.ui.AnimatedValue;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockSection extends KeyguardSection {
    public final AodBurnInViewModel aodBurnInViewModel;
    public final Lazy blueprintInteractor;
    public final KeyguardClockInteractor clockInteractor;
    public final Context context;
    public DisposableHandles disposableHandle;
    public final KeyguardClockViewModel keyguardClockViewModel;
    public final Lazy largeScreenHeaderHelperLazy;
    public final KeyguardRootViewModel rootViewModel;

    public ClockSection(KeyguardClockInteractor keyguardClockInteractor, KeyguardClockViewModel keyguardClockViewModel, Context context, Lazy lazy, KeyguardRootViewModel keyguardRootViewModel, AodBurnInViewModel aodBurnInViewModel, Lazy lazy2) {
        this.clockInteractor = keyguardClockInteractor;
        this.keyguardClockViewModel = keyguardClockViewModel;
        this.context = context;
        this.blueprintInteractor = lazy;
        this.rootViewModel = keyguardRootViewModel;
        this.aodBurnInViewModel = aodBurnInViewModel;
        this.largeScreenHeaderHelperLazy = lazy2;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        Object obj;
        KeyguardClockViewModel keyguardClockViewModel = this.keyguardClockViewModel;
        ClockController clockController = (ClockController) keyguardClockViewModel.currentClock.$$delegate_0.getValue();
        if (clockController != null) {
            ReadonlyStateFlow readonlyStateFlow = keyguardClockViewModel.clockShouldBeCentered;
            ReadonlyStateFlow readonlyStateFlow2 = keyguardClockViewModel.shouldDateWeatherBeBelowSmallClock;
            int i = ((Boolean) readonlyStateFlow.$$delegate_0.getValue()).booleanValue() ? 0 : R.id.split_shade_guideline;
            ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
            constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 6, 0, 6);
            constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 7, i, 7);
            constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 4, R.id.device_entry_icon_view, 3);
            constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 3, 0, 3, this.context.getResources().getDimensionPixelSize(R$dimen.enhanced_smartspace_height) + keyguardClockViewModel.resources.getDimensionPixelSize(R$dimen.keyguard_smartspace_top_offset) + (SystemBarUtils.getStatusBarHeight(keyguardClockViewModel.systemBarUtils.appContext) / 2));
            constraintSet.constrainWidth(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
            constraintSet.constrainHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), -2);
            constraintSet.constrainMaxHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), 0);
            constraintSet.constrainWidth(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), -2);
            constraintSet.constrainHeight(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), this.context.getResources().getDimensionPixelSize(R$dimen.small_clock_height));
            constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 6, 0, 6, this.context.getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal) + this.context.getResources().getDimensionPixelSize(R$dimen.clock_padding_start));
            int smallClockTopMargin = keyguardClockViewModel.getSmallClockTopMargin();
            constraintSet.create(R.id.small_clock_guideline_top, 0);
            constraintSet.setGuidelineBegin(R.id.small_clock_guideline_top, smallClockTopMargin);
            constraintSet.connect(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 3, R.id.small_clock_guideline_top, 4);
            constraintSet.setTransformPivot(clockViewIds.getLOCKSCREEN_CLOCK_VIEW_LARGE(), Float.NaN, Float.NaN);
            int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R$dimen.small_clock_height) + keyguardClockViewModel.getSmallClockTopMargin();
            int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_status_view_bottom_margin) + (this.context.getResources().getBoolean(R.bool.config_use_large_screen_shade_header) ? ((LargeScreenHeaderHelper) this.largeScreenHeaderHelperLazy.get()).getLargeScreenHeaderHeight() : 0);
            boolean zBooleanValue = ((Boolean) readonlyStateFlow2.$$delegate_0.getValue()).booleanValue();
            KeyguardClockInteractor keyguardClockInteractor = this.clockInteractor;
            if (zBooleanValue) {
                ClockEventController$$ExternalSyntheticOutline0.m(dimensionPixelSize + this.context.getResources().getDimensionPixelSize(R$dimen.date_weather_view_height) + dimensionPixelSize2, keyguardClockInteractor.wallpaperFocalAreaInteractor.wallpaperFocalAreaRepository.notificationDefaultTop, (Object) null);
            } else {
                ClockEventController$$ExternalSyntheticOutline0.m(keyguardClockViewModel.getSmallClockTopMargin() + dimensionPixelSize2, keyguardClockInteractor.wallpaperFocalAreaInteractor.wallpaperFocalAreaRepository.notificationDefaultTop, (Object) null);
            }
            constraintSet.createBarrier(R.id.weather_clock_bc_smartspace_bottom, 3, this.context.getResources().getDimensionPixelSize(R$dimen.enhanced_smartspace_height), clockViewIds.getWEATHER_CLOCK_TIME());
            AnimatedValue animatedValue = (AnimatedValue) this.rootViewModel.isNotifIconContainerVisible.$$delegate_0.getValue();
            if (animatedValue instanceof AnimatedValue.Animating) {
                obj = ((AnimatedValue.Animating) animatedValue).value;
            } else {
                if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                    throw new NoWhenBranchMatchedException();
                }
                obj = ((AnimatedValue.NotAnimating) animatedValue).value;
            }
            if (((Boolean) obj).booleanValue() && ((Boolean) keyguardClockViewModel.hasAodIcons.$$delegate_0.getValue()).booleanValue()) {
                constraintSet.createBarrier(clockViewIds.getWEATHER_CLOCK_DATE_BARRIER_BOTTOM(), 3, 0, R.id.aod_notification_icon_container, R.id.weather_clock_bc_smartspace_bottom);
            } else {
                constraintSet.createBarrier(clockViewIds.getWEATHER_CLOCK_DATE_BARRIER_BOTTOM(), 3, 0, R.id.weather_clock_bc_smartspace_bottom);
            }
            getNonTargetClockFace(clockController).applyConstraints(constraintSet);
            getTargetClockFace(clockController).applyConstraints(constraintSet);
            Iterator it = getTargetClockFace(clockController).getViews().iterator();
            while (it.hasNext()) {
                constraintSet.setVisibility(((View) it.next()).getId(), 0);
            }
            Iterator it2 = getNonTargetClockFace(clockController).getViews().iterator();
            while (it2.hasNext()) {
                constraintSet.setVisibility(((View) it2.next()).getId(), 8);
            }
            Iterator it3 = getTargetClockFace(clockController).getViews().iterator();
            while (it3.hasNext()) {
                constraintSet.setAlpha(((View) it3.next()).getId(), 1.0f);
            }
            Iterator it4 = getNonTargetClockFace(clockController).getViews().iterator();
            while (it4.hasNext()) {
                constraintSet.setAlpha(((View) it4.next()).getId(), 0.0f);
            }
            if (((Boolean) keyguardClockViewModel.isLargeClockVisible.$$delegate_0.getValue()).booleanValue()) {
                ReadonlyStateFlow readonlyStateFlow3 = this.aodBurnInViewModel.movement;
                if (((BurnInModel) readonlyStateFlow3.$$delegate_0.getValue()).scaleClockOnly) {
                    List views = getTargetClockFace(clockController).getViews();
                    float f = ((BurnInModel) readonlyStateFlow3.$$delegate_0.getValue()).scale;
                    Iterator it5 = views.iterator();
                    while (it5.hasNext()) {
                        constraintSet.setScaleX(((View) it5.next()).getId(), f);
                    }
                    List views2 = getTargetClockFace(clockController).getViews();
                    float f2 = ((BurnInModel) readonlyStateFlow3.$$delegate_0.getValue()).scale;
                    Iterator it6 = views2.iterator();
                    while (it6.hasNext()) {
                        constraintSet.setScaleY(((View) it6.next()).getId(), f2);
                    }
                }
            } else if (((Boolean) readonlyStateFlow2.$$delegate_0.getValue()).booleanValue()) {
                constraintSet.connect(R.id.bc_smartspace_view, 3, R.id.date_smartspace_view, 4);
            } else {
                constraintSet.connect(R.id.bc_smartspace_view, 3, clockViewIds.getLOCKSCREEN_CLOCK_VIEW_SMALL(), 4);
            }
            constraintSet.applyDeltaFrom(constraintSet);
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        DisposableHandles disposableHandles = this.disposableHandle;
        if (disposableHandles != null) {
            disposableHandles.dispose();
        }
        this.disposableHandle = KeyguardClockViewBinder.bind(this, constraintLayout, this.keyguardClockViewModel, this.clockInteractor, (KeyguardBlueprintInteractor) this.blueprintInteractor.get(), this.rootViewModel, this.aodBurnInViewModel);
    }

    public final ClockFaceLayout getNonTargetClockFace(ClockController clockController) {
        return ((Boolean) this.keyguardClockViewModel.isLargeClockVisible.$$delegate_0.getValue()).booleanValue() ? clockController.getSmallClock().getLayout() : clockController.getLargeClock().getLayout();
    }

    public final ClockFaceLayout getTargetClockFace(ClockController clockController) {
        return ((Boolean) this.keyguardClockViewModel.isLargeClockVisible.$$delegate_0.getValue()).booleanValue() ? clockController.getLargeClock().getLayout() : clockController.getSmallClock().getLayout();
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        DisposableHandles disposableHandles = this.disposableHandle;
        if (disposableHandles != null) {
            disposableHandles.dispose();
        }
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
    }
}
