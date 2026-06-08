package com.android.systemui.user.domain.interactor;

import android.R;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.SystemUISecondaryUserService;
import com.android.systemui.accessibility.keygesture.domain.KeyGestureDialogInteractor$$ExternalSyntheticLambda0;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.telephony.domain.interactor.TelephonyInteractor;
import com.android.systemui.user.CreateUserActivity;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$2;
import com.android.systemui.user.domain.model.ShowDialogRequestModel;
import com.android.systemui.user.shared.model.UserActionModel;
import com.android.systemui.user.ui.dialog.DialogShowerImpl;
import com.android.systemui.user.utils.MultiUserActionsEvent;
import com.android.systemui.util.kotlin.WithPrev;
import com.android.systemui.utils.UserRestrictionChecker;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserSwitcherInteractor {
    public final StateFlowImpl _dialogDismissRequests;
    public final StateFlowImpl _dialogShowRequests;
    public final ActivityManager activityManager;
    public final ActivityStarter activityStarter;
    public final Context applicationContext;
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher backgroundDispatcher;
    public final MutexImpl callbackMutex = MutexKt.Mutex(false);
    public final Set callbacks = new LinkedHashSet();
    public final ReadonlyStateFlow dialogDismissRequests;
    public final ReadonlyStateFlow dialogShowRequests;
    public final FeatureFlags featureFlags;
    public final GuestUserInteractor guestUserInteractor;
    public final HeadlessSystemUserModeImpl headlessSystemUserMode;
    public final boolean isGuestUserAutoCreated;
    public final boolean isGuestUserResetting;
    public final KeyguardInteractor keyguardInteractor;
    public final KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback;
    public final CoroutineDispatcher mainDispatcher;
    public final UserManager manager;
    public final ProcessWrapper processWrapper;
    public final RefreshUsersScheduler refreshUsersScheduler;
    public final UserRepositoryImpl repository;
    public final ReadonlyStateFlow selectedUserRecord;
    public final UiEventLogger uiEventLogger;
    public final UserSwitcherInteractor$special$$inlined$map$1 userInfos;
    public final UserLogoutInteractor userLogoutInteractor;
    public final ReadonlyStateFlow userRecords;
    public final UserRestrictionChecker userRestrictionChecker;

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserSwitcherInteractor.this.refreshUsersScheduler.refreshIfNotPaused();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(3, (Continuation) obj3);
            anonymousClass4.L$0 = (Intent) obj;
            anonymousClass4.L$1 = (WithPrev) obj2;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Intent intent = (Intent) this.L$0;
            WithPrev withPrev = (WithPrev) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new Pair(intent, withPrev.previousValue);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass5 anonymousClass5 = UserSwitcherInteractor.this.new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Intent intent = (Intent) pair.component1();
                UserInfo userInfo = (UserInfo) pair.component2();
                UserSwitcherInteractor userSwitcherInteractor = UserSwitcherInteractor.this;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 1;
                if (UserSwitcherInteractor.access$onBroadcastReceived(userSwitcherInteractor, intent, userInfo, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ KeyguardUpdateMonitor $keyguardUpdateMonitor;
        int label;
        final /* synthetic */ UserSwitcherInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ KeyguardUpdateMonitor $keyguardUpdateMonitor;
            int label;
            final /* synthetic */ UserSwitcherInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(KeyguardUpdateMonitor keyguardUpdateMonitor, UserSwitcherInteractor userSwitcherInteractor, Continuation continuation) {
                super(2, continuation);
                this.$keyguardUpdateMonitor = keyguardUpdateMonitor;
                this.this$0 = userSwitcherInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$keyguardUpdateMonitor, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$keyguardUpdateMonitor.registerCallback(this.this$0.keyguardUpdateMonitorCallback);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(KeyguardUpdateMonitor keyguardUpdateMonitor, UserSwitcherInteractor userSwitcherInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = userSwitcherInteractor;
            this.$keyguardUpdateMonitor = keyguardUpdateMonitor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass6(this.$keyguardUpdateMonitor, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UserSwitcherInteractor userSwitcherInteractor = this.this$0;
                CoroutineDispatcher coroutineDispatcher = userSwitcherInteractor.mainDispatcher;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$keyguardUpdateMonitor, userSwitcherInteractor, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface UserCallback {
        default boolean isEvictable() {
            return false;
        }

        void onUserStateChanged();
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$addCallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08121 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserCallback $callback;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08121(UserCallback userCallback, Continuation continuation) {
            super(2, continuation);
            this.$callback = userCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new C08121(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08121) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UserSwitcherInteractor userSwitcherInteractor;
            Mutex mutex;
            UserCallback userCallback;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                userSwitcherInteractor = UserSwitcherInteractor.this;
                MutexImpl mutexImpl = userSwitcherInteractor.callbackMutex;
                UserCallback userCallback2 = this.$callback;
                this.L$0 = mutexImpl;
                this.L$1 = userSwitcherInteractor;
                this.L$2 = userCallback2;
                this.I$0 = 0;
                this.label = 1;
                if (mutexImpl.lock(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                mutex = mutexImpl;
                userCallback = userCallback2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                userCallback = (UserCallback) this.L$2;
                userSwitcherInteractor = (UserSwitcherInteractor) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                userSwitcherInteractor.callbacks.add(userCallback);
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08131 extends ContinuationImpl {
        int I$0;
        int I$1;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public C08131(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UserSwitcherInteractor.this.canSwitchUsers(0, this, false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $selectedUserId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, Continuation continuation) {
            super(2, continuation);
            this.$selectedUserId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new AnonymousClass2(this.$selectedUserId, continuation);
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
            return new Integer(UserSwitcherInteractor.this.manager.getUserSwitchability(UserHandle.of(this.$selectedUserId)));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$executeAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C08141 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((UserSwitcherInteractor) this.receiver).showDialog((ShowDialogRequestModel) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$executeAction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C08152 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((UserSwitcherInteractor) this.receiver).dismissDialog();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$executeAction$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08164 extends SuspendLambda implements Function2 {
        int label;

        public C08164(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new C08164(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C08164 c08164 = (C08164) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c08164.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserSwitcherInteractor.this.userLogoutInteractor.logOut();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$exitGuestUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C08171 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((UserSwitcherInteractor) this.receiver).showDialog((ShowDialogRequestModel) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$exitGuestUser$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C08182 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((UserSwitcherInteractor) this.receiver).dismissDialog();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$exitGuestUser$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((UserSwitcherInteractor) this.receiver).switchUser(((Number) obj).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$getUserImage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08191 extends ContinuationImpl {
        int I$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C08191(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UserSwitcherInteractor.this.getUserImage(0, this, false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08201 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C08201(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UserSwitcherInteractor.this.isAnyUserUnlocked(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$removeCallback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08211 extends SuspendLambda implements Function2 {
        final /* synthetic */ UserCallback $callback;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08211(UserCallback userCallback, Continuation continuation) {
            super(2, continuation);
            this.$callback = userCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new C08211(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08211) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UserSwitcherInteractor userSwitcherInteractor;
            Mutex mutex;
            UserCallback userCallback;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                userSwitcherInteractor = UserSwitcherInteractor.this;
                MutexImpl mutexImpl = userSwitcherInteractor.callbackMutex;
                UserCallback userCallback2 = this.$callback;
                this.L$0 = mutexImpl;
                this.L$1 = userSwitcherInteractor;
                this.L$2 = userCallback2;
                this.I$0 = 0;
                this.label = 1;
                if (mutexImpl.lock(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                mutex = mutexImpl;
                userCallback = userCallback2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                userCallback = (UserCallback) this.L$2;
                userSwitcherInteractor = (UserSwitcherInteractor) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                userSwitcherInteractor.callbacks.remove(userCallback);
                mutex.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                mutex.unlock(null);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$removeGuestUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08221 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $guestUserId;
        final /* synthetic */ int $targetUserId;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$removeGuestUser$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final /* synthetic */ class C04681 extends FunctionReferenceImpl implements Function1 {
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((UserSwitcherInteractor) this.receiver).showDialog((ShowDialogRequestModel) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$removeGuestUser$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ((UserSwitcherInteractor) this.receiver).dismissDialog();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$removeGuestUser$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1 {
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((UserSwitcherInteractor) this.receiver).switchUser(((Number) obj).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08221(int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$guestUserId = i;
            this.$targetUserId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new C08221(this.$guestUserId, this.$targetUserId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08221) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GuestUserInteractor guestUserInteractor = UserSwitcherInteractor.this.guestUserInteractor;
                int i2 = this.$guestUserId;
                int i3 = this.$targetUserId;
                C04681 c04681 = new C04681(1, UserSwitcherInteractor.this, UserSwitcherInteractor.class, "showDialog", "showDialog(Lcom/android/systemui/user/domain/model/ShowDialogRequestModel;)V", 0);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0, UserSwitcherInteractor.this, UserSwitcherInteractor.class, "dismissDialog", "dismissDialog()V", 0);
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(1, UserSwitcherInteractor.this, UserSwitcherInteractor.class, "switchUser", "switchUser(I)V", 0);
                this.label = 1;
                if (guestUserInteractor.remove(i2, i3, c04681, anonymousClass2, anonymousClass3, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$selectUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C08231 extends FunctionReferenceImpl implements Function3 {
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            ((UserSwitcherInteractor) this.receiver).exitGuestUser(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Boolean) obj3).booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$selectUser$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C08242 extends FunctionReferenceImpl implements Function3 {
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            ((UserSwitcherInteractor) this.receiver).exitGuestUser(((Number) obj).intValue(), ((Number) obj2).intValue(), ((Boolean) obj3).booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$switchUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08251 extends SuspendLambda implements Function2 {
        final /* synthetic */ Runnable $runnable;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$switchUser$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04691 extends SuspendLambda implements Function2 {
            final /* synthetic */ Runnable $runnable;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04691(Runnable runnable, Continuation continuation) {
                super(2, continuation);
                this.$runnable = runnable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04691(this.$runnable, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C04691 c04691 = (C04691) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c04691.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$runnable.run();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08251(Runnable runnable, Continuation continuation) {
            super(2, continuation);
            this.$runnable = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserSwitcherInteractor.this.new C08251(this.$runnable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08251) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcher = UserSwitcherInteractor.this.backgroundDispatcher;
                C04691 c04691 = new C04691(this.$runnable, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcher, c04691, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toUserModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08261 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C08261(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return UserSwitcherInteractor.this.toUserModel(null, 0, false, this);
        }
    }

    public UserSwitcherInteractor(Context context, UserRepositoryImpl userRepositoryImpl, ActivityStarter activityStarter, KeyguardInteractor keyguardInteractor, FeatureFlags featureFlags, UserManager userManager, HeadlessSystemUserModeImpl headlessSystemUserModeImpl, CoroutineScope coroutineScope, TelephonyInteractor telephonyInteractor, BroadcastDispatcher broadcastDispatcher, KeyguardUpdateMonitor keyguardUpdateMonitor, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, ActivityManager activityManager, RefreshUsersScheduler refreshUsersScheduler, GuestUserInteractor guestUserInteractor, UiEventLogger uiEventLogger, UserRestrictionChecker userRestrictionChecker, ProcessWrapper processWrapper, UserLogoutInteractor userLogoutInteractor) {
        this.applicationContext = context;
        this.repository = userRepositoryImpl;
        this.activityStarter = activityStarter;
        this.keyguardInteractor = keyguardInteractor;
        this.featureFlags = featureFlags;
        this.manager = userManager;
        this.headlessSystemUserMode = headlessSystemUserModeImpl;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        this.mainDispatcher = coroutineDispatcher2;
        this.activityManager = activityManager;
        this.refreshUsersScheduler = refreshUsersScheduler;
        this.guestUserInteractor = guestUserInteractor;
        this.uiEventLogger = uiEventLogger;
        this.userRestrictionChecker = userRestrictionChecker;
        this.processWrapper = processWrapper;
        this.userLogoutInteractor = userLogoutInteractor;
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = userRepositoryImpl.userInfos;
        UserSwitcherInteractor$special$$inlined$map$1 userSwitcherInteractor$special$$inlined$map$1 = new UserSwitcherInteractor$special$$inlined$map$1();
        userSwitcherInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
        VarHandle.storeStoreFence();
        this.userInfos = userSwitcherInteractor$special$$inlined$map$1;
        UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$2 = userRepositoryImpl.selectedUserInfo;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowKt.combine(userSwitcherInteractor$special$$inlined$map$1, userRepositoryImpl$special$$inlined$map$2, getActions(), userRepositoryImpl.userSwitcherSettings, new UserSwitcherInteractor$userRecords$1(this, null)), new UserSwitcherInteractor$userRecords$2(this, null));
        ArrayList arrayList = new ArrayList();
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.userRecords = FlowKt.stateIn(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, coroutineScope, startedEagerly, arrayList);
        UserSwitcherInteractor$special$$inlined$map$2 userSwitcherInteractor$special$$inlined$map$2 = new UserSwitcherInteractor$special$$inlined$map$2(0);
        userSwitcherInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = userRepositoryImpl$special$$inlined$map$2;
        userSwitcherInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.selectedUserRecord = FlowKt.stateIn(userSwitcherInteractor$special$$inlined$map$2, coroutineScope, startedEagerly, null);
        this.isGuestUserAutoCreated = guestUserInteractor.isGuestUserAutoCreated;
        this.isGuestUserResetting = guestUserInteractor.isGuestUserResetting;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._dialogShowRequests = stateFlowImplMutableStateFlow;
        this.dialogShowRequests = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._dialogDismissRequests = stateFlowImplMutableStateFlow2;
        this.dialogDismissRequests = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        UserSwitcherInteractor$keyguardUpdateMonitorCallback$1 userSwitcherInteractor$keyguardUpdateMonitorCallback$1 = new UserSwitcherInteractor$keyguardUpdateMonitorCallback$1();
        userSwitcherInteractor$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = userSwitcherInteractor$keyguardUpdateMonitorCallback$1;
        refreshUsersScheduler.refreshIfNotPaused();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(telephonyInteractor.callState), new AnonymousClass1(null)), coroutineScope);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_ADDED");
        intentFilter.addAction("android.intent.action.USER_REMOVED");
        intentFilter.addAction("android.intent.action.USER_INFO_CHANGED");
        intentFilter.addAction("android.intent.action.USER_SWITCHED");
        intentFilter.addAction("android.intent.action.USER_STOPPED");
        intentFilter.addAction("android.intent.action.USER_UNLOCKED");
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        FlowKt.launchIn(FlowKt.onEach(FlowKt.flowCombine(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, UserHandle.SYSTEM, new KeyGestureDialogInteractor$$ExternalSyntheticLambda0(), 12), com.android.systemui.util.kotlin.FlowKt.pairwise(userRepositoryImpl$special$$inlined$map$2, null), new AnonymousClass4(3, null)), new AnonymousClass5(null)), coroutineScope);
        restartSecondaryService(userRepositoryImpl.getSelectedUserInfo().id);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass6(keyguardUpdateMonitor, this, null), 7);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$onBroadcastReceived(com.android.systemui.user.domain.interactor.UserSwitcherInteractor r11, android.content.Intent r12, android.content.pm.UserInfo r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.access$onBroadcastReceived(com.android.systemui.user.domain.interactor.UserSwitcherInteractor, android.content.Intent, android.content.pm.UserInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$toRecord(com.android.systemui.user.domain.interactor.UserSwitcherInteractor r23, android.content.pm.UserInfo r24, int r25, kotlin.coroutines.jvm.internal.ContinuationImpl r26) throws java.lang.Throwable {
        /*
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r26
            r0.getClass()
            boolean r4 = r3 instanceof com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$1
            if (r4 == 0) goto L1e
            r4 = r3
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$1 r4 = (com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1e
            int r5 = r5 - r6
            r4.label = r5
            goto L23
        L1e:
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$1 r4 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$toRecord$1
            r4.<init>(r0, r3)
        L23:
            java.lang.Object r3 = r4.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r6 = r4.label
            r7 = 0
            r8 = 1
            if (r6 == 0) goto L4a
            if (r6 != r8) goto L42
            int r0 = r4.I$1
            java.lang.Object r1 = r4.L$2
            android.os.UserManager r1 = (android.os.UserManager) r1
            java.lang.Object r2 = r4.L$1
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r4 = r4.L$0
            android.content.pm.UserInfo r4 = (android.content.pm.UserInfo) r4
            kotlin.ResultKt.throwOnFailure(r3)
            r11 = r4
            goto L70
        L42:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4a:
            kotlin.ResultKt.throwOnFailure(r3)
            android.content.Context r3 = r0.applicationContext
            android.os.UserManager r6 = r0.manager
            int r9 = r1.id
            if (r9 != r2) goto L57
            r9 = r8
            goto L58
        L57:
            r9 = r7
        L58:
            r4.L$0 = r1
            r4.L$1 = r3
            r4.L$2 = r6
            r4.I$0 = r2
            r4.I$1 = r9
            r4.label = r8
            java.lang.Object r0 = r0.canSwitchUsers(r2, r4, r7)
            if (r0 != r5) goto L6b
            return r5
        L6b:
            r11 = r1
            r2 = r3
            r1 = r6
            r3 = r0
            r0 = r9
        L70:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r0 == 0) goto L7a
            r14 = r8
            goto L7b
        L7a:
            r14 = r7
        L7b:
            boolean r13 = r11.isGuest()
            com.android.systemui.user.data.source.UserRecord r10 = new com.android.systemui.user.data.source.UserRecord
            boolean r0 = r11.isGuest()
            r4 = 0
            if (r0 == 0) goto L8a
        L88:
            r12 = r4
            goto La3
        L8a:
            int r0 = r11.id
            android.graphics.Bitmap r0 = r1.getUserIcon(r0)
            if (r0 != 0) goto L93
            goto L88
        L93:
            android.content.res.Resources r1 = r2.getResources()
            r2 = 2131167220(0x7f0707f4, float:1.7948707E38)
            int r1 = r1.getDimensionPixelSize(r2)
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createScaledBitmap(r0, r1, r1, r8)
            goto L88
        La3:
            if (r3 != 0) goto Lad
            if (r14 == 0) goto Laa
            if (r13 != 0) goto Laa
            goto Lad
        Laa:
            r17 = r7
            goto Laf
        Lad:
            r17 = r8
        Laf:
            r21 = 0
            r22 = 1968(0x7b0, float:2.758E-42)
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.access$toRecord(com.android.systemui.user.domain.interactor.UserSwitcherInteractor, android.content.pm.UserInfo, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007a, code lost:
    
        if (r15 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f5, code lost:
    
        if (r15 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f7, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f5 -> B:40:0x00f8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$toUserModels(com.android.systemui.user.domain.interactor.UserSwitcherInteractor r11, java.util.List r12, int r13, boolean r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.access$toUserModels(com.android.systemui.user.domain.interactor.UserSwitcherInteractor, java.util.List, int, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void addCallback(UserCallback userCallback) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C08121(userCallback, null), 7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
    
        if (r12 == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object canSwitchUsers(int r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12, boolean r13) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.android.systemui.user.domain.interactor.UserSwitcherInteractor.C08131
            if (r0 == 0) goto L13
            r0 = r12
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$1 r0 = (com.android.systemui.user.domain.interactor.UserSwitcherInteractor.C08131) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$1 r0 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 0
            kotlinx.coroutines.CoroutineDispatcher r5 = r10.backgroundDispatcher
            r6 = 3
            r7 = 2
            r8 = 1
            if (r2 == 0) goto L4c
            if (r2 == r8) goto L44
            if (r2 == r7) goto L3a
            if (r2 != r6) goto L32
            kotlin.ResultKt.throwOnFailure(r12)
            goto La6
        L32:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3a:
            boolean r11 = r0.Z$1
            boolean r13 = r0.Z$0
            int r2 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7e
        L44:
            boolean r13 = r0.Z$0
            int r11 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L61
        L4c:
            kotlin.ResultKt.throwOnFailure(r12)
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$isHeadlessSystemUserMode$1 r12 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$isHeadlessSystemUserMode$1
            r12.<init>(r10, r4)
            r0.I$0 = r11
            r0.Z$0 = r13
            r0.label = r8
            java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r5, r12, r0)
            if (r12 != r1) goto L61
            goto La5
        L61:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r13 == 0) goto L8b
            if (r12 == 0) goto L8b
            r0.I$0 = r11
            r0.Z$0 = r13
            r0.Z$1 = r12
            r0.label = r7
            java.lang.Object r2 = r10.isAnyUserUnlocked(r0)
            if (r2 != r1) goto L7a
            goto La5
        L7a:
            r9 = r2
            r2 = r11
            r11 = r12
            r12 = r9
        L7e:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L89
            r12 = r11
            r11 = r2
            goto L8b
        L89:
            r12 = r3
            goto L8e
        L8b:
            r2 = r11
            r11 = r12
            r12 = r8
        L8e:
            if (r12 == 0) goto Laf
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$2 r7 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$canSwitchUsers$2
            r7.<init>(r2, r4)
            r0.I$0 = r2
            r0.Z$0 = r13
            r0.Z$1 = r11
            r0.I$1 = r12
            r0.label = r6
            java.lang.Object r12 = kotlinx.coroutines.BuildersKt.withContext(r5, r7, r0)
            if (r12 != r1) goto La6
        La5:
            return r1
        La6:
            java.lang.Number r12 = (java.lang.Number) r12
            int r10 = r12.intValue()
            if (r10 != 0) goto Laf
            r3 = r8
        Laf:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r3)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.canSwitchUsers(int, kotlin.coroutines.jvm.internal.ContinuationImpl, boolean):java.lang.Object");
    }

    public final void dismissDialog() {
        StateFlowImpl stateFlowImpl = this._dialogDismissRequests;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, Unit.INSTANCE);
    }

    public final void executeAction(UserActionModel userActionModel, DialogShowerImpl dialogShowerImpl) {
        int iOrdinal = userActionModel.ordinal();
        if (iOrdinal == 0) {
            this.uiEventLogger.log(MultiUserActionsEvent.CREATE_GUEST_FROM_USER_SWITCHER);
            C08141 c08141 = new C08141(1, this, UserSwitcherInteractor.class, "showDialog", "showDialog(Lcom/android/systemui/user/domain/model/ShowDialogRequestModel;)V", 0);
            C08152 c08152 = new C08152(0, this, UserSwitcherInteractor.class, "dismissDialog", "dismissDialog()V", 0);
            UserSwitcherInteractor$$ExternalSyntheticLambda0 userSwitcherInteractor$$ExternalSyntheticLambda0 = new UserSwitcherInteractor$$ExternalSyntheticLambda0();
            userSwitcherInteractor$$ExternalSyntheticLambda0.f$0 = this;
            userSwitcherInteractor$$ExternalSyntheticLambda0.f$1 = dialogShowerImpl;
            VarHandle.storeStoreFence();
            GuestUserInteractor guestUserInteractor = this.guestUserInteractor;
            CoroutineTracingKt.launchTraced$default(guestUserInteractor.applicationScope, null, null, null, new GuestUserInteractor$createAndSwitchTo$1(guestUserInteractor, c08141, c08152, userSwitcherInteractor$$ExternalSyntheticLambda0, null), 7);
            return;
        }
        if (iOrdinal == 1) {
            this.uiEventLogger.log(MultiUserActionsEvent.CREATE_USER_FROM_USER_SWITCHER);
            UserInfo selectedUserInfo = this.repository.getSelectedUserInfo();
            dismissDialog();
            Context context = this.applicationContext;
            boolean zIsKeyguardShowing = this.keyguardInteractor.repository.isKeyguardShowing();
            int i = CreateUserActivity.$r8$clinit;
            Intent intent = new Intent(context, (Class<?>) CreateUserActivity.class);
            intent.addFlags(335544320);
            intent.putExtra("extra_is_keyguard_showing", zIsKeyguardShowing);
            this.activityStarter.startActivity(intent, true, null, true, selectedUserInfo.getUserHandle());
            return;
        }
        ActivityStarter activityStarter = this.activityStarter;
        if (iOrdinal == 2) {
            this.uiEventLogger.log(MultiUserActionsEvent.CREATE_RESTRICTED_USER_FROM_USER_SWITCHER);
            dismissDialog();
            activityStarter.startActivity(new Intent().setAction("android.os.action.CREATE_SUPERVISED_USER").setPackage(this.applicationContext.getString(R.string.config_vendorColorModesRestoreHint)).addFlags(268435456), true);
        } else if (iOrdinal == 3) {
            activityStarter.startActivity(new Intent("android.settings.USER_SETTINGS"), true);
        } else {
            if (iOrdinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
            dismissDialog();
            CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C08164(null), 7);
        }
    }

    public final void exitGuestUser(int i, int i2, boolean z) {
        C08171 c08171 = new C08171(1, this, UserSwitcherInteractor.class, "showDialog", "showDialog(Lcom/android/systemui/user/domain/model/ShowDialogRequestModel;)V", 0);
        C08182 c08182 = new C08182(0, this, UserSwitcherInteractor.class, "dismissDialog", "dismissDialog()V", 0);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(1, this, UserSwitcherInteractor.class, "switchUser", "switchUser(I)V", 0);
        GuestUserInteractor guestUserInteractor = this.guestUserInteractor;
        UserInfo selectedUserInfo = guestUserInteractor.repository.getSelectedUserInfo();
        int i3 = selectedUserInfo.id;
        if (i3 != i) {
            Log.w("GuestUserInteractor", MutableVectorKt$$ExternalSyntheticOutline0.m(i, i3, "User requesting to start a new session (", ") is not current user (", ")"));
            return;
        }
        if (selectedUserInfo.isGuest()) {
            CoroutineTracingKt.launchTraced$default(guestUserInteractor.applicationScope, null, null, null, new GuestUserInteractor$exit$1(guestUserInteractor, i2, selectedUserInfo, z, c08171, c08182, anonymousClass3, null), 7);
            return;
        }
        Log.w("GuestUserInteractor", "User requesting to start a new session (" + i + ") is not a guest");
    }

    public final Flow getActions() {
        UserRepositoryImpl userRepositoryImpl = this.repository;
        return FlowKt.flowOn(FlowKt.combine(userRepositoryImpl.selectedUserInfo, this.userInfos, userRepositoryImpl.userSwitcherSettings, this.keyguardInteractor.isKeyguardShowing, new UserSwitcherInteractor$actions$1(this, null)), this.backgroundDispatcher);
    }

    public final UserSwitcherInteractor$special$$inlined$map$2 getSelectedUser() {
        UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$2 = this.repository.selectedUserInfo;
        UserSwitcherInteractor$special$$inlined$map$2 userSwitcherInteractor$special$$inlined$map$2 = new UserSwitcherInteractor$special$$inlined$map$2(1);
        userSwitcherInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = userRepositoryImpl$special$$inlined$map$2;
        userSwitcherInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        return userSwitcherInteractor$special$$inlined$map$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getUserImage(int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6, boolean r7) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.user.domain.interactor.UserSwitcherInteractor.C08191
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$getUserImage$1 r0 = (com.android.systemui.user.domain.interactor.UserSwitcherInteractor.C08191) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$getUserImage$1 r0 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$getUserImage$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            int r5 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            if (r7 == 0) goto L4a
            android.content.Context r4 = r4.applicationContext
            r5 = 2131232368(0x7f080670, float:1.8080843E38)
            android.graphics.drawable.Drawable r4 = r4.getDrawable(r5)
            if (r4 == 0) goto L42
            return r4
        L42:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Required value was null."
            r4.<init>(r5)
            throw r4
        L4a:
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$getUserImage$userIcon$1 r6 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$getUserImage$userIcon$1
            r2 = 0
            r6.<init>(r4, r5, r2)
            r0.Z$0 = r7
            r0.I$0 = r5
            r0.label = r3
            kotlinx.coroutines.CoroutineDispatcher r7 = r4.backgroundDispatcher
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r6, r0)
            if (r6 != r1) goto L5f
            return r1
        L5f:
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            if (r6 == 0) goto L69
            android.graphics.drawable.BitmapDrawable r4 = new android.graphics.drawable.BitmapDrawable
            r4.<init>(r6)
            return r4
        L69:
            android.content.Context r4 = r4.applicationContext
            android.content.res.Resources r4 = r4.getResources()
            r6 = 0
            android.graphics.drawable.Drawable r4 = com.android.internal.util.UserIcons.getDefaultUserIcon(r4, r5, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.getUserImage(int, kotlin.coroutines.jvm.internal.ContinuationImpl, boolean):java.lang.Object");
    }

    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 getUsers() {
        UserRepositoryImpl userRepositoryImpl = this.repository;
        return FlowKt.combine(this.userInfos, userRepositoryImpl.selectedUserInfo, userRepositoryImpl.userSwitcherSettings, new UserSwitcherInteractor$users$1(this, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        if (r9 == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0081 -> B:27:0x0084). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object isAnyUserUnlocked(kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.systemui.user.domain.interactor.UserSwitcherInteractor.C08201
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$1 r0 = (com.android.systemui.user.domain.interactor.UserSwitcherInteractor.C08201) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$1 r0 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$3
            android.content.pm.UserInfo r5 = (android.content.pm.UserInfo) r5
            java.lang.Object r5 = r0.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$0
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L84
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            kotlin.ResultKt.throwOnFailure(r9)
            android.os.UserManager r9 = r8.manager
            java.util.List r9 = r9.getAliveUsers()
            if (r9 == 0) goto L51
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L51
        L4f:
            r3 = r4
            goto L91
        L51:
            java.util.Iterator r9 = r9.iterator()
            r5 = r9
            r2 = r4
        L57:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L4f
            java.lang.Object r9 = r5.next()
            android.content.pm.UserInfo r9 = (android.content.pm.UserInfo) r9
            int r6 = r9.id
            if (r6 == 0) goto L8e
            com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$2$1 r6 = new com.android.systemui.user.domain.interactor.UserSwitcherInteractor$isAnyUserUnlocked$2$1
            r7 = 0
            r6.<init>(r8, r9, r7)
            r0.L$0 = r7
            r0.L$1 = r5
            r0.L$2 = r7
            r0.L$3 = r7
            r0.I$0 = r2
            r0.I$1 = r4
            r0.label = r3
            kotlinx.coroutines.CoroutineDispatcher r9 = r8.backgroundDispatcher
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r6, r0)
            if (r9 != r1) goto L84
            return r1
        L84:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L8e
            r9 = r3
            goto L8f
        L8e:
            r9 = r4
        L8f:
            if (r9 == 0) goto L57
        L91:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.isAnyUserUnlocked(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void removeCallback(UserCallback userCallback) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C08211(userCallback, null), 7);
    }

    public final void removeGuestUser(int i) {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C08221(i, -10000, null), 7);
    }

    public final void restartSecondaryService(int i) {
        if (this.manager.isUserRunning(i)) {
            Intent intent = new Intent(this.applicationContext, (Class<?>) SystemUISecondaryUserService.class);
            UserRepositoryImpl userRepositoryImpl = this.repository;
            int i2 = userRepositoryImpl.secondaryUserId;
            if (i2 != -10000) {
                this.applicationContext.stopServiceAsUser(intent, UserHandle.of(i2));
                userRepositoryImpl.secondaryUserId = -10000;
            }
            if (i == Process.myUserHandle().getIdentifier() || ProcessWrapper.isSystemUser()) {
                return;
            }
            this.applicationContext.startServiceAsUser(intent, UserHandle.of(i));
            userRepositoryImpl.secondaryUserId = i;
        }
    }

    public final void selectUser(int i, DialogShowerImpl dialogShowerImpl) {
        UserRepositoryImpl userRepositoryImpl = this.repository;
        UserInfo selectedUserInfo = userRepositoryImpl.getSelectedUserInfo();
        int i2 = selectedUserInfo.id;
        KeyguardInteractor keyguardInteractor = this.keyguardInteractor;
        if (i == i2 && selectedUserInfo.isGuest()) {
            showDialog(new ShowDialogRequestModel.ShowExitGuestDialog(selectedUserInfo.id, userRepositoryImpl.lastSelectedNonGuestUserId, selectedUserInfo.isEphemeral(), keyguardInteractor.repository.isKeyguardShowing(), new C08231(3, this, UserSwitcherInteractor.class, "exitGuestUser", "exitGuestUser(IIZ)V", 0), dialogShowerImpl));
        } else {
            if (selectedUserInfo.isGuest()) {
                showDialog(new ShowDialogRequestModel.ShowExitGuestDialog(selectedUserInfo.id, i, selectedUserInfo.isEphemeral(), keyguardInteractor.repository.isKeyguardShowing(), new C08242(3, this, UserSwitcherInteractor.class, "exitGuestUser", "exitGuestUser(IIZ)V", 0), dialogShowerImpl));
                return;
            }
            if (dialogShowerImpl != null) {
                dialogShowerImpl.dismiss();
            }
            switchUser(i);
        }
    }

    public final void showDialog(ShowDialogRequestModel showDialogRequestModel) {
        this._dialogShowRequests.setValue(showDialogRequestModel);
    }

    public final void showUserSwitcher(Context context, Expandable expandable) {
        if (((FeatureFlagsClassicDebug) this.featureFlags).isEnabled(Flags.FULL_SCREEN_USER_SWITCHER)) {
            ShowDialogRequestModel.ShowUserSwitcherFullscreenDialog showUserSwitcherFullscreenDialog = new ShowDialogRequestModel.ShowUserSwitcherFullscreenDialog(7, null);
            showUserSwitcherFullscreenDialog.expandable = expandable;
            showUserSwitcherFullscreenDialog.context = context;
            VarHandle.storeStoreFence();
            showDialog(showUserSwitcherFullscreenDialog);
            return;
        }
        ShowDialogRequestModel.ShowUserSwitcherDialog showUserSwitcherDialog = new ShowDialogRequestModel.ShowUserSwitcherDialog(7, null);
        showUserSwitcherDialog.expandable = expandable;
        showUserSwitcherDialog.context = context;
        VarHandle.storeStoreFence();
        showDialog(showUserSwitcherDialog);
    }

    public final void switchUser(int i) {
        RefreshUsersScheduler refreshUsersScheduler = this.refreshUsersScheduler;
        CoroutineTracingKt.launchTraced$default(refreshUsersScheduler.applicationScope, null, refreshUsersScheduler.mainDispatcher, null, new RefreshUsersScheduler$pause$1(refreshUsersScheduler, null), 5);
        UserSwitcherInteractor$switchUser$runnable$1 userSwitcherInteractor$switchUser$runnable$1 = new UserSwitcherInteractor$switchUser$runnable$1();
        userSwitcherInteractor$switchUser$runnable$1.this$0 = this;
        userSwitcherInteractor$switchUser$runnable$1.$userId = i;
        VarHandle.storeStoreFence();
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C08251(userSwitcherInteractor$switchUser$runnable$1, null), 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object toUserModel(android.content.pm.UserInfo r19, int r20, boolean r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.toUserModel(android.content.pm.UserInfo, int, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.android.systemui.user.domain.interactor.UserSwitcherInteractor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$toRecord(com.android.systemui.user.domain.interactor.UserSwitcherInteractor r25, com.android.systemui.user.shared.model.UserActionModel r26, int r27, boolean r28, kotlin.coroutines.jvm.internal.ContinuationImpl r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.user.domain.interactor.UserSwitcherInteractor.access$toRecord(com.android.systemui.user.domain.interactor.UserSwitcherInteractor, com.android.systemui.user.shared.model.UserActionModel, int, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
