package com.android.settingslib.widget;

import android.view.View;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.android.settingslib.widget.IllustrationPreference.AnonymousClass3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IllustrationPreference$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ IllustrationPreference f$0;
    public /* synthetic */ LottieAnimationView f$1;
    public /* synthetic */ ViewGroup f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        IllustrationPreference illustrationPreference = this.f$0;
        LottieAnimationView lottieAnimationView = this.f$1;
        ViewGroup viewGroup = this.f$2;
        boolean z = illustrationPreference.mIsAnimationPaused;
        illustrationPreference.mIsAnimationPaused = !z;
        if (z) {
            lottieAnimationView.resumeAnimation();
        } else {
            lottieAnimationView.pauseAnimation();
        }
        viewGroup.setAccessibilityDelegate(illustrationPreference.new AnonymousClass3());
    }
}
