package com.android.systemui.authentication.data.repository;

import android.app.admin.DevicePolicyManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.authentication.AuthenticationModule$getSecurityMode$1;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$special$$inlined$map$2$2;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$2;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRepositoryImpl {
    public final StateFlowImpl _failedAuthenticationAttempts;
    public final StateFlowImpl _hasLockoutOccurred;
    public final CoroutineScope applicationScope;
    public final Flow authenticationMethod;
    public final CoroutineDispatcher backgroundDispatcher;
    public final SystemClock clock;
    public final DevicePolicyManager devicePolicyManager;
    public final ReadonlyStateFlow failedAuthenticationAttempts;
    public final AuthenticationModule$getSecurityMode$1 getSecurityMode;
    public final ReadonlyStateFlow hasLockoutOccurred;
    public final ReadonlyStateFlow isAutoConfirmFeatureEnabled;
    public final ReadonlyStateFlow isPatternVisible;
    public final ReadonlyStateFlow isPinEnhancedPrivacyEnabled;
    public final LockPatternUtils lockPatternUtils;
    public final int minPasswordLength;
    public final int minPatternLength;
    public final ReadonlyStateFlow patternSize;
    public final UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$checkCredential$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ LockscreenCredential $credential;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(LockscreenCredential lockscreenCredential, Continuation continuation) {
            super(2, continuation);
            this.$credential = lockscreenCredential;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new AnonymousClass2(this.$credential, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                AuthenticationRepositoryImpl authenticationRepositoryImpl = AuthenticationRepositoryImpl.this;
                return new AuthenticationResultModel(0, authenticationRepositoryImpl.lockPatternUtils.checkCredential(this.$credential, authenticationRepositoryImpl.getSelectedUserId(), AuthenticationRepositoryImpl$checkCredential$2$matched$1.INSTANCE));
            } catch (LockPatternUtils.RequestThrottledException e) {
                return new AuthenticationResultModel(e.getTimeoutMs(), false);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$getAuthenticationMethod$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(int i, Continuation continuation) {
            super(2, continuation);
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new AnonymousClass3(this.$userId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            switch (((KeyguardSecurityModel.SecurityMode) AuthenticationRepositoryImpl.this.getSecurityMode.apply(new Integer(this.$userId))).ordinal()) {
                case 0:
                    throw new IllegalStateException("Invalid security mode!");
                case 1:
                    return AuthenticationMethodModel.None.INSTANCE;
                case 2:
                    return AuthenticationMethodModel.Pattern.INSTANCE;
                case 3:
                    return AuthenticationMethodModel.Password.INSTANCE;
                case 4:
                    return AuthenticationMethodModel.Pin.INSTANCE;
                case 5:
                case 6:
                    return AuthenticationMethodModel.Sim.INSTANCE;
                case 7:
                    return AuthenticationMethodModel.Biometric.INSTANCE;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$getMaxFailedUnlockAttemptsForWipe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05772 extends SuspendLambda implements Function2 {
        int label;

        public C05772(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C05772(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05772) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthenticationRepositoryImpl authenticationRepositoryImpl = AuthenticationRepositoryImpl.this;
            return new Integer(authenticationRepositoryImpl.lockPatternUtils.getMaximumFailedPasswordsForWipe(authenticationRepositoryImpl.getSelectedUserId()));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$getMaximumTimeToLock$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05782 extends SuspendLambda implements Function2 {
        int label;

        public C05782(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C05782(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05782) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthenticationRepositoryImpl authenticationRepositoryImpl = AuthenticationRepositoryImpl.this;
            return new Long(authenticationRepositoryImpl.devicePolicyManager.getMaximumTimeToLock(null, authenticationRepositoryImpl.getSelectedUserId()));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$getPinLength$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05792 extends SuspendLambda implements Function2 {
        int label;

        public C05792(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C05792(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05792) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthenticationRepositoryImpl authenticationRepositoryImpl = AuthenticationRepositoryImpl.this;
            return new Integer(authenticationRepositoryImpl.lockPatternUtils.getPinLength(authenticationRepositoryImpl.getSelectedUserId()));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$getPowerButtonInstantlyLocks$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05802 extends SuspendLambda implements Function2 {
        int label;

        public C05802(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C05802(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05802) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthenticationRepositoryImpl authenticationRepositoryImpl = AuthenticationRepositoryImpl.this;
            return Boolean.valueOf(authenticationRepositoryImpl.lockPatternUtils.getPowerButtonInstantlyLocks(authenticationRepositoryImpl.getSelectedUserId()));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$getProfileWithMinFailedUnlockAttemptsForWipe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05812 extends SuspendLambda implements Function2 {
        int label;

        public C05812(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C05812(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05812) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthenticationRepositoryImpl authenticationRepositoryImpl = AuthenticationRepositoryImpl.this;
            return new Integer(authenticationRepositoryImpl.devicePolicyManager.getProfileWithMinimumFailedPasswordsForWipe(authenticationRepositoryImpl.getSelectedUserId()));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportAuthenticationAttempt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05822 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isSuccessful;
        Object L$0;
        int label;
        final /* synthetic */ AuthenticationRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05822(boolean z, AuthenticationRepositoryImpl authenticationRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.$isSuccessful = z;
            this.this$0 = authenticationRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C05822(this.$isSuccessful, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05822) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            MutableStateFlow mutableStateFlow;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$isSuccessful) {
                    AuthenticationRepositoryImpl authenticationRepositoryImpl = this.this$0;
                    authenticationRepositoryImpl.lockPatternUtils.userPresent(authenticationRepositoryImpl.getSelectedUserId());
                    AuthenticationRepositoryImpl authenticationRepositoryImpl2 = this.this$0;
                    authenticationRepositoryImpl2.lockPatternUtils.reportSuccessfulPasswordAttempt(authenticationRepositoryImpl2.getSelectedUserId());
                    StateFlowImpl stateFlowImpl = this.this$0._hasLockoutOccurred;
                    Boolean bool = Boolean.FALSE;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, bool);
                } else {
                    AuthenticationRepositoryImpl authenticationRepositoryImpl3 = this.this$0;
                    authenticationRepositoryImpl3.lockPatternUtils.reportFailedPasswordAttempt(authenticationRepositoryImpl3.getSelectedUserId());
                }
                AuthenticationRepositoryImpl authenticationRepositoryImpl4 = this.this$0;
                StateFlowImpl stateFlowImpl2 = authenticationRepositoryImpl4._failedAuthenticationAttempts;
                this.L$0 = stateFlowImpl2;
                this.label = 1;
                obj = BuildersKt.withContext(authenticationRepositoryImpl4.backgroundDispatcher, new AuthenticationRepositoryImpl$getFailedAuthenticationAttemptCount$2(authenticationRepositoryImpl4, null), this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
                mutableStateFlow = stateFlowImpl2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableStateFlow = (MutableStateFlow) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            mutableStateFlow.setValue(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05831 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C05831(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AuthenticationRepositoryImpl.this.reportLockoutStarted(0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05842 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $durationMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05842(int i, Continuation continuation) {
            super(2, continuation);
            this.$durationMs = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new C05842(this.$durationMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C05842 c05842 = (C05842) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c05842.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AuthenticationRepositoryImpl authenticationRepositoryImpl = AuthenticationRepositoryImpl.this;
            authenticationRepositoryImpl.lockPatternUtils.reportPasswordLockout(this.$durationMs, authenticationRepositoryImpl.getSelectedUserId());
            return Unit.INSTANCE;
        }
    }

    public AuthenticationRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, SystemClock systemClock, AuthenticationModule$getSecurityMode$1 authenticationModule$getSecurityMode$1, UserRepositoryImpl userRepositoryImpl, LockPatternUtils lockPatternUtils, DevicePolicyManager devicePolicyManager, BroadcastDispatcher broadcastDispatcher, MobileConnectionsRepository mobileConnectionsRepository) {
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.clock = systemClock;
        this.getSecurityMode = authenticationModule$getSecurityMode$1;
        this.userRepository = userRepositoryImpl;
        this.lockPatternUtils = lockPatternUtils;
        this.devicePolicyManager = devicePolicyManager;
        this.patternSize = refreshingFlow((byte) 3, new AuthenticationRepositoryImpl$patternSize$1(2, lockPatternUtils, LockPatternUtils.class, "getLockPatternSize", "getLockPatternSize(I)B", 4));
        Boolean bool = Boolean.TRUE;
        this.isPatternVisible = refreshingFlow(bool, new AuthenticationRepositoryImpl$isPatternVisible$1(2, lockPatternUtils, LockPatternUtils.class, "isVisiblePatternEnabled", "isVisiblePatternEnabled(I)Z", 4));
        this.isAutoConfirmFeatureEnabled = refreshingFlow(Boolean.valueOf(lockPatternUtils.isAutoPinConfirmEnabled(userRepositoryImpl.getSelectedUserInfo().id)), new AuthenticationRepositoryImpl$isAutoConfirmFeatureEnabled$1(2, lockPatternUtils, LockPatternUtils.class, "isAutoPinConfirmEnabled", "isAutoPinConfirmEnabled(I)Z", 4));
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(FlowKt.flowCombine(userRepositoryImpl.selectedUserInfo, mobileConnectionsRepository.isAnySimSecure(), new AuthenticationRepositoryImpl$authenticationMethod$1(3, null)), new AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$1(null, broadcastDispatcher));
        AuthenticationRepositoryImpl$special$$inlined$map$1 authenticationRepositoryImpl$special$$inlined$map$1 = new AuthenticationRepositoryImpl$special$$inlined$map$1();
        authenticationRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        authenticationRepositoryImpl$special$$inlined$map$1.$receiver$inlined = this;
        VarHandle.storeStoreFence();
        this.authenticationMethod = FlowKt.distinctUntilChanged(authenticationRepositoryImpl$special$$inlined$map$1);
        this.minPatternLength = 4;
        this.minPasswordLength = 4;
        this.isPinEnhancedPrivacyEnabled = refreshingFlow(bool, new AuthenticationRepositoryImpl$isPinEnhancedPrivacyEnabled$1(this, null));
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this._failedAuthenticationAttempts = stateFlowImplMutableStateFlow;
        this.failedAuthenticationAttempts = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._hasLockoutOccurred = stateFlowImplMutableStateFlow2;
        this.hasLockoutOccurred = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
    }

    public final Object checkCredential(LockscreenCredential lockscreenCredential, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(lockscreenCredential, null), continuation);
    }

    public final Object getAuthenticationMethod(int i, ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass3(i, null), continuationImpl);
    }

    public final Long getLockoutEndTimestamp() {
        long lockoutAttemptDeadline = this.lockPatternUtils.getLockoutAttemptDeadline(getSelectedUserId());
        Long lValueOf = Long.valueOf(lockoutAttemptDeadline);
        ((SystemClockImpl) this.clock).getClass();
        if (android.os.SystemClock.elapsedRealtime() < lockoutAttemptDeadline) {
            return lValueOf;
        }
        return null;
    }

    public final Object getMaxFailedUnlockAttemptsForWipe(AuthenticationInteractor$special$$inlined$map$2$2.AnonymousClass1 anonymousClass1) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C05772(null), anonymousClass1);
    }

    public final Object getMaximumTimeToLock(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C05782(null), continuation);
    }

    public final Object getPinLength(ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C05792(null), continuationImpl);
    }

    public final Object getPowerButtonInstantlyLocks(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C05802(null), continuation);
    }

    public final Object getProfileWithMinFailedUnlockAttemptsForWipe(Continuation continuation) {
        return BuildersKt.withContext(this.backgroundDispatcher, new C05812(null), continuation);
    }

    public final int getSelectedUserId() {
        return this.userRepository.getSelectedUserInfo().id;
    }

    public final ReadonlyStateFlow refreshingFlow(Object obj, Function2 function2) {
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(obj);
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(stateFlowImplMutableStateFlow, function2, null), 7);
        return new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
    }

    public final Object reportAuthenticationAttempt(boolean z, Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C05822(z, this, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object reportLockoutStarted(int r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl.C05831
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$1 r0 = (com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl.C05831) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$1 r0 = new com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L28
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4e
        L28:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.internal.widget.LockPatternUtils r7 = r5.lockPatternUtils
            int r2 = r5.getSelectedUserId()
            r7.setLockoutAttemptDeadline(r2, r6)
            com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$2 r7 = new com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$reportLockoutStarted$2
            r7.<init>(r6, r3)
            r0.I$0 = r6
            r0.label = r4
            kotlinx.coroutines.CoroutineDispatcher r6 = r5.backgroundDispatcher
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r0)
            if (r6 != r1) goto L4e
            return r1
        L4e:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            kotlinx.coroutines.flow.StateFlowImpl r5 = r5._hasLockoutOccurred
            r5.getClass()
            r5.updateState(r3, r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl.reportLockoutStarted(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MutableStateFlow $flow;
        final /* synthetic */ Function2 $getFreshValue;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function3 {
            /* synthetic */ int I$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int iIntValue = ((Number) obj).intValue();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
                anonymousClass2.I$0 = iIntValue;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Integer(i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MutableStateFlow mutableStateFlow, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$flow = mutableStateFlow;
            this.$getFreshValue = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AuthenticationRepositoryImpl.this.new AnonymousClass1(this.$flow, this.$getFreshValue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$2 = AuthenticationRepositoryImpl.this.userRepository.selectedUserInfo;
                AuthenticationRepositoryImpl$refreshingFlow$1$invokeSuspend$$inlined$map$1 authenticationRepositoryImpl$refreshingFlow$1$invokeSuspend$$inlined$map$1 = new AuthenticationRepositoryImpl$refreshingFlow$1$invokeSuspend$$inlined$map$1();
                authenticationRepositoryImpl$refreshingFlow$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = userRepositoryImpl$special$$inlined$map$2;
                VarHandle.storeStoreFence();
                FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(FlowKt.distinctUntilChanged(authenticationRepositoryImpl$refreshingFlow$1$invokeSuspend$$inlined$map$1), com.android.systemui.util.kotlin.FlowKt.onSubscriberAdded(this.$flow), new AnonymousClass2(3, null));
                MutableStateFlow mutableStateFlow = this.$flow;
                AuthenticationRepositoryImpl authenticationRepositoryImpl = AuthenticationRepositoryImpl.this;
                Function2 function2 = this.$getFreshValue;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.$flow = mutableStateFlow;
                anonymousClass3.this$0 = authenticationRepositoryImpl;
                anonymousClass3.$getFreshValue = function2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(anonymousClass3, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass3 implements FlowCollector {
            public /* synthetic */ MutableStateFlow $flow;
            public /* synthetic */ Function2 $getFreshValue;
            public /* synthetic */ AuthenticationRepositoryImpl this$0;

            /* JADX INFO: renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C00431 extends SuspendLambda implements Function2 {
                final /* synthetic */ Function2 $getFreshValue;
                final /* synthetic */ int $selectedUserId;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00431(Function2 function2, int i, Continuation continuation) {
                    super(2, continuation);
                    this.$getFreshValue = function2;
                    this.$selectedUserId = i;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C00431(this.$getFreshValue, this.$selectedUserId, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C00431) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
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
                    Function2 function2 = this.$getFreshValue;
                    Integer num = new Integer(this.$selectedUserId);
                    this.label = 1;
                    Object objInvoke = function2.invoke(num, this);
                    return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(int r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$emit$1
                    if (r0 == 0) goto L13
                    r0 = r9
                    com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$emit$1 r0 = (com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$emit$1 r0 = new com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$emit$1
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.result
                    kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r2 = r0.label
                    r3 = 1
                    if (r2 == 0) goto L33
                    if (r2 != r3) goto L2b
                    java.lang.Object r7 = r0.L$0
                    kotlinx.coroutines.flow.MutableStateFlow r7 = (kotlinx.coroutines.flow.MutableStateFlow) r7
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L54
                L2b:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L33:
                    kotlin.ResultKt.throwOnFailure(r9)
                    kotlinx.coroutines.flow.MutableStateFlow r9 = r7.$flow
                    com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl r2 = r7.this$0
                    kotlinx.coroutines.CoroutineDispatcher r2 = r2.backgroundDispatcher
                    com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$1 r4 = new com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$refreshingFlow$1$3$1
                    kotlin.jvm.functions.Function2 r7 = r7.$getFreshValue
                    r5 = 0
                    r4.<init>(r7, r8, r5)
                    r0.L$0 = r9
                    r0.I$0 = r8
                    r0.label = r3
                    java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)
                    if (r7 != r1) goto L51
                    return r1
                L51:
                    r6 = r9
                    r9 = r7
                    r7 = r6
                L54:
                    r7.setValue(r9)
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl.AnonymousClass1.AnonymousClass3.emit(int, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit(((Number) obj).intValue(), continuation);
            }
        }
    }
}
