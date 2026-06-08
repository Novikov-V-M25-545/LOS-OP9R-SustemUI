package com.android.systemui.volume.dialog.sliders.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.volume.dialog.sliders.dagger.VolumeDialogSliderComponent;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderUiModel;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSlidersViewModel;
import com.android.systemui.volume.dialog.ui.binder.ViewBinder;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSlidersViewBinder implements ViewBinder {
    public VolumeDialogViewModel dialogViewModel;
    public VolumeDialogSlidersViewModel viewModel;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlidersViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ViewGroup $floatingSlidersContainer;
        final /* synthetic */ View $mainSliderContainer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, ViewGroup viewGroup, Continuation continuation) {
            super(2, continuation);
            this.$mainSliderContainer = view;
            this.$floatingSlidersContainer = viewGroup;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogSlidersViewBinder.this.new AnonymousClass1(this.$mainSliderContainer, this.$floatingSlidersContainer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogViewModel volumeDialogViewModel = VolumeDialogSlidersViewBinder.this.dialogViewModel;
            View[] viewArr = {this.$mainSliderContainer, this.$floatingSlidersContainer};
            this.label = 1;
            volumeDialogViewModel.addTouchableBounds(viewArr, this);
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlidersViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ View $background;
        final /* synthetic */ View $bottomSection;
        final /* synthetic */ ViewGroup $floatingSlidersContainer;
        final /* synthetic */ View $mainSliderContainer;
        final /* synthetic */ CoroutineScope $this_bind;
        final /* synthetic */ View $topSection;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CoroutineScope coroutineScope, View view, View view2, View view3, View view4, ViewGroup viewGroup, Continuation continuation) {
            super(2, continuation);
            this.$this_bind = coroutineScope;
            this.$mainSliderContainer = view;
            this.$background = view2;
            this.$bottomSection = view3;
            this.$topSection = view4;
            this.$floatingSlidersContainer = viewGroup;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = VolumeDialogSlidersViewBinder.this.new AnonymousClass2(this.$this_bind, this.$mainSliderContainer, this.$background, this.$bottomSection, this.$topSection, this.$floatingSlidersContainer, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((VolumeDialogSliderUiModel) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VolumeDialogSliderUiModel volumeDialogSliderUiModel = (VolumeDialogSliderUiModel) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VolumeDialogSlidersViewBinder volumeDialogSlidersViewBinder = VolumeDialogSlidersViewBinder.this;
            CoroutineScope coroutineScope = this.$this_bind;
            VolumeDialogSliderComponent volumeDialogSliderComponent = volumeDialogSliderUiModel.sliderComponent;
            View view = this.$mainSliderContainer;
            VolumeDialogSlidersViewBinder.access$bindSlider(volumeDialogSlidersViewBinder, coroutineScope, volumeDialogSliderComponent, view, new View[]{view, this.$background, this.$bottomSection, this.$topSection});
            List list = volumeDialogSliderUiModel.floatingSliderComponent;
            ViewGroup viewGroup = this.$floatingSlidersContainer;
            int childCount = viewGroup.getChildCount() - list.size();
            if (childCount > 0) {
                viewGroup.removeViews(0, childCount);
            } else if (childCount < 0) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                int i = -childCount;
                for (int i2 = 0; i2 < i; i2++) {
                    layoutInflaterFrom.inflate(R.layout.volume_dialog_slider_floating, viewGroup, true);
                }
            }
            ViewGroup viewGroup2 = this.$floatingSlidersContainer;
            VolumeDialogSlidersViewBinder volumeDialogSlidersViewBinder2 = VolumeDialogSlidersViewBinder.this;
            CoroutineScope coroutineScope2 = this.$this_bind;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                VolumeDialogSliderComponent volumeDialogSliderComponent2 = (VolumeDialogSliderComponent) list.get(i3);
                View childAt = viewGroup2.getChildAt(i3);
                childAt.getClass();
                VolumeDialogSlidersViewBinder.access$bindSlider(volumeDialogSlidersViewBinder2, coroutineScope2, volumeDialogSliderComponent2, childAt, new View[]{childAt});
            }
            return Unit.INSTANCE;
        }
    }

    public static final void access$bindSlider(VolumeDialogSlidersViewBinder volumeDialogSlidersViewBinder, CoroutineScope coroutineScope, VolumeDialogSliderComponent volumeDialogSliderComponent, View view, View[] viewArr) {
        volumeDialogSlidersViewBinder.getClass();
        VolumeDialogSliderViewBinder volumeDialogSliderViewBinderSliderViewBinder = volumeDialogSliderComponent.sliderViewBinder();
        volumeDialogSliderViewBinderSliderViewBinder.desktopAudioTileDetailsFeatureInteractor.getClass();
        ComposeView composeView = (ComposeView) view.requireViewById(R.id.volume_dialog_slider);
        VolumeDialogSliderViewBinder$$ExternalSyntheticLambda0 volumeDialogSliderViewBinder$$ExternalSyntheticLambda0 = new VolumeDialogSliderViewBinder$$ExternalSyntheticLambda0(0);
        volumeDialogSliderViewBinder$$ExternalSyntheticLambda0.f$0 = volumeDialogSliderViewBinderSliderViewBinder;
        VarHandle.storeStoreFence();
        composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-509173949, true, volumeDialogSliderViewBinder$$ExternalSyntheticLambda0));
        VolumeDialogOverscrollViewBinder volumeDialogOverscrollViewBinderOverscrollViewBinder = volumeDialogSliderComponent.overscrollViewBinder();
        volumeDialogOverscrollViewBinderOverscrollViewBinder.getClass();
        FloatValueHolder floatValueHolder = new FloatValueHolder(0);
        SpringAnimation springAnimation = new SpringAnimation(floatValueHolder);
        SpringForce springForce = new SpringForce(0.0f);
        springForce.setStiffness(800.0f);
        springForce.setDampingRatio(0.6f);
        springAnimation.mSpring = springForce;
        VolumeDialogOverscrollViewBinder$bind$animation$2 volumeDialogOverscrollViewBinder$bind$animation$2 = new VolumeDialogOverscrollViewBinder$bind$animation$2();
        volumeDialogOverscrollViewBinder$bind$animation$2.$viewsToAnimate = viewArr;
        volumeDialogOverscrollViewBinder$bind$animation$2.this$0 = volumeDialogOverscrollViewBinderOverscrollViewBinder;
        VarHandle.storeStoreFence();
        springAnimation.addUpdateListener(volumeDialogOverscrollViewBinder$bind$animation$2);
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(volumeDialogOverscrollViewBinderOverscrollViewBinder.viewModel.overscrollEvent, new VolumeDialogOverscrollViewBinder$bind$1(springAnimation, viewArr, volumeDialogOverscrollViewBinderOverscrollViewBinder, floatValueHolder, null)), "VDOVB#overscrollEvent", coroutineScope);
    }

    @Override // com.android.systemui.volume.dialog.ui.binder.ViewBinder
    public final void bind(CoroutineScope coroutineScope, View view) {
        ViewGroup viewGroup = (ViewGroup) view.requireViewById(R.id.volume_dialog_floating_sliders_container);
        View viewRequireViewById = view.requireViewById(R.id.volume_dialog_main_slider_container);
        View viewRequireViewById2 = view.requireViewById(R.id.volume_dialog_background);
        View viewRequireViewById3 = view.requireViewById(R.id.volume_dialog_bottom_section_container);
        View viewRequireViewById4 = view.requireViewById(R.id.volume_dialog_top_section_container);
        CoroutineTracingKt.launchTraced$default(coroutineScope, "VDSVB#addTouchableBounds", null, null, new AnonymousClass1(viewRequireViewById, viewGroup, null), 6);
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(this.viewModel.sliders, new AnonymousClass2(coroutineScope, viewRequireViewById, viewRequireViewById2, viewRequireViewById3, viewRequireViewById4, viewGroup, null)), "VDSVB#sliders", coroutineScope);
    }
}
