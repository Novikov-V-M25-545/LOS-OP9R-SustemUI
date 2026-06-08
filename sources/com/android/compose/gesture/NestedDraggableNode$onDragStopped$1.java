package com.android.compose.gesture;

import androidx.compose.ui.unit.Velocity;
import com.android.compose.gesture.NestedDraggable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class NestedDraggableNode$onDragStopped$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ NestedDraggable.Controller $controller;
    final /* synthetic */ long $velocity;
    Object L$0;
    int label;
    final /* synthetic */ NestedDraggableNode this$0;

    /* JADX INFO: renamed from: com.android.compose.gesture.NestedDraggableNode$onDragStopped$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ NestedDraggable.Controller $controller;
        final /* synthetic */ CompletableDeferred $flingCompletable;
        /* synthetic */ long J$0;
        int label;
        final /* synthetic */ NestedDraggableNode this$0;

        /* JADX INFO: renamed from: com.android.compose.gesture.NestedDraggableNode$onDragStopped$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00321 extends SuspendLambda implements Function2 {
            final /* synthetic */ NestedDraggable.Controller $controller;
            final /* synthetic */ CompletableDeferred $flingCompletable;
            /* synthetic */ long J$0;
            Object L$0;
            int label;
            final /* synthetic */ NestedDraggableNode this$0;

            /* JADX INFO: renamed from: com.android.compose.gesture.NestedDraggableNode$onDragStopped$1$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C00331 extends SuspendLambda implements Function1 {
                final /* synthetic */ CompletableDeferred $flingCompletable;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00331(CompletableDeferred completableDeferred, Continuation continuation) {
                    super(1, continuation);
                    this.$flingCompletable = completableDeferred;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Continuation continuation) {
                    return new C00331(this.$flingCompletable, continuation);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ((C00331) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        CompletableDeferred completableDeferred = this.$flingCompletable;
                        this.label = 1;
                        if (((CompletableDeferredImpl) completableDeferred).awaitInternal(this) == coroutineSingletons) {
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
            public C00321(NestedDraggableNode nestedDraggableNode, NestedDraggable.Controller controller, CompletableDeferred completableDeferred, Continuation continuation) {
                super(2, continuation);
                this.this$0 = nestedDraggableNode;
                this.$controller = controller;
                this.$flingCompletable = completableDeferred;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00321 c00321 = new C00321(this.this$0, this.$controller, this.$flingCompletable, continuation);
                c00321.J$0 = ((Velocity) obj).packedValue;
                return c00321;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00321) create(Velocity.m775boximpl(((Velocity) obj).packedValue), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                NestedDraggableNode nestedDraggableNode;
                long j = this.J$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    NestedDraggableNode nestedDraggableNode2 = this.this$0;
                    NestedDraggable.Controller controller = this.$controller;
                    float fM847toFloatTH1AsA0$1 = nestedDraggableNode2.m847toFloatTH1AsA0$1(j);
                    C00331 c00331 = new C00331(this.$flingCompletable, null);
                    this.L$0 = nestedDraggableNode2;
                    this.J$0 = j;
                    this.label = 1;
                    Object objOnDragStopped = controller.onDragStopped(fM847toFloatTH1AsA0$1, c00331, this);
                    if (objOnDragStopped == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = objOnDragStopped;
                    nestedDraggableNode = nestedDraggableNode2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    nestedDraggableNode = (NestedDraggableNode) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return Velocity.m775boximpl(nestedDraggableNode.m850toVelocityadjELrA$1(((Number) obj).floatValue()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NestedDraggableNode nestedDraggableNode, NestedDraggable.Controller controller, CompletableDeferred completableDeferred, Continuation continuation) {
            super(2, continuation);
            this.this$0 = nestedDraggableNode;
            this.$controller = controller;
            this.$flingCompletable = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$controller, this.$flingCompletable, continuation);
            anonymousClass1.J$0 = ((Velocity) obj).packedValue;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create(Velocity.m775boximpl(((Velocity) obj).packedValue), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            long j = this.J$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            NestedDraggableNode nestedDraggableNode = this.this$0;
            C00321 c00321 = new C00321(nestedDraggableNode, this.$controller, this.$flingCompletable, null);
            this.J$0 = j;
            this.label = 1;
            Object objM843access$flingWithNestedScrollTK7Wm2c = NestedDraggableNode.m843access$flingWithNestedScrollTK7Wm2c(nestedDraggableNode, j, c00321, this);
            return objM843access$flingWithNestedScrollTK7Wm2c == coroutineSingletons ? coroutineSingletons : objM843access$flingWithNestedScrollTK7Wm2c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedDraggableNode$onDragStopped$1(NestedDraggableNode nestedDraggableNode, long j, NestedDraggable.Controller controller, Continuation continuation) {
        super(2, continuation);
        this.this$0 = nestedDraggableNode;
        this.$velocity = j;
        this.$controller = controller;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NestedDraggableNode$onDragStopped$1(this.this$0, this.$velocity, this.$controller, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NestedDraggableNode$onDragStopped$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        CompletableDeferred completableDeferred;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CompletableDeferredImpl completableDeferredImplCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default();
            try {
                NestedDraggableNode nestedDraggableNode = this.this$0;
                long j = this.$velocity;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(nestedDraggableNode, this.$controller, completableDeferredImplCompletableDeferred$default, null);
                this.L$0 = completableDeferredImplCompletableDeferred$default;
                this.label = 1;
                Object objM845flingWithOverscrollxgHb9do = nestedDraggableNode.m845flingWithOverscrollxgHb9do(nestedDraggableNode.overscrollEffect, j, anonymousClass1, this);
                if (objM845flingWithOverscrollxgHb9do == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objM845flingWithOverscrollxgHb9do;
                completableDeferred = completableDeferredImplCompletableDeferred$default;
            } catch (Throwable th2) {
                th = th2;
                completableDeferred = completableDeferredImplCompletableDeferred$default;
                ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            completableDeferred = (CompletableDeferred) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
                throw th;
            }
        }
        ((Velocity) obj).getClass();
        ((CompletableDeferredImpl) completableDeferred).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(unit);
        return unit;
    }
}
