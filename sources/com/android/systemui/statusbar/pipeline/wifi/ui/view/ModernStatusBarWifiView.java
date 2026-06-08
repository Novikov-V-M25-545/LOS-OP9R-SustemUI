package com.android.systemui.statusbar.pipeline.wifi.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.animation.core.TransitionKt$$ExternalSyntheticOutline0;
import com.android.keyguard.AlphaOptimizedLinearLayout;
import com.android.keyguard.logging.CarrierTextManagerLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView;
import com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.LocationBasedWifiViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModernStatusBarWifiView extends ModernStatusBarView {
    public ModernStatusBarWifiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static final ModernStatusBarWifiView constructAndBind(Context context, String str, LocationBasedWifiViewModel locationBasedWifiViewModel) {
        ModernStatusBarWifiView modernStatusBarWifiView = (ModernStatusBarWifiView) LayoutInflater.from(context).inflate(R.layout.new_status_bar_wifi_group, (ViewGroup) null);
        modernStatusBarWifiView.updateDimensions();
        ModernStatusBarWifiView$Companion$$ExternalSyntheticLambda0 modernStatusBarWifiView$Companion$$ExternalSyntheticLambda0 = new ModernStatusBarWifiView$Companion$$ExternalSyntheticLambda0();
        modernStatusBarWifiView$Companion$$ExternalSyntheticLambda0.f$0 = modernStatusBarWifiView;
        modernStatusBarWifiView$Companion$$ExternalSyntheticLambda0.f$1 = locationBasedWifiViewModel;
        VarHandle.storeStoreFence();
        modernStatusBarWifiView.initView(str, modernStatusBarWifiView$Companion$$ExternalSyntheticLambda0);
        return modernStatusBarWifiView;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        updateDimensions();
    }

    @Override // android.view.View
    public final String toString() {
        String str = this.slot;
        if (str == null) {
            str = null;
        }
        ModernStatusBarViewBinding modernStatusBarViewBinding = this.binding;
        return TransitionKt$$ExternalSyntheticOutline0.m(CarrierTextManagerLogger$$ExternalSyntheticOutline0.m("ModernStatusBarWifiView(slot='", str, "', isCollecting=", (modernStatusBarViewBinding != null ? modernStatusBarViewBinding : null).isCollecting(), ", visibleState="), StatusBarIconView.getVisibleStateString(this.iconVisibleState), "); viewString=", super.toString());
    }

    public final void updateDimensions() {
        ImageView imageView = (ImageView) requireViewById(R.id.wifi_signal);
        imageView.setAdjustViewBounds(true);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = getResources().getDimensionPixelSize(R.dimen.status_bar_wifi_signal_height_updated);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((AlphaOptimizedLinearLayout) requireViewById(R.id.wifi_group)).getLayoutParams();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.status_bar_wifi_signal_horizontal_margin);
        marginLayoutParams.setMarginStart(dimensionPixelSize);
        marginLayoutParams.setMarginEnd(dimensionPixelSize);
    }
}
