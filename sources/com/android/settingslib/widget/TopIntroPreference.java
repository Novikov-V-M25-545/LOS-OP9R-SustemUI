package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.theme.R$styleable;
import com.android.wm.shell.R;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class TopIntroPreference extends Preference implements GroupSectionDividerMixin, OnScreenWidgetMixin {
    public final boolean isCollapsable;
    public final int minLines;

    public TopIntroPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.minLines = 2;
        this.mLayoutResId = R.layout.settingslib_expressive_top_intro;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CollapsableTextView, 0, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.isCollapsable = z;
        this.minLines = RangesKt.coerceIn(typedArrayObtainStyledAttributes.getInt(1, z ? 2 : 50), 1, 50);
        typedArrayObtainStyledAttributes.recycle();
        setSelectable(false);
        this.mPersistent = false;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedAbove = false;
        preferenceViewHolder.mDividerAllowedBelow = false;
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.collapsable_text_view);
        CollapsableTextView collapsableTextView = viewFindViewById instanceof CollapsableTextView ? (CollapsableTextView) viewFindViewById : null;
        if (collapsableTextView != null) {
            boolean z = this.isCollapsable;
            collapsableTextView.isCollapsable = z;
            if (z) {
                collapsableTextView.isCollapsed = true;
            }
            collapsableTextView.updateView();
            collapsableTextView.minLines = RangesKt.coerceIn(this.minLines, 1, 50);
            collapsableTextView.updateView();
            CharSequence charSequence = this.mTitle;
            collapsableTextView.setVisibility((charSequence == null || charSequence.length() == 0) ? 8 : 0);
            CharSequence charSequence2 = this.mTitle;
            if (charSequence2 != null) {
                collapsableTextView.titleTextView.setText(charSequence2.toString());
            }
            if (TextUtils.equals(null, null)) {
                return;
            }
            collapsableTextView.learnMoreTextView.setVisibility(8);
            collapsableTextView.isLearnMoreEnabled = false;
        }
    }
}
