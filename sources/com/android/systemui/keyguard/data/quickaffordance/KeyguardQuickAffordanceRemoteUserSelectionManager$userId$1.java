package com.android.systemui.keyguard.data.quickaffordance;

import com.android.app.tracing.FlowTracing;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTrackerImpl;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KeyguardQuickAffordanceRemoteUserSelectionManager this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Executor {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1(KeyguardQuickAffordanceRemoteUserSelectionManager keyguardQuickAffordanceRemoteUserSelectionManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardQuickAffordanceRemoteUserSelectionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1 keyguardQuickAffordanceRemoteUserSelectionManager$userId$1 = new KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1(this.this$0, continuation);
        keyguardQuickAffordanceRemoteUserSelectionManager$userId$1.L$0 = obj;
        return keyguardQuickAffordanceRemoteUserSelectionManager$userId$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1 keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1 = new KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1();
            keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1.$$this$tracedConflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ((UserTrackerImpl) this.this$0.userTracker).addCallback(keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1, AnonymousClass1.INSTANCE);
            Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(new Integer(((UserTrackerImpl) this.this$0.userTracker).getUserId()));
            if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "KeyguardQuickAffordanceMultiUserSelectionManager", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
            }
            FlowTracing flowTracing = FlowTracing.INSTANCE;
            KeyguardQuickAffordanceRemoteUserSelectionManager keyguardQuickAffordanceRemoteUserSelectionManager = this.this$0;
            KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0 keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0 = new KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0();
            keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0.f$0 = keyguardQuickAffordanceRemoteUserSelectionManager;
            keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0.f$1 = keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowTracing.tracedAwaitClose(producerScope, "userId", keyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
