package com.android.systemui.keyguard.data.repository;

import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryFingerprintAuthRepositoryImpl implements DeviceEntryFingerprintAuthRepository {
    public final AuthController authController;
    public final ReadonlyStateFlow isEngaged;
    public final Lazy isLockedOut$delegate;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final CoroutineDispatcher mainDispatcher;
    public final ReadonlySharedFlow shouldUpdateIndicatorVisibility;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepositoryImpl$isRunning$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DeviceEntryFingerprintAuthRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1 deviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1 = new DeviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1();
                deviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                DeviceEntryFingerprintAuthRepositoryImpl.this.keyguardUpdateMonitor.registerCallback(deviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1);
                Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(DeviceEntryFingerprintAuthRepositoryImpl.this.keyguardUpdateMonitor.isFingerprintDetectionRunning()));
                if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                    Log.e("DeviceEntryFingerprintAuthRepositoryImpl", "Failed to send Initial fingerprint running state - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                }
                DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl = DeviceEntryFingerprintAuthRepositoryImpl.this;
                DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 = new DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0(5);
                deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0.f$1 = deviceEntryFingerprintAuthRepositoryImpl;
                deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0.f$0 = deviceEntryFingerprintAuthRepositoryImpl$isRunning$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    public DeviceEntryFingerprintAuthRepositoryImpl(AuthController authController, KeyguardUpdateMonitor keyguardUpdateMonitor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.authController = authController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mainDispatcher = coroutineDispatcher;
        int i = 0;
        DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 = new DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0(i);
        deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0.f$0 = coroutineScope;
        deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.isLockedOut$delegate = LazyKt__LazyJVMKt.lazy(deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0);
        Flow authenticationStatus = getAuthenticationStatus();
        DeviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1 deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1 = new DeviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1(i);
        deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = authenticationStatus;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1);
        DeviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1 deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$12 = new DeviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$1(1);
        deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
        VarHandle.storeStoreFence();
        this.isEngaged = FlowKt.stateIn(deviceEntryFingerprintAuthRepositoryImpl$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
        this.shouldUpdateIndicatorVisibility = FlowKt.shareIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 1);
    }

    public final Flow getAuthenticationStatus() {
        return FlowKt.buffer$default(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceEntryFingerprintAuthRepositoryImpl$authenticationStatus$1(this, null)), this.mainDispatcher), 4, 2);
    }

    public final Flow getAvailableFpSensorType() {
        return this.authController.mAllFingerprintAuthenticatorsRegistered ? FlowKt.flowOf(getFpSensorType()) : FlowConflatedKt.conflatedCallbackFlow(new DeviceEntryFingerprintAuthRepositoryImpl$availableFpSensorType$1(this, null));
    }

    public final BiometricType getFpSensorType() {
        AuthController authController = this.authController;
        if (authController.isUdfpsSupported()) {
            return BiometricType.UNDER_DISPLAY_FINGERPRINT;
        }
        List list = authController.mSidefpsProps;
        if (list != null && !list.isEmpty()) {
            return BiometricType.SIDE_FINGERPRINT;
        }
        List list2 = authController.mFpProps;
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((FingerprintSensorPropertiesInternal) it.next()).sensorType == 1) {
                    return BiometricType.REAR_FINGERPRINT;
                }
            }
        }
        List list3 = authController.mFpProps;
        if (list3 == null) {
            return null;
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            if (((FingerprintSensorPropertiesInternal) it2.next()).sensorType == 0) {
                return BiometricType.OTHER_FINGERPRINT;
            }
        }
        return null;
    }

    public final Flow isRunning() {
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), this.mainDispatcher);
    }
}
