package com.android.systemui.qs;

import android.view.View;
import com.android.systemui.plugins.qs.QS;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSImpl$$ExternalSyntheticLambda1 implements View.OnScrollChangeListener {
    public /* synthetic */ QSImpl f$0;

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
        QSImpl qSImpl = this.f$0;
        qSImpl.mQSAnimator.mNeedsAnimatorUpdate = true;
        QS.ScrollListener scrollListener = qSImpl.mScrollListener;
        if (scrollListener != null) {
            scrollListener.onQsPanelScrollChanged(i2);
        }
    }
}
