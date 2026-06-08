package com.android.settingslib;

import androidx.preference.DropDownPreference;
import androidx.preference.PreferenceViewHolder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class RestrictedDropDownPreference extends DropDownPreference {
    @Override // androidx.preference.DropDownPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        throw null;
    }

    @Override // androidx.preference.Preference
    public final void performClick() {
        throw null;
    }

    @Override // androidx.preference.Preference
    public final void setEnabled(boolean z) {
        if (z) {
            throw null;
        }
        super.setEnabled(z);
    }
}
