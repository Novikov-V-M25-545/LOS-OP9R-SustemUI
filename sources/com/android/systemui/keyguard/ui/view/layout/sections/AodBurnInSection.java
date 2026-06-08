package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.view.KeyguardRootView;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AodBurnInSection extends KeyguardSection {
    public AodBurnInLayer burnInLayer;
    public KeyguardClockViewModel clockViewModel;
    public Context context;
    public Lazy emptyView$delegate;
    public KeyguardRootView rootView;

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        Lazy lazy = this.emptyView$delegate;
        if (((View) lazy.getValue()).getParent() != null) {
            ViewParent parent = ((View) lazy.getValue()).getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView((View) lazy.getValue());
            }
        }
        constraintLayout.addView((View) lazy.getValue());
        AodBurnInLayer aodBurnInLayer = new AodBurnInLayer(this.context);
        aodBurnInLayer.mRotationCenterX = Float.NaN;
        aodBurnInLayer.mRotationCenterY = Float.NaN;
        aodBurnInLayer.mGroupRotateAngle = Float.NaN;
        aodBurnInLayer.mScaleX = 1.0f;
        aodBurnInLayer.mScaleY = 1.0f;
        aodBurnInLayer.mComputedCenterX = Float.NaN;
        aodBurnInLayer.mComputedCenterY = Float.NaN;
        aodBurnInLayer.mComputedMaxX = Float.NaN;
        aodBurnInLayer.mComputedMaxY = Float.NaN;
        aodBurnInLayer.mComputedMinX = Float.NaN;
        aodBurnInLayer.mComputedMinY = Float.NaN;
        aodBurnInLayer.mNeedBounds = true;
        aodBurnInLayer.mViews = null;
        aodBurnInLayer.mShiftX = 0.0f;
        aodBurnInLayer.mShiftY = 0.0f;
        aodBurnInLayer._scaleX = 1.0f;
        aodBurnInLayer._scaleY = 1.0f;
        AodBurnInLayer$_predrawListener$1 aodBurnInLayer$_predrawListener$1 = new AodBurnInLayer$_predrawListener$1();
        aodBurnInLayer$_predrawListener$1.this$0 = aodBurnInLayer;
        VarHandle.storeStoreFence();
        aodBurnInLayer._predrawListener = aodBurnInLayer$_predrawListener$1;
        VarHandle.storeStoreFence();
        aodBurnInLayer.setId(R.id.burn_in_layer);
        aodBurnInLayer.getRootView().getViewTreeObserver().addOnPreDrawListener(aodBurnInLayer$_predrawListener$1);
        aodBurnInLayer.addView((View) lazy.getValue());
        this.burnInLayer = aodBurnInLayer;
        constraintLayout.addView(aodBurnInLayer);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        constraintSet.constrainHeight(R.id.burn_in_layer_empty_view, 1);
        constraintSet.constrainWidth(R.id.burn_in_layer_empty_view, 0);
        constraintSet.connect(R.id.burn_in_layer_empty_view, 4, 0, 4);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        KeyguardClockViewModel keyguardClockViewModel = this.clockViewModel;
        AodBurnInLayer aodBurnInLayer = this.burnInLayer;
        if (aodBurnInLayer == null) {
            aodBurnInLayer = null;
        }
        keyguardClockViewModel.burnInLayer = aodBurnInLayer;
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        AodBurnInLayer aodBurnInLayer = this.burnInLayer;
        if (aodBurnInLayer == null) {
            aodBurnInLayer = null;
        }
        KeyguardRootView keyguardRootView = this.rootView;
        aodBurnInLayer.getClass();
        keyguardRootView.getViewTreeObserver().removeOnPreDrawListener(aodBurnInLayer._predrawListener);
        ExtensionsKt.removeView(constraintLayout, R.id.burn_in_layer);
    }
}
