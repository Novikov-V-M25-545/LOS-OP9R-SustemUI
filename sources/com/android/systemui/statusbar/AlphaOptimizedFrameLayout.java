package com.android.systemui.statusbar;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class AlphaOptimizedFrameLayout extends FrameLayout implements LaunchableView {
    public final LaunchableViewDelegate mLaunchableViewDelegate;

    public AlphaOptimizedFrameLayout(Context context) {
        super(context);
        AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0 alphaOptimizedFrameLayout$$ExternalSyntheticLambda0 = new AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0();
        alphaOptimizedFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLaunchableViewDelegate = new LaunchableViewDelegate(this, alphaOptimizedFrameLayout$$ExternalSyntheticLambda0);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // com.android.systemui.animation.LaunchableView
    public final void setShouldBlockVisibilityChanges(boolean z) {
        this.mLaunchableViewDelegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        this.mLaunchableViewDelegate.setVisibility(i);
    }

    public AlphaOptimizedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0 alphaOptimizedFrameLayout$$ExternalSyntheticLambda0 = new AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0();
        alphaOptimizedFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLaunchableViewDelegate = new LaunchableViewDelegate(this, alphaOptimizedFrameLayout$$ExternalSyntheticLambda0);
    }

    public AlphaOptimizedFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0 alphaOptimizedFrameLayout$$ExternalSyntheticLambda0 = new AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0();
        alphaOptimizedFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLaunchableViewDelegate = new LaunchableViewDelegate(this, alphaOptimizedFrameLayout$$ExternalSyntheticLambda0);
    }

    public AlphaOptimizedFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0 alphaOptimizedFrameLayout$$ExternalSyntheticLambda0 = new AlphaOptimizedFrameLayout$$ExternalSyntheticLambda0();
        alphaOptimizedFrameLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mLaunchableViewDelegate = new LaunchableViewDelegate(this, alphaOptimizedFrameLayout$$ExternalSyntheticLambda0);
    }
}
