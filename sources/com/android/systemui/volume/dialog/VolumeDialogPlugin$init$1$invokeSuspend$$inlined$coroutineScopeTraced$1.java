package com.android.systemui.volume.dialog;

import com.android.app.tracing.coroutines.DebugSysProps;
import com.android.app.tracing.coroutines.TraceContextElementKt;
import com.android.app.tracing.coroutines.TraceStorage;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.volume.dialog.dagger.VolumeDialogPluginComponent;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel;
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
public final class VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $traceName$inlined;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ VolumeDialogPlugin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1(Continuation continuation, String str, VolumeDialogPlugin volumeDialogPlugin) {
        super(2, continuation);
        this.$traceName$inlined = str;
        this.this$0 = volumeDialogPlugin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1 volumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1 = new VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1(continuation, this.$traceName$inlined, this.this$0);
        volumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1.L$0 = obj;
        return volumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1 volumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1 = (VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        volumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TraceStorage traceStorage;
        TraceStorage traceStorage2;
        TraceStorage traceStorage3;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            boolean z = DebugSysProps.coroutineTracingEnabled;
            if (z && (traceStorage3 = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                traceStorage3.beginCoroutineTrace(this.$traceName$inlined);
            }
            VolumeDialogPluginComponent volumeDialogPluginComponentCreate = this.this$0.volumeDialogPluginComponentFactory.create(coroutineScope);
            VolumeDialogPlugin volumeDialogPlugin = this.this$0;
            VolumeDialogPluginViewModel volumeDialogPluginViewModelViewModel = ((DaggerReferenceGlobalRootComponent.VolumeDialogPluginComponentImpl) volumeDialogPluginComponentCreate).viewModel();
            volumeDialogPlugin.getClass();
            volumeDialogPluginViewModelViewModel.launchVolumeDialog();
            FlowKt.launchIn(FlowKt.mapLatest(volumeDialogPluginViewModelViewModel.isShowingSafetyWarning, new VolumeDialogPlugin$bindPlugin$1(volumeDialogPluginViewModelViewModel, volumeDialogPlugin, null)), coroutineScope);
            FlowKt.launchIn(FlowKt.mapLatest(volumeDialogPluginViewModelViewModel.csdWarning, new VolumeDialogPlugin$bindPlugin$2(volumeDialogPluginViewModelViewModel, volumeDialogPlugin, null)), coroutineScope);
            Unit unit = Unit.INSTANCE;
            if (z && (traceStorage2 = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                traceStorage2.endCoroutineTrace();
            }
            return unit;
        } catch (Throwable th) {
            if (DebugSysProps.coroutineTracingEnabled && (traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get()) != null) {
                traceStorage.endCoroutineTrace();
            }
            throw th;
        }
    }
}
