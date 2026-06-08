package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.preference.statusbanner.R$styleable;
import com.android.wm.shell.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StatusBannerPreference extends Preference implements GroupSectionDividerMixin {
    public final BannerStatus buttonLevel;
    public final String buttonText;
    public final BannerStatus iconLevel;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BannerStatus {
        public static final /* synthetic */ BannerStatus[] $VALUES;
        public static final BannerStatus GENERIC;
        public static final BannerStatus HIGH;
        public static final BannerStatus LOADING_DETERMINATE;
        public static final BannerStatus LOADING_INDETERMINATE;
        public static final BannerStatus LOW;
        public static final BannerStatus MEDIUM;
        public static final BannerStatus OFF;

        static {
            BannerStatus bannerStatus = new BannerStatus("GENERIC", 0);
            GENERIC = bannerStatus;
            BannerStatus bannerStatus2 = new BannerStatus("LOW", 1);
            LOW = bannerStatus2;
            BannerStatus bannerStatus3 = new BannerStatus("MEDIUM", 2);
            MEDIUM = bannerStatus3;
            BannerStatus bannerStatus4 = new BannerStatus("HIGH", 3);
            HIGH = bannerStatus4;
            BannerStatus bannerStatus5 = new BannerStatus("OFF", 4);
            OFF = bannerStatus5;
            BannerStatus bannerStatus6 = new BannerStatus("LOADING_DETERMINATE", 5);
            LOADING_DETERMINATE = bannerStatus6;
            BannerStatus bannerStatus7 = new BannerStatus("LOADING_INDETERMINATE", 6);
            LOADING_INDETERMINATE = bannerStatus7;
            BannerStatus[] bannerStatusArr = {bannerStatus, bannerStatus2, bannerStatus3, bannerStatus4, bannerStatus5, bannerStatus6, bannerStatus7};
            $VALUES = bannerStatusArr;
            EnumEntriesKt.enumEntries(bannerStatusArr);
        }

        public static BannerStatus valueOf(String str) {
            return (BannerStatus) Enum.valueOf(BannerStatus.class, str);
        }

        public static BannerStatus[] values() {
            return (BannerStatus[]) $VALUES.clone();
        }
    }

    public StatusBannerPreference(Context context, AttributeSet attributeSet) {
        BannerStatus bannerStatus;
        super(context, attributeSet, 0, 0);
        BannerStatus bannerStatus2 = BannerStatus.GENERIC;
        this.iconLevel = bannerStatus2;
        this.buttonLevel = bannerStatus2;
        this.buttonText = "";
        this.mLayoutResId = R.layout.settingslib_expressive_preference_statusbanner;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.StatusBanner, 0, 0);
        switch (typedArrayObtainStyledAttributes.getInteger(2, 0)) {
            case 1:
                bannerStatus = BannerStatus.LOW;
                break;
            case 2:
                bannerStatus = BannerStatus.MEDIUM;
                break;
            case 3:
                bannerStatus = BannerStatus.HIGH;
                break;
            case 4:
                bannerStatus = BannerStatus.OFF;
                break;
            case 5:
                bannerStatus = BannerStatus.LOADING_DETERMINATE;
                break;
            case 6:
                bannerStatus = BannerStatus.LOADING_INDETERMINATE;
                break;
            default:
                bannerStatus = bannerStatus2;
                break;
        }
        this.iconLevel = bannerStatus;
        Drawable icon = getIcon();
        if (icon != null) {
            icon.setTintList(ColorStateList.valueOf(getBackgroundColor(bannerStatus)));
        }
        notifyChanged();
        if (getIcon() == null) {
            int iOrdinal = this.iconLevel.ordinal();
            setIcon(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? null : context.getDrawable(R.drawable.settingslib_expressive_icon_status_level_off) : context.getDrawable(R.drawable.settingslib_expressive_icon_status_level_high) : context.getDrawable(R.drawable.settingslib_expressive_icon_status_level_medium) : context.getDrawable(R.drawable.settingslib_expressive_icon_status_level_low));
        } else {
            BannerStatus bannerStatus3 = this.iconLevel;
            Drawable icon2 = getIcon();
            if (icon2 != null) {
                icon2.setTintList(ColorStateList.valueOf(getBackgroundColor(bannerStatus3)));
            }
        }
        switch (typedArrayObtainStyledAttributes.getInteger(0, 0)) {
            case 1:
                bannerStatus2 = BannerStatus.LOW;
                break;
            case 2:
                bannerStatus2 = BannerStatus.MEDIUM;
                break;
            case 3:
                bannerStatus2 = BannerStatus.HIGH;
                break;
            case 4:
                bannerStatus2 = BannerStatus.OFF;
                break;
            case 5:
                bannerStatus2 = BannerStatus.LOADING_DETERMINATE;
                break;
            case 6:
                bannerStatus2 = BannerStatus.LOADING_INDETERMINATE;
                break;
        }
        this.buttonLevel = bannerStatus2;
        notifyChanged();
        String string = typedArrayObtainStyledAttributes.getString(1);
        this.buttonText = string != null ? string : "";
        notifyChanged();
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int getBackgroundColor(BannerStatus bannerStatus) {
        int iOrdinal = bannerStatus.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? this.mContext.getColor(R.color.settingslib_materialColorPrimary) : this.mContext.getColor(R.color.settingslib_expressive_color_status_level_off) : this.mContext.getColor(R.color.settingslib_expressive_color_status_level_high) : this.mContext.getColor(R.color.settingslib_expressive_color_status_level_medium) : this.mContext.getColor(R.color.settingslib_expressive_color_status_level_low);
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        BannerStatus bannerStatus;
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedBelow = false;
        preferenceViewHolder.mDividerAllowedAbove = false;
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.icon_background);
        ImageView imageView = viewFindViewById instanceof ImageView ? (ImageView) viewFindViewById : null;
        if (imageView != null) {
            int iOrdinal = this.iconLevel.ordinal();
            imageView.setImageDrawable(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? this.mContext.getDrawable(R.drawable.settingslib_expressive_background_generic) : this.mContext.getDrawable(R.drawable.settingslib_expressive_background_level_high) : this.mContext.getDrawable(R.drawable.settingslib_expressive_background_level_medium) : this.mContext.getDrawable(R.drawable.settingslib_expressive_background_level_low));
        }
        View viewFindViewById2 = preferenceViewHolder.findViewById(android.R.id.icon_frame);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility((getIcon() != null || (bannerStatus = this.iconLevel) == BannerStatus.LOADING_DETERMINATE || bannerStatus == BannerStatus.LOADING_INDETERMINATE) ? 0 : 8);
        }
        View viewFindViewById3 = preferenceViewHolder.findViewById(android.R.id.icon);
        if (viewFindViewById3 != null) {
            BannerStatus bannerStatus2 = this.iconLevel;
            viewFindViewById3.setVisibility((bannerStatus2 == BannerStatus.LOADING_DETERMINATE || bannerStatus2 == BannerStatus.LOADING_INDETERMINATE) ? 8 : 0);
        }
        View viewFindViewById4 = preferenceViewHolder.findViewById(R.id.progress_indicator);
        CircularProgressIndicator circularProgressIndicator = viewFindViewById4 instanceof CircularProgressIndicator ? (CircularProgressIndicator) viewFindViewById4 : null;
        if (circularProgressIndicator != null) {
            circularProgressIndicator.setVisibility(this.iconLevel == BannerStatus.LOADING_DETERMINATE ? 0 : 8);
        }
        View viewFindViewById5 = preferenceViewHolder.findViewById(R.id.loading_indicator);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setVisibility(this.iconLevel != BannerStatus.LOADING_INDETERMINATE ? 8 : 0);
        }
        View viewFindViewById6 = preferenceViewHolder.findViewById(R.id.status_banner_button);
        MaterialButton materialButton = viewFindViewById6 instanceof MaterialButton ? (MaterialButton) viewFindViewById6 : null;
        if (materialButton != null) {
            BannerStatus bannerStatus3 = this.buttonLevel;
            materialButton.setBackgroundColor(bannerStatus3 == BannerStatus.OFF ? getBackgroundColor(BannerStatus.GENERIC) : getBackgroundColor(bannerStatus3));
            materialButton.setText(this.buttonText);
            materialButton.setOnClickListener(null);
            materialButton.setVisibility(8);
        }
    }
}
