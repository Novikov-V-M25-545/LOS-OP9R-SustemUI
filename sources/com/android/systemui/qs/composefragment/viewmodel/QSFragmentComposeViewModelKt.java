package com.android.systemui.qs.composefragment.viewmodel;

import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.util.animation.DisappearParameters;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class QSFragmentComposeViewModelKt {
    public static final void access$applyDisappearParameters(MediaHost mediaHost, boolean z) {
        DisappearParameters disappearParameters = mediaHost.state.disappearParameters;
        disappearParameters.fadeStartPosition = 0.95f;
        if (z) {
            disappearParameters.disappearSize.set(0.0f, 0.4f);
            disappearParameters.gonePivot.set(1.0f, 0.0f);
            disappearParameters.contentTranslationFraction.set(0.25f, 1.0f);
            disappearParameters.disappearEnd = 0.6f;
            return;
        }
        disappearParameters.disappearSize.set(1.0f, 0.0f);
        disappearParameters.gonePivot.set(0.0f, 0.0f);
        disappearParameters.contentTranslationFraction.set(0.0f, 1.0f);
        disappearParameters.disappearEnd = 0.95f;
    }
}
