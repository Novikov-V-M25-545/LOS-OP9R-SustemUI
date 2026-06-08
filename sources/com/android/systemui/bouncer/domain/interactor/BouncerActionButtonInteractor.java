package com.android.systemui.bouncer.domain.interactor;

import android.app.ActivityTaskManager;
import android.content.Context;
import android.telecom.TelecomManager;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.util.EmergencyAffordanceManager;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.bouncer.data.repository.EmergencyServicesRepository;
import com.android.systemui.doze.DozeLogger;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.telephony.domain.interactor.TelephonyInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerActionButtonInteractor {
    public final Flow actionButton;
    public final ActivityTaskManager activityTaskManager;
    public final Context applicationContext;
    public final AuthenticationInteractor authenticationInteractor;
    public final CoroutineDispatcher backgroundDispatcher;
    public final DozeLogger dozeLogger;
    public final EmergencyAffordanceManager emergencyAffordanceManager;
    public final BouncerInteractorModule$emergencyDialerIntentFactory$1 emergencyDialerIntentFactory;
    public final MetricsLogger metricsLogger;
    public final MobileConnectionsRepository mobileConnectionsRepository;
    public final EmergencyServicesRepository repository;
    public final Flow secureLockDeviceActionButton;
    public final SecureLockDeviceInteractor secureLockDeviceInteractor;
    public final SelectedUserInteractor selectedUserInteractor;
    public final TelecomManager telecomManager;
    public final TelephonyInteractor telephonyInteractor;

    public BouncerActionButtonInteractor(Context context, CoroutineDispatcher coroutineDispatcher, EmergencyServicesRepository emergencyServicesRepository, MobileConnectionsRepository mobileConnectionsRepository, TelephonyInteractor telephonyInteractor, AuthenticationInteractor authenticationInteractor, SelectedUserInteractor selectedUserInteractor, SecureLockDeviceInteractor secureLockDeviceInteractor, ActivityTaskManager activityTaskManager, TelecomManager telecomManager, EmergencyAffordanceManager emergencyAffordanceManager, BouncerInteractorModule$emergencyDialerIntentFactory$1 bouncerInteractorModule$emergencyDialerIntentFactory$1, MetricsLogger metricsLogger, DozeLogger dozeLogger, Lazy lazy) {
        Flow flowFlowOf;
        this.applicationContext = context;
        this.backgroundDispatcher = coroutineDispatcher;
        this.repository = emergencyServicesRepository;
        this.mobileConnectionsRepository = mobileConnectionsRepository;
        this.telephonyInteractor = telephonyInteractor;
        this.authenticationInteractor = authenticationInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.secureLockDeviceInteractor = secureLockDeviceInteractor;
        this.activityTaskManager = activityTaskManager;
        this.telecomManager = telecomManager;
        this.emergencyAffordanceManager = emergencyAffordanceManager;
        this.emergencyDialerIntentFactory = bouncerInteractorModule$emergencyDialerIntentFactory$1;
        this.metricsLogger = metricsLogger;
        this.dozeLogger = dozeLogger;
        if (telecomManager == null || !telephonyInteractor.repository.hasTelephonyRadio) {
            flowFlowOf = FlowKt.flowOf(null);
        } else {
            ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(getAsUnitFlow(telephonyInteractor.isInCall), getAsUnitFlow(mobileConnectionsRepository.isAnySimSecure()), getAsUnitFlow(authenticationInteractor.authenticationMethod), getAsUnitFlow(emergencyServicesRepository.enableEmergencyCallWhileSimLocked));
            BouncerActionButtonInteractor$special$$inlined$map$1 bouncerActionButtonInteractor$special$$inlined$map$1 = new BouncerActionButtonInteractor$special$$inlined$map$1(0);
            bouncerActionButtonInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
            bouncerActionButtonInteractor$special$$inlined$map$1.this$0 = this;
            VarHandle.storeStoreFence();
            flowFlowOf = FlowKt.distinctUntilChanged(bouncerActionButtonInteractor$special$$inlined$map$1);
        }
        this.actionButton = flowFlowOf;
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge2 = FlowKt.merge(getAsUnitFlow(secureLockDeviceInteractor.showConfirmBiometricAuthButton), getAsUnitFlow(secureLockDeviceInteractor.showTryAgainButton));
        BouncerActionButtonInteractor$special$$inlined$map$1 bouncerActionButtonInteractor$special$$inlined$map$12 = new BouncerActionButtonInteractor$special$$inlined$map$1(1);
        bouncerActionButtonInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge2;
        bouncerActionButtonInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.secureLockDeviceActionButton = FlowKt.distinctUntilChanged(bouncerActionButtonInteractor$special$$inlined$map$12);
    }

    public static BouncerActionButtonInteractor$special$$inlined$map$3 getAsUnitFlow(Flow flow) {
        BouncerActionButtonInteractor$special$$inlined$map$3 bouncerActionButtonInteractor$special$$inlined$map$3 = new BouncerActionButtonInteractor$special$$inlined$map$3();
        bouncerActionButtonInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return bouncerActionButtonInteractor$special$$inlined$map$3;
    }
}
