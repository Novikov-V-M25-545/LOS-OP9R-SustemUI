package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ValuePreference extends Preference implements GroupSectionDividerMixin {
    public ValuePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.mLayoutResId = R.layout.settingslib_expressive_value_preference;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedAbove = false;
        preferenceViewHolder.mDividerAllowedBelow = false;
        preferenceViewHolder.itemView.setClickable(false);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.value_container_1);
        if (viewFindViewById != null) {
            viewFindViewById.setContentDescription(null);
        }
        View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.value_container_2);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
    }
}
