package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IntroPreference extends Preference implements GroupSectionDividerMixin, OnScreenWidgetMixin {
    public final int minLines;

    public IntroPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.minLines = 1;
        this.mLayoutResId = R.layout.settingslib_expressive_preference_intro;
        setSelectable(false);
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedBelow = false;
        preferenceViewHolder.mDividerAllowedAbove = false;
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.collapsable_summary);
        CollapsableTextView collapsableTextView = viewFindViewById instanceof CollapsableTextView ? (CollapsableTextView) viewFindViewById : null;
        if (collapsableTextView != null) {
            collapsableTextView.isCollapsable = false;
            collapsableTextView.updateView();
            collapsableTextView.minLines = RangesKt.coerceIn(this.minLines, 1, 50);
            collapsableTextView.updateView();
            CharSequence summary = getSummary();
            collapsableTextView.setVisibility((summary == null || summary.length() == 0) ? 8 : 0);
            CharSequence summary2 = getSummary();
            if (summary2 != null) {
                collapsableTextView.titleTextView.setText(summary2.toString());
            }
        }
    }
}
