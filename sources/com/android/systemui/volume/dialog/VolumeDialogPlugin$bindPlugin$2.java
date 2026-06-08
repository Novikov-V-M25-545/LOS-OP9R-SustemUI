package com.android.systemui.volume.dialog;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.volume.CsdWarningDialog;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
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
final class VolumeDialogPlugin$bindPlugin$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ VolumeDialogPluginViewModel $viewModel;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VolumeDialogPlugin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogPlugin$bindPlugin$2(VolumeDialogPluginViewModel volumeDialogPluginViewModel, VolumeDialogPlugin volumeDialogPlugin, Continuation continuation) {
        super(2, continuation);
        this.$viewModel = volumeDialogPluginViewModel;
        this.this$0 = volumeDialogPlugin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogPlugin$bindPlugin$2 volumeDialogPlugin$bindPlugin$2 = new VolumeDialogPlugin$bindPlugin$2(this.$viewModel, this.this$0, continuation);
        volumeDialogPlugin$bindPlugin$2.L$0 = obj;
        return volumeDialogPlugin$bindPlugin$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogPlugin$bindPlugin$2) create((Integer) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num = (Integer) this.L$0;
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
        if (num != null) {
            this.$viewModel.dialogVisibilityInteractor.resetDismissTimeout();
            VolumeDialogPlugin volumeDialogPlugin = this.this$0;
            int iIntValue = num.intValue();
            VolumeDialogPluginViewModel volumeDialogPluginViewModel = this.$viewModel;
            List list = volumeDialogPluginViewModel.csdWarningConfigModel.actions;
            VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 = new VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0(1);
            volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0.f$0 = volumeDialogPluginViewModel;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.label = 1;
            volumeDialogPlugin.getClass();
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            cancellableContinuationImpl.initCancellability();
            DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass148 anonymousClass148 = volumeDialogPlugin.csdWarningDialogFactory;
            VolumeDialogPlugin$showCsdWarningDialog$2$dialog$1 volumeDialogPlugin$showCsdWarningDialog$2$dialog$1 = new VolumeDialogPlugin$showCsdWarningDialog$2$dialog$1();
            volumeDialogPlugin$showCsdWarningDialog$2$dialog$1.$onDismissed = volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0;
            volumeDialogPlugin$showCsdWarningDialog$2$dialog$1.$continuation = cancellableContinuationImpl;
            VarHandle.storeStoreFence();
            CsdWarningDialog csdWarningDialogCreate = anonymousClass148.create(iIntValue, volumeDialogPlugin$showCsdWarningDialog$2$dialog$1, Optional.of(list));
            csdWarningDialogCreate.show();
            VolumeDialogPlugin$showCsdWarningDialog$2$1 volumeDialogPlugin$showCsdWarningDialog$2$1 = new VolumeDialogPlugin$showCsdWarningDialog$2$1(0);
            volumeDialogPlugin$showCsdWarningDialog$2$1.$dialog = csdWarningDialogCreate;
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
