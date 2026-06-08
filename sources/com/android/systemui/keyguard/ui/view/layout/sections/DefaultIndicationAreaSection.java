package com.android.systemui.keyguard.ui.view.layout.sections;

import android.content.Context;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyguard.shared.model.KeyguardSection;
import com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder;
import com.android.systemui.keyguard.ui.view.KeyguardIndicationArea;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardIndicationAreaViewModel;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.util.kotlin.DisposableHandles;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultIndicationAreaSection extends KeyguardSection {
    public Context context;
    public DisposableHandles indicationAreaHandle;
    public KeyguardIndicationController indicationController;
    public KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel;

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void addViews(ConstraintLayout constraintLayout) {
        constraintLayout.addView(new KeyguardIndicationArea(this.context));
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void applyConstraints(ConstraintSet constraintSet) {
        constraintSet.constrainWidth(R.id.keyguard_indication_area, -1);
        constraintSet.constrainHeight(R.id.keyguard_indication_area, -2);
        constraintSet.connect(R.id.keyguard_indication_area, 4, 0, 4, this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_indication_margin_bottom));
        constraintSet.connect(R.id.keyguard_indication_area, 6, 0, 6);
        constraintSet.connect(R.id.keyguard_indication_area, 7, 0, 7);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void bindData(ConstraintLayout constraintLayout) {
        this.indicationAreaHandle = KeyguardIndicationAreaBinder.bind((ViewGroup) constraintLayout.requireViewById(R.id.keyguard_indication_area), this.keyguardIndicationAreaViewModel, this.indicationController);
    }

    @Override // com.android.systemui.keyguard.shared.model.KeyguardSection
    public final void removeViews(ConstraintLayout constraintLayout) {
        DisposableHandles disposableHandles = this.indicationAreaHandle;
        if (disposableHandles != null) {
            disposableHandles.dispose();
        }
        ExtensionsKt.removeView(constraintLayout, R.id.keyguard_indication_area);
    }
}
