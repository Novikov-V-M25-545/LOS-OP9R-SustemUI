package com.android.systemui.animation.view;

import android.content.Context;
import android.widget.FrameLayout;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LaunchableFrameLayout extends FrameLayout implements LaunchableView {
    public final LaunchableViewDelegate delegate;

    public LaunchableFrameLayout(Context context) {
        super(context);
        LaunchableFrameLayout$$ExternalSyntheticLambda0 launchableFrameLayout$$ExternalSyntheticLambda0 = new LaunchableFrameLayout$$ExternalSyntheticLambda0();
        launchableFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableFrameLayout$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public final void setShouldBlockVisibilityChanges(boolean z) {
        this.delegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        this.delegate.setVisibility(i);
    }
}
