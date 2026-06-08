package com.android.systemui.shade;

import android.view.View;
import com.android.systemui.shade.QuickSettingsControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0 implements View.OnLayoutChangeListener {
    public /* synthetic */ QuickSettingsControllerImpl.QsFragmentListener f$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        QuickSettingsControllerImpl.QsFragmentListener qsFragmentListener = this.f$0;
        if (i4 - i2 != i8 - i6) {
            qsFragmentListener.this$0.onHeightChanged();
        } else {
            qsFragmentListener.getClass();
        }
    }
}
