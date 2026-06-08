package com.android.systemui.keyguard;

import android.util.Log;
import android.view.WindowManagerGlobal;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.utils.GlobalWindowManager;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ResourceTrimmer implements CoreStartable {
    public CoroutineScope applicationScope;
    public CoroutineDispatcher bgDispatcher;
    public GlobalWindowManager globalWindowManager;
    public KeyguardTransitionInteractor keyguardTransitionInteractor;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ResourceTrimmer$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ResourceTrimmer$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ ResourceTrimmer this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).booleanValue();
                ResourceTrimmer resourceTrimmer = this.this$0;
                resourceTrimmer.getClass();
                Log.d("ResourceTrimmer", "Sending TRIM_MEMORY_UI_HIDDEN.");
                resourceTrimmer.globalWindowManager.getClass();
                WindowManagerGlobal.getInstance().trimMemory(20);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ResourceTrimmer.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardTransitionInteractor keyguardTransitionInteractor = ResourceTrimmer.this.keyguardTransitionInteractor;
                SceneKey sceneKey = Scenes.Communal;
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(KeyguardState.GONE));
                ResourceTrimmer resourceTrimmer = ResourceTrimmer.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = resourceTrimmer;
                VarHandle.storeStoreFence();
                this.label = 1;
                ResourceTrimmer$start$1$invokeSuspend$$inlined$filter$1$2 resourceTrimmer$start$1$invokeSuspend$$inlined$filter$1$2 = new ResourceTrimmer$start$1$invokeSuspend$$inlined$filter$1$2();
                resourceTrimmer$start$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = anonymousClass2;
                VarHandle.storeStoreFence();
                Object objCollect = flowDistinctUntilChanged.collect(resourceTrimmer$start$1$invokeSuspend$$inlined$filter$1$2, this);
                if (objCollect != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objCollect = unit;
                }
                if (objCollect == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Log.d("ResourceTrimmer", "Resource trimmer registered.");
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.bgDispatcher, null, new AnonymousClass1(null), 5);
    }
}
