package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.KairosActivatableKt;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.CombineKt$$ExternalSyntheticLambda10;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstantsImpl;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconViewModelKairos$$ExternalSyntheticLambda12 implements Function2 {
    public /* synthetic */ MobileIconViewModelKairos f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        State stateBuildState;
        MobileIconViewModelKairos mobileIconViewModelKairos = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        if (((Boolean) obj2).booleanValue()) {
            return (CarrierBasedSatelliteViewModelKairosImpl) mobileIconViewModelKairos.satelliteProvider$delegate.getValue();
        }
        MobileIconViewModelKairos$vmProvider$1$1$1 mobileIconViewModelKairos$vmProvider$1$1$1 = new MobileIconViewModelKairos$vmProvider$1$1$1();
        mobileIconViewModelKairos$vmProvider$1$1$1.this$0 = mobileIconViewModelKairos;
        VarHandle.storeStoreFence();
        MobileIconViewModelKairos mobileIconViewModelKairos2 = mobileIconViewModelKairos$vmProvider$1$1$1.this$0;
        int i = mobileIconViewModelKairos2.subscriptionId;
        MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = mobileIconViewModelKairos2.iconInteractor;
        AirplaneModeInteractor airplaneModeInteractor = mobileIconViewModelKairos2.airplaneModeInteractor;
        ConnectivityConstants connectivityConstants = mobileIconViewModelKairos2.constants;
        CellularIconViewModelKairos cellularIconViewModelKairos = new CellularIconViewModelKairos();
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        cellularIconViewModelKairos.$$delegate_0 = kairosBuilderImplKairosBuilder;
        cellularIconViewModelKairos.subscriptionId = i;
        cellularIconViewModelKairos.iconInteractor = mobileIconInteractorKairosImpl;
        ConnectivityConstantsImpl connectivityConstantsImpl = (ConnectivityConstantsImpl) connectivityConstants;
        final int i2 = 0;
        if (connectivityConstantsImpl.hasDataCapabilities) {
            CellularIconViewModelKairos$$ExternalSyntheticLambda0 cellularIconViewModelKairos$$ExternalSyntheticLambda0 = new CellularIconViewModelKairos$$ExternalSyntheticLambda0(0);
            cellularIconViewModelKairos$$ExternalSyntheticLambda0.f$0 = airplaneModeInteractor;
            cellularIconViewModelKairos$$ExternalSyntheticLambda0.f$1 = cellularIconViewModelKairos;
            VarHandle.storeStoreFence();
            stateBuildState = kairosBuilderImplKairosBuilder.buildState(cellularIconViewModelKairos$$ExternalSyntheticLambda0);
        } else {
            stateBuildState = StateKt.stateOf(Boolean.FALSE);
        }
        cellularIconViewModelKairos.isVisible = stateBuildState;
        StateInit signalLevelIcon = mobileIconInteractorKairosImpl.getSignalLevelIcon();
        State networkName = mobileIconInteractorKairosImpl.getNetworkName();
        CellularIconViewModelKairos$$ExternalSyntheticLambda1 cellularIconViewModelKairos$$ExternalSyntheticLambda1 = new CellularIconViewModelKairos$$ExternalSyntheticLambda1();
        VarHandle.storeStoreFence();
        cellularIconViewModelKairos.contentDescription = CombineKt.combine(signalLevelIcon, networkName, cellularIconViewModelKairos$$ExternalSyntheticLambda1);
        StateInit stateInitIsDataConnected = mobileIconInteractorKairosImpl.isDataConnected();
        State stateIsDataEnabled = mobileIconInteractorKairosImpl.isDataEnabled();
        State alwaysShowDataRatIcon = mobileIconInteractorKairosImpl.getAlwaysShowDataRatIcon();
        State mobileIsDefault = mobileIconInteractorKairosImpl.getMobileIsDefault();
        State carrierNetworkChangeActive = mobileIconInteractorKairosImpl.getCarrierNetworkChangeActive();
        CellularIconViewModelKairos$$ExternalSyntheticLambda2 cellularIconViewModelKairos$$ExternalSyntheticLambda2 = new CellularIconViewModelKairos$$ExternalSyntheticLambda2();
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("combine5"), "combine5");
        CombineKt$$ExternalSyntheticLambda10 combineKt$$ExternalSyntheticLambda10 = new CombineKt$$ExternalSyntheticLambda10();
        combineKt$$ExternalSyntheticLambda10.f$0 = nameData;
        combineKt$$ExternalSyntheticLambda10.f$1 = stateInitIsDataConnected;
        combineKt$$ExternalSyntheticLambda10.f$2 = stateIsDataEnabled;
        combineKt$$ExternalSyntheticLambda10.f$3 = alwaysShowDataRatIcon;
        combineKt$$ExternalSyntheticLambda10.f$4 = mobileIsDefault;
        combineKt$$ExternalSyntheticLambda10.f$5 = carrierNetworkChangeActive;
        combineKt$$ExternalSyntheticLambda10.f$6 = cellularIconViewModelKairos$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        StateInit stateInit = new StateInit(new Init(nameData, combineKt$$ExternalSyntheticLambda10));
        final int i3 = 1;
        CellularIconViewModelKairos$$ExternalSyntheticLambda0 cellularIconViewModelKairos$$ExternalSyntheticLambda02 = new CellularIconViewModelKairos$$ExternalSyntheticLambda0(1);
        cellularIconViewModelKairos$$ExternalSyntheticLambda02.f$1 = cellularIconViewModelKairos;
        cellularIconViewModelKairos$$ExternalSyntheticLambda02.f$0 = stateInit;
        VarHandle.storeStoreFence();
        cellularIconViewModelKairos.onActivated(cellularIconViewModelKairos$$ExternalSyntheticLambda02);
        cellularIconViewModelKairos.networkTypeIcon = CombineKt.combine(mobileIconInteractorKairosImpl.getNetworkTypeIconGroup(), stateInit, new CellularIconViewModelKairos$$ExternalSyntheticLambda4());
        cellularIconViewModelKairos.networkTypeBackground = StateKt.map(mobileIconInteractorKairosImpl.getShowSliceAttribution(), new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModelKairos$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj3, Object obj4) {
                Icon.Resource resource;
                switch (i2) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        if (zBooleanValue) {
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background_updated, null);
                        } else {
                            if (!zBooleanValue) {
                                return null;
                            }
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background, null);
                        }
                        return resource;
                    case 1:
                        DataActivityModel dataActivityModel = (DataActivityModel) obj4;
                        return Boolean.valueOf(dataActivityModel != null ? dataActivityModel.hasActivityIn : false);
                    case 2:
                        DataActivityModel dataActivityModel2 = (DataActivityModel) obj4;
                        return Boolean.valueOf(dataActivityModel2 != null ? dataActivityModel2.hasActivityOut : false);
                    default:
                        DataActivityModel dataActivityModel3 = (DataActivityModel) obj4;
                        if (dataActivityModel3 != null && (dataActivityModel3.hasActivityIn || dataActivityModel3.hasActivityOut)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        State stateIsRoaming = mobileIconInteractorKairosImpl.isRoaming();
        final int i4 = 2;
        CellularIconViewModelKairos$$ExternalSyntheticLambda0 cellularIconViewModelKairos$$ExternalSyntheticLambda03 = new CellularIconViewModelKairos$$ExternalSyntheticLambda0(2);
        cellularIconViewModelKairos$$ExternalSyntheticLambda03.f$0 = stateIsRoaming;
        cellularIconViewModelKairos$$ExternalSyntheticLambda03.f$1 = cellularIconViewModelKairos;
        VarHandle.storeStoreFence();
        cellularIconViewModelKairos.onActivated(cellularIconViewModelKairos$$ExternalSyntheticLambda03);
        cellularIconViewModelKairos.roaming = stateIsRoaming;
        State stateStateOf = !connectivityConstantsImpl.shouldShowActivityConfig ? StateKt.stateOf(null) : mobileIconInteractorKairosImpl.getActivity();
        cellularIconViewModelKairos.activityInVisible = StateKt.map(stateStateOf, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModelKairos$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj3, Object obj4) {
                Icon.Resource resource;
                switch (i3) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        if (zBooleanValue) {
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background_updated, null);
                        } else {
                            if (!zBooleanValue) {
                                return null;
                            }
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background, null);
                        }
                        return resource;
                    case 1:
                        DataActivityModel dataActivityModel = (DataActivityModel) obj4;
                        return Boolean.valueOf(dataActivityModel != null ? dataActivityModel.hasActivityIn : false);
                    case 2:
                        DataActivityModel dataActivityModel2 = (DataActivityModel) obj4;
                        return Boolean.valueOf(dataActivityModel2 != null ? dataActivityModel2.hasActivityOut : false);
                    default:
                        DataActivityModel dataActivityModel3 = (DataActivityModel) obj4;
                        if (dataActivityModel3 != null && (dataActivityModel3.hasActivityIn || dataActivityModel3.hasActivityOut)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        cellularIconViewModelKairos.activityOutVisible = StateKt.map(stateStateOf, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModelKairos$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj3, Object obj4) {
                Icon.Resource resource;
                switch (i4) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        if (zBooleanValue) {
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background_updated, null);
                        } else {
                            if (!zBooleanValue) {
                                return null;
                            }
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background, null);
                        }
                        return resource;
                    case 1:
                        DataActivityModel dataActivityModel = (DataActivityModel) obj4;
                        return Boolean.valueOf(dataActivityModel != null ? dataActivityModel.hasActivityIn : false);
                    case 2:
                        DataActivityModel dataActivityModel2 = (DataActivityModel) obj4;
                        return Boolean.valueOf(dataActivityModel2 != null ? dataActivityModel2.hasActivityOut : false);
                    default:
                        DataActivityModel dataActivityModel3 = (DataActivityModel) obj4;
                        if (dataActivityModel3 != null && (dataActivityModel3.hasActivityIn || dataActivityModel3.hasActivityOut)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        final int i5 = 3;
        cellularIconViewModelKairos.activityContainerVisible = StateKt.map(stateStateOf, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModelKairos$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj3, Object obj4) {
                Icon.Resource resource;
                switch (i5) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                        if (zBooleanValue) {
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background_updated, null);
                        } else {
                            if (!zBooleanValue) {
                                return null;
                            }
                            resource = new Icon.Resource(R.drawable.mobile_network_type_background, null);
                        }
                        return resource;
                    case 1:
                        DataActivityModel dataActivityModel = (DataActivityModel) obj4;
                        return Boolean.valueOf(dataActivityModel != null ? dataActivityModel.hasActivityIn : false);
                    case 2:
                        DataActivityModel dataActivityModel2 = (DataActivityModel) obj4;
                        return Boolean.valueOf(dataActivityModel2 != null ? dataActivityModel2.hasActivityOut : false);
                    default:
                        DataActivityModel dataActivityModel3 = (DataActivityModel) obj4;
                        if (dataActivityModel3 != null && (dataActivityModel3.hasActivityIn || dataActivityModel3.hasActivityOut)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                }
            }
        });
        VarHandle.storeStoreFence();
        cellularIconViewModelKairos.activate(buildScope);
        return cellularIconViewModelKairos;
    }
}
