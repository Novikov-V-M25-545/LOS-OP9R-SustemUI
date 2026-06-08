package com.android.systemui.statusbar.notification.stack;

import android.view.View;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.statusbar.notification.headsup.HeadsUpUtil;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewState$$ExternalSyntheticLambda0 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ ViewState f$0;
    public /* synthetic */ View f$1;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        ViewState viewState = this.f$0;
        View view = this.f$1;
        viewState.getClass();
        if (z) {
            return;
        }
        HeadsUpUtil.setNeedsHeadsUpDisappearAnimationAfterClick(view, false);
        viewState.onYTranslationAnimationFinished(view);
    }
}
