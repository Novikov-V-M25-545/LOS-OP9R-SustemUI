package com.android.systemui.tuner;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.ArrayMap;
import android.util.ArraySet;
import androidx.preference.PreferenceScreen;
import com.android.systemui.plugins.PluginEnablerImpl;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.tuner.PluginFragment;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PluginFragment$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ PluginFragment f$0;
    public /* synthetic */ ArrayMap f$1;
    public /* synthetic */ PluginManager f$2;
    public /* synthetic */ Context f$3;
    public /* synthetic */ PreferenceScreen f$4;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PluginFragment pluginFragment = this.f$0;
        ArrayMap arrayMap = this.f$1;
        PluginManager pluginManager = this.f$2;
        Context context = this.f$3;
        PreferenceScreen preferenceScreen = this.f$4;
        PackageInfo packageInfo = (PackageInfo) obj;
        if (arrayMap.containsKey(packageInfo.packageName) && !pluginManager.getConfig().isPackagePrivileged(packageInfo.packageName)) {
            PluginEnablerImpl pluginEnablerImpl = pluginFragment.mPluginEnabler;
            PluginFragment.PluginPreference pluginPreference = new PluginFragment.PluginPreference(context, null);
            PackageManager packageManager = context.getPackageManager();
            boolean z = false;
            pluginPreference.mHasSettings = packageManager.resolveActivity(new Intent("com.android.systemui.action.PLUGIN_SETTINGS").setPackage(packageInfo.packageName), 0) != null;
            pluginPreference.mInfo = packageInfo;
            pluginPreference.mPluginEnabler = pluginEnablerImpl;
            pluginPreference.setTitle(packageInfo.applicationInfo.loadLabel(packageManager));
            int i = 0;
            while (true) {
                if (i >= pluginPreference.mInfo.services.length) {
                    z = true;
                    break;
                }
                PackageInfo packageInfo2 = pluginPreference.mInfo;
                if (!pluginPreference.mPluginEnabler.isEnabled(new ComponentName(packageInfo2.packageName, packageInfo2.services[i].name))) {
                    break;
                } else {
                    i++;
                }
            }
            pluginPreference.setChecked(z);
            pluginPreference.mWidgetLayoutResId = R.layout.tuner_widget_settings_switch;
            VarHandle.storeStoreFence();
            StringBuilder sb = new StringBuilder("Plugins: ");
            ArraySet<String> arraySet = (ArraySet) arrayMap.get(packageInfo.packageName);
            StringBuilder sb2 = new StringBuilder();
            for (String str : arraySet) {
                if (sb2.length() != 0) {
                    sb2.append(", ");
                }
                sb2.append(str);
            }
            sb.append(sb2.toString());
            pluginPreference.setSummary(sb.toString());
            preferenceScreen.addPreference(pluginPreference);
        }
    }
}
