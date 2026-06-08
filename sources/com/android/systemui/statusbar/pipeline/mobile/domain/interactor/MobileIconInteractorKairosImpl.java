package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import com.android.settingslib.mobile.MobileIconCarrierIdOverridesImpl;
import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileIconInteractorKairosImpl implements KairosActivatable {
    public /* synthetic */ KairosBuilderImpl $$delegate_0;
    public StateInit alwaysShowDataRatIcon;
    public MobileIconCarrierIdOverridesImpl carrierIdOverrides;
    public StateInit carrierName;
    public StateInit cellularIcon;
    public StateInit cellularShownLevel;
    public MobileConnectionRepositoryKairos connectionRepository;
    public Context context;
    public StateInit defaultNetworkType;
    public StateInit isDataConnected;
    public State isDataEnabled;
    public State isForceHidden;
    public StateInit isRoaming;
    public StateInit isSingleCarrier;
    public StateInit level;
    public StateInit mobileIsDefault;
    public StateInit networkName;
    public StateInit networkTypeIconGroup;
    public StateInit satelliteIcon;
    public StateInit showExclamationMark;
    public StateInit showSliceAttribution;
    public StateInit signalLevelIcon;

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }

    public final State getActivity() {
        return this.connectionRepository.getDataActivityDirection();
    }

    public final State getAlwaysShowDataRatIcon() {
        return this.alwaysShowDataRatIcon;
    }

    public final State getCarrierNetworkChangeActive() {
        return this.connectionRepository.getCarrierNetworkChangeActive();
    }

    public final State getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    public final State getNetworkName() {
        return this.networkName;
    }

    public final StateInit getNetworkTypeIconGroup() {
        return this.networkTypeIconGroup;
    }

    public final StateInit getShowSliceAttribution() {
        return this.showSliceAttribution;
    }

    public final StateInit getSignalLevelIcon() {
        return this.signalLevelIcon;
    }

    public final int getSubscriptionId() {
        return this.connectionRepository.getSubId();
    }

    public final TableLogBuffer getTableLogBuffer() {
        return this.connectionRepository.getTableLogBuffer();
    }

    public final State isAllowedDuringAirplaneMode() {
        return this.connectionRepository.isAllowedDuringAirplaneMode();
    }

    public final StateInit isDataConnected() {
        return this.isDataConnected;
    }

    public final State isDataEnabled() {
        return this.isDataEnabled;
    }

    public final State isForceHidden() {
        return this.isForceHidden;
    }

    public final State isNonTerrestrial() {
        return this.connectionRepository.isNonTerrestrial();
    }

    public final State isRoaming() {
        return this.isRoaming;
    }

    public final void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }
}
