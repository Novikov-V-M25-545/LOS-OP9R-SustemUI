package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.AlwaysOnDisplayNotificationIconViewStore;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarIconViewBindingFailureTracker;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.util.ui.AnimatedValue;
import com.android.wm.shell.R;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AodNotificationIconsSection extends KeyguardSection {
    public ConfigurationState configurationState;
    public Context context;
    public StatusBarIconViewBindingFailureTracker iconBindingFailureTracker;
    public NotificationIconContainer nic;
    public AlwaysOnDisplayNotificationIconViewStore nicAodIconViewStore;
    public NotificationIconContainerAlwaysOnDisplayViewModel nicAodViewModel;
    public RepeatWhenAttachedKt$repeatWhenAttached$1 nicBindingDisposable;
    public KeyguardRootViewModel rootViewModel;
    public ShadeModeInteractorImpl shadeModeInteractor;
    public SystemBarUtilsState systemBarUtilsState;

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        NotificationIconContainer notificationIconContainer = new NotificationIconContainer(this.context, null);
        notificationIconContainer.setId(R.id.aod_notification_icon_container);
        notificationIconContainer.setPaddingRelative(notificationIconContainer.getResources().getDimensionPixelSize(R.dimen.below_clock_padding_start_icons), 0, notificationIconContainer.getResources().getDimensionPixelOffset(R.dimen.shelf_icon_container_padding), 0);
        notificationIconContainer.setVisibility(4);
        this.nic = notificationIconContainer;
        constraintLayout.addView(notificationIconContainer);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        Object obj;
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_status_view_bottom_margin);
        int dimensionPixelSize2 = this.context.getResources().getDimensionPixelSize(R$dimen.status_view_margin_horizontal);
        int dimensionPixelSize3 = this.context.getResources().getDimensionPixelSize(R.dimen.notification_shelf_height);
        AnimatedValue animatedValue = (AnimatedValue) this.rootViewModel.isNotifIconContainerVisible.$$delegate_0.getValue();
        boolean zBooleanValue = ((Boolean) this.shadeModeInteractor.isFullWidthShade.$$delegate_0.getValue()).booleanValue();
        constraintSet.connect(R.id.aod_notification_icon_container, 3, R.id.aod_promoted_notification_frame, 4, dimensionPixelSize);
        constraintSet.setGoneMargin(R.id.aod_notification_icon_container, 4, dimensionPixelSize);
        if (animatedValue instanceof AnimatedValue.Animating) {
            obj = ((AnimatedValue.Animating) animatedValue).value;
        } else {
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                throw new NoWhenBranchMatchedException();
            }
            obj = ((AnimatedValue.NotAnimating) animatedValue).value;
        }
        constraintSet.setVisibility(R.id.aod_notification_icon_container, ((Boolean) obj).booleanValue() ? 0 : 8);
        if (zBooleanValue) {
            constraintSet.connect(R.id.aod_notification_icon_container, 6, 0, 6, dimensionPixelSize2);
        }
        constraintSet.connect(R.id.aod_notification_icon_container, 7, 0, 7, dimensionPixelSize2);
        constraintSet.constrainHeight(R.id.aod_notification_icon_container, dimensionPixelSize3);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.nicBindingDisposable;
        if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
            repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
        }
        NotificationIconContainer notificationIconContainer = this.nic;
        if (notificationIconContainer == null) {
            notificationIconContainer = null;
        }
        this.nicBindingDisposable = NotificationIconContainerViewBinder.bindWhileAttached(notificationIconContainer, this.nicAodViewModel, this.configurationState, this.systemBarUtilsState, this.iconBindingFailureTracker, this.nicAodIconViewStore);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        ExtensionsKt.removeView(constraintLayout, R.id.aod_notification_icon_container);
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.nicBindingDisposable;
        if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
            repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
        }
    }
}
