package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.preference.CheckBoxPreference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.preference.selector.R$styleable;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class SelectorWithWidgetPreference extends CheckBoxPreference {
    static final int DEFAULT_MAX_LINES = 2;
    public final int mAppendixVisibility;
    public ImageView mExtraWidget;
    public View mExtraWidgetContainer;
    public final int mTitleMaxLines;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectorWithWidgetPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.expressiveSelectorWithWidgetPreferenceTheme});
        if (typedArrayObtainStyledAttributes.getResourceId(0, 0) == 0) {
            context.getTheme().applyStyle(R.style.ThemeOverlay_ExpressiveSelectorWithWidgetPreference, false);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.mAppendixVisibility = -1;
        this.mWidgetLayoutResId = R.layout.settingslib_preference_widget_radiobutton;
        this.mLayoutResId = R.layout.settingslib_preference_selector_with_widget;
        if (this.mIconSpaceReserved) {
            this.mIconSpaceReserved = false;
            notifyChanged();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.SelectorWithWidgetPreference, 0, 0);
        this.mTitleMaxLines = typedArrayObtainStyledAttributes2.getInt(0, 2);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public View getExtraWidget() {
        return this.mExtraWidget;
    }

    @Override // androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        int i;
        super.onBindViewHolder(preferenceViewHolder);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.summary_container);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(TextUtils.isEmpty(getSummary()) ? 8 : 0);
            View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.appendix);
            if (viewFindViewById2 != null && (i = this.mAppendixVisibility) != -1) {
                viewFindViewById2.setVisibility(i);
            }
        }
        this.mExtraWidget = (ImageView) preferenceViewHolder.findViewById(R.id.selector_extra_widget);
        View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.selector_extra_widget_container);
        this.mExtraWidgetContainer = viewFindViewById3;
        ImageView imageView = this.mExtraWidget;
        if (imageView != null && viewFindViewById3 != null) {
            imageView.setOnClickListener(null);
            this.mExtraWidgetContainer.setVisibility(8);
        }
        ImageView imageView2 = this.mExtraWidget;
        if (imageView2 != null) {
            imageView2.setContentDescription(this.mContext.getString(R.string.settings_label));
        }
        ((TextView) preferenceViewHolder.findViewById(android.R.id.title)).setMaxLines(this.mTitleMaxLines);
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    public final void onClick() {
    }
}
