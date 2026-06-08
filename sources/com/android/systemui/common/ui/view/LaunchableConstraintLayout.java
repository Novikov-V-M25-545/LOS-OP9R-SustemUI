package com.android.systemui.common.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class LaunchableConstraintLayout extends ConstraintLayout implements LaunchableView {
    public final LaunchableViewDelegate delegate;

    public LaunchableConstraintLayout(Context context) {
        super(context);
        LaunchableConstraintLayout$$ExternalSyntheticLambda0 launchableConstraintLayout$$ExternalSyntheticLambda0 = new LaunchableConstraintLayout$$ExternalSyntheticLambda0();
        launchableConstraintLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableConstraintLayout$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public final void setShouldBlockVisibilityChanges(boolean z) {
        this.delegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        this.delegate.setVisibility(i);
    }

    public LaunchableConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LaunchableConstraintLayout$$ExternalSyntheticLambda0 launchableConstraintLayout$$ExternalSyntheticLambda0 = new LaunchableConstraintLayout$$ExternalSyntheticLambda0();
        launchableConstraintLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableConstraintLayout$$ExternalSyntheticLambda0);
    }

    public LaunchableConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LaunchableConstraintLayout$$ExternalSyntheticLambda0 launchableConstraintLayout$$ExternalSyntheticLambda0 = new LaunchableConstraintLayout$$ExternalSyntheticLambda0();
        launchableConstraintLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableConstraintLayout$$ExternalSyntheticLambda0);
    }

    public LaunchableConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        LaunchableConstraintLayout$$ExternalSyntheticLambda0 launchableConstraintLayout$$ExternalSyntheticLambda0 = new LaunchableConstraintLayout$$ExternalSyntheticLambda0();
        launchableConstraintLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableConstraintLayout$$ExternalSyntheticLambda0);
    }
}
