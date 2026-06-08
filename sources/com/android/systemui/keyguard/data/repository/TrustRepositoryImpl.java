package com.android.systemui.keyguard.data.repository;

import android.app.trust.TrustManager;
import android.content.pm.UserInfo;
import com.android.keyguard.logging.TrustRepositoryLogger;
import com.android.keyguard.logging.TrustRepositoryLogger$$ExternalSyntheticLambda0;
import com.android.systemui.keyguard.shared.model.TrustModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StartedWhileSubscribed;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TrustRepositoryImpl {
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher backgroundDispatcher;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 isCurrentUserActiveUnlockEnabled;
    public final ReadonlyStateFlow isCurrentUserTrustUsuallyManaged;
    public final TrustRepositoryLogger logger;
    public final ReadonlySharedFlow trust;
    public final TrustManager trustManager;
    public final UserRepositoryImpl userRepository;
    public final Map latestTrustModelForUser = new LinkedHashMap();
    public final Map activeUnlockRunningForUser = new LinkedHashMap();
    public final Map trustManagedForUser = new LinkedHashMap();

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrustManaged$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new Pair(obj, (UserInfo) obj2);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrustManaged$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = TrustRepositoryImpl.this.new AnonymousClass5(continuation);
            anonymousClass5.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass5 anonymousClass5 = (AnonymousClass5) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass5.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LogBuffer logBuffer = TrustRepositoryImpl.this.logger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("TrustRepositoryLog", LogLevel.DEBUG, new TrustRepositoryLogger$$ExternalSyntheticLambda0(4), null);
            ((LogMessageImpl) logMessageObtain).bool1 = z;
            logBuffer.commit(logMessageObtain);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrustManaged$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass6 anonymousClass6 = new AnonymousClass6(2, continuation);
            anonymousClass6.L$0 = obj;
            return anonymousClass6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean bool = Boolean.FALSE;
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(bool, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrusted$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C06843 extends AdaptedFunctionReference implements Function3 {
        public static final C06843 INSTANCE = new C06843();

        public C06843() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new Pair(obj, (UserInfo) obj2);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrusted$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06855 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public C06855(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06855 c06855 = TrustRepositoryImpl.this.new C06855(continuation);
            c06855.Z$0 = ((Boolean) obj).booleanValue();
            return c06855;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            C06855 c06855 = (C06855) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06855.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LogBuffer logBuffer = TrustRepositoryImpl.this.logger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("TrustRepositoryLog", LogLevel.DEBUG, new TrustRepositoryLogger$$ExternalSyntheticLambda0(3), null);
            ((LogMessageImpl) logMessageObtain).bool1 = z;
            logBuffer.commit(logMessageObtain);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$isCurrentUserTrusted$6, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06866 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06866 c06866 = new C06866(2, continuation);
            c06866.L$0 = obj;
            return c06866;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06866) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean bool = Boolean.FALSE;
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(bool, this) == coroutineSingletons) {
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

    public TrustRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, UserRepositoryImpl userRepositoryImpl, TrustManager trustManager, TrustRepositoryLogger trustRepositoryLogger) {
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.userRepository = userRepositoryImpl;
        this.trustManager = trustManager;
        this.logger = trustRepositoryLogger;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowConflatedKt.conflatedCallbackFlow(new TrustRepositoryImpl$trust$1(this, null)), new TrustRepositoryImpl$trust$2(this, null));
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlySharedFlow readonlySharedFlowShareIn = FlowKt.shareIn(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, coroutineScope, startedEagerly, 1);
        this.trust = readonlySharedFlowShareIn;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(readonlySharedFlowShareIn, userRepositoryImpl.selectedUserInfo, TrustRepositoryImpl$isCurrentUserActiveUnlockEnabled$3.INSTANCE);
        TrustRepositoryImpl$special$$inlined$map$1 trustRepositoryImpl$special$$inlined$map$1 = new TrustRepositoryImpl$special$$inlined$map$1(0);
        trustRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        trustRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isCurrentUserActiveUnlockEnabled = FlowKt.onStart(FlowKt.onEach(FlowKt.distinctUntilChanged(trustRepositoryImpl$special$$inlined$map$1), new TrustRepositoryImpl$isCurrentUserActiveUnlockEnabled$5(this, null)), new TrustRepositoryImpl$isCurrentUserActiveUnlockEnabled$6(this, null));
        this.isCurrentUserTrustUsuallyManaged = FlowKt.stateIn(FlowKt.transformLatest(userRepositoryImpl.selectedUserInfo, new TrustRepositoryImpl$special$$inlined$flatMapLatest$1(this, null)), coroutineScope, startedEagerly, Boolean.FALSE);
    }

    public final TrustRepositoryImpl$special$$inlined$map$4 getTrustAgentRequestingToDismissKeyguard() {
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(this.trust, this.userRepository.selectedUserInfo, TrustRepositoryImpl$trustAgentRequestingToDismissKeyguard$3.INSTANCE);
        TrustRepositoryImpl$special$$inlined$map$1 trustRepositoryImpl$special$$inlined$map$1 = new TrustRepositoryImpl$special$$inlined$map$1(2);
        trustRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        trustRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(trustRepositoryImpl$special$$inlined$map$1);
        TrustRepositoryImpl$special$$inlined$map$4 trustRepositoryImpl$special$$inlined$map$4 = new TrustRepositoryImpl$special$$inlined$map$4(1);
        trustRepositoryImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        TrustRepositoryImpl$special$$inlined$map$4 trustRepositoryImpl$special$$inlined$map$42 = new TrustRepositoryImpl$special$$inlined$map$4(0);
        trustRepositoryImpl$special$$inlined$map$42.$this_unsafeTransform$inlined = trustRepositoryImpl$special$$inlined$map$4;
        VarHandle.storeStoreFence();
        return trustRepositoryImpl$special$$inlined$map$42;
    }

    public final ReadonlyStateFlow isCurrentUserTrustManaged() {
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(this.trust, this.userRepository.selectedUserInfo, AnonymousClass3.INSTANCE);
        TrustRepositoryImpl$special$$inlined$map$1 trustRepositoryImpl$special$$inlined$map$1 = new TrustRepositoryImpl$special$$inlined$map$1(1);
        trustRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        trustRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.stateIn(FlowKt.onStart(FlowKt.onEach(FlowKt.distinctUntilChanged(trustRepositoryImpl$special$$inlined$map$1), new AnonymousClass5(null)), new AnonymousClass6(2, null)), this.applicationScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
    }

    public final ReadonlyStateFlow isCurrentUserTrusted() {
        UserRepositoryImpl userRepositoryImpl = this.userRepository;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(this.trust, userRepositoryImpl.selectedUserInfo, C06843.INSTANCE);
        TrustRepositoryImpl$special$$inlined$map$1 trustRepositoryImpl$special$$inlined$map$1 = new TrustRepositoryImpl$special$$inlined$map$1(3);
        trustRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        trustRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(FlowKt.onEach(FlowKt.distinctUntilChanged(trustRepositoryImpl$special$$inlined$map$1), new C06855(null)), new C06866(2, null));
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        TrustModel trustModel = (TrustModel) this.latestTrustModelForUser.get(Integer.valueOf(userRepositoryImpl.getSelectedUserInfo().id));
        return FlowKt.stateIn(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, this.applicationScope, startedWhileSubscribedWhileSubscribed, Boolean.valueOf(trustModel != null ? trustModel.isTrusted : false));
    }
}
