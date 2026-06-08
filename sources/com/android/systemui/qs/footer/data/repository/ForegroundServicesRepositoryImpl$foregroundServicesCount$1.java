package com.android.systemui.qs.footer.data.repository;

import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.qs.FgsManagerController;
import com.android.systemui.qs.FgsManagerControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ForegroundServicesRepositoryImpl$foregroundServicesCount$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ FgsManagerController $fgsManagerController;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForegroundServicesRepositoryImpl$foregroundServicesCount$1(FgsManagerController fgsManagerController, Continuation continuation) {
        super(2, continuation);
        this.$fgsManagerController = fgsManagerController;
    }

    public static final void invokeSuspend$updateState(ProducerScope producerScope, int i) {
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Integer.valueOf(i));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "ForegroundServicesRepositoryImpl", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ForegroundServicesRepositoryImpl$foregroundServicesCount$1 foregroundServicesRepositoryImpl$foregroundServicesCount$1 = new ForegroundServicesRepositoryImpl$foregroundServicesCount$1(this.$fgsManagerController, continuation);
        foregroundServicesRepositoryImpl$foregroundServicesCount$1.L$0 = obj;
        return foregroundServicesRepositoryImpl$foregroundServicesCount$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ForegroundServicesRepositoryImpl$foregroundServicesCount$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int numVisiblePackagesLocked;
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1 foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1 = new ForegroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1();
            foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            FgsManagerControllerImpl fgsManagerControllerImpl = (FgsManagerControllerImpl) this.$fgsManagerController;
            synchronized (fgsManagerControllerImpl.lock) {
                fgsManagerControllerImpl.onNumberOfPackagesChangedListeners.add(foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1);
            }
            FgsManagerControllerImpl fgsManagerControllerImpl2 = (FgsManagerControllerImpl) this.$fgsManagerController;
            synchronized (fgsManagerControllerImpl2.lock) {
                numVisiblePackagesLocked = fgsManagerControllerImpl2.getNumVisiblePackagesLocked();
            }
            invokeSuspend$updateState(producerScope, numVisiblePackagesLocked);
            FgsManagerController fgsManagerController = this.$fgsManagerController;
            ForegroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0 foregroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0 = new ForegroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0();
            foregroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0.f$0 = fgsManagerController;
            foregroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0.f$1 = foregroundServicesRepositoryImpl$foregroundServicesCount$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, foregroundServicesRepositoryImpl$foregroundServicesCount$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
