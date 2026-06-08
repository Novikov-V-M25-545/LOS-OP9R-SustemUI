package com.android.systemui.controls.management;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Intent;
import android.util.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsProviderSelectorActivity$launchFavoritingActivity$1 implements Runnable {
    public /* synthetic */ ComponentName $component;
    public /* synthetic */ ControlsProviderSelectorActivity this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ComponentName componentName = this.$component;
        if (componentName != null) {
            ControlsProviderSelectorActivity controlsProviderSelectorActivity = this.this$0;
            Intent intent = new Intent(controlsProviderSelectorActivity.getApplicationContext(), (Class<?>) ControlsFavoritingActivity.class);
            intent.putExtra("extra_app_label", ((ControlsListingControllerImpl) controlsProviderSelectorActivity.listingController).getAppLabel(componentName));
            intent.putExtra("android.intent.extra.COMPONENT_NAME", componentName);
            intent.putExtra("extra_source", (byte) 1);
            controlsProviderSelectorActivity.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(controlsProviderSelectorActivity, new Pair[0]).toBundle());
        }
    }
}
