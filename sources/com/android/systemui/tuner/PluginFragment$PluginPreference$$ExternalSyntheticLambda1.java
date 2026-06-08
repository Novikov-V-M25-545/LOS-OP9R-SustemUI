package com.android.systemui.tuner;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.android.systemui.tuner.PluginFragment;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PluginFragment$PluginPreference$$ExternalSyntheticLambda1 implements View.OnLongClickListener {
    public /* synthetic */ PluginFragment.PluginPreference f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        PluginFragment.PluginPreference pluginPreference = this.f$0;
        pluginPreference.getClass();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", pluginPreference.mInfo.packageName, null));
        pluginPreference.mContext.startActivity(intent);
        return true;
    }
}
