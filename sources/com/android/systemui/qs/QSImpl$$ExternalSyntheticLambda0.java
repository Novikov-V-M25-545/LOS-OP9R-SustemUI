package com.android.systemui.qs;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSImpl$$ExternalSyntheticLambda0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSImpl f$0;

    public /* synthetic */ QSImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.$r8$classId;
        QSImpl qSImpl = this.f$0;
        switch (i9) {
            case 0:
                qSImpl.updateQsBounds();
                break;
            default:
                if (i6 - i8 == i2 - i4) {
                    qSImpl.getClass();
                } else {
                    qSImpl.setQsExpansion(qSImpl.mLastQSExpansion, qSImpl.mLastPanelFraction, qSImpl.mLastHeaderTranslation, qSImpl.mSquishinessFraction);
                }
                break;
        }
    }
}
