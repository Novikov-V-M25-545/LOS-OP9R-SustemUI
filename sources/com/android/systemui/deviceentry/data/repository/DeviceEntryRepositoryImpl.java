package com.android.systemui.deviceentry.data.repository;

import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryRepositoryImpl {
    public final StateFlowImpl _isLockscreenEnabled;
    public final CoroutineDispatcher backgroundDispatcher;
    public final StateFlowImpl deviceUnlockStatus;
    public final ReadonlyStateFlow isLockscreenEnabled;
    public final LockPatternUtils lockPatternUtils;
    public final UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryRepositoryImpl$isLockscreenEnabled$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DeviceEntryRepositoryImpl.this.new AnonymousClass2(continuation);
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
            boolean z = !DeviceEntryRepositoryImpl.this.lockPatternUtils.isLockScreenDisabled(DeviceEntryRepositoryImpl.this.userRepository.getSelectedUserInfo().id);
            StateFlowImpl stateFlowImpl = DeviceEntryRepositoryImpl.this._isLockscreenEnabled;
            Boolean boolValueOf = Boolean.valueOf(z);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, boolValueOf);
            return Boolean.valueOf(z);
        }
    }

    public DeviceEntryRepositoryImpl(CoroutineDispatcher coroutineDispatcher, UserRepositoryImpl userRepositoryImpl, LockPatternUtils lockPatternUtils) {
        this.backgroundDispatcher = coroutineDispatcher;
        this.userRepository = userRepositoryImpl;
        this.lockPatternUtils = lockPatternUtils;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this._isLockscreenEnabled = stateFlowImplMutableStateFlow;
        this.isLockscreenEnabled = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.deviceUnlockStatus = StateFlowKt.MutableStateFlow(new DeviceUnlockStatus(false, null));
    }

    public final Object isLockscreenEnabled(ContinuationImpl continuationImpl) {
        return BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuationImpl);
    }
}
