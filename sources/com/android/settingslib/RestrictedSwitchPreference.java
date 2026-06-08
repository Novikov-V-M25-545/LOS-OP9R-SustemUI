package com.android.settingslib;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.preference.PreferenceManager;
import androidx.preference.SwitchPreferenceCompat;
import com.android.settingslib.widget.SettingsThemeHelper;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class RestrictedSwitchPreference extends SwitchPreferenceCompat {
    public final RestrictedPreferenceHelper mHelper;
    public final CharSequence mRestrictedSwitchSummary;
    public final boolean mUseAdditionalSummary;

    public RestrictedSwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.mUseAdditionalSummary = false;
        RestrictedPreferenceHelper restrictedPreferenceHelper = new RestrictedPreferenceHelper(context, this, attributeSet, 0);
        this.mHelper = restrictedPreferenceHelper;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RestrictedSwitchPreference);
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
            if (typedValuePeekValue != null) {
                this.mUseAdditionalSummary = typedValuePeekValue.type == 18 && typedValuePeekValue.data != 0;
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(0);
            typedArrayObtainStyledAttributes.recycle();
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 3) {
                int i = typedValuePeekValue2.resourceId;
                if (i != 0) {
                    this.mRestrictedSwitchSummary = context.getText(i);
                } else {
                    this.mRestrictedSwitchSummary = typedValuePeekValue2.string;
                }
            }
        }
        if (this.mUseAdditionalSummary) {
            this.mLayoutResId = SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.restricted_switch_preference_expressive : R.layout.restricted_switch_preference;
            restrictedPreferenceHelper.mDisabledSummary = false;
        }
    }

    @Override // androidx.preference.Preference
    public final void onAttachedToHierarchy(PreferenceManager preferenceManager) {
        this.mHelper.onAttachedToHierarchy();
        super.onAttachedToHierarchy(preferenceManager);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    @Override // androidx.preference.SwitchPreferenceCompat, androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBindViewHolder(androidx.preference.PreferenceViewHolder r5) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.RestrictedSwitchPreference.onBindViewHolder(androidx.preference.PreferenceViewHolder):void");
    }

    @Override // androidx.preference.Preference
    public final void performClick() {
        if (this.mHelper.performClick()) {
            return;
        }
        super.performClick();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    @Override // androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setEnabled(boolean r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 == 0) goto Le
            com.android.settingslib.RestrictedPreferenceHelper r1 = r4.mHelper
            boolean r2 = r1.mDisabledByAdmin
            if (r2 == 0) goto Le
            r1.setDisabledByEnforcingAdmin()
            r1 = r0
            goto Lf
        Le:
            r1 = 0
        Lf:
            if (r5 == 0) goto L1b
            com.android.settingslib.RestrictedPreferenceHelper r2 = r4.mHelper
            boolean r3 = r2.mDisabledByEcm
            if (r3 == 0) goto L1b
            r2.setDisabledByEcm()
            goto L1c
        L1b:
            r0 = r1
        L1c:
            if (r0 != 0) goto L21
            super.setEnabled(r5)
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.RestrictedSwitchPreference.setEnabled(boolean):void");
    }

    @Override // androidx.preference.TwoStatePreference
    public final void syncSummaryView(View view) {
        RestrictedPreferenceHelper restrictedPreferenceHelper = this.mHelper;
        if (restrictedPreferenceHelper.mDisabledByAdmin || restrictedPreferenceHelper.mDisabledByEcm) {
            return;
        }
        super.syncSummaryView(view);
    }

    public void setAppOps(AppOpsManager appOpsManager) {
    }
}
