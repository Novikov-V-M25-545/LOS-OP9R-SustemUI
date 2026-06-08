package com.android.systemui.statusbar.pipeline.mobile.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.keyguard.AlphaOptimizedLinearLayout;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconBinder;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModernStatusBarMobileView extends ModernStatusBarView {
    public int subId;

    public ModernStatusBarMobileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.subId = -1;
    }

    public static final ModernStatusBarMobileView constructAndBind(Context context, MobileViewLogger mobileViewLogger, String str, LocationBasedMobileViewModel locationBasedMobileViewModel) {
        ModernStatusBarMobileView modernStatusBarMobileView = (ModernStatusBarMobileView) LayoutInflater.from(context).inflate(R.layout.status_bar_mobile_signal_group_new, (ViewGroup) null);
        modernStatusBarMobileView.configureLayoutForNewStatusBarIcons();
        modernStatusBarMobileView.subId = locationBasedMobileViewModel.commonImpl.getSubscriptionId();
        modernStatusBarMobileView.slot = str;
        Context context2 = ((FrameLayout) modernStatusBarMobileView).mContext;
        String str2 = modernStatusBarMobileView.slot;
        if (str2 == null) {
            str2 = null;
        }
        StatusBarIconView statusBarIconView = new StatusBarIconView(context2, str2, null, false);
        statusBarIconView.setId(R.id.status_bar_dot);
        statusBarIconView.setVisibleState(1);
        int dimensionPixelSize = ((FrameLayout) modernStatusBarMobileView).mContext.getResources().getDimensionPixelSize(R.dimen.status_bar_icon_size_sp);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.gravity = 8388627;
        modernStatusBarMobileView.addView(statusBarIconView, layoutParams);
        modernStatusBarMobileView.binding = MobileIconBinder.bind(modernStatusBarMobileView, locationBasedMobileViewModel, 2, mobileViewLogger);
        mobileViewLogger.getClass();
        mobileViewLogger.logNewViewBinding(modernStatusBarMobileView, locationBasedMobileViewModel, locationBasedMobileViewModel.location.name());
        return modernStatusBarMobileView;
    }

    public final void configureLayoutForNewStatusBarIcons() {
        AlphaOptimizedLinearLayout alphaOptimizedLinearLayout = (AlphaOptimizedLinearLayout) requireViewById(R.id.mobile_group);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) alphaOptimizedLinearLayout.getLayoutParams();
        marginLayoutParams.setMarginStart(alphaOptimizedLinearLayout.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_mobile_container_margin_start));
        marginLayoutParams.setMarginEnd(alphaOptimizedLinearLayout.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_mobile_container_margin_end));
        ImageView imageView = (ImageView) requireViewById(R.id.mobile_signal);
        imageView.getLayoutParams().height = imageView.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_mobile_signal_size_updated);
        FrameLayout frameLayout = (FrameLayout) requireViewById(R.id.mobile_type_container);
        ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).setMarginStart(0);
        ((ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams()).setMarginEnd(frameLayout.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_mobile_type_container_margin_end));
        frameLayout.getLayoutParams().height = frameLayout.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_mobile_container_height_updated);
        ImageView imageView2 = (ImageView) requireViewById(R.id.mobile_type);
        imageView2.getLayoutParams().height = imageView2.getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_mobile_type_size_updated);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configureLayoutForNewStatusBarIcons();
    }

    @Override // android.view.View
    public final String toString() {
        String str = this.slot;
        if (str == null) {
            str = null;
        }
        int i = this.subId;
        ModernStatusBarViewBinding modernStatusBarViewBinding = this.binding;
        boolean zIsCollecting = (modernStatusBarViewBinding != null ? modernStatusBarViewBinding : null).isCollecting();
        String visibleStateString = StatusBarIconView.getVisibleStateString(this.iconVisibleState);
        String string = super.toString();
        StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(i, "ModernStatusBarMobileView(slot='", str, "', subId=", ", isCollecting=");
        sbM791m.append(zIsCollecting);
        sbM791m.append(", visibleState=");
        sbM791m.append(visibleStateString);
        sbM791m.append("); viewString=");
        sbM791m.append(string);
        return sbM791m.toString();
    }
}
