package com.android.systemui.qs;

import android.widget.TextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSFooterView$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ QSFooterView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        QSFooterView qSFooterView = this.f$0;
        qSFooterView.mBuildText.setVisibility((qSFooterView.mExpanded && qSFooterView.mShouldShowBuildText) ? 0 : 4);
        TextView textView = qSFooterView.mBuildText;
        textView.setLongClickable(textView.getVisibility() == 0);
        qSFooterView.setClickable(false);
    }
}
