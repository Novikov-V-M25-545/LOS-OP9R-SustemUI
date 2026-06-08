package com.android.systemui.shade.carrier;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.settingslib.Utils;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernShadeCarrierGroupMobileView;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2;
import com.android.wm.shell.R;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ShadeCarrier extends LinearLayout {
    public TextView mCarrierText;
    public boolean mIsSingleCarrier;
    public CellSignalState mLastSignalState;
    public View mMobileGroup;
    public ImageView mMobileRoaming;
    public ImageView mMobileSignal;
    public boolean mMobileSignalInitialized;
    public ModernShadeCarrierGroupMobileView mModernMobileView;
    public View mSpacer;

    public ShadeCarrier(Context context) {
        super(context);
        this.mMobileSignalInitialized = false;
    }

    public View getRSSIView() {
        return this.mMobileGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mCarrierText.setMaxEms(getResources().getBoolean(R.bool.config_use_large_screen_shade_header) ? Integer.MAX_VALUE : getResources().getInteger(R.integer.shade_carrier_max_em));
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mMobileGroup = findViewById(R.id.mobile_combo);
        this.mMobileRoaming = (ImageView) findViewById(R.id.mobile_roaming);
        this.mMobileSignal = (ImageView) findViewById(R.id.mobile_signal);
        this.mCarrierText = (TextView) findViewById(R.id.shade_carrier_text);
        this.mSpacer = findViewById(R.id.spacer);
        this.mCarrierText.setMaxEms(getResources().getBoolean(R.bool.config_use_large_screen_shade_header) ? Integer.MAX_VALUE : getResources().getInteger(R.integer.shade_carrier_max_em));
    }

    public final void updateState(CellSignalState cellSignalState, boolean z) {
        if (Objects.equals(cellSignalState, this.mLastSignalState) && z == this.mIsSingleCarrier) {
            return;
        }
        this.mLastSignalState = cellSignalState;
        this.mIsSingleCarrier = z;
        boolean z2 = cellSignalState.visible;
        String str = cellSignalState.typeContentDescription;
        boolean z3 = cellSignalState.roaming;
        boolean z4 = z2 && !z;
        this.mMobileGroup.setVisibility(z4 ? 0 : 8);
        this.mSpacer.setVisibility(z ? 0 : 8);
        if (z4) {
            this.mMobileRoaming.setVisibility(z3 ? 0 : 8);
            ColorStateList colorAttr = Utils.getColorAttr(android.R.attr.textColorPrimary, ((LinearLayout) this).mContext);
            this.mMobileRoaming.setImageTintList(colorAttr);
            this.mMobileSignal.setImageTintList(colorAttr);
            if (!this.mMobileSignalInitialized) {
                this.mMobileSignalInitialized = true;
                this.mMobileSignal.setImageDrawable(new SignalDrawable(((LinearLayout) this).mContext));
            }
            this.mMobileSignal.setImageLevel(cellSignalState.mobileSignalIconId);
            StringBuilder sb = new StringBuilder();
            String str2 = cellSignalState.contentDescription;
            if (str2 != null) {
                sb.append(str2);
                sb.append(", ");
            }
            if (z3) {
                sb.append(((LinearLayout) this).mContext.getString(R.string.data_connection_roaming));
                sb.append(", ");
            }
            if (TextUtils.equals(str, ((LinearLayout) this).mContext.getString(R.string.data_connection_no_internet)) || TextUtils.equals(str, ((LinearLayout) this).mContext.getString(R.string.cell_data_off_content_description)) || TextUtils.equals(str, ((LinearLayout) this).mContext.getString(R.string.not_default_data_content_description))) {
                sb.append(str);
            }
            this.mMobileSignal.setContentDescription(sb);
        }
    }

    public final void updateTextAppearanceAndTint(int i, int i2) {
        this.mCarrierText.setTextAppearance(R.style.TextAppearance_QS_Status);
        ModernShadeCarrierGroupMobileView modernShadeCarrierGroupMobileView = this.mModernMobileView;
        if (modernShadeCarrierGroupMobileView != null) {
            ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 = modernShadeCarrierGroupMobileView.binding;
            if (modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 == null) {
                modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 = null;
            }
            modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$iconView.setStaticDrawableColor(i, i2);
            modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$shadeCarrierBinding.$carrierTextView.setTextAppearance(R.style.TextAppearance_QS_Status);
        }
    }

    public ShadeCarrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMobileSignalInitialized = false;
    }

    public ShadeCarrier(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMobileSignalInitialized = false;
    }

    public ShadeCarrier(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mMobileSignalInitialized = false;
    }
}
