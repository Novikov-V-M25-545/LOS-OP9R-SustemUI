package com.android.systemui.navigationbar.gestural.data.respository;

import com.android.systemui.navigationbar.gestural.domain.TaskMatcher;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GestureRepositoryImpl {
    public final StateFlowImpl _gestureBlockedMatchers = StateFlowKt.MutableStateFlow(EmptySet.INSTANCE);
    public final CoroutineDispatcher mainDispatcher;

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.data.respository.GestureRepositoryImpl$addGestureBlockedMatcher$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ TaskMatcher $matcher;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TaskMatcher taskMatcher, Continuation continuation) {
            super(2, continuation);
            this.$matcher = taskMatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GestureRepositoryImpl.this.new AnonymousClass2(this.$matcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Set set = (Set) GestureRepositoryImpl.this._gestureBlockedMatchers.getValue();
            boolean zContains = set.contains(this.$matcher);
            Unit unit = Unit.INSTANCE;
            if (zContains) {
                return unit;
            }
            StateFlowImpl stateFlowImpl = GestureRepositoryImpl.this._gestureBlockedMatchers;
            Set mutableSet = CollectionsKt.toMutableSet(set);
            mutableSet.add(this.$matcher);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, mutableSet);
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.gestural.data.respository.GestureRepositoryImpl$removeGestureBlockedMatcher$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07162 extends SuspendLambda implements Function2 {
        final /* synthetic */ TaskMatcher $matcher;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07162(TaskMatcher taskMatcher, Continuation continuation) {
            super(2, continuation);
            this.$matcher = taskMatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GestureRepositoryImpl.this.new C07162(this.$matcher, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C07162 c07162 = (C07162) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c07162.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Set set = (Set) GestureRepositoryImpl.this._gestureBlockedMatchers.getValue();
            boolean zContains = set.contains(this.$matcher);
            Unit unit = Unit.INSTANCE;
            if (!zContains) {
                return unit;
            }
            StateFlowImpl stateFlowImpl = GestureRepositoryImpl.this._gestureBlockedMatchers;
            Set mutableSet = CollectionsKt.toMutableSet(set);
            mutableSet.remove(this.$matcher);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, mutableSet);
            return unit;
        }
    }

    public GestureRepositoryImpl(CoroutineDispatcher coroutineDispatcher) {
        this.mainDispatcher = coroutineDispatcher;
    }

    public final Object addGestureBlockedMatcher(TaskMatcher taskMatcher, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new AnonymousClass2(taskMatcher, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    public final Object removeGestureBlockedMatcher(TaskMatcher taskMatcher, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new C07162(taskMatcher, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
