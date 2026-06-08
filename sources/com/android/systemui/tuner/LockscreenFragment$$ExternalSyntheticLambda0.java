package com.android.systemui.tuner;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.preference.Preference;
import androidx.preference.SwitchPreferenceCompat;
import com.android.systemui.tuner.ShortcutParser;
import com.android.systemui.tuner.TunerService;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LockscreenFragment$$ExternalSyntheticLambda0 implements TunerService.Tunable {
    public /* synthetic */ LockscreenFragment f$0;
    public /* synthetic */ SwitchPreferenceCompat f$1;
    public /* synthetic */ Preference f$2;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        ActivityInfo activityInfo;
        LockscreenFragment lockscreenFragment = this.f$0;
        SwitchPreferenceCompat switchPreferenceCompat = this.f$1;
        Preference preference = this.f$2;
        switchPreferenceCompat.setVisible(!TextUtils.isEmpty(str2));
        if (str2 == null) {
            preference.setSummary(R.string.lockscreen_none);
            return;
        }
        if (!str2.contains("::")) {
            if (!str2.contains("/")) {
                preference.setSummary(R.string.lockscreen_none);
                return;
            }
            try {
                activityInfo = lockscreenFragment.getContext().getPackageManager().getActivityInfo(ComponentName.unflattenFromString(str2), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                activityInfo = null;
            }
            preference.setSummary(activityInfo != null ? activityInfo.loadLabel(lockscreenFragment.getContext().getPackageManager()) : null);
            return;
        }
        Context context = lockscreenFragment.getContext();
        String[] strArrSplit = str2.split("::");
        try {
            for (ShortcutParser.Shortcut shortcut : new ShortcutParser(context, new ComponentName(strArrSplit[0], strArrSplit[1])).getShortcuts()) {
                if (shortcut.id.equals(strArrSplit[2])) {
                    break;
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        shortcut = null;
        preference.setSummary(shortcut != null ? shortcut.label : null);
    }
}
