package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NumberButtonPreference extends Preference implements GroupSectionDividerMixin {
    public BannerMessagePreferenceGroup$maybeCreateExpandCollapsePreference$1$1 clickListener;
    public int count;

    public NumberButtonPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedAbove = false;
        preferenceViewHolder.mDividerAllowedBelow = false;
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.settingslib_number_button);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this.clickListener);
        }
        View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.settingslib_number_title);
        TextView textView = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
        if (textView != null) {
            textView.setText(this.mTitle);
        }
        View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.settingslib_number_count);
        TextView textView2 = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
        if (textView2 != null) {
            textView2.setText(String.valueOf(this.count));
        }
    }

    public NumberButtonPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, (i & 2) != 0 ? null : attributeSet, 0, 0);
        this.mPersistent = false;
        setOrder(Integer.MAX_VALUE);
        this.mLayoutResId = R.layout.settingslib_number_button;
    }
}
