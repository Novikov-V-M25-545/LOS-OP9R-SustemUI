package com.android.systemui.volume.dialog.ringer.ui.viewmodel;

import android.R;
import android.icu.text.NumberFormat;
import android.widget.Toast;
import com.android.systemui.volume.dialog.ringer.domain.VolumeDialogRingerInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogRingerDrawerViewModel$maybeShowToast$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $ringerMode;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ VolumeDialogRingerDrawerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogRingerDrawerViewModel$maybeShowToast$1(VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = volumeDialogRingerDrawerViewModel;
        this.$ringerMode = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VolumeDialogRingerDrawerViewModel$maybeShowToast$1(this.this$0, this.$ringerMode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogRingerDrawerViewModel$maybeShowToast$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String string;
        int i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        Unit unit = Unit.INSTANCE;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            VolumeDialogRingerInteractor volumeDialogRingerInteractor = this.this$0.ringerInteractor;
            this.label = 1;
            obj = volumeDialogRingerInteractor.ringerFeedbackRepository.getToastCount(this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue <= 12) {
            int i3 = this.$ringerMode;
            if (i3 == 0) {
                string = this.this$0.applicationContext.getString(R.string.whichEditApplicationLabel);
            } else if (i3 == 1 || i3 != 2) {
                string = this.this$0.applicationContext.getString(R.string.whichEditApplicationNamed);
            } else {
                VolumeDialogRingerDrawerViewModel volumeDialogRingerDrawerViewModel = this.this$0;
                int i4 = volumeDialogRingerDrawerViewModel.level;
                string = (i4 == -1 || (i = volumeDialogRingerDrawerViewModel.levelMax) == -1) ? null : volumeDialogRingerDrawerViewModel.applicationContext.getString(com.android.wm.shell.R.string.volume_dialog_ringer_guidance_ring, NumberFormat.getPercentInstance().format(((double) i4) / ((double) i)));
            }
            if (string != null) {
                Toast.makeText(this.this$0.applicationContext, string, 0).show();
            }
            VolumeDialogRingerInteractor volumeDialogRingerInteractor2 = this.this$0.ringerInteractor;
            this.L$0 = null;
            this.I$0 = iIntValue;
            this.label = 2;
            Object objUpdateToastCount = volumeDialogRingerInteractor2.ringerFeedbackRepository.updateToastCount(iIntValue, this);
            if (objUpdateToastCount != coroutineSingletons) {
                objUpdateToastCount = unit;
            }
            if (objUpdateToastCount == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
