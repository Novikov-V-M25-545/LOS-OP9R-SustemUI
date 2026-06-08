package com.android.systemui.lifecycle;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.LifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RepeatWhenAttachedKt {
    public static final CoroutineContext MAIN_DISPATCHER_SINGLETON;

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatOnWindowLifecycle$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            RepeatWhenAttachedKt.repeatOnWindowLifecycle(null, null, null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            RepeatWhenAttachedKt.repeatWhenAttachedToWindow(null, null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2 $block;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Continuation continuation, Function2 function2) {
                super(2, continuation);
                this.$block = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation, this.$block);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = this.$block;
                    this.L$0 = null;
                    this.label = 1;
                    if (function2.invoke(coroutineScope, this) == coroutineSingletons) {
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
        public AnonymousClass2(Continuation continuation, Function2 function2) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation, this.$block);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (z) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.$block);
                    this.Z$0 = z;
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(this, anonymousClass1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            RepeatWhenAttachedKt.repeatWhenWindowHasFocus(null, null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07032 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2 $block;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Continuation continuation, Function2 function2) {
                super(2, continuation);
                this.$block = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation, this.$block);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = this.$block;
                    this.L$0 = null;
                    this.label = 1;
                    if (function2.invoke(coroutineScope, this) == coroutineSingletons) {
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
        public C07032(Continuation continuation, Function2 function2) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C07032 c07032 = new C07032(continuation, this.$block);
            c07032.Z$0 = ((Boolean) obj).booleanValue();
            return c07032;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((C07032) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (z) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.$block);
                    this.Z$0 = z;
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(this, anonymousClass1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07041 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            RepeatWhenAttachedKt.repeatWhenWindowIsVisible(null, null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07052 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function2 $block;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Continuation continuation, Function2 function2) {
                super(2, continuation);
                this.$block = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation, this.$block);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2 function2 = this.$block;
                    this.L$0 = null;
                    this.label = 1;
                    if (function2.invoke(coroutineScope, this) == coroutineSingletons) {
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
        public C07052(Continuation continuation, Function2 function2) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C07052 c07052 = new C07052(continuation, this.$block);
            c07052.Z$0 = ((Boolean) obj).booleanValue();
            return c07052;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((C07052) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (z) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.$block);
                    this.Z$0 = z;
                    this.label = 1;
                    if (CoroutineScopeKt.coroutineScope(this, anonymousClass1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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

    static {
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
        CoroutineContext coroutineContextNewTracingContext = TracingKt.newTracingContext("RepeatWhenAttached");
        handlerContext.getClass();
        MAIN_DISPATCHER_SINGLETON = CoroutineContext.DefaultImpls.plus(handlerContext, coroutineContextNewTracingContext);
    }

    public static final ViewLifecycleOwner createLifecycleOwnerAndRun(View view, CoroutineContext coroutineContext, Function3 function3) {
        ViewLifecycleOwner viewLifecycleOwner = new ViewLifecycleOwner(view);
        viewLifecycleOwner.onCreate();
        CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(viewLifecycleOwner.registry), null, coroutineContext, null, new RepeatWhenAttachedKt$createLifecycleOwnerAndRun$1$1(function3, viewLifecycleOwner, view, null), 5);
        return viewLifecycleOwner;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void repeatOnWindowLifecycle(android.view.View r5, com.android.systemui.lifecycle.WindowLifecycleState r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof com.android.systemui.lifecycle.RepeatWhenAttachedKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatOnWindowLifecycle$1 r0 = (com.android.systemui.lifecycle.RepeatWhenAttachedKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatOnWindowLifecycle$1 r0 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatOnWindowLifecycle$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L64
            if (r1 == r4) goto L53
            if (r1 == r3) goto L42
            if (r1 == r2) goto L31
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            java.lang.Object r5 = r0.L$2
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$1
            com.android.systemui.lifecycle.WindowLifecycleState r5 = (com.android.systemui.lifecycle.WindowLifecycleState) r5
            java.lang.Object r5 = r0.L$0
            android.view.View r5 = (android.view.View) r5
            kotlin.KotlinNothingValueException r5 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r8)
            throw r5
        L42:
            java.lang.Object r5 = r0.L$2
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$1
            com.android.systemui.lifecycle.WindowLifecycleState r5 = (com.android.systemui.lifecycle.WindowLifecycleState) r5
            java.lang.Object r5 = r0.L$0
            android.view.View r5 = (android.view.View) r5
            kotlin.KotlinNothingValueException r5 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r8)
            throw r5
        L53:
            java.lang.Object r5 = r0.L$2
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$1
            com.android.systemui.lifecycle.WindowLifecycleState r5 = (com.android.systemui.lifecycle.WindowLifecycleState) r5
            java.lang.Object r5 = r0.L$0
            android.view.View r5 = (android.view.View) r5
            kotlin.KotlinNothingValueException r5 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r8)
            throw r5
        L64:
            kotlin.ResultKt.throwOnFailure(r8)
            int r6 = r6.ordinal()
            r8 = 0
            if (r6 == 0) goto L90
            if (r6 == r4) goto L84
            if (r6 != r3) goto L7e
            r0.L$0 = r8
            r0.L$1 = r8
            r0.L$2 = r8
            r0.label = r2
            repeatWhenWindowHasFocus(r5, r7, r0)
            return
        L7e:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L84:
            r0.L$0 = r8
            r0.L$1 = r8
            r0.L$2 = r8
            r0.label = r3
            repeatWhenWindowIsVisible(r5, r7, r0)
            return
        L90:
            r0.L$0 = r8
            r0.L$1 = r8
            r0.L$2 = r8
            r0.label = r4
            repeatWhenAttachedToWindow(r5, r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.RepeatWhenAttachedKt.repeatOnWindowLifecycle(android.view.View, com.android.systemui.lifecycle.WindowLifecycleState, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttached$default(View view, CoroutineContext coroutineContext, Function3 function3, int i) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            Assert.isMainThread();
        }
        CoroutineContext coroutineContextPlus = MAIN_DISPATCHER_SINGLETON.plus(coroutineContext);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        RepeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1 repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1 = new RepeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1();
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$lifecycleOwner = ref$ObjectRef;
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$view = view;
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$lifecycleCoroutineContext = coroutineContextPlus;
        repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1.$block = (SuspendLambda) function3;
        VarHandle.storeStoreFence();
        view.addOnAttachStateChangeListener(repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1);
        if (view.isAttachedToWindow()) {
            ref$ObjectRef.element = createLifecycleOwnerAndRun(view, coroutineContextPlus, function3);
        }
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = new RepeatWhenAttachedKt$repeatWhenAttached$1();
        repeatWhenAttachedKt$repeatWhenAttached$1.$lifecycleOwner = ref$ObjectRef;
        repeatWhenAttachedKt$repeatWhenAttached$1.$view = view;
        repeatWhenAttachedKt$repeatWhenAttached$1.$onAttachListener = repeatWhenAttachedKt$repeatWhenAttached$onAttachListener$1;
        VarHandle.storeStoreFence();
        return repeatWhenAttachedKt$repeatWhenAttached$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void repeatWhenAttachedToWindow(android.view.View r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof com.android.systemui.lifecycle.RepeatWhenAttachedKt.C07011
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$1 r0 = (com.android.systemui.lifecycle.RepeatWhenAttachedKt.C07011) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$1 r0 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3c
            if (r2 == r3) goto L2f
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$0
            android.view.View r6 = (android.view.View) r6
            kotlin.KotlinNothingValueException r6 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r8)
            throw r6
        L3c:
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$0
            android.view.View r6 = (android.view.View) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L69
        L48:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.util.Assert.isMainThread()
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1 r8 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1
            r8.<init>(r6, r5)
            kotlinx.coroutines.flow.Flow r6 = com.android.systemui.utils.coroutines.flow.FlowConflatedKt.conflatedCallbackFlow(r8)
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$2 r8 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttachedToWindow$2
            r8.<init>(r5, r7)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.collectLatest(r6, r8, r0)
            if (r6 != r1) goto L69
            return
        L69:
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.RepeatWhenAttachedKt.repeatWhenAttachedToWindow(android.view.View, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void repeatWhenWindowHasFocus(android.view.View r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof com.android.systemui.lifecycle.RepeatWhenAttachedKt.C07021
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$1 r0 = (com.android.systemui.lifecycle.RepeatWhenAttachedKt.C07021) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$1 r0 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3c
            if (r2 == r3) goto L2f
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$0
            android.view.View r6 = (android.view.View) r6
            kotlin.KotlinNothingValueException r6 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r8)
            throw r6
        L3c:
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$0
            android.view.View r6 = (android.view.View) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7e
        L48:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.util.Assert.isMainThread()
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1 r8 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1
            r8.<init>(r6, r5)
            kotlinx.coroutines.flow.Flow r8 = com.android.systemui.utils.coroutines.flow.FlowConflatedKt.conflatedCallbackFlow(r8)
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$special$$inlined$map$1 r2 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$special$$inlined$map$1
            r2.<init>()
            r2.$this_unsafeTransform$inlined = r8
            r2.$this_currentViewTreeObserver$inlined = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$isWindowFocused$1 r8 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$isWindowFocused$1
            r8.<init>(r6, r5)
            kotlinx.coroutines.flow.Flow r6 = com.android.systemui.utils.coroutines.flow.LatestConflatedKt.flatMapLatestConflated(r2, r8)
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$2 r8 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowHasFocus$2
            r8.<init>(r5, r7)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.collectLatest(r6, r8, r0)
            if (r6 != r1) goto L7e
            return
        L7e:
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.RepeatWhenAttachedKt.repeatWhenWindowHasFocus(android.view.View, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void repeatWhenWindowIsVisible(android.view.View r6, kotlin.jvm.functions.Function2 r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof com.android.systemui.lifecycle.RepeatWhenAttachedKt.C07041
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$1 r0 = (com.android.systemui.lifecycle.RepeatWhenAttachedKt.C07041) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$1 r0 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3c
            if (r2 == r3) goto L2f
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$0
            android.view.View r6 = (android.view.View) r6
            kotlin.KotlinNothingValueException r6 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r8)
            throw r6
        L3c:
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$0
            android.view.View r6 = (android.view.View) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7e
        L48:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.util.Assert.isMainThread()
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1 r8 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$isAttached$1
            r8.<init>(r6, r5)
            kotlinx.coroutines.flow.Flow r8 = com.android.systemui.utils.coroutines.flow.FlowConflatedKt.conflatedCallbackFlow(r8)
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$special$$inlined$map$1 r2 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$special$$inlined$map$1
            r2.<init>()
            r2.$this_unsafeTransform$inlined = r8
            r2.$this_currentViewTreeObserver$inlined = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$isWindowVisible$1 r8 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$isWindowVisible$1
            r8.<init>(r6, r5)
            kotlinx.coroutines.flow.Flow r6 = com.android.systemui.utils.coroutines.flow.LatestConflatedKt.flatMapLatestConflated(r2, r8)
            com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$2 r8 = new com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenWindowIsVisible$2
            r8.<init>(r5, r7)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.collectLatest(r6, r8, r0)
            if (r6 != r1) goto L7e
            return
        L7e:
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.RepeatWhenAttachedKt.repeatWhenWindowIsVisible(android.view.View, kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }
}
