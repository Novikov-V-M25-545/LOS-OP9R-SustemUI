package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogSliderViewModel$state$2 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ VolumeDialogSliderViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogSliderViewModel$state$2(VolumeDialogSliderViewModel volumeDialogSliderViewModel, Continuation continuation) {
        super(5, continuation);
        this.this$0 = volumeDialogSliderViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        VolumeDialogSliderViewModel$state$2 volumeDialogSliderViewModel$state$2 = new VolumeDialogSliderViewModel$state$2(this.this$0, (Continuation) obj5);
        volumeDialogSliderViewModel$state$2.Z$0 = zBooleanValue;
        volumeDialogSliderViewModel$state$2.L$0 = (VolumeDialogStreamModel) obj2;
        volumeDialogSliderViewModel$state$2.L$1 = (Icon.Loaded) obj3;
        volumeDialogSliderViewModel$state$2.L$2 = (VolumeDialogSliderViewModel.VolumeUpdate) obj4;
        return volumeDialogSliderViewModel$state$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            boolean r0 = r9.Z$0
            java.lang.Object r1 = r9.L$0
            com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel r1 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel) r1
            java.lang.Object r2 = r9.L$1
            com.android.systemui.common.shared.model.Icon$Loaded r2 = (com.android.systemui.common.shared.model.Icon.Loaded) r2
            java.lang.Object r3 = r9.L$2
            com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$VolumeUpdate r3 = (com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel.VolumeUpdate) r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r9.label
            if (r4 != 0) goto L89
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = 1
            r4 = 0
            if (r3 == 0) goto L33
            com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel r5 = r9.this$0
            com.android.systemui.util.time.SystemClock r5 = r5.systemClock
            com.android.systemui.util.time.impl.SystemClockImpl r5 = (com.android.systemui.util.time.impl.SystemClockImpl) r5
            r5.getClass()
            long r5 = android.os.SystemClock.uptimeMillis()
            long r7 = r3.timestampMillis
            long r5 = r5 - r7
            r7 = 1000(0x3e8, double:4.94E-321)
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 >= 0) goto L33
            r5 = r10
            goto L34
        L33:
            r5 = r4
        L34:
            if (r3 == 0) goto L41
            int r6 = r1.levelMin
            float r7 = r3.volume
            int r7 = kotlin.math.MathKt.roundToInt(r7)
            if (r6 != r7) goto L41
            goto L42
        L41:
            r10 = r4
        L42:
            com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderStateModel r4 = new com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderStateModel
            if (r3 == 0) goto L51
            if (r5 == 0) goto L51
            if (r10 == 0) goto L4e
            int r10 = r1.levelMin
        L4c:
            float r10 = (float) r10
            goto L5b
        L4e:
            float r10 = r3.volume
            goto L5b
        L51:
            boolean r10 = r1.muted
            if (r10 == 0) goto L58
            int r10 = r1.levelMin
            goto L4c
        L58:
            int r10 = r1.level
            goto L4c
        L5b:
            int r3 = r1.levelMin
            float r3 = (float) r3
            int r5 = r1.levelMax
            float r5 = (float) r5
            kotlin.ranges.ClosedFloatRange r3 = kotlin.ranges.RangesKt.rangeTo(r3, r5)
            com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel r9 = r9.this$0
            android.content.Context r9 = r9.context
            java.lang.String r5 = r1.remoteLabel
            if (r5 == 0) goto L6e
            goto L78
        L6e:
            android.content.res.Resources r9 = r9.getResources()
            int r1 = r1.name
            java.lang.String r5 = r9.getString(r1)
        L78:
            r4.<init>()
            r4.value = r10
            r4.isDisabled = r0
            r4.valueRange = r3
            r4.icon = r2
            r4.label = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            return r4
        L89:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel$state$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
