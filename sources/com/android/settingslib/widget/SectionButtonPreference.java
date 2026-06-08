package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.wm.shell.R;
import com.google.android.material.button.MaterialButton;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SectionButtonPreference extends Preference implements GroupSectionDividerMixin {
    public MaterialButton button;
    public BannerMessagePreferenceGroup$$ExternalSyntheticLambda0 clickListener;

    public SectionButtonPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedAbove = false;
        preferenceViewHolder.mDividerAllowedBelow = false;
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.settingslib_section_button);
        MaterialButton materialButton = viewFindViewById instanceof MaterialButton ? (MaterialButton) viewFindViewById : null;
        this.button = materialButton;
        if (materialButton != null) {
            materialButton.setText(this.mTitle);
            materialButton.setFocusable(this.mSelectable);
            materialButton.setClickable(this.mSelectable);
            SectionButtonPreference$onBindViewHolder$1$1 sectionButtonPreference$onBindViewHolder$1$1 = new SectionButtonPreference$onBindViewHolder$1$1();
            sectionButtonPreference$onBindViewHolder$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            materialButton.setOnClickListener(sectionButtonPreference$onBindViewHolder$1$1);
        }
        MaterialButton materialButton2 = this.button;
        if (materialButton2 != null) {
            materialButton2.setEnabled(isEnabled());
        }
        MaterialButton materialButton3 = this.button;
        if (materialButton3 != null) {
            materialButton3.setIcon(getIcon());
        }
    }

    public SectionButtonPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, (i & 2) != 0 ? null : attributeSet, 0, 0);
        this.mPersistent = false;
        setOrder(Integer.MAX_VALUE);
        this.mLayoutResId = R.layout.settingslib_section_button;
    }
}
