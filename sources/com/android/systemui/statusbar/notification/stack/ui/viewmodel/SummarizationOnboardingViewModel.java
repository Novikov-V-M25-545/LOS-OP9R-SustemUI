package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import android.content.SharedPreferences;
import android.util.Log;
import com.android.systemui.statusbar.notification.stack.domain.interactor.SummarizationOnboardingInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SummarizationOnboardingViewModel {
    public SummarizationOnboardingInteractor interactor;

    public final void dismissAffordance() {
        SummarizationOnboardingInteractor summarizationOnboardingInteractor = this.interactor;
        Log.i("NotifSummaries", "dismissing onboarding");
        SharedPreferences sharedPreferences = (SharedPreferences) summarizationOnboardingInteractor.sharedPreferencesInteractor.sharedPreferences.$$delegate_0.getValue();
        if (sharedPreferences == null) {
            Log.e("NotifSummaries", "Could not write to shared preferences");
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("show_summarization_onboarding", false);
        editorEdit.apply();
    }
}
