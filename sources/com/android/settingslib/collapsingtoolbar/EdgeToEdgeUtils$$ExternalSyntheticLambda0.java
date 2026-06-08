package com.android.settingslib.collapsingtoolbar;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import com.android.systemui.tuner.TunerActivity;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EdgeToEdgeUtils$$ExternalSyntheticLambda0 implements OnApplyWindowInsetsListener {
    public /* synthetic */ TunerActivity f$0;

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        TunerActivity tunerActivity = this.f$0;
        Insets insets = windowInsetsCompat.mImpl.getInsets(655);
        view.setPadding(insets.left, tunerActivity.getWindow().getDecorView().getRootWindowInsets().getInsets(1).top, insets.right, insets.bottom);
        ViewGroup viewGroup = (ViewGroup) view;
        viewGroup.setClipToPadding(false);
        viewGroup.setClipChildren(false);
        return WindowInsetsCompat.CONSUMED;
    }
}
