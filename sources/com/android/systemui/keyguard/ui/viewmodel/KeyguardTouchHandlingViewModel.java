package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.plugins.FalsingManager;
import com.google.android.msdl.domain.MSDLPlayer;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardTouchHandlingViewModel extends ExclusiveActivatable {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 accessibilityOverlayBoundsWhenListeningForUdfps;
    public final FalsingManager falsingManager;
    public final Hydrator hydrator;
    public final KeyguardTouchHandlingInteractor interactor;
    public final ParcelableSnapshotMutableState isDoubleTapHandlingEnabled$delegate;
    public final ParcelableSnapshotMutableState isLongPressHandlingEnabled$delegate;
    public final MSDLPlayer msdlPlayer;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        KeyguardTouchHandlingViewModel create();
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel$onActivated$1, reason: invalid class name */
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
            KeyguardTouchHandlingViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public KeyguardTouchHandlingViewModel(KeyguardTouchHandlingInteractor keyguardTouchHandlingInteractor, MSDLPlayer mSDLPlayer, FalsingManager falsingManager, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor) {
        this.interactor = keyguardTouchHandlingInteractor;
        this.msdlPlayer = mSDLPlayer;
        this.falsingManager = falsingManager;
        Hydrator hydrator = new Hydrator("KeyguardTouchHandlingViewModel.hydrator", null);
        this.hydrator = hydrator;
        this.accessibilityOverlayBoundsWhenListeningForUdfps = FlowKt.flowCombine(keyguardTouchHandlingInteractor.udfpsAccessibilityOverlayBounds, deviceEntryUdfpsInteractor.isListeningForUdfps, new KeyguardTouchHandlingViewModel$accessibilityOverlayBoundsWhenListeningForUdfps$1(3, null));
        Boolean bool = Boolean.FALSE;
        this.isLongPressHandlingEnabled$delegate = hydrator.hydratedStateOf("longPressHandlingEnabled", bool, keyguardTouchHandlingInteractor.isLongPressHandlingEnabled);
        this.isDoubleTapHandlingEnabled$delegate = hydrator.hydratedStateOf("doubleTapHandlingEnabled", bool, keyguardTouchHandlingInteractor.isDoubleTapHandlingEnabled);
    }

    public final boolean isLongPressHandlingEnabled() {
        return ((Boolean) this.isLongPressHandlingEnabled$delegate.getValue()).booleanValue();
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
            boolean r0 = r5 instanceof com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel$onActivated$1 r0 = (com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel$onActivated$1 r0 = new com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel$onActivated$1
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
            r0.label = r3
            com.android.systemui.lifecycle.Hydrator r4 = r4.hydrator
            r4.activate(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
