package com.android.systemui.volume.dialog;

import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VolumeDialogPlugin$bindPlugin$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ VolumeDialogPluginViewModel $viewModel;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ VolumeDialogPlugin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogPlugin$bindPlugin$1(VolumeDialogPluginViewModel volumeDialogPluginViewModel, VolumeDialogPlugin volumeDialogPlugin, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = volumeDialogPluginViewModel;
        this.this$0 = volumeDialogPlugin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogPlugin$bindPlugin$1 volumeDialogPlugin$bindPlugin$1 = new VolumeDialogPlugin$bindPlugin$1(this.$viewModel, this.this$0, continuation);
        volumeDialogPlugin$bindPlugin$1.Z$0 = ((Boolean) obj).booleanValue();
        return volumeDialogPlugin$bindPlugin$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((VolumeDialogPlugin$bindPlugin$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        if (z) {
            this.$viewModel.dialogVisibilityInteractor.resetDismissTimeout();
            VolumeDialogPlugin volumeDialogPlugin = this.this$0;
            VolumeDialogPluginViewModel volumeDialogPluginViewModel = this.$viewModel;
            VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 = new VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0(0);
            volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0.f$0 = volumeDialogPluginViewModel;
            VarHandle.storeStoreFence();
            this.Z$0 = z;
            this.label = 1;
            volumeDialogPlugin.getClass();
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            cancellableContinuationImpl.initCancellability();
            VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1 volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1 = new VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1(volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0, cancellableContinuationImpl, volumeDialogPlugin.context, volumeDialogPlugin.audioManager);
            volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1.show();
            VolumeDialogPlugin$showCsdWarningDialog$2$1 volumeDialogPlugin$showCsdWarningDialog$2$1 = new VolumeDialogPlugin$showCsdWarningDialog$2$1(1);
            volumeDialogPlugin$showCsdWarningDialog$2$1.$dialog = volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1;
            VarHandle.storeStoreFence();
            cancellableContinuationImpl.invokeOnCancellation(volumeDialogPlugin$showCsdWarningDialog$2$1);
            Object result = cancellableContinuationImpl.getResult();
            if (result != coroutineSingletons) {
                result = unit;
            }
            if (result == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
