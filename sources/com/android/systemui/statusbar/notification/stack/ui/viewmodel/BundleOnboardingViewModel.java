package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import android.content.SharedPreferences;
import android.util.Log;
import com.android.systemui.statusbar.notification.stack.domain.interactor.BundleOnboardingInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleOnboardingViewModel {
    public BundleOnboardingInteractor interactor;

    public final void dismissAffordance() {
        BundleOnboardingInteractor bundleOnboardingInteractor = this.interactor;
        Log.i("NotifBundles", "dismissing onboarding");
        SharedPreferences sharedPreferences = (SharedPreferences) bundleOnboardingInteractor.sharedPreferencesInteractor.sharedPreferences.$$delegate_0.getValue();
        if (sharedPreferences == null) {
            Log.e("NotifBundles", "Could not write to shared preferences");
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("show_bundle_onboarding", false);
        editorEdit.apply();
    }
}
