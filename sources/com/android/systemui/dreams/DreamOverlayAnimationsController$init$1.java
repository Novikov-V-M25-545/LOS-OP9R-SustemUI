package com.android.systemui.dreams;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.complication.ComplicationLayoutParams;
import com.android.systemui.dreams.ui.viewmodel.DreamViewModel$special$$inlined$map$1;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DreamOverlayAnimationsController$init$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DreamOverlayAnimationsController this$0;

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DreamOverlayAnimationsController this$0;

        /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01231 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DreamOverlayAnimationsController this$0;

            /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C01241 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ DreamOverlayAnimationsController this$0;

                /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C01251 implements Consumer {
                    public /* synthetic */ float $px;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ DreamOverlayAnimationsController this$0;

                    public /* synthetic */ C01251(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        switch (this.$r8$classId) {
                            case 0:
                                DreamOverlayAnimationsController.access$setElementsTranslationYAtPosition(this.this$0, this.$px, ((Number) obj).intValue());
                                break;
                            case 1:
                                int iIntValue = ((Number) obj).intValue();
                                DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                                float f = this.$px;
                                Iterator it = dreamOverlayAnimationsController.mComplicationHostViewController.getViewsAtPosition(iIntValue).iterator();
                                while (it.hasNext()) {
                                    ((View) it.next()).setTranslationX(f);
                                }
                                break;
                            default:
                                DreamOverlayAnimationsController.access$setElementsAlphaAtPosition(this.this$0, this.$px, ((Number) obj).intValue(), true);
                                break;
                        }
                    }
                }

                public /* synthetic */ C01241(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    int i = this.$r8$classId;
                    int i2 = 1;
                    Unit unit = Unit.INSTANCE;
                    switch (i) {
                        case 0:
                            float fFloatValue = ((Number) obj).floatValue();
                            DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                            C01251 c01251 = new C01251(0);
                            c01251.this$0 = dreamOverlayAnimationsController;
                            c01251.$px = fFloatValue;
                            VarHandle.storeStoreFence();
                            ComplicationLayoutParams.iteratePositions(c01251, 3);
                            break;
                        case 1:
                            float fFloatValue2 = ((Number) obj).floatValue();
                            DreamOverlayAnimationsController dreamOverlayAnimationsController2 = this.this$0;
                            C01251 c012512 = new C01251(i2);
                            c012512.this$0 = dreamOverlayAnimationsController2;
                            c012512.$px = fFloatValue2;
                            VarHandle.storeStoreFence();
                            ComplicationLayoutParams.iteratePositions(c012512, 3);
                            break;
                        case 2:
                            float fFloatValue3 = ((Number) obj).floatValue();
                            DreamOverlayAnimationsController dreamOverlayAnimationsController3 = this.this$0;
                            C01251 c012513 = new C01251(2);
                            c012513.this$0 = dreamOverlayAnimationsController3;
                            c012513.$px = fFloatValue3;
                            VarHandle.storeStoreFence();
                            ComplicationLayoutParams.iteratePositions(c012513, 3);
                            break;
                        default:
                            DreamOverlayStateController dreamOverlayStateController = this.this$0.mOverlayStateController;
                            dreamOverlayStateController.getClass();
                            dreamOverlayStateController.modifyState(1, 8);
                            break;
                    }
                    return unit;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01231(DreamOverlayAnimationsController dreamOverlayAnimationsController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dreamOverlayAnimationsController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01231(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01231) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                    ChannelFlowTransformLatest channelFlowTransformLatest = dreamOverlayAnimationsController.dreamViewModel.dreamOverlayTranslationY;
                    C01241 c01241 = new C01241(0);
                    c01241.this$0 = dreamOverlayAnimationsController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (channelFlowTransformLatest.collect(c01241, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DreamOverlayAnimationsController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(DreamOverlayAnimationsController dreamOverlayAnimationsController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dreamOverlayAnimationsController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                    Flow flow = dreamOverlayAnimationsController.dreamViewModel.dreamOverlayTranslationX;
                    C01231.C01241 c01241 = new C01231.C01241(i2);
                    c01241.this$0 = dreamOverlayAnimationsController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c01241, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DreamOverlayAnimationsController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(DreamOverlayAnimationsController dreamOverlayAnimationsController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dreamOverlayAnimationsController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                    Flow flow = dreamOverlayAnimationsController.dreamViewModel.dreamOverlayAlpha;
                    C01231.C01241 c01241 = new C01231.C01241(2);
                    c01241.this$0 = dreamOverlayAnimationsController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c01241, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayAnimationsController$init$1$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DreamOverlayAnimationsController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(DreamOverlayAnimationsController dreamOverlayAnimationsController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = dreamOverlayAnimationsController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DreamOverlayAnimationsController dreamOverlayAnimationsController = this.this$0;
                    DreamViewModel$special$$inlined$map$1 dreamViewModel$special$$inlined$map$1 = dreamOverlayAnimationsController.dreamViewModel.transitionEnded;
                    C01231.C01241 c01241 = new C01231.C01241(3);
                    c01241.this$0 = dreamOverlayAnimationsController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (dreamViewModel$special$$inlined$map$1.collect(c01241, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DreamOverlayAnimationsController dreamOverlayAnimationsController, Continuation continuation) {
            super(2, continuation);
            this.this$0 = dreamOverlayAnimationsController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C01231(this.this$0, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.this$0, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass3(this.this$0, null), 7);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass4(this.this$0, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DreamOverlayAnimationsController$init$1(DreamOverlayAnimationsController dreamOverlayAnimationsController, Continuation continuation) {
        super(3, continuation);
        this.this$0 = dreamOverlayAnimationsController;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DreamOverlayAnimationsController$init$1 dreamOverlayAnimationsController$init$1 = new DreamOverlayAnimationsController$init$1(this.this$0, (Continuation) obj3);
        dreamOverlayAnimationsController$init$1.L$0 = (LifecycleOwner) obj;
        return dreamOverlayAnimationsController$init$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.L$0 = null;
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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
