package com.android.systemui.keyguard.ui.binder;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceViewBinder$updateButtonAlpha$4 implements FlowCollector {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $view;

    public /* synthetic */ KeyguardQuickAffordanceViewBinder$updateButtonAlpha$4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                ((View) this.$view).setAlpha(((Number) obj).floatValue());
                return Unit.INSTANCE;
            default:
                KeyguardQuickAffordanceViewBinder.ConfigurationBasedDimensions configurationBasedDimensions = (KeyguardQuickAffordanceViewBinder.ConfigurationBasedDimensions) obj;
                ImageView imageView = (ImageView) this.$view;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.width = configurationBasedDimensions.buttonSizePx.getWidth();
                layoutParams.height = configurationBasedDimensions.buttonSizePx.getHeight();
                imageView.setLayoutParams(layoutParams);
                return Unit.INSTANCE;
        }
    }
}
