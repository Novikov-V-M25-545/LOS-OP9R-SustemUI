package com.android.systemui.lifecycle;

import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.lifecycle.Hydrator.StateDelegateProvider;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.ChannelAsFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class HydratedActivatable implements Activatable {
    public final boolean enableEnqueuedActivations;
    public final Hydrator hydrator = new Hydrator(TextUndoManager$$ExternalSyntheticOutline0.m(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName(), ".hydrator"), null);
    public BufferedChannel requestChannel;

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.HydratedActivatable$activate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            HydratedActivatable.this.activate(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.HydratedActivatable$activate$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.lifecycle.HydratedActivatable$activate$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ HydratedActivatable this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(HydratedActivatable hydratedActivatable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = hydratedActivatable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                Hydrator hydrator = this.this$0.hydrator;
                this.label = 1;
                hydrator.activate(this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.lifecycle.HydratedActivatable$activate$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02492 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ HydratedActivatable this$0;

            /* JADX INFO: renamed from: com.android.systemui.lifecycle.HydratedActivatable$activate$2$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass1 implements FlowCollector {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    Object objInvoke = ((Function1) obj).invoke(continuation);
                    return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02492(HydratedActivatable hydratedActivatable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = hydratedActivatable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02492(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02492) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.requestChannel = ChannelKt.Channel$default(-2, 6, null);
                    BufferedChannel bufferedChannel = this.this$0.requestChannel;
                    bufferedChannel.getClass();
                    ChannelAsFlow channelAsFlowReceiveAsFlow = FlowKt.receiveAsFlow(bufferedChannel);
                    this.label = 1;
                    if (channelAsFlowReceiveAsFlow.collect(AnonymousClass1.INSTANCE, this) == coroutineSingletons) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = HydratedActivatable.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws Throwable {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
            } catch (Throwable th) {
                BufferedChannel bufferedChannel = HydratedActivatable.this.requestChannel;
                if (bufferedChannel != null) {
                    bufferedChannel.cancel(null);
                }
                HydratedActivatable hydratedActivatable = HydratedActivatable.this;
                hydratedActivatable.requestChannel = null;
                this.L$0 = null;
                this.L$1 = th;
                this.label = 3;
                hydratedActivatable.onDeactivated();
                if (Unit.INSTANCE != coroutineSingletons) {
                    throw th;
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(HydratedActivatable.this, null), 3);
                HydratedActivatable hydratedActivatable2 = HydratedActivatable.this;
                if (hydratedActivatable2.enableEnqueuedActivations) {
                    BuildersKt.launch$default(coroutineScope, null, null, new C02492(hydratedActivatable2, null), 3);
                }
                HydratedActivatable hydratedActivatable3 = HydratedActivatable.this;
                this.L$0 = null;
                this.label = 1;
                if (hydratedActivatable3.onActivated(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        throw new KotlinNothingValueException();
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = (Throwable) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    throw th2;
                }
                ResultKt.throwOnFailure(obj);
            }
            this.L$0 = null;
            this.label = 2;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    public HydratedActivatable(boolean z) {
        this.enableEnqueuedActivations = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.Activatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void activate(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.lifecycle.HydratedActivatable.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.lifecycle.HydratedActivatable$activate$1 r0 = (com.android.systemui.lifecycle.HydratedActivatable.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.HydratedActivatable$activate$1 r0 = new com.android.systemui.lifecycle.HydratedActivatable$activate$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L41
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.lifecycle.HydratedActivatable$activate$2 r5 = new com.android.systemui.lifecycle.HydratedActivatable$activate$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            if (r4 != r1) goto L41
            return
        L41:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.HydratedActivatable.activate(kotlin.coroutines.Continuation):void");
    }

    public final Hydrator.StateDelegateProvider hydratedStateOf(StateFlow stateFlow) {
        Hydrator hydrator = this.hydrator;
        hydrator.getClass();
        return hydrator.new StateDelegateProvider(stateFlow.getValue(), stateFlow);
    }

    public Object onActivated(Continuation continuation) {
        return Unit.INSTANCE;
    }

    public final Hydrator.StateDelegateProvider hydratedStateOf(Flow flow, Object obj) {
        Hydrator hydrator = this.hydrator;
        hydrator.getClass();
        return hydrator.new StateDelegateProvider(obj, flow);
    }

    public void onDeactivated() {
    }
}
