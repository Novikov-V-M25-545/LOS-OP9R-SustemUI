package com.android.systemui.volume.dialog.sliders.ui;

import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogOverscrollViewModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogOverscrollViewBinder$bind$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SpringAnimation $animation;
    final /* synthetic */ FloatValueHolder $animationValueHolder;
    final /* synthetic */ View[] $viewsToAnimate;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VolumeDialogOverscrollViewBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogOverscrollViewBinder$bind$1(SpringAnimation springAnimation, View[] viewArr, VolumeDialogOverscrollViewBinder volumeDialogOverscrollViewBinder, FloatValueHolder floatValueHolder, Continuation continuation) {
        super(2, continuation);
        this.$animation = springAnimation;
        this.$viewsToAnimate = viewArr;
        this.this$0 = volumeDialogOverscrollViewBinder;
        this.$animationValueHolder = floatValueHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogOverscrollViewBinder$bind$1 volumeDialogOverscrollViewBinder$bind$1 = new VolumeDialogOverscrollViewBinder$bind$1(this.$animation, this.$viewsToAnimate, this.this$0, this.$animationValueHolder, continuation);
        volumeDialogOverscrollViewBinder$bind$1.L$0 = obj;
        return volumeDialogOverscrollViewBinder$bind$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        VolumeDialogOverscrollViewBinder$bind$1 volumeDialogOverscrollViewBinder$bind$1 = (VolumeDialogOverscrollViewBinder$bind$1) create((VolumeDialogOverscrollViewModel.OverscrollEventModel) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        volumeDialogOverscrollViewBinder$bind$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VolumeDialogOverscrollViewModel.OverscrollEventModel overscrollEventModel = (VolumeDialogOverscrollViewModel.OverscrollEventModel) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (overscrollEventModel instanceof VolumeDialogOverscrollViewModel.OverscrollEventModel.Animate) {
            this.$animation.animateToFinalPosition(0.0f);
        } else {
            if (!(overscrollEventModel instanceof VolumeDialogOverscrollViewModel.OverscrollEventModel.Move)) {
                throw new NoWhenBranchMatchedException();
            }
            this.$animation.cancel();
            View[] viewArr = this.$viewsToAnimate;
            float f = ((VolumeDialogOverscrollViewModel.OverscrollEventModel.Move) overscrollEventModel).touchOffsetPx;
            this.this$0.getClass();
            for (View view : viewArr) {
                view.setTranslationY(f);
            }
            this.$animationValueHolder.mValue = f;
        }
        return Unit.INSTANCE;
    }
}
