package com.android.systemui.navigationbar.gestural.domain;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.navigationbar.gestural.data.respository.GestureRepositoryImpl;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GestureInteractor {
    public final StateFlowImpl _localGestureBlockedMatchers;
    public final ActivityManagerWrapper activityManagerWrapper;
    public final CoroutineContext backgroundCoroutineContext;
    public final GestureRepositoryImpl gestureRepository;
    public final CoroutineScope scope;
    public final TaskStackChangeListeners taskStackChangeListeners;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 topActivityBlocked;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Scope {
        public static final /* synthetic */ Scope[] $VALUES;
        public static final Scope Global;
        public static final Scope Local;

        static {
            Scope scope = new Scope("Local", 0);
            Local = scope;
            Scope scope2 = new Scope("Global", 1);
            Global = scope2;
            Scope[] scopeArr = {scope, scope2};
            $VALUES = scopeArr;
            EnumEntriesKt.enumEntries(scopeArr);
        }

        public static Scope valueOf(String str) {
            return (Scope) Enum.valueOf(Scope.class, str);
        }

        public static Scope[] values() {
            return (Scope[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.domain.GestureInteractor$addGestureBlockedMatcher$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Scope $gestureScope;
        final /* synthetic */ TaskMatcher $matcher;
        int label;
        final /* synthetic */ GestureInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Scope scope, GestureInteractor gestureInteractor, TaskMatcher taskMatcher, Continuation continuation) {
            super(2, continuation);
            this.$gestureScope = scope;
            this.this$0 = gestureInteractor;
            this.$matcher = taskMatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$gestureScope, this.this$0, this.$matcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x005e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x005f A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.label
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                return r2
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                return r2
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor$Scope r6 = r5.$gestureScope
                int r6 = r6.ordinal()
                if (r6 == 0) goto L40
                if (r6 != r4) goto L3a
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor r6 = r5.this$0
                com.android.systemui.navigationbar.gestural.data.respository.GestureRepositoryImpl r6 = r6.gestureRepository
                com.android.systemui.navigationbar.gestural.domain.TaskMatcher r1 = r5.$matcher
                r5.label = r3
                java.lang.Object r5 = r6.addGestureBlockedMatcher(r1, r5)
                if (r5 != r0) goto L5f
                goto L5e
            L3a:
                kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                r5.<init>()
                throw r5
            L40:
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor r6 = r5.this$0
                kotlinx.coroutines.flow.StateFlowImpl r6 = r6._localGestureBlockedMatchers
                java.lang.Object r1 = r6.getValue()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Set r1 = kotlin.collections.CollectionsKt.toMutableSet(r1)
                com.android.systemui.navigationbar.gestural.domain.TaskMatcher r3 = r5.$matcher
                r1.add(r3)
                r5.label = r4
                r6.getClass()
                r5 = 0
                r6.updateState(r5, r1)
                if (r2 != r0) goto L5f
            L5e:
                return r0
            L5f:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.gestural.domain.GestureInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.domain.GestureInteractor$removeGestureBlockedMatcher$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07171 extends SuspendLambda implements Function2 {
        final /* synthetic */ Scope $gestureScope;
        final /* synthetic */ TaskMatcher $matcher;
        int label;
        final /* synthetic */ GestureInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07171(Scope scope, GestureInteractor gestureInteractor, TaskMatcher taskMatcher, Continuation continuation) {
            super(2, continuation);
            this.$gestureScope = scope;
            this.this$0 = gestureInteractor;
            this.$matcher = taskMatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C07171(this.$gestureScope, this.this$0, this.$matcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07171) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x005e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x005f A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.label
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                return r2
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                return r2
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor$Scope r6 = r5.$gestureScope
                int r6 = r6.ordinal()
                if (r6 == 0) goto L40
                if (r6 != r4) goto L3a
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor r6 = r5.this$0
                com.android.systemui.navigationbar.gestural.data.respository.GestureRepositoryImpl r6 = r6.gestureRepository
                com.android.systemui.navigationbar.gestural.domain.TaskMatcher r1 = r5.$matcher
                r5.label = r3
                java.lang.Object r5 = r6.removeGestureBlockedMatcher(r1, r5)
                if (r5 != r0) goto L5f
                goto L5e
            L3a:
                kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                r5.<init>()
                throw r5
            L40:
                com.android.systemui.navigationbar.gestural.domain.GestureInteractor r6 = r5.this$0
                kotlinx.coroutines.flow.StateFlowImpl r6 = r6._localGestureBlockedMatchers
                java.lang.Object r1 = r6.getValue()
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Set r1 = kotlin.collections.CollectionsKt.toMutableSet(r1)
                com.android.systemui.navigationbar.gestural.domain.TaskMatcher r3 = r5.$matcher
                r1.remove(r3)
                r5.label = r4
                r6.getClass()
                r5 = 0
                r6.updateState(r5, r1)
                if (r2 != r0) goto L5f
            L5e:
                return r0
            L5f:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.gestural.domain.GestureInteractor.C07171.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public GestureInteractor(GestureRepositoryImpl gestureRepositoryImpl, CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext, CoroutineScope coroutineScope, ActivityManagerWrapper activityManagerWrapper, TaskStackChangeListeners taskStackChangeListeners) {
        this.gestureRepository = gestureRepositoryImpl;
        this.backgroundCoroutineContext = coroutineContext;
        this.scope = coroutineScope;
        this.activityManagerWrapper = activityManagerWrapper;
        this.taskStackChangeListeners = taskStackChangeListeners;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(EmptySet.INSTANCE);
        this._localGestureBlockedMatchers = stateFlowImplMutableStateFlow;
        this.topActivityBlocked = FlowKt.combine(FlowKt.distinctUntilChanged(FlowKt.mapLatest(FlowKt.onStart(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new GestureInteractor$_topActivity$1(this, null)), coroutineDispatcher), new GestureInteractor$special$$inlined$emitOnStart$1(2, null)), new GestureInteractor$_topActivity$2(this, null))), gestureRepositoryImpl._gestureBlockedMatchers, new ReadonlyStateFlow(stateFlowImplMutableStateFlow), new GestureInteractor$topActivityBlocked$1(4, null));
    }

    public final void addGestureBlockedMatcher(TaskMatcher taskMatcher, Scope scope) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(scope, this, taskMatcher, null), 7);
    }

    public final void removeGestureBlockedMatcher(TaskMatcher taskMatcher) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C07171(Scope.Global, this, taskMatcher, null), 7);
    }
}
