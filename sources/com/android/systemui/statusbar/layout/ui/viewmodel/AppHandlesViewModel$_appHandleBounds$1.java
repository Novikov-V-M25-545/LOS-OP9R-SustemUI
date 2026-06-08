package com.android.systemui.statusbar.layout.ui.viewmodel;

import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier;
import com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier$AppHandlesImpl$addListener$1;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class AppHandlesViewModel$_appHandleBounds$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Optional $appHandles;
    final /* synthetic */ Executor $sysuiMainExecutor;
    final /* synthetic */ int $thisDisplayId;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppHandlesViewModel$_appHandleBounds$1(Optional optional, Executor executor, int i, Continuation continuation) {
        super(2, continuation);
        this.$appHandles = optional;
        this.$sysuiMainExecutor = executor;
        this.$thisDisplayId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AppHandlesViewModel$_appHandleBounds$1 appHandlesViewModel$_appHandleBounds$1 = new AppHandlesViewModel$_appHandleBounds$1(this.$appHandles, this.$sysuiMainExecutor, this.$thisDisplayId, continuation);
        appHandlesViewModel$_appHandleBounds$1.L$0 = obj;
        return appHandlesViewModel$_appHandleBounds$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppHandlesViewModel$_appHandleBounds$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = this.$thisDisplayId;
            AppHandlesViewModel$_appHandleBounds$1$listener$1 appHandlesViewModel$_appHandleBounds$1$listener$1 = new AppHandlesViewModel$_appHandleBounds$1$listener$1();
            appHandlesViewModel$_appHandleBounds$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            appHandlesViewModel$_appHandleBounds$1$listener$1.$thisDisplayId = i2;
            VarHandle.storeStoreFence();
            AppHandleNotifier.AppHandlesImpl appHandlesImpl = (AppHandleNotifier.AppHandlesImpl) this.$appHandles.get();
            Executor executor = this.$sysuiMainExecutor;
            AppHandleNotifier appHandleNotifier = appHandlesImpl.this$0;
            ShellExecutor shellExecutor = appHandleNotifier.shellExecutor;
            AppHandleNotifier$AppHandlesImpl$addListener$1 appHandleNotifier$AppHandlesImpl$addListener$1 = new AppHandleNotifier$AppHandlesImpl$addListener$1();
            appHandleNotifier$AppHandlesImpl$addListener$1.this$0 = appHandleNotifier;
            appHandleNotifier$AppHandlesImpl$addListener$1.$sysuiExecutor = executor;
            appHandleNotifier$AppHandlesImpl$addListener$1.$listener = appHandlesViewModel$_appHandleBounds$1$listener$1;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(appHandleNotifier$AppHandlesImpl$addListener$1);
            Optional optional = this.$appHandles;
            AppHandlesViewModel$_appHandleBounds$1$$ExternalSyntheticLambda0 appHandlesViewModel$_appHandleBounds$1$$ExternalSyntheticLambda0 = new AppHandlesViewModel$_appHandleBounds$1$$ExternalSyntheticLambda0();
            appHandlesViewModel$_appHandleBounds$1$$ExternalSyntheticLambda0.f$0 = optional;
            appHandlesViewModel$_appHandleBounds$1$$ExternalSyntheticLambda0.f$1 = appHandlesViewModel$_appHandleBounds$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, appHandlesViewModel$_appHandleBounds$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
