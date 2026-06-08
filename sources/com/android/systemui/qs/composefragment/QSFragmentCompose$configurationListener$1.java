package com.android.systemui.qs.composefragment;

import android.content.res.Configuration;
import android.view.View;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFragmentCompose$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ QSFragmentCompose this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        View view = this.this$0.getView();
        if (view != null) {
            view.dispatchConfigurationChanged(configuration);
        }
    }
}
