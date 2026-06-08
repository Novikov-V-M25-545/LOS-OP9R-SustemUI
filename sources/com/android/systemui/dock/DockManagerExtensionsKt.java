package com.android.systemui.dock;

import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DockManagerExtensionsKt {

    /* JADX INFO: renamed from: com.android.systemui.dock.DockManagerExtensionsKt$retrieveIsDocked$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ DockManager $this_retrieveIsDocked;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DockManager dockManager, Continuation continuation) {
            super(2, continuation);
            this.$this_retrieveIsDocked = dockManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_retrieveIsDocked, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DockManager dockManager = this.$this_retrieveIsDocked;
                DockManagerExtensionsKt$retrieveIsDocked$1$callback$1 dockManagerExtensionsKt$retrieveIsDocked$1$callback$1 = new DockManagerExtensionsKt$retrieveIsDocked$1$callback$1();
                dockManager.getClass();
                this.$this_retrieveIsDocked.getClass();
                ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
                producerCoroutine.mo2676trySendJP2dKIU(Boolean.FALSE);
                DockManager dockManager2 = this.$this_retrieveIsDocked;
                DockManagerExtensionsKt$retrieveIsDocked$1$$ExternalSyntheticLambda0 dockManagerExtensionsKt$retrieveIsDocked$1$$ExternalSyntheticLambda0 = new DockManagerExtensionsKt$retrieveIsDocked$1$$ExternalSyntheticLambda0();
                dockManagerExtensionsKt$retrieveIsDocked$1$$ExternalSyntheticLambda0.f$0 = dockManager2;
                dockManagerExtensionsKt$retrieveIsDocked$1$$ExternalSyntheticLambda0.f$1 = dockManagerExtensionsKt$retrieveIsDocked$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerCoroutine, dockManagerExtensionsKt$retrieveIsDocked$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public static final Flow retrieveIsDocked(DockManager dockManager) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(dockManager, null));
    }
}
