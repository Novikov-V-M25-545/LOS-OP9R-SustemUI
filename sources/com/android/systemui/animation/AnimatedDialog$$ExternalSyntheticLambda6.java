package com.android.systemui.animation;

import android.view.ViewGroup;
import com.android.systemui.animation.AnimatedDialog;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimatedDialog$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AnimatedDialog f$0;
    public /* synthetic */ AnimatedDialog$$ExternalSyntheticLambda3 f$1;

    public /* synthetic */ AnimatedDialog$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                AnimatedDialog animatedDialog = this.f$0;
                AnimatedDialog$$ExternalSyntheticLambda3 animatedDialog$$ExternalSyntheticLambda3 = this.f$1;
                ViewGroup viewGroup = animatedDialog.dialogContentWithBackground;
                viewGroup.getClass();
                viewGroup.setVisibility(4);
                AnimatedDialog.AnimatedBoundsLayoutListener animatedBoundsLayoutListener = animatedDialog.backgroundLayoutListener;
                if (animatedBoundsLayoutListener != null) {
                    viewGroup.removeOnLayoutChangeListener(animatedBoundsLayoutListener);
                }
                animatedDialog.controller.stopDrawingInOverlay();
                AnimatedDialog$$ExternalSyntheticLambda6 animatedDialog$$ExternalSyntheticLambda6 = new AnimatedDialog$$ExternalSyntheticLambda6(1);
                animatedDialog$$ExternalSyntheticLambda6.f$1 = animatedDialog$$ExternalSyntheticLambda3;
                animatedDialog$$ExternalSyntheticLambda6.f$0 = animatedDialog;
                VarHandle.storeStoreFence();
                animatedDialog.synchronizeNextDraw(animatedDialog$$ExternalSyntheticLambda6);
                break;
            default:
                AnimatedDialog$$ExternalSyntheticLambda3 animatedDialog$$ExternalSyntheticLambda32 = this.f$1;
                AnimatedDialog animatedDialog2 = this.f$0;
                animatedDialog$$ExternalSyntheticLambda32.invoke(Boolean.TRUE);
                animatedDialog2.onDialogDismissed.invoke(animatedDialog2);
                break;
        }
        return unit;
    }
}
