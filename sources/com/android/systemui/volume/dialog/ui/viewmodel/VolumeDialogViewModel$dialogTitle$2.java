package com.android.systemui.volume.dialog.ui.viewmodel;

import android.content.Context;
import com.android.systemui.accessibility.data.repository.AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogViewModel$dialogTitle$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ VolumeDialogViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogViewModel$dialogTitle$2(VolumeDialogViewModel volumeDialogViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = volumeDialogViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogViewModel$dialogTitle$2 volumeDialogViewModel$dialogTitle$2 = new VolumeDialogViewModel$dialogTitle$2(this.this$0, (Continuation) obj3);
        volumeDialogViewModel$dialogTitle$2.L$0 = (VolumeDialogStateModel) obj;
        volumeDialogViewModel$dialogTitle$2.L$1 = (VolumeDialogSliderType) obj2;
        return volumeDialogViewModel$dialogTitle$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VolumeDialogStateModel volumeDialogStateModel = (VolumeDialogStateModel) this.L$0;
        VolumeDialogSliderType volumeDialogSliderType = (VolumeDialogSliderType) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        VolumeDialogStreamModel volumeDialogStreamModel = (VolumeDialogStreamModel) AccessibilityShortcutsRepositoryImpl$$ExternalSyntheticOutline0.m(volumeDialogSliderType.getAudioStream(), volumeDialogStateModel.streamModels);
        if (volumeDialogStreamModel == null) {
            return "";
        }
        Context context = this.this$0.context;
        String string = volumeDialogStreamModel.remoteLabel;
        if (string == null) {
            string = context.getResources().getString(volumeDialogStreamModel.name);
        }
        String string2 = context.getString(R.string.volume_dialog_title, string);
        return string2 == null ? "" : string2;
    }
}
