package com.android.systemui.statusbar.phone.fragment;

import androidx.core.animation.ValueAnimator;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CollapsedStatusBarFragment$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CollapsedStatusBarFragment f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        CollapsedStatusBarFragment collapsedStatusBarFragment = this.f$0;
        Float f = (Float) obj;
        switch (i) {
            case 0:
                MultiSourceMinAlphaController multiSourceMinAlphaController = collapsedStatusBarFragment.mEndSideAlphaController;
                f.floatValue();
                ValueAnimator valueAnimator = (ValueAnimator) multiSourceMinAlphaController.animators.get(1);
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                multiSourceMinAlphaController.alphas.put(1, f);
                Iterator it = multiSourceMinAlphaController.alphas.entrySet().iterator();
                if (it.hasNext()) {
                    float fFloatValue = ((Number) ((Map.Entry) it.next()).getValue()).floatValue();
                    while (it.hasNext()) {
                        fFloatValue = Math.min(fFloatValue, ((Number) ((Map.Entry) it.next()).getValue()).floatValue());
                    }
                }
                break;
            default:
                collapsedStatusBarFragment.mEndSideContent.setTranslationX(f.floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
