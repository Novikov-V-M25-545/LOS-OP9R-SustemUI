package com.android.settingslib.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.TwoStatePreference;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class MainSwitchPreference extends TwoStatePreference implements CompoundButton.OnCheckedChangeListener, GroupSectionDividerMixin {
    public final List mSwitchChangeListeners;

    public MainSwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        this.mSwitchChangeListeners = new ArrayList();
        this.mLayoutResId = SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.settingslib_expressive_main_switch_layout : R.layout.settingslib_main_switch_layout;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.mDividerAllowedAbove = false;
        preferenceViewHolder.mDividerAllowedBelow = false;
        MainSwitchBar mainSwitchBar = (MainSwitchBar) preferenceViewHolder.itemView.requireViewById(R.id.settingslib_main_switch_bar);
        CharSequence charSequence = this.mTitle;
        TextView textView = mainSwitchBar.mTextView;
        if (textView != null) {
            textView.setText(charSequence);
        }
        CharSequence summary = getSummary();
        TextView textView2 = mainSwitchBar.mSummaryView;
        if (textView2 != null) {
            textView2.setText(summary);
            mainSwitchBar.mSummaryView.setVisibility(TextUtils.isEmpty(summary) ? 8 : 0);
        }
        MainSwitchPreference$$ExternalSyntheticLambda0 mainSwitchPreference$$ExternalSyntheticLambda0 = new MainSwitchPreference$$ExternalSyntheticLambda0();
        mainSwitchPreference$$ExternalSyntheticLambda0.f$0 = this;
        mainSwitchPreference$$ExternalSyntheticLambda0.f$1 = mainSwitchBar;
        VarHandle.storeStoreFence();
        mainSwitchBar.setOnClickListener(mainSwitchPreference$$ExternalSyntheticLambda0);
        mainSwitchBar.mSwitchChangeListeners.clear();
        boolean z = this.mChecked;
        CompoundButton compoundButton = mainSwitchBar.mSwitch;
        if (compoundButton != null) {
            compoundButton.setChecked(z);
        }
        mainSwitchBar.mFrameView.setActivated(z);
        if (!mainSwitchBar.mSwitchChangeListeners.contains(this)) {
            mainSwitchBar.mSwitchChangeListeners.add(this);
        }
        if (this.mVisible) {
            mainSwitchBar.setVisibility(0);
            mainSwitchBar.mSwitch.setOnCheckedChangeListener(mainSwitchBar);
        } else if (mainSwitchBar.getVisibility() == 0) {
            mainSwitchBar.setVisibility(8);
            mainSwitchBar.mSwitch.setOnCheckedChangeListener(null);
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        Iterator it = this.mSwitchChangeListeners.iterator();
        while (it.hasNext()) {
            ((CompoundButton.OnCheckedChangeListener) it.next()).onCheckedChanged(compoundButton, z);
        }
    }
}
