package com.android.systemui.volume.dialog.captions.ui.binder;

import android.graphics.drawable.TransitionDrawable;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.View;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.volume.CaptionsToggleImageButton;
import com.android.systemui.volume.CaptionsToggleImageButton$$ExternalSyntheticLambda0;
import com.android.systemui.volume.dialog.captions.ui.viewmodel.VolumeDialogCaptionsButtonViewModel;
import com.android.systemui.volume.dialog.ui.binder.ViewBinder;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogCaptionsButtonViewBinder implements ViewBinder {
    public Handler bgHandler;
    public VolumeDialogViewModel dialogViewModel;
    public VolumeDialogCaptionsButtonViewModel viewModel;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CaptionsToggleImageButton $captionsButton;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CaptionsToggleImageButton captionsToggleImageButton, Continuation continuation) {
            super(2, continuation);
            this.$captionsButton = captionsToggleImageButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogCaptionsButtonViewBinder.this.new AnonymousClass1(this.$captionsButton, continuation);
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
            VolumeDialogViewModel volumeDialogViewModel = VolumeDialogCaptionsButtonViewBinder.this.dialogViewModel;
            View[] viewArr = {this.$captionsButton};
            this.label = 1;
            volumeDialogViewModel.addTouchableBounds(viewArr, this);
            return coroutineSingletons;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ CaptionsToggleImageButton $captionsButton;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CaptionsToggleImageButton captionsToggleImageButton, Continuation continuation) {
            super(2, continuation);
            this.$captionsButton = captionsToggleImageButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$captionsButton, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$captionsButton.setVisibility(z ? 0 : 8);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder$bind$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ CaptionsToggleImageButton $captionsButton;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(CaptionsToggleImageButton captionsToggleImageButton, Continuation continuation) {
            super(2, continuation);
            this.$captionsButton = captionsToggleImageButton;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$captionsButton, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create((IndexedValue) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IndexedValue indexedValue = (IndexedValue) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i = indexedValue.index;
            boolean zBooleanValue = ((Boolean) indexedValue.value).booleanValue();
            CaptionsToggleImageButton captionsToggleImageButton = this.$captionsButton;
            int i2 = R.drawable.ic_volume_odi_captions_disabled;
            captionsToggleImageButton.setImageResource(zBooleanValue ? R.drawable.ic_volume_odi_captions : R.drawable.ic_volume_odi_captions_disabled);
            captionsToggleImageButton.setColorFilter(captionsToggleImageButton.getContext().getColor(zBooleanValue ? android.R.color.materialColorOnSecondary : android.R.color.materialColorOnTertiaryFixed));
            TransitionDrawable transitionDrawable = (TransitionDrawable) captionsToggleImageButton.getBackground();
            transitionDrawable.setCrossFadeEnabled(true);
            if (i == 0) {
                if (zBooleanValue) {
                    transitionDrawable.startTransition(0);
                }
            } else if (zBooleanValue) {
                transitionDrawable.startTransition(500);
            } else {
                transitionDrawable.reverseTransition(500);
            }
            captionsToggleImageButton.mCaptionsEnabled = zBooleanValue;
            AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK;
            String string = zBooleanValue ? captionsToggleImageButton.getContext().getString(R.string.volume_odi_captions_hint_disable) : captionsToggleImageButton.getContext().getString(R.string.volume_odi_captions_hint_enable);
            CaptionsToggleImageButton$$ExternalSyntheticLambda0 captionsToggleImageButton$$ExternalSyntheticLambda0 = new CaptionsToggleImageButton$$ExternalSyntheticLambda0();
            captionsToggleImageButton$$ExternalSyntheticLambda0.f$0 = captionsToggleImageButton;
            VarHandle.storeStoreFence();
            ViewCompat.replaceAccessibilityAction(captionsToggleImageButton, accessibilityActionCompat, string, captionsToggleImageButton$$ExternalSyntheticLambda0);
            if (captionsToggleImageButton.mCaptionsEnabled) {
                i2 = R.drawable.ic_volume_odi_captions;
            }
            captionsToggleImageButton.setImageResourceAsync(i2);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder$bind$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 {
        public /* synthetic */ VolumeDialogCaptionsButtonViewBinder this$0;
    }

    @Override // com.android.systemui.volume.dialog.ui.binder.ViewBinder
    public final void bind(CoroutineScope coroutineScope, View view) {
        CaptionsToggleImageButton captionsToggleImageButton = (CaptionsToggleImageButton) view.requireViewById(R.id.odi_captions_icon);
        CoroutineTracingKt.launchTraced$default(coroutineScope, "VDCBVB#addTouchableBounds", null, null, new AnonymousClass1(captionsToggleImageButton, null), 6);
        VolumeDialogCaptionsButtonViewModel volumeDialogCaptionsButtonViewModel = this.viewModel;
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(volumeDialogCaptionsButtonViewModel.isVisible, new AnonymousClass2(captionsToggleImageButton, null)), "VDCBVB#isVisible", coroutineScope);
        StateFlow stateFlow = volumeDialogCaptionsButtonViewModel.isEnable;
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = new FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1(0);
        flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1.$this_withIndex$inlined = stateFlow;
        VarHandle.storeStoreFence();
        CoroutineTracingKt.launchInTraced(FlowKt.onEach(flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1, new AnonymousClass3(captionsToggleImageButton, null)), "VDCBVB#isEnabled", coroutineScope);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        Handler handler = this.bgHandler;
        captionsToggleImageButton.mConfirmedTapListener = anonymousClass4;
        if (captionsToggleImageButton.mGestureDetector == null) {
            captionsToggleImageButton.mGestureDetector = new GestureDetector(captionsToggleImageButton.getContext(), captionsToggleImageButton.mGestureListener, handler);
        }
    }
}
