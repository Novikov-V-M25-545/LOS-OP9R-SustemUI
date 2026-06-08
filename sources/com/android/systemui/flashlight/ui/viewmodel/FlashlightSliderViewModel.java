package com.android.systemui.flashlight.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.flashlight.domain.interactor.FlashlightInteractor;
import com.android.systemui.flashlight.shared.logger.FlashlightLogger;
import com.android.systemui.flashlight.shared.logger.FlashlightUiEvent;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlashlightSliderViewModel extends ExclusiveActivatable {
    public ParcelableSnapshotMutableState currentFlashlightLevel$delegate;
    public FlashlightInteractor flashlightInteractor;
    public SliderHapticsViewModel.Factory hapticsViewModelFactory;
    public Hydrator hydrator;
    public ParcelableSnapshotMutableState isFlashlightAdjustable$delegate;
    public FlashlightLogger logger;
    public UiEventLogger uiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            FlashlightSliderViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel$onActivated$1 r0 = (com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel$onActivated$1 r0 = new com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.lifecycle.Hydrator r4 = r4.hydrator
            r0.label = r3
            r4.activate(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setFlashlightLevel(int i, boolean z) {
        FlashlightLogger flashlightLogger = this.logger;
        FlashlightInteractor flashlightInteractor = this.flashlightInteractor;
        if (!((Boolean) this.isFlashlightAdjustable$delegate.getValue()).booleanValue()) {
            flashlightLogger.w("FlashlightSliderViewModel attempted to set level to " + i + " when state was not adjustable");
            return;
        }
        this.uiEventLogger.logWithPosition(FlashlightUiEvent.FLASHLIGHT_SLIDER_SET_LEVEL, 0, (String) null, i);
        if (i == 0) {
            flashlightInteractor.repository.setEnabled(false);
            return;
        }
        try {
            if (z) {
                flashlightInteractor.repository.setLevel(i, false);
            } else {
                flashlightInteractor.repository.setLevel(i, true);
            }
        } catch (IllegalArgumentException e) {
            flashlightLogger.w("FlashlightSliderViewModel#setFlashlightLevel: " + e);
        }
    }
}
