package com.android.systemui.tuner;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.view.View;
import com.android.systemui.tuner.PluginFragment;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PluginFragment$PluginPreference$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ PluginFragment.PluginPreference f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PluginFragment.PluginPreference pluginPreference = this.f$0;
        pluginPreference.getClass();
        ResolveInfo resolveInfoResolveActivity = view.getContext().getPackageManager().resolveActivity(new Intent("com.android.systemui.action.PLUGIN_SETTINGS").setPackage(pluginPreference.mInfo.packageName), 0);
        if (resolveInfoResolveActivity != null) {
            Context context = view.getContext();
            Intent intent = new Intent();
            ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
            context.startActivity(intent.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name)));
        }
    }
}
