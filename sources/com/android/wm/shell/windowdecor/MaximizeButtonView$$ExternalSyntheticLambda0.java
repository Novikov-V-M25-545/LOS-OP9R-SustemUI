package com.android.wm.shell.windowdecor;

import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MaximizeButtonView$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MaximizeButtonView f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ViewStub viewStub = this.f$0.stubProgressBarContainer;
        if (viewStub == null) {
            viewStub = null;
        }
        return (ProgressBar) ((FrameLayout) viewStub.inflate()).requireViewById(R.id.progress_bar);
    }
}
