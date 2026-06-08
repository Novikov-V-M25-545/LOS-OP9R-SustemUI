package com.android.systemui.user.data.repository;

import android.R;
import android.app.ActivityManager;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.os.UserHandle;
import android.os.UserManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.model.SelectionStatus;
import com.android.systemui.user.data.model.UserSwitcherSettingsModel;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserRepositoryImpl {
    public final StateFlowImpl _userInfos;
    public final ReadonlyStateFlow _userSwitcherSettings;
    public final ActivityManager activityManager;
    public final Context appContext;
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher backgroundDispatcher;
    public final BroadcastDispatcher broadcastDispatcher;
    public final DevicePolicyManager devicePolicyManager;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 devicePolicyManagerStateChangeEvents;
    public final GlobalSettings globalSettings;
    public final boolean isGuestUserAutoCreated;
    public final AtomicBoolean isGuestUserCreationScheduled;
    public boolean isGuestUserResetting;
    public final ReadonlyStateFlow isPolicyManagerLogoutEnabled;
    public final boolean isStatusBarUserChipEnabled;
    public final ReadonlyStateFlow isUserManagerLogoutEnabled;
    public int lastSelectedNonGuestUserId;
    public final CoroutineDispatcher mainDispatcher;
    public int mainUserId;
    public final UserManager manager;
    public final Resources resources;
    public int secondaryUserId;
    public final ReadonlyStateFlow selectedUser;
    public final UserRepositoryImpl$special$$inlined$map$2 selectedUserInfo;
    public final IStatusBarService statusBarService;
    public final UserTracker tracker;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 userInfos;
    public final ReadonlyStateFlow userSwitcherSettings;

    /* JADX INFO: renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$isUserUnlocked$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserHandle $userHandle;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ UserRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserHandle userHandle, UserRepositoryImpl userRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.this$0 = userRepositoryImpl;
            this.$userHandle = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$userHandle, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
        
            if (r0.emit(r8, r7) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r7.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L25
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L15
                kotlin.ResultKt.throwOnFailure(r8)
                goto L4d
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1d:
                java.lang.Object r0 = r7.L$1
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L40
            L25:
                kotlin.ResultKt.throwOnFailure(r8)
                com.android.systemui.user.data.repository.UserRepositoryImpl r8 = r7.this$0
                android.os.UserHandle r2 = r7.$userHandle
                r7.L$0 = r5
                r7.L$1 = r0
                r7.label = r4
                kotlinx.coroutines.CoroutineDispatcher r4 = r8.backgroundDispatcher
                com.android.systemui.user.data.repository.UserRepositoryImpl$getUnlockedState$2 r6 = new com.android.systemui.user.data.repository.UserRepositoryImpl$getUnlockedState$2
                r6.<init>(r2, r8, r5)
                java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r4, r6, r7)
                if (r8 != r1) goto L40
                goto L4c
            L40:
                r7.L$0 = r5
                r7.L$1 = r5
                r7.label = r3
                java.lang.Object r7 = r0.emit(r8, r7)
                if (r7 != r1) goto L4d
            L4c:
                return r1
            L4d:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserRepositoryImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$logOutWithPolicyManager$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08082 extends SuspendLambda implements Function2 {
        int label;

        public C08082(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserRepositoryImpl.this.new C08082(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08082) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new Integer(UserRepositoryImpl.this.devicePolicyManager.logoutUser());
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$logOutWithUserManager$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08092 extends SuspendLambda implements Function2 {
        int label;

        public C08092(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserRepositoryImpl.this.new C08092(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08092) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(UserRepositoryImpl.this.activityManager.logoutUser(((UserTrackerImpl) UserRepositoryImpl.this.tracker).getUserId()));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04671 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ UserRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04671(UserRepositoryImpl userRepositoryImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = userRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04671(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04671) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.manager.getAliveUsers();
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserRepositoryImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
        
            if (r8 == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
            /*
                r7 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L21
                if (r1 == r3) goto L19
                if (r1 != r2) goto L11
                kotlin.ResultKt.throwOnFailure(r8)
                goto L6d
            L11:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L19:
                java.lang.Object r1 = r7.L$0
                kotlinx.coroutines.flow.MutableStateFlow r1 = (kotlinx.coroutines.flow.MutableStateFlow) r1
                kotlin.ResultKt.throwOnFailure(r8)
                goto L3a
            L21:
                kotlin.ResultKt.throwOnFailure(r8)
                com.android.systemui.user.data.repository.UserRepositoryImpl r8 = com.android.systemui.user.data.repository.UserRepositoryImpl.this
                kotlinx.coroutines.flow.StateFlowImpl r1 = r8._userInfos
                kotlinx.coroutines.CoroutineDispatcher r5 = r8.backgroundDispatcher
                com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$1 r6 = new com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$1
                r6.<init>(r8, r4)
                r7.L$0 = r1
                r7.label = r3
                java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r7)
                if (r8 != r0) goto L3a
                goto L6c
            L3a:
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$invokeSuspend$$inlined$sortedBy$1 r3 = new com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$invokeSuspend$$inlined$sortedBy$1
                r5 = 0
                r3.<init>()
                java.util.List r8 = kotlin.collections.CollectionsKt.sortedWith(r8, r3)
                com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$invokeSuspend$$inlined$sortedBy$1 r3 = new com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$invokeSuspend$$inlined$sortedBy$1
                r5 = 1
                r3.<init>()
                java.util.List r8 = kotlin.collections.CollectionsKt.sortedWith(r8, r3)
                r1.setValue(r8)
                com.android.systemui.user.data.repository.UserRepositoryImpl r8 = com.android.systemui.user.data.repository.UserRepositoryImpl.this
                int r1 = r8.mainUserId
                r3 = -10000(0xffffffffffffd8f0, float:NaN)
                if (r1 != r3) goto L79
                kotlinx.coroutines.CoroutineDispatcher r1 = r8.backgroundDispatcher
                com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$mainUser$1 r3 = new com.android.systemui.user.data.repository.UserRepositoryImpl$refreshUsers$1$mainUser$1
                r3.<init>(r8, r4)
                r7.L$0 = r4
                r7.label = r2
                java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r1, r3, r7)
                if (r8 != r0) goto L6d
            L6c:
                return r0
            L6d:
                android.os.UserHandle r8 = (android.os.UserHandle) r8
                if (r8 == 0) goto L79
                com.android.systemui.user.data.repository.UserRepositoryImpl r7 = com.android.systemui.user.data.repository.UserRepositoryImpl.this
                int r8 = r8.getIdentifier()
                r7.mainUserId = r8
            L79:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.data.repository.UserRepositoryImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public UserRepositoryImpl(Context context, Resources resources, UserManager userManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, GlobalSettings globalSettings, UserTracker userTracker, DevicePolicyManager devicePolicyManager, BroadcastDispatcher broadcastDispatcher, IStatusBarService iStatusBarService, ActivityManager activityManager) {
        this.appContext = context;
        this.resources = resources;
        this.manager = userManager;
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.globalSettings = globalSettings;
        this.tracker = userTracker;
        this.devicePolicyManager = devicePolicyManager;
        this.broadcastDispatcher = broadcastDispatcher;
        this.statusBarService = iStatusBarService;
        this.activityManager = activityManager;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SettingsProxyExt.observerFlow(globalSettings, "lockscreenSimpleUserSwitcher", "add_users_when_locked", "user_switcher_enabled"), new UserRepositoryImpl$_userSwitcherSettings$1(2, null));
        UserRepositoryImpl$special$$inlined$map$1 userRepositoryImpl$special$$inlined$map$1 = new UserRepositoryImpl$special$$inlined$map$1(0);
        userRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        userRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        UserSwitcherSettingsModel userSwitcherSettingsModel = (UserSwitcherSettingsModel) CoroutineTracingKt.runBlockingTraced$default(null, new UserRepositoryImpl$_userSwitcherSettings$3(this, null), 3);
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(userRepositoryImpl$special$$inlined$map$1, coroutineScope, startedEagerly, userSwitcherSettingsModel);
        this._userSwitcherSettings = readonlyStateFlowStateIn;
        this.userSwitcherSettings = readonlyStateFlowStateIn;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._userInfos = stateFlowImplMutableStateFlow;
        this.userInfos = FlowKt.filterNotNull(stateFlowImplMutableStateFlow);
        this.mainUserId = -10000;
        this.lastSelectedNonGuestUserId = -10000;
        this.isGuestUserAutoCreated = context.getResources().getBoolean(R.bool.config_ignoreUdfpsVote);
        this.isGuestUserResetting = false;
        this.isGuestUserCreationScheduled = new AtomicBoolean();
        this.isStatusBarUserChipEnabled = context.getResources().getBoolean(com.android.wm.shell.R.bool.flag_user_switcher_chip);
        this.secondaryUserId = -10000;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = SelectionStatus.SELECTION_COMPLETE;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.onEach(FlowConflatedKt.conflatedCallbackFlow(new UserRepositoryImpl$selectedUser$1$1(this, ref$ObjectRef, null)), new UserRepositoryImpl$selectedUser$1$2(this, null)), coroutineScope, startedEagerly, new SelectedUserModel(((UserTrackerImpl) userTracker).getUserInfo(), (SelectionStatus) ref$ObjectRef.element));
        this.selectedUser = readonlyStateFlowStateIn2;
        UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$2 = new UserRepositoryImpl$special$$inlined$map$2();
        userRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.selectedUserInfo = userRepositoryImpl$special$$inlined$map$2;
        this.devicePolicyManagerStateChangeEvents = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED"), null, 14), new UserRepositoryImpl$devicePolicyManagerStateChangeEvents$1(2, null));
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(readonlyStateFlowStateIn2, new UserRepositoryImpl$isPolicyManagerLogoutEnabled$1(this, null));
        Boolean bool = Boolean.FALSE;
        this.isPolicyManagerLogoutEnabled = FlowKt.stateIn(flowFlatMapLatestConflated, coroutineScope, startedEagerly, bool);
        UserRepositoryImpl$special$$inlined$map$1 userRepositoryImpl$special$$inlined$map$12 = new UserRepositoryImpl$special$$inlined$map$1(2);
        userRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        userRepositoryImpl$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.isUserManagerLogoutEnabled = FlowKt.stateIn(userRepositoryImpl$special$$inlined$map$12, coroutineScope, startedEagerly, bool);
    }

    public final UserInfo getSelectedUserInfo() {
        return ((SelectedUserModel) this.selectedUser.$$delegate_0.getValue()).userInfo;
    }

    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 isUserUnlocked(UserHandle userHandle) {
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(this.broadcastDispatcher, new IntentFilter("android.intent.action.USER_UNLOCKED"), null, 14);
        UserRepositoryImpl$isUserUnlocked$$inlined$map$1 userRepositoryImpl$isUserUnlocked$$inlined$map$1 = new UserRepositoryImpl$isUserUnlocked$$inlined$map$1();
        userRepositoryImpl$isUserUnlocked$$inlined$map$1.$this_unsafeTransform$inlined = flowBroadcastFlow$default;
        userRepositoryImpl$isUserUnlocked$$inlined$map$1.this$0 = this;
        userRepositoryImpl$isUserUnlocked$$inlined$map$1.$userHandle$inlined = userHandle;
        VarHandle.storeStoreFence();
        return FlowKt.onStart(userRepositoryImpl$isUserUnlocked$$inlined$map$1, new AnonymousClass2(userHandle, this, null));
    }

    public final Object logOutWithPolicyManager(Continuation continuation) throws Throwable {
        if (((Boolean) this.isPolicyManagerLogoutEnabled.$$delegate_0.getValue()).booleanValue()) {
            Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C08082(null), continuation);
            if (objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objWithContext;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object logOutWithUserManager(SuspendLambda suspendLambda) throws Throwable {
        if (((Boolean) this.isUserManagerLogoutEnabled.$$delegate_0.getValue()).booleanValue()) {
            Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new C08092(null), suspendLambda);
            if (objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objWithContext;
            }
        }
        return Unit.INSTANCE;
    }

    public final void refreshUsers() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
