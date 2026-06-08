package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.preference.Preference;
import com.android.settingslib.widget.preference.banner.R$styleable;
import com.android.wm.shell.R;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class BannerMessagePreference extends Preference implements GroupSectionDividerMixin {
    public final AttentionLevel mAttentionLevel;
    public final int mButtonOrientation;
    public final DismissButtonInfo mDismissButtonInfo;
    public final CharSequence mHeader;
    public final ButtonInfo mNegativeButtonInfo;
    public final ButtonInfo mPositiveButtonInfo;
    public final CharSequence mSubtitle;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum AttentionLevel {
        HIGH(0, R.color.banner_background_attention_high, R.color.banner_accent_attention_high, R.color.settingslib_banner_button_background_high, R.color.settingslib_banner_filled_button_content_high),
        /* JADX INFO: Fake field, exist only in values array */
        MEDIUM(1, R.color.banner_background_attention_medium, R.color.banner_accent_attention_medium, R.color.settingslib_banner_button_background_medium, R.color.settingslib_banner_filled_button_content_medium),
        /* JADX INFO: Fake field, exist only in values array */
        LOW(2, R.color.banner_background_attention_low, R.color.banner_accent_attention_low, R.color.settingslib_banner_button_background_low, R.color.settingslib_banner_filled_button_content_low),
        NORMAL(3, R.color.banner_background_attention_normal, R.color.banner_accent_attention_normal, R.color.settingslib_banner_button_background_normal, R.color.settingslib_banner_filled_button_content_normal);

        private final int mAccentColorResId;
        private final int mAttrValue;
        private final int mBackgroundColorResId;
        private final int mButtonBackgroundColorResId;
        private final int mButtonContentColorResId;

        AttentionLevel(int i, int i2, int i3, int i4, int i5) {
            this.mAttrValue = i;
            this.mBackgroundColorResId = i2;
            this.mAccentColorResId = i3;
            this.mButtonBackgroundColorResId = i4;
            this.mButtonContentColorResId = i5;
        }

        public static AttentionLevel fromAttr(int i) {
            for (AttentionLevel attentionLevel : values()) {
                if (attentionLevel.mAttrValue == i) {
                    return attentionLevel;
                }
            }
            throw new IllegalArgumentException();
        }

        public final int getAccentColorResId() {
            return this.mAccentColorResId;
        }

        public final int getBackgroundColorResId() {
            return this.mBackgroundColorResId;
        }

        public final int getButtonBackgroundColorResId() {
            return this.mButtonBackgroundColorResId;
        }

        public final int getButtonContentColorResId() {
            return this.mButtonContentColorResId;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ButtonInfo {
        public ColorStateList mBackgroundColor;
        public Button mButton;
        public int mColor;
        public ColorStateList mStrokeColor;
        public ColorStateList mTextColor;

        public static boolean shouldBeVisible() {
            return !TextUtils.isEmpty(null);
        }

        public final void setUpButton() {
            Button button = this.mButton;
            if (button == null) {
                return;
            }
            button.setText((CharSequence) null);
            this.mButton.setOnClickListener(null);
            this.mButton.setEnabled(true);
            Button button2 = this.mButton;
            MaterialButton materialButton = button2 instanceof MaterialButton ? (MaterialButton) button2 : null;
            if (materialButton == null || !SettingsThemeHelper.isExpressiveTheme(materialButton.getContext())) {
                this.mButton.setTextColor(this.mColor);
            } else {
                ColorStateList colorStateList = this.mBackgroundColor;
                if (colorStateList != null) {
                    materialButton.setSupportBackgroundTintList(colorStateList);
                }
                ColorStateList colorStateList2 = this.mStrokeColor;
                if (colorStateList2 != null) {
                    materialButton.setStrokeColor(colorStateList2);
                }
                ColorStateList colorStateList3 = this.mTextColor;
                if (colorStateList3 != null) {
                    materialButton.setTextColor(colorStateList3);
                }
            }
            if (shouldBeVisible()) {
                this.mButton.setVisibility(0);
            } else {
                this.mButton.setVisibility(8);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DismissButtonInfo {
        public ImageButton mButton;
    }

    public BannerMessagePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPositiveButtonInfo = new ButtonInfo();
        this.mNegativeButtonInfo = new ButtonInfo();
        this.mDismissButtonInfo = new DismissButtonInfo();
        this.mAttentionLevel = AttentionLevel.HIGH;
        setSelectable(false);
        this.mLayoutResId = SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.settingslib_expressive_banner_message : R.layout.settingslib_banner_message;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BannerMessagePreference);
            this.mAttentionLevel = AttentionLevel.fromAttr(typedArrayObtainStyledAttributes.getInt(0, 0));
            this.mSubtitle = typedArrayObtainStyledAttributes.getString(3);
            this.mHeader = typedArrayObtainStyledAttributes.getString(1);
            this.mButtonOrientation = typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0191  */
    @Override // androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBindViewHolder(androidx.preference.PreferenceViewHolder r13) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.widget.BannerMessagePreference.onBindViewHolder(androidx.preference.PreferenceViewHolder):void");
    }
}
