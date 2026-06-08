package com.android.systemui.ambient.statusbar.ui;

import com.android.systemui.privacy.PrivacyItemController;
import com.android.wm.shell.R;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbientStatusBarViewController$$ExternalSyntheticLambda9 implements PrivacyItemController.Callback {
    public /* synthetic */ AmbientStatusBarViewController f$0;

    @Override // com.android.systemui.privacy.PrivacyItemController.Callback
    public final void onPrivacyItemsChanged$1(List list) {
        AmbientStatusBarViewController ambientStatusBarViewController = this.f$0;
        ambientStatusBarViewController.getClass();
        ambientStatusBarViewController.showIcon(7, R.string.location_active_dream_overlay_content_description, list.stream().anyMatch(new AmbientStatusBarViewController$$ExternalSyntheticLambda10()));
    }
}
