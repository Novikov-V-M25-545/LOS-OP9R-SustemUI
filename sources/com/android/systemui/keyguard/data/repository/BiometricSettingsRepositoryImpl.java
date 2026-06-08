package com.android.systemui.keyguard.data.repository;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.IntentFilter;
import android.hardware.biometrics.BiometricManager;
import android.os.UserHandle;
import android.util.Log;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl;
import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.shared.model.AuthenticationFlags;
import com.android.systemui.keyguard.shared.model.DevicePosture;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$2;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricSettingsRepositoryImpl implements Dumpable {
    public final ReadonlyStateFlow areBiometricsEnabledForDeviceEntryFromUserSetting;
    public final ChannelFlowTransformLatest authenticationFlags;
    public final Flow devicePolicyChangedForAllUsers;
    public final Map faceEnabledForUser;
    public final Map fingerprintEnabledForUser;
    public final BiometricSettingsRepositoryImpl$special$$inlined$map$1 isCurrentUserInLockdown;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isFaceAuthCurrentlyAllowed;
    public final ReadonlyStateFlow isFaceAuthEnrolledAndEnabled;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 isFaceAuthSupportedInCurrentPosture;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isFaceAuthenticationEnabled;
    public final ChannelFlowTransformLatest isFaceBiometricsAllowed;
    public final ChannelFlowTransformLatest isFaceEnabledForCurrentUser;
    public final ChannelFlowTransformLatest isFaceEnrolled;
    public final ReadonlyStateFlow isFingerprintAuthCurrentlyAllowed;
    public final ChannelFlowTransformLatest isFingerprintBiometricAllowed;
    public final ChannelFlowTransformLatest isFingerprintEnabledByDevicePolicy;
    public final ChannelFlowTransformLatest isFingerprintEnabledForCurrentUser;
    public final ChannelFlowTransformLatest isFingerprintEnrolled;
    public final ReadonlyStateFlow isFingerprintEnrolledAndEnabled;
    public final ReadonlyStateFlow isNonStrongBiometricAllowed;
    public final ReadonlyStateFlow isStrongBiometricAllowed;
    public final BiometricSettingsRepositoryImpl$special$$inlined$map$1 requiresPrimaryAuthForSecureLockDevice;
    public final BiometricSettingsRepositoryImpl$special$$inlined$map$1 requiresStrongBiometricAuthForSecureLockDevice;
    public final UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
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
            Log.d("BiometricsRepositoryImpl", "isFaceAuthSupportedInCurrentPosture value changed to: " + z);
            return Unit.INSTANCE;
        }
    }

    public BiometricSettingsRepositoryImpl(Context context, LockPatternUtils lockPatternUtils, BroadcastDispatcher broadcastDispatcher, AuthController authController, UserRepositoryImpl userRepositoryImpl, DevicePolicyManager devicePolicyManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, BiometricManager biometricManager, DevicePostureRepositoryImpl devicePostureRepositoryImpl, FacePropertyRepositoryImpl facePropertyRepositoryImpl, FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl, MobileConnectionsRepository mobileConnectionsRepository, DumpManager dumpManager) {
        Flow flowFlowOf;
        this.userRepository = userRepositoryImpl;
        new LinkedHashMap();
        this.fingerprintEnabledForUser = new LinkedHashMap();
        this.faceEnabledForUser = new LinkedHashMap();
        StrongAuthTracker strongAuthTracker = new StrongAuthTracker(context);
        strongAuthTracker.userRepository = userRepositoryImpl;
        UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$2 = userRepositoryImpl.selectedUserInfo;
        UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$22 = userRepositoryImpl.selectedUserInfo;
        StrongAuthTracker$special$$inlined$map$1 strongAuthTracker$special$$inlined$map$1 = new StrongAuthTracker$special$$inlined$map$1(0);
        strongAuthTracker$special$$inlined$map$1.$this_unsafeTransform$inlined = userRepositoryImpl$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(strongAuthTracker$special$$inlined$map$1);
        strongAuthTracker._authFlags = StateFlowKt.MutableStateFlow(new AuthenticationFlags(userRepositoryImpl.getSelectedUserInfo().id, strongAuthTracker.getStrongAuthForUser(userRepositoryImpl.getSelectedUserInfo().id)));
        strongAuthTracker._nonStrongBiometricAllowed = StateFlowKt.MutableStateFlow(new Pair(Integer.valueOf(userRepositoryImpl.getSelectedUserInfo().id), Boolean.valueOf(strongAuthTracker.isNonStrongBiometricAllowedAfterIdleTimeout(userRepositoryImpl.getSelectedUserInfo().id))));
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(flowDistinctUntilChanged, new StrongAuthTracker$special$$inlined$flatMapLatest$1(null, strongAuthTracker));
        strongAuthTracker.currentUserAuthFlags = channelFlowTransformLatestTransformLatest;
        StrongAuthTracker$special$$inlined$map$2 strongAuthTracker$special$$inlined$map$2 = new StrongAuthTracker$special$$inlined$map$2();
        strongAuthTracker$special$$inlined$map$2.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        strongAuthTracker$special$$inlined$map$2.this$0 = strongAuthTracker;
        VarHandle.storeStoreFence();
        strongAuthTracker.isStrongBiometricAllowed = strongAuthTracker$special$$inlined$map$2;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(FlowKt.transformLatest(flowDistinctUntilChanged, new StrongAuthTracker$special$$inlined$flatMapLatest$2(null, strongAuthTracker)), strongAuthTracker$special$$inlined$map$2, new StrongAuthTracker$isNonStrongBiometricAllowed$2(3, null));
        strongAuthTracker.isNonStrongBiometricAllowed = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        VarHandle.storeStoreFence();
        this.authenticationFlags = channelFlowTransformLatestTransformLatest;
        BiometricSettingsRepositoryImpl$special$$inlined$map$1 biometricSettingsRepositoryImpl$special$$inlined$map$1 = new BiometricSettingsRepositoryImpl$special$$inlined$map$1(0);
        biometricSettingsRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        VarHandle.storeStoreFence();
        this.isCurrentUserInLockdown = biometricSettingsRepositoryImpl$special$$inlined$map$1;
        BiometricSettingsRepositoryImpl$special$$inlined$map$1 biometricSettingsRepositoryImpl$special$$inlined$map$12 = new BiometricSettingsRepositoryImpl$special$$inlined$map$1(1);
        biometricSettingsRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        VarHandle.storeStoreFence();
        this.requiresPrimaryAuthForSecureLockDevice = biometricSettingsRepositoryImpl$special$$inlined$map$12;
        BiometricSettingsRepositoryImpl$special$$inlined$map$1 biometricSettingsRepositoryImpl$special$$inlined$map$13 = new BiometricSettingsRepositoryImpl$special$$inlined$map$1(2);
        biometricSettingsRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        VarHandle.storeStoreFence();
        this.requiresStrongBiometricAuthForSecureLockDevice = biometricSettingsRepositoryImpl$special$$inlined$map$13;
        Log.d("BiometricsRepositoryImpl", "Registering StrongAuthTracker");
        lockPatternUtils.registerStrongAuthTracker(strongAuthTracker);
        dumpManager.registerDumpable(this);
        DevicePosture.Companion companion = DevicePosture.Companion;
        int integer = context.getResources().getInteger(R.integer.config_face_auth_supported_posture);
        companion.getClass();
        DevicePosture posture = DevicePosture.Companion.toPosture(integer);
        if (posture == DevicePosture.UNKNOWN) {
            flowFlowOf = FlowKt.flowOf(Boolean.TRUE);
        } else {
            Flow currentDevicePosture = devicePostureRepositoryImpl.getCurrentDevicePosture();
            BiometricSettingsRepositoryImpl$special$$inlined$map$4 biometricSettingsRepositoryImpl$special$$inlined$map$4 = new BiometricSettingsRepositoryImpl$special$$inlined$map$4();
            biometricSettingsRepositoryImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = currentDevicePosture;
            biometricSettingsRepositoryImpl$special$$inlined$map$4.$configFaceAuthSupportedPosture$inlined = posture;
            VarHandle.storeStoreFence();
            flowFlowOf = biometricSettingsRepositoryImpl$special$$inlined$map$4;
        }
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(flowFlowOf, new AnonymousClass2(2, null));
        this.isFaceAuthSupportedInCurrentPosture = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        BiometricSettingsRepositoryImpl$special$$inlined$map$1 biometricSettingsRepositoryImpl$special$$inlined$map$14 = new BiometricSettingsRepositoryImpl$special$$inlined$map$1(3);
        biometricSettingsRepositoryImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = userRepositoryImpl$special$$inlined$map$22;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(biometricSettingsRepositoryImpl$special$$inlined$map$14);
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED"), UserHandle.ALL, 12);
        this.devicePolicyChangedForAllUsers = flowBroadcastFlow$default;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest2 = FlowKt.transformLatest(flowDistinctUntilChanged2, new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$1(null, authController));
        this.isFingerprintEnrolled = channelFlowTransformLatestTransformLatest2;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest3 = FlowKt.transformLatest(flowDistinctUntilChanged2, new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$2(null, authController));
        this.isFaceEnrolled = channelFlowTransformLatestTransformLatest3;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest4 = FlowKt.transformLatest(userRepositoryImpl$special$$inlined$map$22, new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$3(this, null));
        this.isFingerprintEnabledForCurrentUser = channelFlowTransformLatestTransformLatest4;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest5 = FlowKt.transformLatest(userRepositoryImpl$special$$inlined$map$22, new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$4(this, null));
        this.isFaceEnabledForCurrentUser = channelFlowTransformLatestTransformLatest5;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2 = FlowKt.flowCombine(channelFlowTransformLatestTransformLatest5, FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowKt.onStart(FlowKt.flowCombine(flowDistinctUntilChanged2, flowBroadcastFlow$default, new BiometricSettingsRepositoryImpl$isFaceEnabledByDevicePolicy$1(devicePolicyManager, null)), new BiometricSettingsRepositoryImpl$isFaceEnabledByDevicePolicy$2(devicePolicyManager, this, null)), coroutineDispatcher)), new BiometricSettingsRepositoryImpl$isFaceAuthenticationEnabled$1(3, null));
        this.isFaceAuthenticationEnabled = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach2 = FlowKt.onEach(FlowKt.callbackFlow(new BiometricSettingsRepositoryImpl$areBiometricsEnabledForDeviceEntryFromUserSetting$1(biometricManager, null)), new BiometricSettingsRepositoryImpl$areBiometricsEnabledForDeviceEntryFromUserSetting$2(this, null));
        Boolean bool = Boolean.FALSE;
        Triple triple = new Triple(0, bool, 0);
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.areBiometricsEnabledForDeviceEntryFromUserSetting = FlowKt.stateIn(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach2, coroutineScope, startedEagerly, triple);
        this.isStrongBiometricAllowed = FlowKt.stateIn(strongAuthTracker$special$$inlined$map$2, coroutineScope, startedEagerly, Boolean.valueOf(strongAuthTracker.isBiometricAllowedForUser(true, userRepositoryImpl.getSelectedUserInfo().id)));
        this.isNonStrongBiometricAllowed = FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, coroutineScope, startedEagerly, Boolean.valueOf(strongAuthTracker.isBiometricAllowedForUser(false, userRepositoryImpl.getSelectedUserInfo().id)));
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest6 = FlowKt.transformLatest(fingerprintPropertyRepositoryImpl.strength, new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$5(this, null));
        this.isFingerprintBiometricAllowed = channelFlowTransformLatestTransformLatest6;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest7 = FlowKt.transformLatest(facePropertyRepositoryImpl.sensorInfo, new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$6(this, null));
        this.isFaceBiometricsAllowed = channelFlowTransformLatestTransformLatest7;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest8 = FlowKt.transformLatest(flowDistinctUntilChanged2, new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$7(null, this, coroutineDispatcher, devicePolicyManager));
        this.isFingerprintEnabledByDevicePolicy = channelFlowTransformLatestTransformLatest8;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.combine(channelFlowTransformLatestTransformLatest2, channelFlowTransformLatestTransformLatest4, channelFlowTransformLatestTransformLatest8, new BiometricSettingsRepositoryImpl$isFingerprintEnrolledAndEnabled$1(4, null)), coroutineScope, startedEagerly, bool);
        this.isFingerprintEnrolledAndEnabled = readonlyStateFlowStateIn;
        this.isFingerprintAuthCurrentlyAllowed = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlowStateIn, channelFlowTransformLatestTransformLatest6, new BiometricSettingsRepositoryImpl$isFingerprintAuthCurrentlyAllowed$1(3, null)), coroutineScope, startedEagerly, bool);
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.combine(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2, channelFlowTransformLatestTransformLatest3, mobileConnectionsRepository.isAnySimSecure(), new BiometricSettingsRepositoryImpl$isFaceAuthEnrolledAndEnabled$1(4, null)), coroutineScope, startedEagerly, bool);
        this.isFaceAuthEnrolledAndEnabled = readonlyStateFlowStateIn2;
        this.isFaceAuthCurrentlyAllowed = FlowKt.combine(readonlyStateFlowStateIn2, channelFlowTransformLatestTransformLatest7, flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, new BiometricSettingsRepositoryImpl$isFaceAuthCurrentlyAllowed$1(4, null));
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("isFingerprintEnrolledAndEnabled=", this.isFingerprintEnrolledAndEnabled.$$delegate_0.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("isFingerprintAuthCurrentlyAllowed=", this.isFingerprintAuthCurrentlyAllowed.$$delegate_0.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("isNonStrongBiometricAllowed=", this.isNonStrongBiometricAllowed.$$delegate_0.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("isStrongBiometricAllowed=", this.isStrongBiometricAllowed.$$delegate_0.getValue(), printWriter);
    }
}
