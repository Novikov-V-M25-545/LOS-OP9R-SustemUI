package com.android.systemui.qs.tileimpl;

import android.widget.ImageView;
import com.android.systemui.plugins.qs.QSTile;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSIconViewImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ QSIconViewImpl f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ ImageView f$2;
    public /* synthetic */ QSTile.State f$3;
    public /* synthetic */ boolean f$4;

    @Override // java.lang.Runnable
    public final void run() {
        QSIconViewImpl qSIconViewImpl = this.f$0;
        long j = this.f$1;
        ImageView imageView = this.f$2;
        QSTile.State state = this.f$3;
        boolean z = this.f$4;
        if (qSIconViewImpl.mScheduledIconChangeTransactionId == j) {
            qSIconViewImpl.updateIcon(imageView, state, z);
        }
    }
}
