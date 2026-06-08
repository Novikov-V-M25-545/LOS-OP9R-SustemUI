package com.android.systemui.volume.dialog.ui.viewmodel;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerExtKt;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import com.android.systemui.volume.dialog.sliders.domain.interactor.VolumeDialogSlidersInteractor;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogViewModel {
    public final Context context;
    public final ReadonlyStateFlow dialogTitle;
    public final VolumeDialogVisibilityInteractor dialogVisibilityInteractor;
    public final ReadonlyStateFlow dialogVisibilityModel;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isHalfOpened;
    public final Collection touchableBoundsViews;
    public final VolumeDialogStateInteractor volumeDialogStateInteractor;

    /* JADX INFO: renamed from: com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            VolumeDialogViewModel.this.addTouchableBounds(null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public VolumeDialogViewModel(Context context, CoroutineScope coroutineScope, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, VolumeDialogSlidersInteractor volumeDialogSlidersInteractor, VolumeDialogStateInteractor volumeDialogStateInteractor, DevicePostureController devicePostureController, ConfigurationController configurationController) {
        this.context = context;
        this.dialogVisibilityInteractor = volumeDialogVisibilityInteractor;
        this.volumeDialogStateInteractor = volumeDialogStateInteractor;
        this.isHalfOpened = FlowKt.flowCombine(DevicePostureControllerExtKt.devicePosture(devicePostureController), FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(configurationController), new VolumeDialogViewModel$isHalfOpened$1(this, null)), new VolumeDialogViewModel$isHalfOpened$2(this, null));
        this.dialogVisibilityModel = volumeDialogVisibilityInteractor.dialogVisibility;
        ReadonlyStateFlow readonlyStateFlow = volumeDialogStateInteractor.volumeDialogState;
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = volumeDialogSlidersInteractor.sliders;
        VolumeDialogViewModel$special$$inlined$map$1 volumeDialogViewModel$special$$inlined$map$1 = new VolumeDialogViewModel$special$$inlined$map$1();
        volumeDialogViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
        VarHandle.storeStoreFence();
        this.dialogTitle = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlow, volumeDialogViewModel$special$$inlined$map$1, new VolumeDialogViewModel$dialogTitle$2(this, null)), coroutineScope, SharingStarted.Companion.Eagerly, "");
        this.touchableBoundsViews = new LinkedHashSet();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void addTouchableBounds(android.view.View[] r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$1 r0 = (com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$1 r0 = new com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r4 = r0.L$0
            android.view.View[] r4 = (android.view.View[]) r4
            kotlin.ResultKt.throwOnFailure(r6)
            goto L64
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r6 = 0
            r0.I$0 = r6
            r0.label = r3
            kotlinx.coroutines.CancellableContinuationImpl r6 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)
            r6.<init>(r3, r0)
            r6.initCancellability()
            java.util.Collection r0 = r4.touchableBoundsViews
            kotlin.collections.CollectionsKt__MutableCollectionsKt.addAll(r0, r5)
            com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$2$1 r0 = new com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel$addTouchableBounds$2$1
            r0.<init>()
            r0.this$0 = r4
            r0.$views = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.invokeOnCancellation(r0)
            java.lang.Object r4 = r6.getResult()
            if (r4 != r1) goto L64
            return
        L64:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogViewModel.addTouchableBounds(android.view.View[], kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }
}
