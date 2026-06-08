package com.android.systemui.settings;

import android.content.Context;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserTrackerImpl$handleUserSwitchingCoroutines$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $newUserId;
    final /* synthetic */ Function0 $onDone;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ UserTrackerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.android.systemui.settings.UserTrackerImpl$handleUserSwitchingCoroutines$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserTracker.Callback $callback;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ UserTrackerImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.settings.UserTrackerImpl$handleUserSwitchingCoroutines$2$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ Object $mutex;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        ((MutexImpl) this.$mutex).unlock(null);
                        break;
                    case 1:
                        ((CountDownLatch) this.$mutex).countDown();
                        break;
                    default:
                        ((CountDownLatch) this.$mutex).countDown();
                        break;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserTrackerImpl userTrackerImpl, UserTracker.Callback callback, Continuation continuation) {
            super(2, continuation);
            this.this$0 = userTrackerImpl;
            this.$callback = callback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$callback, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job job;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutexImpl mutexImplMutex = MutexKt.Mutex(true);
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, this.this$0.backgroundContext, null, new UserTrackerImpl$handleUserSwitchingCoroutines$2$2$thresholdLogJob$1(this.$callback, null), 5);
                UserTracker.Callback callback = this.$callback;
                int userId = this.this$0.getUserId();
                Context userContext = this.this$0.getUserContext();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.$mutex = mutexImplMutex;
                VarHandle.storeStoreFence();
                callback.onUserChanging(userId, userContext, anonymousClass1);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = jobLaunchTraced$default;
                this.label = 1;
                if (mutexImplMutex.lock(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                job = jobLaunchTraced$default;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                job = (Job) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            job.cancel(null);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserTrackerImpl$handleUserSwitchingCoroutines$2(int i, UserTrackerImpl userTrackerImpl, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$newUserId = i;
        this.this$0 = userTrackerImpl;
        this.$onDone = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UserTrackerImpl$handleUserSwitchingCoroutines$2 userTrackerImpl$handleUserSwitchingCoroutines$2 = new UserTrackerImpl$handleUserSwitchingCoroutines$2(this.$newUserId, this.this$0, this.$onDone, continuation);
        userTrackerImpl$handleUserSwitchingCoroutines$2.L$0 = obj;
        return userTrackerImpl$handleUserSwitchingCoroutines$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserTrackerImpl$handleUserSwitchingCoroutines$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        Iterator it;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Assert.isNotMainThread();
            Log.i("UserTrackerImpl", "Switching to user " + this.$newUserId);
            UserTrackerImpl userTrackerImpl = this.this$0;
            synchronized (userTrackerImpl.callbacks) {
                list = CollectionsKt.toList(userTrackerImpl.callbacks);
            }
            it = list.iterator();
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterator it2 = (Iterator) this.L$1;
            ResultKt.throwOnFailure(obj);
            it = it2;
        }
        while (it.hasNext()) {
            DataItem dataItem = (DataItem) it.next();
            UserTracker.Callback callback = (UserTracker.Callback) dataItem.callback.get();
            if (callback != null) {
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, ExecutorsKt.from(dataItem.executor), null, new AnonymousClass2(this.this$0, callback, null), 5);
                this.L$0 = coroutineScope;
                this.L$1 = it;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 1;
                if (((JobSupport) jobLaunchTraced$default).join(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
        this.$onDone.invoke();
        return Unit.INSTANCE;
    }
}
