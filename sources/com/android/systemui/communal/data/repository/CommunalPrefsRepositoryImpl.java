package com.android.systemui.communal.data.repository;

import android.content.IntentFilter;
import android.content.pm.UserInfo;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.settings.UserFileManager;
import com.android.systemui.settings.UserFileManagerImpl;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalPrefsRepositoryImpl {
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 backupRestorationEvents;
    public final CoroutineDispatcher bgDispatcher;
    public final Lazy logger$delegate;
    public final UserFileManager userFileManager;

    /* JADX INFO: renamed from: com.android.systemui.communal.data.repository.CommunalPrefsRepositoryImpl$setBooleanKeyValueForUser$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $key;
        final /* synthetic */ String $logMsg;
        final /* synthetic */ UserInfo $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserInfo userInfo, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$user = userInfo;
            this.$key = str;
            this.$logMsg = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalPrefsRepositoryImpl.this.new AnonymousClass2(this.$user, this.$key, this.$logMsg, continuation);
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
            CommunalPrefsRepositoryImpl communalPrefsRepositoryImpl = CommunalPrefsRepositoryImpl.this;
            UserInfo userInfo = this.$user;
            ((UserFileManagerImpl) communalPrefsRepositoryImpl.userFileManager).getSharedPreferences$1(userInfo.id, "communal_hub_prefs").edit().putBoolean(this.$key, true).apply();
            Logger.i$default((Logger) CommunalPrefsRepositoryImpl.this.logger$delegate.getValue(), this.$logMsg, null, 2, null);
            return Unit.INSTANCE;
        }
    }

    public CommunalPrefsRepositoryImpl(CoroutineDispatcher coroutineDispatcher, UserFileManager userFileManager, BroadcastDispatcher broadcastDispatcher, LogBuffer logBuffer) {
        this.bgDispatcher = coroutineDispatcher;
        this.userFileManager = userFileManager;
        CommunalPrefsRepositoryImpl$$ExternalSyntheticLambda0 communalPrefsRepositoryImpl$$ExternalSyntheticLambda0 = new CommunalPrefsRepositoryImpl$$ExternalSyntheticLambda0();
        communalPrefsRepositoryImpl$$ExternalSyntheticLambda0.f$0 = logBuffer;
        VarHandle.storeStoreFence();
        this.logger$delegate = LazyKt__LazyJVMKt.lazy(communalPrefsRepositoryImpl$$ExternalSyntheticLambda0);
        this.backupRestorationEvents = FlowKt.onStart(FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("com.android.systemui.backup.RESTORE_FINISHED"), null, 2), new CommunalPrefsRepositoryImpl$backupRestorationEvents$1(this, null)), new CommunalPrefsRepositoryImpl$special$$inlined$emitOnStart$1(2, null));
    }

    public final Flow readKeyForUser(UserInfo userInfo, String str) {
        return FlowKt.flowOn(FlowKt.transformLatest(this.backupRestorationEvents, new CommunalPrefsRepositoryImpl$readKeyForUser$$inlined$flatMapLatest$1(null, this, userInfo, str)), this.bgDispatcher);
    }

    public final Object setBooleanKeyValueForUser(UserInfo userInfo, String str, String str2, SuspendLambda suspendLambda) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(userInfo, str, str2, null), suspendLambda);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
