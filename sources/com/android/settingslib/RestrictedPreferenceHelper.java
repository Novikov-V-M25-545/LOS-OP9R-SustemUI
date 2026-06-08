package com.android.settingslib;

import android.R;
import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.app.admin.EnforcingAdmin;
import android.app.admin.SystemAuthority;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.RestrictedLockUtils;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RestrictedPreferenceHelper {
    public final Context mContext;
    public boolean mDisabledByAdmin;
    public boolean mDisabledByEcm;
    public boolean mDisabledSummary;
    RestrictedLockUtils.EnforcedAdmin mEnforcedAdmin;
    public final Preference mPreference;
    public final Restriction mRestriction;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Restriction {
        public String mRestriction;
    }

    public RestrictedPreferenceHelper(Context context, Preference preference, AttributeSet attributeSet, int i) {
        CharSequence text = null;
        this.mRestriction = null;
        boolean z = false;
        this.mDisabledSummary = false;
        this.mContext = context;
        this.mPreference = preference;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RestrictedPreference);
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
            if (typedValuePeekValue != null && typedValuePeekValue.type == 3) {
                int i2 = typedValuePeekValue.resourceId;
                text = i2 != 0 ? context.getText(i2) : typedValuePeekValue.string;
            }
            if (text == null) {
                return;
            }
            if (!RestrictedLockUtilsInternal.hasBaseUserRestriction(context, text.toString(), UserHandle.myUserId())) {
                String string = text.toString();
                Restriction restriction = new Restriction();
                restriction.mRestriction = string;
                VarHandle.storeStoreFence();
                this.mRestriction = restriction;
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(0);
            if (typedValuePeekValue2 != null) {
                if (typedValuePeekValue2.type == 18 && typedValuePeekValue2.data != 0) {
                    z = true;
                }
                this.mDisabledSummary = z;
            }
        }
    }

    public final String getDisabledByAdminSummaryString() {
        EnforcingAdmin enforcingAdmin;
        RestrictedLockUtils.EnforcedAdmin enforcedAdmin = this.mEnforcedAdmin;
        if (enforcedAdmin != null) {
            Context context = this.mContext;
            String str = enforcedAdmin.enforcedRestriction;
            int iMyUserId = UserHandle.myUserId();
            boolean z = RestrictedLockUtilsInternal.DEBUG;
            if (str != null && (enforcingAdmin = ((DevicePolicyManager) context.getSystemService(DevicePolicyManager.class)).getEnforcingAdmin(iMyUserId, str)) != null) {
                SystemAuthority authority = enforcingAdmin.getAuthority();
                if ((authority instanceof SystemAuthority) && "android.security.advancedprotection".equals(authority.getSystemEntity())) {
                    return null;
                }
            }
        }
        DevicePolicyResourcesManager resources = ((DevicePolicyManager) this.mContext.getSystemService(DevicePolicyManager.class)).getResources();
        RestrictedPreferenceHelper$$ExternalSyntheticLambda0 restrictedPreferenceHelper$$ExternalSyntheticLambda0 = new RestrictedPreferenceHelper$$ExternalSyntheticLambda0();
        restrictedPreferenceHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return resources.getString("Settings.CONTROLLED_BY_ADMIN_SUMMARY", restrictedPreferenceHelper$$ExternalSyntheticLambda0);
    }

    public final void onAttachedToHierarchy() {
        Restriction restriction = this.mRestriction;
        if (restriction != null) {
            String str = restriction.mRestriction;
            int iMyUserId = UserHandle.myUserId();
            Objects.requireNonNull(str);
            setDisabledByAdmin(RestrictedLockUtilsInternal.checkIfRestrictionEnforced(this.mContext, str, iMyUserId));
        }
    }

    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        TextView textView;
        if (this.mDisabledByAdmin || this.mDisabledByEcm) {
            preferenceViewHolder.itemView.setEnabled(true);
        }
        if (!this.mDisabledSummary || (textView = (TextView) preferenceViewHolder.findViewById(R.id.summary)) == null) {
            return;
        }
        String disabledByAdminSummaryString = getDisabledByAdminSummaryString();
        if (this.mDisabledByAdmin && disabledByAdminSummaryString != null) {
            textView.setText(disabledByAdminSummaryString);
        } else if (this.mDisabledByEcm) {
            textView.setText(com.android.wm.shell.R.string.disabled_by_app_ops_text);
        } else if (TextUtils.equals(disabledByAdminSummaryString, textView.getText())) {
            textView.setText((CharSequence) null);
        }
    }

    public final boolean performClick() {
        if (this.mDisabledByAdmin) {
            RestrictedLockUtils.sendShowAdminSupportDetailsIntent(this.mContext, this.mEnforcedAdmin);
            return true;
        }
        if (!this.mDisabledByEcm) {
            return false;
        }
        this.mContext.startActivity(null);
        return true;
    }

    public final void setDisabledByAdmin(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
        boolean z;
        RestrictedLockUtils.EnforcedAdmin enforcedAdmin2 = this.mEnforcedAdmin;
        this.mEnforcedAdmin = null;
        boolean z2 = true;
        if (enforcedAdmin != null) {
            RestrictedLockUtils.EnforcedAdmin enforcedAdmin3 = new RestrictedLockUtils.EnforcedAdmin();
            enforcedAdmin3.component = null;
            enforcedAdmin3.enforcedRestriction = null;
            enforcedAdmin3.user = null;
            enforcedAdmin3.component = enforcedAdmin.component;
            enforcedAdmin3.enforcedRestriction = enforcedAdmin.enforcedRestriction;
            enforcedAdmin3.user = enforcedAdmin.user;
            this.mEnforcedAdmin = enforcedAdmin3;
            z = enforcedAdmin2 == null || !enforcedAdmin2.equals(enforcedAdmin);
            z = true;
        } else {
            z = false;
        }
        if (this.mDisabledByAdmin != z) {
            this.mDisabledByAdmin = z;
        } else {
            z2 = z;
        }
        if (z2) {
            updateDisabledState();
        }
    }

    public final void setDisabledByEcm() {
        if (this.mDisabledByEcm) {
            this.mDisabledByEcm = false;
            updateDisabledState();
        }
    }

    public final void setDisabledByEnforcingAdmin() {
        boolean z = this.mDisabledByAdmin;
        this.mDisabledByAdmin = false;
        if (z) {
            updateDisabledState();
        }
    }

    public final void updateDisabledState() {
        boolean z = (this.mDisabledByAdmin || this.mDisabledByEcm) ? false : true;
        Preference preference = this.mPreference;
        if (!(preference instanceof RestrictedTopLevelPreference)) {
            preference.setEnabled(z);
        }
        if (preference instanceof PrimarySwitchPreference) {
            PrimarySwitchPreference primarySwitchPreference = (PrimarySwitchPreference) preference;
            primarySwitchPreference.mEnableSwitch = z;
            CompoundButton compoundButton = primarySwitchPreference.mSwitch;
            if (compoundButton != null) {
                compoundButton.setEnabled(z);
            }
        }
        if (!this.mDisabledByAdmin) {
            if (this.mDisabledByEcm) {
                preference.setSummary(com.android.wm.shell.R.string.disabled_by_app_ops_text);
            }
        } else {
            String disabledByAdminSummaryString = getDisabledByAdminSummaryString();
            if (disabledByAdminSummaryString != null) {
                preference.setSummary(disabledByAdminSummaryString);
            }
        }
    }
}
