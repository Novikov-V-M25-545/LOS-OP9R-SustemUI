package com.android.systemui.tuner;

import android.content.Context;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceManager;
import androidx.preference.PreferenceScreen;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.Dependency;
import com.android.systemui.tuner.ShortcutParser;
import com.android.systemui.tuner.TunerService;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ShortcutPicker extends PreferenceFragmentCompat implements TunerService.Tunable {
    public String mKey;
    public SelectablePreference mNonePreference;
    public final ArrayList mSelectablePreferences = new ArrayList();
    public TunerService mTunerService;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AppPreference extends SelectablePreference {
        public final /* synthetic */ int $r8$classId;
        public boolean mBinding;
        public Object mInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AppPreference(int i, Context context) {
            super(context);
            this.$r8$classId = i;
        }

        @Override // androidx.preference.Preference
        public final void notifyChanged() {
            switch (this.$r8$classId) {
                case 0:
                    if (!this.mBinding) {
                        super.notifyChanged();
                        break;
                    }
                    break;
                default:
                    if (!this.mBinding) {
                        super.notifyChanged();
                        break;
                    }
                    break;
            }
        }

        @Override // androidx.preference.CheckBoxPreference, androidx.preference.Preference
        public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
            switch (this.$r8$classId) {
                case 0:
                    this.mBinding = true;
                    if (getIcon() == null) {
                        setIcon(((LauncherActivityInfo) this.mInfo).getBadgedIcon(this.mContext.getResources().getConfiguration().densityDpi));
                    }
                    this.mBinding = false;
                    super.onBindViewHolder(preferenceViewHolder);
                    break;
                default:
                    this.mBinding = true;
                    if (getIcon() == null) {
                        setIcon(((ShortcutParser.Shortcut) this.mInfo).icon.loadDrawable(this.mContext));
                    }
                    this.mBinding = false;
                    super.onBindViewHolder(preferenceViewHolder);
                    break;
            }
        }

        @Override // com.android.systemui.tuner.SelectablePreference, androidx.preference.Preference
        public final String toString() {
            switch (this.$r8$classId) {
                case 0:
                    return ((LauncherActivityInfo) this.mInfo).getComponentName().flattenToString();
                default:
                    return ((ShortcutParser.Shortcut) this.mInfo).toString();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
        if ("sysui_keyguard_left".equals(this.mKey)) {
            getActivity().setTitle(R.string.lockscreen_shortcut_left);
        } else {
            getActivity().setTitle(R.string.lockscreen_shortcut_right);
        }
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public final void onCreatePreferences(String str) {
        PreferenceManager preferenceManager = this.mPreferenceManager;
        Context context = preferenceManager.mContext;
        PreferenceScreen preferenceScreen = new PreferenceScreen(context, null);
        preferenceScreen.onAttachedToHierarchy(preferenceManager);
        preferenceScreen.mOrderingAsAdded = true;
        PreferenceCategory preferenceCategory = new PreferenceCategory(context, null);
        preferenceCategory.setTitle(R.string.tuner_other_apps);
        SelectablePreference selectablePreference = new SelectablePreference(context);
        this.mNonePreference = selectablePreference;
        this.mSelectablePreferences.add(selectablePreference);
        this.mNonePreference.setTitle(R.string.lockscreen_none);
        SelectablePreference selectablePreference2 = this.mNonePreference;
        selectablePreference2.setIcon(AppCompatResources.getDrawable(R.drawable.ic_remove_circle, selectablePreference2.mContext));
        selectablePreference2.mIconResId = R.drawable.ic_remove_circle;
        preferenceScreen.addPreference(this.mNonePreference);
        List<LauncherActivityInfo> activityList = ((LauncherApps) getContext().getSystemService(LauncherApps.class)).getActivityList(null, Process.myUserHandle());
        preferenceScreen.addPreference(preferenceCategory);
        ShortcutPicker$$ExternalSyntheticLambda0 shortcutPicker$$ExternalSyntheticLambda0 = new ShortcutPicker$$ExternalSyntheticLambda0(0);
        shortcutPicker$$ExternalSyntheticLambda0.f$0 = this;
        shortcutPicker$$ExternalSyntheticLambda0.f$1 = context;
        shortcutPicker$$ExternalSyntheticLambda0.f$2 = preferenceScreen;
        shortcutPicker$$ExternalSyntheticLambda0.f$3 = preferenceCategory;
        VarHandle.storeStoreFence();
        activityList.forEach(shortcutPicker$$ExternalSyntheticLambda0);
        preferenceScreen.removePreference(preferenceCategory);
        for (int i = 0; i < preferenceCategory.getPreferenceCount(); i++) {
            Preference preference = preferenceCategory.getPreference(0);
            preferenceCategory.removePreference(preference);
            preference.setOrder(Integer.MAX_VALUE);
            preferenceScreen.addPreference(preference);
        }
        setPreferenceScreen(preferenceScreen);
        this.mKey = this.mArguments.getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT");
        TunerService tunerService = (TunerService) Dependency.sDependency.getDependencyInner(TunerService.class);
        this.mTunerService = tunerService;
        tunerService.addTunable(this, this.mKey);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.mCalled = true;
        this.mTunerService.removeTunable(this);
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.preference.PreferenceManager.OnPreferenceTreeClickListener
    public final boolean onPreferenceTreeClick(Preference preference) {
        TunerService tunerService = this.mTunerService;
        TunerServiceImpl tunerServiceImpl = (TunerServiceImpl) tunerService;
        Settings.Secure.putStringForUser(tunerServiceImpl.mContentResolver, this.mKey, preference.toString(), tunerServiceImpl.mCurrentUser);
        getActivity().onBackPressed();
        return true;
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        ArrayList arrayList = this.mSelectablePreferences;
        ShortcutPicker$$ExternalSyntheticLambda1 shortcutPicker$$ExternalSyntheticLambda1 = new ShortcutPicker$$ExternalSyntheticLambda1();
        shortcutPicker$$ExternalSyntheticLambda1.f$0 = str2;
        VarHandle.storeStoreFence();
        arrayList.forEach(shortcutPicker$$ExternalSyntheticLambda1);
    }
}
