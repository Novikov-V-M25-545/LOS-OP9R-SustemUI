package com.android.systemui.tuner;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.view.View;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceManager;
import androidx.preference.PreferenceScreen;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.SwitchPreferenceCompat;
import com.android.systemui.Dependency;
import com.android.systemui.plugins.PluginEnablerImpl;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.shared.plugins.PluginEnabler;
import com.android.systemui.shared.plugins.PluginPrefs;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class PluginFragment extends PreferenceFragmentCompat {
    public PluginEnablerImpl mPluginEnabler;
    public PluginPrefs mPluginPrefs;
    public final AnonymousClass1 mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.tuner.PluginFragment.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            PluginFragment.this.loadPrefs();
        }
    };

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PluginPreference extends SwitchPreferenceCompat {
        public boolean mHasSettings;
        public PackageInfo mInfo;
        public PluginEnablerImpl mPluginEnabler;

        @Override // androidx.preference.SwitchPreferenceCompat, androidx.preference.Preference
        public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
            super.onBindViewHolder(preferenceViewHolder);
            preferenceViewHolder.findViewById(R.id.settings).setVisibility(this.mHasSettings ? 0 : 8);
            preferenceViewHolder.findViewById(R.id.divider).setVisibility(this.mHasSettings ? 0 : 8);
            View viewFindViewById = preferenceViewHolder.findViewById(R.id.settings);
            PluginFragment$PluginPreference$$ExternalSyntheticLambda0 pluginFragment$PluginPreference$$ExternalSyntheticLambda0 = new PluginFragment$PluginPreference$$ExternalSyntheticLambda0();
            pluginFragment$PluginPreference$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            viewFindViewById.setOnClickListener(pluginFragment$PluginPreference$$ExternalSyntheticLambda0);
            View view = preferenceViewHolder.itemView;
            PluginFragment$PluginPreference$$ExternalSyntheticLambda1 pluginFragment$PluginPreference$$ExternalSyntheticLambda1 = new PluginFragment$PluginPreference$$ExternalSyntheticLambda1();
            pluginFragment$PluginPreference$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            view.setOnLongClickListener(pluginFragment$PluginPreference$$ExternalSyntheticLambda1);
        }

        @Override // androidx.preference.Preference
        public final void persistBoolean(boolean z) {
            PackageInfo packageInfo;
            int i = 0;
            boolean z2 = false;
            while (true) {
                packageInfo = this.mInfo;
                if (i >= packageInfo.services.length) {
                    break;
                }
                PackageInfo packageInfo2 = this.mInfo;
                ComponentName componentName = new ComponentName(packageInfo2.packageName, packageInfo2.services[i].name);
                if (this.mPluginEnabler.isEnabled(componentName) != z) {
                    if (z) {
                        this.mPluginEnabler.setEnabled(componentName);
                    } else {
                        this.mPluginEnabler.setDisabled(componentName, PluginEnabler.DisableReason.DISABLED_MANUALLY);
                    }
                    z2 = true;
                }
                i++;
            }
            if (z2) {
                String str = packageInfo.packageName;
                this.mContext.sendBroadcast(new Intent("com.android.systemui.action.PLUGIN_CHANGED", str != null ? Uri.fromParts("package", str, null) : null));
            }
        }
    }

    public final void loadPrefs() {
        PluginManager pluginManager = (PluginManager) Dependency.sDependency.getDependencyInner(PluginManager.class);
        PreferenceManager preferenceManager = this.mPreferenceManager;
        Context context = getContext();
        preferenceManager.getClass();
        PreferenceScreen preferenceScreen = new PreferenceScreen(context, null);
        preferenceScreen.onAttachedToHierarchy(preferenceManager);
        preferenceScreen.mOrderingAsAdded = false;
        Context context2 = this.mPreferenceManager.mContext;
        this.mPluginPrefs = new PluginPrefs(getContext());
        PackageManager packageManager = getContext().getPackageManager();
        PluginPrefs pluginPrefs = this.mPluginPrefs;
        pluginPrefs.getClass();
        ArraySet<String> arraySet = new ArraySet(pluginPrefs.mPluginActions);
        ArrayMap arrayMap = new ArrayMap();
        for (String str : arraySet) {
            String strReplace = str.replace("com.android.systemui.action.PLUGIN_", "");
            StringBuilder sb = new StringBuilder();
            for (String str2 : strReplace.split("_")) {
                if (sb.length() != 0) {
                    sb.append(' ');
                }
                sb.append(str2.substring(0, 1));
                sb.append(str2.substring(1).toLowerCase());
            }
            String string = sb.toString();
            Iterator<ResolveInfo> it = packageManager.queryIntentServices(new Intent(str), 512).iterator();
            while (it.hasNext()) {
                String str3 = it.next().serviceInfo.packageName;
                if (!arrayMap.containsKey(str3)) {
                    arrayMap.put(str3, new ArraySet());
                }
                ((ArraySet) arrayMap.get(str3)).add(string);
            }
        }
        List<PackageInfo> packagesHoldingPermissions = packageManager.getPackagesHoldingPermissions(new String[]{"com.android.systemui.permission.PLUGIN"}, 516);
        PluginFragment$$ExternalSyntheticLambda0 pluginFragment$$ExternalSyntheticLambda0 = new PluginFragment$$ExternalSyntheticLambda0();
        pluginFragment$$ExternalSyntheticLambda0.f$0 = this;
        pluginFragment$$ExternalSyntheticLambda0.f$1 = arrayMap;
        pluginFragment$$ExternalSyntheticLambda0.f$2 = pluginManager;
        pluginFragment$$ExternalSyntheticLambda0.f$3 = context2;
        pluginFragment$$ExternalSyntheticLambda0.f$4 = preferenceScreen;
        VarHandle.storeStoreFence();
        packagesHoldingPermissions.forEach(pluginFragment$$ExternalSyntheticLambda0);
        setPreferenceScreen(preferenceScreen);
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        getContext().registerReceiver(this.mReceiver, intentFilter);
        getContext().registerReceiver(this.mReceiver, new IntentFilter("android.intent.action.USER_UNLOCKED"));
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public final void onCreatePreferences(String str) {
        this.mPluginEnabler = new PluginEnablerImpl(getContext(), getContext().getPackageManager());
        loadPrefs();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.mCalled = true;
        getContext().unregisterReceiver(this.mReceiver);
    }
}
