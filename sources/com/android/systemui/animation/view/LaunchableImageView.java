package com.android.systemui.animation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class LaunchableImageView extends ImageView implements LaunchableView {
    public final LaunchableViewDelegate delegate;

    public LaunchableImageView(Context context) {
        super(context);
        LaunchableImageView$$ExternalSyntheticLambda0 launchableImageView$$ExternalSyntheticLambda0 = new LaunchableImageView$$ExternalSyntheticLambda0();
        launchableImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableImageView$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public final void setShouldBlockVisibilityChanges(boolean z) {
        this.delegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void setVisibility(int i) {
        this.delegate.setVisibility(i);
    }

    public LaunchableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LaunchableImageView$$ExternalSyntheticLambda0 launchableImageView$$ExternalSyntheticLambda0 = new LaunchableImageView$$ExternalSyntheticLambda0();
        launchableImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableImageView$$ExternalSyntheticLambda0);
    }

    public LaunchableImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LaunchableImageView$$ExternalSyntheticLambda0 launchableImageView$$ExternalSyntheticLambda0 = new LaunchableImageView$$ExternalSyntheticLambda0();
        launchableImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableImageView$$ExternalSyntheticLambda0);
    }

    public LaunchableImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        LaunchableImageView$$ExternalSyntheticLambda0 launchableImageView$$ExternalSyntheticLambda0 = new LaunchableImageView$$ExternalSyntheticLambda0();
        launchableImageView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, launchableImageView$$ExternalSyntheticLambda0);
    }
}
