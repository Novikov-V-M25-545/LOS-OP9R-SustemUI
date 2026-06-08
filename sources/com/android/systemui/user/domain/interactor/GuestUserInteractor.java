package com.android.systemui.user.domain.interactor;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.os.UserManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.GuestResetOrExitSessionReceiver;
import com.android.systemui.GuestResumeSessionReceiver;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GuestUserInteractor {
    public final Context applicationContext;
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher backgroundDispatcher;
    public final DevicePolicyManager devicePolicyManager;
    public final DeviceProvisionedController deviceProvisionedController;
    public final boolean isGuestUserAutoCreated;
    public final boolean isGuestUserResetting;
    public final CoroutineDispatcher mainDispatcher;
    public final UserManager manager;
    public final RefreshUsersScheduler refreshUsersScheduler;
    public final UserRepositoryImpl repository;
    public final UiEventLogger uiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return GuestUserInteractor.this.guaranteePresent(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$onDeviceBootCompleted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08101 extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        int label;

        public C08101(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GuestUserInteractor.this.new C08101(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08101) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (GuestUserInteractor.this.isDeviceAllowedToAddGuest()) {
                    GuestUserInteractor guestUserInteractor = GuestUserInteractor.this;
                    this.label = 1;
                    if (guestUserInteractor.guaranteePresent(this) != coroutineSingletons) {
                        return unit;
                    }
                } else {
                    GuestUserInteractor guestUserInteractor2 = GuestUserInteractor.this;
                    this.L$0 = guestUserInteractor2;
                    this.I$0 = 0;
                    this.label = 2;
                    CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                    cancellableContinuationImpl.initCancellability();
                    GuestUserInteractor$onDeviceBootCompleted$1$1$callback$1 guestUserInteractor$onDeviceBootCompleted$1$1$callback$1 = new GuestUserInteractor$onDeviceBootCompleted$1$1$callback$1();
                    guestUserInteractor$onDeviceBootCompleted$1$1$callback$1.$continuation = cancellableContinuationImpl;
                    guestUserInteractor$onDeviceBootCompleted$1$1$callback$1.this$0 = guestUserInteractor2;
                    VarHandle.storeStoreFence();
                    ((DeviceProvisionedControllerImpl) guestUserInteractor2.deviceProvisionedController).addCallback(guestUserInteractor$onDeviceBootCompleted$1$1$callback$1);
                    if (cancellableContinuationImpl.getResult() != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            if (GuestUserInteractor.this.isDeviceAllowedToAddGuest()) {
                GuestUserInteractor guestUserInteractor3 = GuestUserInteractor.this;
                this.L$0 = null;
                this.label = 3;
                if (guestUserInteractor3.guaranteePresent(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$remove$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08111 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C08111(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return GuestUserInteractor.this.remove(0, 0, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$remove$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserInfo $currentUser;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(UserInfo userInfo, Continuation continuation) {
            super(2, continuation);
            this.$currentUser = userInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GuestUserInteractor.this.new AnonymousClass3(this.$currentUser, continuation);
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
            return new Integer(GuestUserInteractor.this.manager.removeUserWhenPossible(UserHandle.of(this.$currentUser.id), false));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.GuestUserInteractor$remove$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserInfo $currentUser;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(UserInfo userInfo, Continuation continuation) {
            super(2, continuation);
            this.$currentUser = userInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GuestUserInteractor.this.new AnonymousClass4(this.$currentUser, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new Integer(GuestUserInteractor.this.manager.removeUserWhenPossible(UserHandle.of(this.$currentUser.id), false));
        }
    }

    public GuestUserInteractor(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, UserManager userManager, UserRepositoryImpl userRepositoryImpl, DeviceProvisionedController deviceProvisionedController, DevicePolicyManager devicePolicyManager, RefreshUsersScheduler refreshUsersScheduler, UiEventLogger uiEventLogger, GuestResumeSessionReceiver guestResumeSessionReceiver, GuestResetOrExitSessionReceiver guestResetOrExitSessionReceiver) {
        this.applicationContext = context;
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.manager = userManager;
        this.repository = userRepositoryImpl;
        this.deviceProvisionedController = deviceProvisionedController;
        this.devicePolicyManager = devicePolicyManager;
        this.refreshUsersScheduler = refreshUsersScheduler;
        this.uiEventLogger = uiEventLogger;
        this.isGuestUserAutoCreated = userRepositoryImpl.isGuestUserAutoCreated;
        this.isGuestUserResetting = userRepositoryImpl.isGuestUserResetting;
        if (context.getUserId() == 0) {
            ((UserTrackerImpl) guestResumeSessionReceiver.mUserTracker).addCallback(guestResumeSessionReceiver.mUserChangedCallback, guestResumeSessionReceiver.mMainExecutor);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.GUEST_RESET");
            intentFilter.addAction("android.intent.action.GUEST_EXIT");
            guestResetOrExitSessionReceiver.mBroadcastDispatcher.registerReceiver(guestResetOrExitSessionReceiver, intentFilter, null, UserHandle.SYSTEM);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object guaranteePresent(kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.systemui.user.domain.interactor.GuestUserInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$1 r0 = (com.android.systemui.user.domain.interactor.GuestUserInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$1 r0 = new com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlinx.coroutines.CoroutineDispatcher r3 = r8.backgroundDispatcher
            r4 = 2
            r5 = 0
            r6 = 1
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            if (r2 == 0) goto L3f
            if (r2 == r6) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r8 = r0.L$0
            android.content.pm.UserInfo r8 = (android.content.pm.UserInfo) r8
            kotlin.ResultKt.throwOnFailure(r9)
            return r7
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L57
        L3f:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = r8.isDeviceAllowedToAddGuest()
            if (r9 != 0) goto L49
            goto L7a
        L49:
            com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$guestUser$1 r9 = new com.android.systemui.user.domain.interactor.GuestUserInteractor$guaranteePresent$guestUser$1
            r9.<init>(r8, r5)
            r0.label = r6
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r3, r9, r0)
            if (r9 != r1) goto L57
            goto L79
        L57:
            android.content.pm.UserInfo r9 = (android.content.pm.UserInfo) r9
            if (r9 != 0) goto L7a
            r0.L$0 = r5
            r0.label = r4
            com.android.systemui.user.data.repository.UserRepositoryImpl r9 = r8.repository
            java.util.concurrent.atomic.AtomicBoolean r9 = r9.isGuestUserCreationScheduled
            r2 = 0
            boolean r9 = r9.compareAndSet(r2, r6)
            if (r9 != 0) goto L6c
        L6a:
            r8 = r7
            goto L77
        L6c:
            com.android.systemui.user.domain.interactor.GuestUserInteractor$scheduleCreation$2 r9 = new com.android.systemui.user.domain.interactor.GuestUserInteractor$scheduleCreation$2
            r9.<init>(r8, r5)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r3, r9, r0)
            if (r8 != r1) goto L6a
        L77:
            if (r8 != r1) goto L7a
        L79:
            return r1
        L7a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.GuestUserInteractor.guaranteePresent(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final boolean isDeviceAllowedToAddGuest() {
        return ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).deviceProvisioned.get() && !this.devicePolicyManager.isDeviceManaged();
    }

    public final void onDeviceBootCompleted() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C08101(null), 7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x01d0, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r13, r2, r3) != r4) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object remove(int r18, int r19, kotlin.jvm.functions.Function1 r20, kotlin.jvm.functions.Function0 r21, kotlin.jvm.functions.Function1 r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 559
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.GuestUserInteractor.remove(int, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
