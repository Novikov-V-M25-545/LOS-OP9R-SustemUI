package com.android.systemui.shade;

import android.content.res.Configuration;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.android.systemui.shade.carrier.ShadeCarrier;
import com.android.systemui.shade.carrier.ShadeCarrierGroup;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeHeaderController$configurationControllerListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ShadeHeaderController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        ShadeHeaderController shadeHeaderController = this.this$0;
        MotionLayout motionLayout = shadeHeaderController.header;
        motionLayout.setPadding(motionLayout.getResources().getDimensionPixelSize(R.dimen.large_screen_shade_header_left_padding), motionLayout.getPaddingTop(), motionLayout.getPaddingRight(), motionLayout.getPaddingBottom());
        shadeHeaderController.systemIconsHoverContainer.setPaddingRelative(shadeHeaderController.mView.getResources().getDimensionPixelSize(R.dimen.hover_system_icons_container_padding_start), shadeHeaderController.mView.getResources().getDimensionPixelSize(R.dimen.hover_system_icons_container_padding_top), shadeHeaderController.mView.getResources().getDimensionPixelSize(R.dimen.hover_system_icons_container_padding_end), shadeHeaderController.mView.getResources().getDimensionPixelSize(R.dimen.hover_system_icons_container_padding_bottom));
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        ShadeHeaderController shadeHeaderController = this.this$0;
        Clock clock = shadeHeaderController.clock;
        clock.setTextAppearance(R.style.TextAppearance_QS_Status);
        shadeHeaderController.date.setTextAppearance(R.style.TextAppearance_QS_Status);
        ShadeCarrierGroup shadeCarrierGroup = shadeHeaderController.mShadeCarrierGroup;
        MotionLayout motionLayout = shadeHeaderController.header;
        int color = motionLayout.getContext().getColor(R.color.shade_header_text_color);
        int color2 = motionLayout.getContext().getColor(R.color.shade_header_text_color_bg);
        ((TextView) shadeCarrierGroup.findViewById(R.id.no_carrier_text)).setTextAppearance(R.style.TextAppearance_QS_Status);
        ((ShadeCarrier) shadeCarrierGroup.findViewById(R.id.carrier1)).updateTextAppearanceAndTint(color, color2);
        ((ShadeCarrier) shadeCarrierGroup.findViewById(R.id.carrier2)).updateTextAppearanceAndTint(color, color2);
        ((ShadeCarrier) shadeCarrierGroup.findViewById(R.id.carrier3)).updateTextAppearanceAndTint(color, color2);
        motionLayout.getConstraintSet(R.id.qqs_header_constraint).load(shadeHeaderController.context, shadeHeaderController.mView.getResources().getXml(R.xml.qqs_header));
        motionLayout.getConstraintSet(R.id.qs_header_constraint).load(shadeHeaderController.context, shadeHeaderController.mView.getResources().getXml(R.xml.qs_header));
        motionLayout.getConstraintSet(R.id.large_screen_header_constraint).load(shadeHeaderController.context, shadeHeaderController.mView.getResources().getXml(R.xml.large_screen_shade_header));
        int dimensionPixelSize = shadeHeaderController.mView.getResources().getDimensionPixelSize(R.dimen.large_screen_shade_header_min_height);
        if (dimensionPixelSize != motionLayout.mMinHeight) {
            motionLayout.mMinHeight = dimensionPixelSize;
            motionLayout.requestLayout();
        }
        WindowInsets windowInsets = shadeHeaderController.lastInsets;
        if (windowInsets != null) {
            shadeHeaderController.updateConstraintsForInsets(motionLayout, windowInsets);
        }
        shadeHeaderController.mView.getResources().getDimensionPixelSize(R.dimen.rounded_corner_content_padding);
        int dimensionPixelSize2 = shadeHeaderController.mView.getResources().getDimensionPixelSize(R.dimen.qs_panel_padding);
        motionLayout.setPadding(dimensionPixelSize2, motionLayout.getPaddingTop(), dimensionPixelSize2, motionLayout.getPaddingBottom());
        shadeHeaderController.updateQQSPaddings();
        shadeHeaderController.qsBatteryModeController.updateResources();
        shadeHeaderController.updateCarrierGroupPadding();
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            return;
        }
        clock.onDensityOrFontScaleChanged();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        ShadeHeaderController.access$updateColors(this.this$0);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        ShadeHeaderController.access$updateColors(this.this$0);
    }
}
