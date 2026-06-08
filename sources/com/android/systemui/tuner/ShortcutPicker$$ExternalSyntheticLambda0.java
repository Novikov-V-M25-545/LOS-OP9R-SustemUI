package com.android.systemui.tuner;

import android.content.Context;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.PackageManager;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceScreen;
import com.android.systemui.tuner.ShortcutParser;
import com.android.systemui.tuner.ShortcutPicker;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShortcutPicker$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShortcutPicker f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ PreferenceScreen f$2;
    public /* synthetic */ Object f$3;

    public /* synthetic */ ShortcutPicker$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                ShortcutPicker shortcutPicker = this.f$0;
                Context context = this.f$1;
                PreferenceScreen preferenceScreen = this.f$2;
                PreferenceCategory preferenceCategory = (PreferenceCategory) this.f$3;
                LauncherActivityInfo launcherActivityInfo = (LauncherActivityInfo) obj;
                try {
                    List shortcuts = new ShortcutParser(shortcutPicker.getContext(), launcherActivityInfo.getComponentName()).getShortcuts();
                    ShortcutPicker.AppPreference appPreference = new ShortcutPicker.AppPreference(0, context);
                    appPreference.mInfo = launcherActivityInfo;
                    appPreference.setTitle(context.getString(R.string.tuner_launch_app, launcherActivityInfo.getLabel()));
                    appPreference.setSummary(context.getString(R.string.tuner_app, launcherActivityInfo.getLabel()));
                    VarHandle.storeStoreFence();
                    shortcutPicker.mSelectablePreferences.add(appPreference);
                    ArrayList arrayList = (ArrayList) shortcuts;
                    if (arrayList.size() != 0) {
                        preferenceScreen.addPreference(appPreference);
                        ShortcutPicker$$ExternalSyntheticLambda0 shortcutPicker$$ExternalSyntheticLambda0 = new ShortcutPicker$$ExternalSyntheticLambda0(i);
                        shortcutPicker$$ExternalSyntheticLambda0.f$0 = shortcutPicker;
                        shortcutPicker$$ExternalSyntheticLambda0.f$1 = context;
                        shortcutPicker$$ExternalSyntheticLambda0.f$3 = launcherActivityInfo;
                        shortcutPicker$$ExternalSyntheticLambda0.f$2 = preferenceScreen;
                        VarHandle.storeStoreFence();
                        arrayList.forEach(shortcutPicker$$ExternalSyntheticLambda0);
                    } else {
                        preferenceCategory.addPreference(appPreference);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    return;
                }
                break;
            default:
                ShortcutPicker shortcutPicker2 = this.f$0;
                Context context2 = this.f$1;
                LauncherActivityInfo launcherActivityInfo2 = (LauncherActivityInfo) this.f$3;
                PreferenceScreen preferenceScreen2 = this.f$2;
                ShortcutParser.Shortcut shortcut = (ShortcutParser.Shortcut) obj;
                shortcutPicker2.getClass();
                CharSequence label = launcherActivityInfo2.getLabel();
                ShortcutPicker.AppPreference appPreference2 = new ShortcutPicker.AppPreference(i, context2);
                appPreference2.mInfo = shortcut;
                appPreference2.setTitle(shortcut.label);
                appPreference2.setSummary(context2.getString(R.string.tuner_app, label));
                VarHandle.storeStoreFence();
                shortcutPicker2.mSelectablePreferences.add(appPreference2);
                preferenceScreen2.addPreference(appPreference2);
                break;
        }
    }
}
