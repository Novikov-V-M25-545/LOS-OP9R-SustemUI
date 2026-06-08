package com.android.systemui.deviceentry.domain.interactor;

import android.util.Log;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.CoreStartable;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.deviceentry.data.repository.DeviceEntryRepositoryImpl;
import com.android.systemui.deviceentry.shared.model.DeviceEntryRestrictionReason;
import com.android.systemui.deviceentry.shared.model.DeviceUnlockStatus;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.TrustInteractor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceUnlockedInteractor extends ExclusiveActivatable {
    public final AuthenticationInteractor authenticationInteractor;
    public final DeviceEntryBiometricSettingsInteractor biometricSettingsInteractor;
    public final ChannelFlowTransformLatest deviceEntryRestrictionReason;
    public final ChannelFlowTransformLatest deviceUnlockSource;
    public final ReadonlyStateFlow deviceUnlockStatus;
    public final ReadonlyStateFlow faceEnrolledAndEnabled;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 faceOrFingerprintOrTrustEnabled;
    public final ReadonlyStateFlow fingerprintEnrolledAndEnabled;
    public final ReadonlyStateFlow isFullyUnlockedAndReadyToDismissInSecureLockDevice;
    public final DeviceUnlockedInteractor$special$$inlined$map$1 isInLockdown;
    public final ReadonlyStateFlow isSecureLockDeviceEnabled;
    public final KeyguardInteractor keyguardInteractor;
    public final BufferedChannel lockNowRequests;
    public final DeviceUnlockedInteractor$special$$inlined$filter$1 onUnlockFromBouncer;
    public final PowerInteractor powerInteractor;
    public final DeviceEntryRepositoryImpl repository;
    public final UserAwareSecureSettingsRepository secureSettingsRepository;
    public final SystemPropertiesHelper systemPropertiesHelper;
    public final TableLogBuffer tableLogBuffer;
    public final ReadonlyStateFlow trustAgentEnabled;
    public final TrustInteractor trustInteractor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CancelDelayedLock implements LockEvent {
        public final String debugReason;

        public CancelDelayedLock(String str) {
            this.debugReason = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CancelDelayedLock) && Intrinsics.areEqual(this.debugReason, ((CancelDelayedLock) obj).debugReason);
        }

        @Override // com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.LockEvent
        public final String getDebugReason() {
            return this.debugReason;
        }

        public final int hashCode() {
            return this.debugReason.hashCode();
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("CancelDelayedLock(debugReason=", this.debugReason, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface LockEvent {
        String getDebugReason();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LockImmediately implements LockEvent {
        public final String debugReason;

        public LockImmediately(String str) {
            this.debugReason = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LockImmediately) && Intrinsics.areEqual(this.debugReason, ((LockImmediately) obj).debugReason);
        }

        @Override // com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.LockEvent
        public final String getDebugReason() {
            return this.debugReason;
        }

        public final int hashCode() {
            return this.debugReason.hashCode();
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("LockImmediately(debugReason=", this.debugReason, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LockWithDelay implements LockEvent {
        public final String debugReason;

        public LockWithDelay(String str) {
            this.debugReason = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LockWithDelay) && Intrinsics.areEqual(this.debugReason, ((LockWithDelay) obj).debugReason);
        }

        @Override // com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.LockEvent
        public final String getDebugReason() {
            return this.debugReason;
        }

        public final int hashCode() {
            return this.debugReason.hashCode();
        }

        public final String toString() {
            return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("LockWithDelay(debugReason=", this.debugReason, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceEntryRestrictionReason.values().length];
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason = DeviceEntryRestrictionReason.UserLockdown;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason2 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason3 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[12] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason4 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[13] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason5 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[1] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason6 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[11] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason7 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[10] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason8 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[8] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason9 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[9] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason10 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[6] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason11 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[5] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason12 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[2] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason13 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[4] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                DeviceEntryRestrictionReason deviceEntryRestrictionReason14 = DeviceEntryRestrictionReason.UserLockdown;
                iArr[7] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$lockDelay$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return DeviceUnlockedInteractor.this.lockDelay(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06441 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C06441(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            DeviceUnlockedInteractor.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DeviceUnlockedInteractor this$0;

            /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C01151 extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ DeviceUnlockedInteractor this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01151(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = deviceUnlockedInteractor;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    C01151 c01151 = new C01151(this.this$0, continuation);
                    c01151.L$0 = obj;
                    return c01151;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C01151) create((AuthenticationMethodModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    AuthenticationMethodModel authenticationMethodModel = (AuthenticationMethodModel) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (!authenticationMethodModel.isSecure) {
                            Log.d("DeviceUnlockedInteractor", "remaining unlocked because auth method not secure");
                            StateFlowImpl stateFlowImpl = this.this$0.repository.deviceUnlockStatus;
                            DeviceUnlockStatus deviceUnlockStatus = new DeviceUnlockStatus(true, null);
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, deviceUnlockStatus);
                        } else if (authenticationMethodModel.equals(AuthenticationMethodModel.Sim.INSTANCE)) {
                            Log.d("DeviceUnlockedInteractor", "remaining locked because SIM locked");
                            StateFlowImpl stateFlowImpl2 = this.this$0.repository.deviceUnlockStatus;
                            DeviceUnlockStatus deviceUnlockStatus2 = new DeviceUnlockStatus(false, null);
                            stateFlowImpl2.getClass();
                            stateFlowImpl2.updateState(null, deviceUnlockStatus2);
                        } else {
                            DeviceUnlockedInteractor deviceUnlockedInteractor = this.this$0;
                            this.L$0 = null;
                            this.label = 1;
                            if (DeviceUnlockedInteractor.access$handleLockAndUnlockEvents(deviceUnlockedInteractor, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = deviceUnlockedInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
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
                    DeviceUnlockedInteractor deviceUnlockedInteractor = this.this$0;
                    SafeFlow safeFlow = deviceUnlockedInteractor.authenticationInteractor.authenticationMethod;
                    C01151 c01151 = new C01151(deviceUnlockedInteractor, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(safeFlow, c01151, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01162 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DeviceUnlockedInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01162(DeviceUnlockedInteractor deviceUnlockedInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = deviceUnlockedInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01162(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C01162) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DeviceUnlockedInteractor deviceUnlockedInteractor = this.this$0;
                    ReadonlyStateFlow readonlyStateFlow = deviceUnlockedInteractor.deviceUnlockStatus;
                    DeviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1 deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1 = new DeviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1(0);
                    deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
                    VarHandle.storeStoreFence();
                    SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1, deviceUnlockedInteractor.tableLogBuffer, "", "isUnlocked", ((DeviceUnlockStatus) readonlyStateFlow.$$delegate_0.getValue()).isUnlocked);
                    this.label = 1;
                    if (FlowKt.collect(this, safeFlowLogDiffsForTable) == coroutineSingletons) {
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

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DeviceUnlockedInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(DeviceUnlockedInteractor.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C01162(DeviceUnlockedInteractor.this, null), 3);
        }
    }

    public DeviceUnlockedInteractor(AuthenticationInteractor authenticationInteractor, DeviceEntryRepositoryImpl deviceEntryRepositoryImpl, TrustInteractor trustInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, PowerInteractor powerInteractor, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, Lazy lazy, SystemPropertiesHelper systemPropertiesHelper, UserAwareSecureSettingsRepository userAwareSecureSettingsRepository, KeyguardInteractor keyguardInteractor, TableLogBuffer tableLogBuffer, DeviceEntryBypassInteractor deviceEntryBypassInteractor) {
        this.authenticationInteractor = authenticationInteractor;
        this.repository = deviceEntryRepositoryImpl;
        this.trustInteractor = trustInteractor;
        this.powerInteractor = powerInteractor;
        this.biometricSettingsInteractor = deviceEntryBiometricSettingsInteractor;
        this.systemPropertiesHelper = systemPropertiesHelper;
        this.secureSettingsRepository = userAwareSecureSettingsRepository;
        this.keyguardInteractor = keyguardInteractor;
        this.tableLogBuffer = tableLogBuffer;
        ReadonlyStateFlow readonlyStateFlow = deviceEntryBiometricSettingsInteractor.isFaceAuthEnrolledAndEnabled;
        this.faceEnrolledAndEnabled = readonlyStateFlow;
        ReadonlyStateFlow readonlyStateFlow2 = deviceEntryBiometricSettingsInteractor.isFingerprintAuthEnrolledAndEnabled;
        this.fingerprintEnrolledAndEnabled = readonlyStateFlow2;
        ReadonlyStateFlow readonlyStateFlow3 = trustInteractor.isEnrolledAndEnabled;
        this.trustAgentEnabled = readonlyStateFlow3;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(readonlyStateFlow, readonlyStateFlow2, readonlyStateFlow3, DeviceUnlockedInteractor$faceOrFingerprintOrTrustEnabled$3.INSTANCE);
        this.faceOrFingerprintOrTrustEnabled = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, new DeviceUnlockedInteractor$special$$inlined$flatMapLatest$1(null, this, deviceEntryFaceAuthInteractor, deviceEntryFingerprintAuthInteractor));
        this.deviceEntryRestrictionReason = channelFlowTransformLatestTransformLatest;
        int i = 0;
        DeviceUnlockedInteractor$special$$inlined$map$1 deviceUnlockedInteractor$special$$inlined$map$1 = new DeviceUnlockedInteractor$special$$inlined$map$1(i);
        deviceUnlockedInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        deviceUnlockedInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isInLockdown = deviceUnlockedInteractor$special$$inlined$map$1;
        ReadonlyStateFlow readonlyStateFlow4 = ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled;
        this.isSecureLockDeviceEnabled = readonlyStateFlow4;
        this.isFullyUnlockedAndReadyToDismissInSecureLockDevice = ((SecureLockDeviceInteractor) lazy.get()).isFullyUnlockedAndReadyToDismiss;
        ReadonlySharedFlow readonlySharedFlow = authenticationInteractor.onAuthenticationResult;
        DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$1 = new DeviceUnlockedInteractor$special$$inlined$filter$1(i);
        deviceUnlockedInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = readonlySharedFlow;
        VarHandle.storeStoreFence();
        this.onUnlockFromBouncer = deviceUnlockedInteractor$special$$inlined$filter$1;
        this.deviceUnlockSource = FlowKt.transformLatest(readonlyStateFlow4, new DeviceUnlockedInteractor$special$$inlined$flatMapLatest$2(null, this, deviceEntryFingerprintAuthInteractor, deviceEntryFaceAuthInteractor, deviceEntryBypassInteractor));
        this.deviceUnlockStatus = new ReadonlyStateFlow(deviceEntryRepositoryImpl.deviceUnlockStatus);
        this.lockNowRequests = ChannelKt.Channel$default(0, 7, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$handleLockAndUnlockEvents(com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6.getClass()
            boolean r0 = r7 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$1 r0 = (com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$1 r0 = new com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$1
            r0.<init>(r6, r7)
        L1b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            java.lang.String r3 = "stopped watching for lock and unlock events"
            r4 = 1
            java.lang.String r5 = "DeviceUnlockedInteractor"
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L2f
            goto L51
        L2f:
            r6 = move-exception
            goto L59
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = "started watching for lock and unlock events"
            android.util.Log.d(r5, r7)     // Catch: java.lang.Throwable -> L2f
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$2 r7 = new com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$handleLockAndUnlockEvents$2     // Catch: java.lang.Throwable -> L2f
            r2 = 0
            r7.<init>(r6, r2)     // Catch: java.lang.Throwable -> L2f
            r0.label = r4     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r7 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r7)     // Catch: java.lang.Throwable -> L2f
            if (r7 != r1) goto L51
            return r1
        L51:
            kotlinx.coroutines.Job r7 = (kotlinx.coroutines.Job) r7     // Catch: java.lang.Throwable -> L2f
            android.util.Log.d(r5, r3)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L59:
            android.util.Log.d(r5, r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.access$handleLockAndUnlockEvents(com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(6:12|45|13|32|38|39)(2:15|16))(1:17))(4:18|(1:20)(2:21|(3:23|(1:26)|30)(2:36|(2:40|41)))|38|39)|27|43|28|(4:31|32|38|39)|30) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00df, code lost:
    
        r3 = r13;
        r13 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$onLockEvent(com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor r13, com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.LockEvent r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.access$onLockEvent(com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor, com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$LockEvent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object lockDelay(kotlin.coroutines.jvm.internal.ContinuationImpl r18) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.lockDelay(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.C06441
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$1 r0 = (com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.C06441) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$1 r0 = new com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 == r3) goto L30
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            kotlin.KotlinNothingValueException r5 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$2 r6 = new com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor$onActivated$2
            r2 = 0
            r6.<init>(r2)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.DeviceUnlockedInteractor.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Activator implements CoreStartable {
        public final DeviceUnlockedInteractor interactor;

        public Activator(CoroutineScope coroutineScope, DeviceUnlockedInteractor deviceUnlockedInteractor) {
            this.interactor = deviceUnlockedInteractor;
        }

        @Override // com.android.systemui.CoreStartable
        public final void start() {
        }
    }
}
