package com.android.systemui.authentication.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationInteractor {
    public final SharedFlowImpl _onAuthenticationResult;
    public final CoroutineScope applicationScope;
    public final SafeFlow authenticationMethod;
    public final CoroutineDispatcher backgroundDispatcher;
    public final ReadonlyStateFlow hintedPinLength;
    public final ReadonlyStateFlow isAutoConfirmEnabled;
    public final ReadonlyStateFlow isPatternVisible;
    public final ReadonlyStateFlow isPinEnhancedPrivacyEnabled;
    public final ReadonlySharedFlow onAuthenticationResult;
    public final ReadonlyStateFlow patternSize;
    public final AuthenticationRepositoryImpl repository;
    public final SelectedUserInteractor selectedUserInteractor;
    public final AuthenticationInteractor$special$$inlined$map$1 upcomingWipe;

    /* JADX INFO: renamed from: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$authenticate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AuthenticationInteractor.this.authenticate(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getPowerButtonInstantlyLocks$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05851 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C05851(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AuthenticationInteractor.this.getPowerButtonInstantlyLocks(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$isInputTooShort$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05861 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05861(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AuthenticationInteractor.this.isInputTooShort(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$shouldSkipAuthenticationAttempt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05871 extends ContinuationImpl {
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C05871(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AuthenticationInteractor.this.shouldSkipAuthenticationAttempt(null, false, 0, this);
        }
    }

    public AuthenticationInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, AuthenticationRepositoryImpl authenticationRepositoryImpl, SelectedUserInteractor selectedUserInteractor, TableLogBuffer tableLogBuffer) {
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.repository = authenticationRepositoryImpl;
        this.selectedUserInteractor = selectedUserInteractor;
        this.authenticationMethod = DiffableExtensionsKt.logDiffsForTable(authenticationRepositoryImpl.authenticationMethod, tableLogBuffer, "", AuthenticationMethodModel.None.INSTANCE);
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowCombine(authenticationRepositoryImpl.isAutoConfirmFeatureEnabled, authenticationRepositoryImpl.hasLockoutOccurred, new AuthenticationInteractor$isAutoConfirmEnabled$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        this.isAutoConfirmEnabled = readonlyStateFlowStateIn;
        AuthenticationInteractor$special$$inlined$map$1 authenticationInteractor$special$$inlined$map$1 = new AuthenticationInteractor$special$$inlined$map$1(0);
        authenticationInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        authenticationInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.hintedPinLength = FlowKt.stateIn(authenticationInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.patternSize = authenticationRepositoryImpl.patternSize;
        this.isPatternVisible = authenticationRepositoryImpl.isPatternVisible;
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._onAuthenticationResult = sharedFlowImplMutableSharedFlow$default;
        this.onAuthenticationResult = new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow$default);
        this.isPinEnhancedPrivacyEnabled = authenticationRepositoryImpl.isPinEnhancedPrivacyEnabled;
        ReadonlyStateFlow readonlyStateFlow = authenticationRepositoryImpl.failedAuthenticationAttempts;
        AuthenticationInteractor$special$$inlined$map$1 authenticationInteractor$special$$inlined$map$12 = new AuthenticationInteractor$special$$inlined$map$1(1);
        authenticationInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow;
        authenticationInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.upcomingWipe = authenticationInteractor$special$$inlined$map$12;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$getWipeTarget(com.android.systemui.authentication.domain.interactor.AuthenticationInteractor r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            com.android.systemui.user.domain.interactor.SelectedUserInteractor r0 = r5.selectedUserInteractor
            boolean r1 = r6 instanceof com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getWipeTarget$1
            if (r1 == 0) goto L15
            r1 = r6
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getWipeTarget$1 r1 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getWipeTarget$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getWipeTarget$1 r1 = new com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getWipeTarget$1
            r1.<init>(r5, r6)
        L1a:
            java.lang.Object r6 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L31
            if (r3 != r4) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3f
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl r5 = r5.repository
            r1.label = r4
            java.lang.Object r6 = r5.getProfileWithMinFailedUnlockAttemptsForWipe(r1)
            if (r6 != r2) goto L3f
            return r2
        L3f:
            java.lang.Number r6 = (java.lang.Number) r6
            int r5 = r6.intValue()
            com.android.systemui.user.data.repository.UserRepositoryImpl r6 = r0.repository
            int r6 = r6.mainUserId
            int r0 = r0.getSelectedUserId()
            if (r5 != r0) goto L55
            if (r5 != r6) goto L52
            goto L59
        L52:
            com.android.systemui.authentication.shared.model.AuthenticationWipeModel$WipeTarget$User r5 = com.android.systemui.authentication.shared.model.AuthenticationWipeModel.WipeTarget.User.INSTANCE
            return r5
        L55:
            r6 = -10000(0xffffffffffffd8f0, float:NaN)
            if (r5 != r6) goto L5c
        L59:
            com.android.systemui.authentication.shared.model.AuthenticationWipeModel$WipeTarget$WholeDevice r5 = com.android.systemui.authentication.shared.model.AuthenticationWipeModel.WipeTarget.WholeDevice.INSTANCE
            return r5
        L5c:
            com.android.systemui.authentication.shared.model.AuthenticationWipeModel$WipeTarget$ManagedProfile r5 = com.android.systemui.authentication.shared.model.AuthenticationWipeModel.WipeTarget.ManagedProfile.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.access$getWipeTarget(com.android.systemui.authentication.domain.interactor.AuthenticationInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0232, code lost:
    
        if (kotlin.Unit.INSTANCE != r3) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x027b, code lost:
    
        if (r6.emit(r1, r2) == r3) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x020b A[PHI: r4
  0x020b: PHI (r4v11 boolean) = (r4v9 boolean), (r4v12 boolean) binds: [B:65:0x0207, B:16:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object authenticate(java.util.List r20, boolean r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.authenticate(java.util.List, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object getAuthenticationMethod(ContinuationImpl continuationImpl) {
        AuthenticationRepositoryImpl authenticationRepositoryImpl = this.repository;
        return authenticationRepositoryImpl.getAuthenticationMethod(authenticationRepositoryImpl.getSelectedUserId(), continuationImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getPowerButtonInstantlyLocks(kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C05851
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getPowerButtonInstantlyLocks$1 r0 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C05851) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getPowerButtonInstantlyLocks$1 r0 = new com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$getPowerButtonInstantlyLocks$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.label = r4
            java.lang.Object r6 = r5.getAuthenticationMethod(r0)
            if (r6 != r1) goto L42
            goto L52
        L42:
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel r6 = (com.android.systemui.authentication.shared.model.AuthenticationMethodModel) r6
            boolean r6 = r6.isSecure
            if (r6 == 0) goto L54
            r0.label = r3
            com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl r5 = r5.repository
            java.lang.Object r5 = r5.getPowerButtonInstantlyLocks(r0)
            if (r5 != r1) goto L53
        L52:
            return r1
        L53:
            return r5
        L54:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.getPowerButtonInstantlyLocks(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object isInputTooShort(com.android.systemui.authentication.shared.model.AuthenticationMethodModel r6, int r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C05861
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$isInputTooShort$1 r0 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C05861) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$isInputTooShort$1 r0 = new com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$isInputTooShort$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            int r7 = r0.I$1
            java.lang.Object r5 = r0.L$0
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel r5 = (com.android.systemui.authentication.shared.model.AuthenticationMethodModel) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6e
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel$Pattern r8 = com.android.systemui.authentication.shared.model.AuthenticationMethodModel.Pattern.INSTANCE
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl r5 = r5.repository
            if (r8 == 0) goto L49
            int r5 = r5.minPatternLength
            if (r7 >= r5) goto L77
        L47:
            r3 = r4
            goto L77
        L49:
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel$Password r8 = com.android.systemui.authentication.shared.model.AuthenticationMethodModel.Password.INSTANCE
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r8 == 0) goto L56
            int r5 = r5.minPasswordLength
            if (r7 >= r5) goto L77
            goto L47
        L56:
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel$Pin r8 = com.android.systemui.authentication.shared.model.AuthenticationMethodModel.Pin.INSTANCE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r6 == 0) goto L77
            r6 = 0
            r0.L$0 = r6
            r0.I$0 = r7
            r0.I$1 = r7
            r0.label = r4
            java.lang.Object r8 = r5.getPinLength(r0)
            if (r8 != r1) goto L6e
            return r1
        L6e:
            java.lang.Number r8 = (java.lang.Number) r8
            int r5 = r8.intValue()
            if (r7 >= r5) goto L77
            goto L47
        L77:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.isInputTooShort(com.android.systemui.authentication.shared.model.AuthenticationMethodModel, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        if (r9 == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008f, code lost:
    
        if (r9 != r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object shouldSkipAuthenticationAttempt(com.android.systemui.authentication.shared.model.AuthenticationMethodModel r6, boolean r7, int r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C05871
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$shouldSkipAuthenticationAttempt$1 r0 = (com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.C05871) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$shouldSkipAuthenticationAttempt$1 r0 = new com.android.systemui.authentication.domain.interactor.AuthenticationInteractor$shouldSkipAuthenticationAttempt$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel r5 = (com.android.systemui.authentication.shared.model.AuthenticationMethodModel) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L92
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            int r8 = r0.I$0
            boolean r7 = r0.Z$0
            java.lang.Object r6 = r0.L$0
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel r6 = (com.android.systemui.authentication.shared.model.AuthenticationMethodModel) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L78
        L42:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl r9 = r5.repository
            java.lang.Long r9 = r9.getLockoutEndTimestamp()
            if (r9 == 0) goto L4e
            goto L9c
        L4e:
            if (r7 == 0) goto L61
            kotlinx.coroutines.flow.ReadonlyStateFlow r9 = r5.isAutoConfirmEnabled
            kotlinx.coroutines.flow.StateFlow r9 = r9.$$delegate_0
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L61
            goto L9c
        L61:
            com.android.systemui.authentication.shared.model.AuthenticationMethodModel$Pin r9 = com.android.systemui.authentication.shared.model.AuthenticationMethodModel.Pin.INSTANCE
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r9)
            if (r9 == 0) goto L82
            r0.L$0 = r6
            r0.Z$0 = r7
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r9 = r5.isInputTooShort(r6, r8, r0)
            if (r9 != r1) goto L78
            goto L91
        L78:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L82
            r4 = r7
            goto L9c
        L82:
            r9 = 0
            r0.L$0 = r9
            r0.Z$0 = r7
            r0.I$0 = r8
            r0.label = r3
            java.lang.Object r9 = r5.isInputTooShort(r6, r8, r0)
            if (r9 != r1) goto L92
        L91:
            return r1
        L92:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r5 = r9.booleanValue()
            if (r5 == 0) goto L9b
            goto L9c
        L9b:
            r4 = 0
        L9c:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.authentication.domain.interactor.AuthenticationInteractor.shouldSkipAuthenticationAttempt(com.android.systemui.authentication.shared.model.AuthenticationMethodModel, boolean, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
