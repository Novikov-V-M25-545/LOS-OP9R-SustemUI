package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.satellite.ui.model.SatelliteIconModel;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconsInteractorKairosImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl = this.f$0;
                ConnectivityRepositoryImpl connectivityRepositoryImpl = (ConnectivityRepositoryImpl) this.f$1;
                StateInit stateInit = mobileIconsInteractorKairosImpl.subscriptionsBasedFilteredSubs;
                State activeMobileDataSubscriptionId = mobileIconsInteractorKairosImpl.mobileConnectionsRepo.getActiveMobileDataSubscriptionId();
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
                State state = buildScopeImpl.toState(connectivityRepositoryImpl.vcnSubId, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.vcnSubId"));
                MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda24 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda24 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda24();
                mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda24.f$0 = mobileIconsInteractorKairosImpl;
                VarHandle.storeStoreFence();
                StateInit stateInitCombine = CombineKt.combine(stateInit, activeMobileDataSubscriptionId, state, mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda24);
                DiffableExtensionsKairosKt.logListDiffsForTable(buildScopeImpl, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.filteredSubscriptions"), stateInitCombine, mobileIconsInteractorKairosImpl.tableLogger, "Intr", "filteredSubscriptions");
                return stateInitCombine;
            default:
                MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl2 = this.f$0;
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos = (MobileConnectionRepositoryKairos) this.f$1;
                MobileIconsInteractorKairosImpl$mobileConnection$1 mobileIconsInteractorKairosImpl$mobileConnection$1 = new MobileIconsInteractorKairosImpl$mobileConnection$1();
                mobileIconsInteractorKairosImpl$mobileConnection$1.this$0 = mobileIconsInteractorKairosImpl2;
                mobileIconsInteractorKairosImpl$mobileConnection$1.$repo = mobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl3 = mobileIconsInteractorKairosImpl$mobileConnection$1.this$0;
                StateInit stateInit2 = mobileIconsInteractorKairosImpl3.activeDataConnectionHasDataEnabled;
                StateInit stateInit3 = mobileIconsInteractorKairosImpl3.alwaysShowDataRatIcon;
                StateInit stateInit4 = mobileIconsInteractorKairosImpl3.alwaysUseCdmaLevel;
                StateInit stateInit5 = mobileIconsInteractorKairosImpl3.isSingleCarrier;
                StateInit stateInit6 = mobileIconsInteractorKairosImpl3.mobileIsDefault;
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = mobileIconsInteractorKairosImpl3.mobileConnectionsRepo;
                State defaultMobileIconMapping = mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                State defaultMobileIconGroup = mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                StateInit stateInit7 = mobileIconsInteractorKairosImpl3.isDefaultConnectionFailed;
                State state2 = mobileIconsInteractorKairosImpl3.isForceHidden;
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = mobileIconsInteractorKairosImpl$mobileConnection$1.$repo;
                Context context = mobileIconsInteractorKairosImpl3.context;
                MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = new MobileIconInteractorKairosImpl();
                mobileIconInteractorKairosImpl.$$delegate_0 = KairosActivatableKt.kairosBuilder();
                mobileIconInteractorKairosImpl.alwaysShowDataRatIcon = stateInit3;
                mobileIconInteractorKairosImpl.isSingleCarrier = stateInit5;
                mobileIconInteractorKairosImpl.mobileIsDefault = stateInit6;
                mobileIconInteractorKairosImpl.isForceHidden = state2;
                mobileIconInteractorKairosImpl.connectionRepository = mobileConnectionRepositoryKairos2;
                mobileIconInteractorKairosImpl.context = context;
                mobileIconInteractorKairosImpl.isDataEnabled = mobileConnectionRepositoryKairos2.getDataEnabled();
                final int i = 0;
                mobileIconInteractorKairosImpl.networkName = CombineKt.combine(mobileConnectionRepositoryKairos2.getOperatorAlphaShort(), mobileConnectionRepositoryKairos2.getNetworkName(), new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        switch (i) {
                            case 0:
                                String str = (String) obj3;
                                NetworkNameModel networkNameModel = (NetworkNameModel) obj4;
                                return (!(networkNameModel instanceof NetworkNameModel.Default) || str == null) ? networkNameModel : new NetworkNameModel.IntentDerived(str);
                            case 1:
                                return Boolean.valueOf(((Boolean) obj3).booleanValue() && ((Boolean) obj4).booleanValue());
                            default:
                                String str2 = (String) obj3;
                                NetworkNameModel networkNameModel2 = (NetworkNameModel) obj4;
                                return (!(networkNameModel2 instanceof NetworkNameModel.Default) || str2 == null) ? networkNameModel2.getName() : str2;
                        }
                    }
                });
                final int i2 = 2;
                mobileIconInteractorKairosImpl.carrierName = CombineKt.combine(mobileConnectionRepositoryKairos2.getOperatorAlphaShort(), mobileConnectionRepositoryKairos2.getCarrierName(), new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        switch (i2) {
                            case 0:
                                String str = (String) obj3;
                                NetworkNameModel networkNameModel = (NetworkNameModel) obj4;
                                return (!(networkNameModel instanceof NetworkNameModel.Default) || str == null) ? networkNameModel : new NetworkNameModel.IntentDerived(str);
                            case 1:
                                return Boolean.valueOf(((Boolean) obj3).booleanValue() && ((Boolean) obj4).booleanValue());
                            default:
                                String str2 = (String) obj3;
                                NetworkNameModel networkNameModel2 = (NetworkNameModel) obj4;
                                return (!(networkNameModel2 instanceof NetworkNameModel.Default) || str2 == null) ? networkNameModel2.getName() : str2;
                        }
                    }
                });
                StateInit stateInitCombine2 = CombineKt.combine(mobileConnectionRepositoryKairos2.getResolvedNetworkType(), defaultMobileIconMapping, defaultMobileIconGroup, new Function4() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        switch (i2) {
                            case 0:
                                return Boolean.valueOf((((Boolean) obj3).booleanValue() && !((Boolean) obj4).booleanValue() && ((Boolean) obj5).booleanValue()) ? false : true);
                            case 1:
                                int iIntValue = ((Integer) obj3).intValue();
                                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                                if (!zBooleanValue) {
                                    iIntValue = 0;
                                } else if (zBooleanValue2) {
                                    iIntValue++;
                                }
                                return Integer.valueOf(iIntValue);
                            default:
                                ResolvedNetworkType resolvedNetworkType = (ResolvedNetworkType) obj3;
                                Map map = (Map) obj4;
                                SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) obj5;
                                if (resolvedNetworkType instanceof ResolvedNetworkType.CarrierMergedNetworkType) {
                                    return ResolvedNetworkType.CarrierMergedNetworkType.iconGroupOverride;
                                }
                                SignalIcon$MobileIconGroup signalIcon$MobileIconGroup2 = (SignalIcon$MobileIconGroup) map.get(resolvedNetworkType.getLookupKey());
                                return signalIcon$MobileIconGroup2 == null ? signalIcon$MobileIconGroup : signalIcon$MobileIconGroup2;
                        }
                    }
                });
                State carrierId = mobileConnectionRepositoryKairos2.getCarrierId();
                MobileIconInteractorKairosImpl$$ExternalSyntheticLambda9 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda9 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda9();
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda9.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                StateInit stateInitCombine3 = CombineKt.combine(stateInitCombine2, carrierId, mobileIconInteractorKairosImpl$$ExternalSyntheticLambda9);
                final int i3 = 1;
                MobileIconInteractorKairosImpl$$ExternalSyntheticLambda6 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda6 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda6(i3);
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda6.f$0 = stateInitCombine3;
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda6.f$1 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                mobileIconInteractorKairosImpl.onActivated(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda6);
                mobileIconInteractorKairosImpl.networkTypeIconGroup = stateInitCombine3;
                mobileIconInteractorKairosImpl.showSliceAttribution = CombineKt.combine(mobileConnectionRepositoryKairos2.getAllowNetworkSliceIndicator(), mobileConnectionRepositoryKairos2.getHasPrioritizedNetworkCapabilities(), new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        switch (i3) {
                            case 0:
                                String str = (String) obj3;
                                NetworkNameModel networkNameModel = (NetworkNameModel) obj4;
                                return (!(networkNameModel instanceof NetworkNameModel.Default) || str == null) ? networkNameModel : new NetworkNameModel.IntentDerived(str);
                            case 1:
                                return Boolean.valueOf(((Boolean) obj3).booleanValue() && ((Boolean) obj4).booleanValue());
                            default:
                                String str2 = (String) obj3;
                                NetworkNameModel networkNameModel2 = (NetworkNameModel) obj4;
                                return (!(networkNameModel2 instanceof NetworkNameModel.Default) || str2 == null) ? networkNameModel2.getName() : str2;
                        }
                    }
                });
                mobileIconInteractorKairosImpl.isRoaming = CombineKt.combine(mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive(), mobileConnectionRepositoryKairos2.isGsm(), mobileConnectionRepositoryKairos2.isRoaming(), mobileConnectionRepositoryKairos2.getCdmaRoaming(), new Function5() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function5
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                        switch (i3) {
                            case 0:
                                return new SignalIconModel.Cellular(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), ((Boolean) obj5).booleanValue(), ((Boolean) obj6).booleanValue());
                            case 1:
                                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                                boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
                                boolean zBooleanValue4 = ((Boolean) obj6).booleanValue();
                                if (zBooleanValue) {
                                    zBooleanValue3 = false;
                                } else if (!zBooleanValue2) {
                                    zBooleanValue3 = zBooleanValue4;
                                }
                                return Boolean.valueOf(zBooleanValue3);
                            default:
                                boolean zBooleanValue5 = ((Boolean) obj3).booleanValue();
                                int iIntValue = ((Integer) obj4).intValue();
                                int iIntValue2 = ((Integer) obj5).intValue();
                                boolean zBooleanValue6 = ((Boolean) obj6).booleanValue();
                                if (!zBooleanValue5 && zBooleanValue6) {
                                    iIntValue = iIntValue2;
                                }
                                return Integer.valueOf(iIntValue);
                        }
                    }
                });
                StateInit stateInitCombine4 = CombineKt.combine(mobileConnectionRepositoryKairos2.isGsm(), mobileConnectionRepositoryKairos2.getPrimaryLevel(), mobileConnectionRepositoryKairos2.getCdmaLevel(), stateInit4, new Function5() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function5
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                        switch (i2) {
                            case 0:
                                return new SignalIconModel.Cellular(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), ((Boolean) obj5).booleanValue(), ((Boolean) obj6).booleanValue());
                            case 1:
                                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                                boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
                                boolean zBooleanValue4 = ((Boolean) obj6).booleanValue();
                                if (zBooleanValue) {
                                    zBooleanValue3 = false;
                                } else if (!zBooleanValue2) {
                                    zBooleanValue3 = zBooleanValue4;
                                }
                                return Boolean.valueOf(zBooleanValue3);
                            default:
                                boolean zBooleanValue5 = ((Boolean) obj3).booleanValue();
                                int iIntValue = ((Integer) obj4).intValue();
                                int iIntValue2 = ((Integer) obj5).intValue();
                                boolean zBooleanValue6 = ((Boolean) obj6).booleanValue();
                                if (!zBooleanValue5 && zBooleanValue6) {
                                    iIntValue = iIntValue2;
                                }
                                return Integer.valueOf(iIntValue);
                        }
                    }
                });
                StateInit map = StateKt.map(mobileConnectionRepositoryKairos2.getDataConnectionState(), new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (i3) {
                            case 0:
                                int iIntValue = ((Integer) obj3).intValue();
                                Icon.Resource resourceFromSignalStrength = SatelliteIconModel.fromSignalStrength(iIntValue);
                                if (resourceFromSignalStrength == null) {
                                    resourceFromSignalStrength = SatelliteIconModel.fromSignalStrength(0);
                                    resourceFromSignalStrength.getClass();
                                }
                                return new SignalIconModel.Satellite(iIntValue, resourceFromSignalStrength);
                            default:
                                return Boolean.valueOf(((DataConnectionState) obj3) == DataConnectionState.Connected);
                        }
                    }
                });
                MobileIconInteractorKairosImpl$$ExternalSyntheticLambda6 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda62 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda6(i2);
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda62.f$0 = map;
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda62.f$1 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                mobileIconInteractorKairosImpl.onActivated(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda62);
                mobileIconInteractorKairosImpl.isDataConnected = map;
                StateInit stateInitCombine5 = CombineKt.combine(stateInit2, stateInit7, mobileConnectionRepositoryKairos2.isInService(), new Function4() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        switch (i) {
                            case 0:
                                return Boolean.valueOf((((Boolean) obj3).booleanValue() && !((Boolean) obj4).booleanValue() && ((Boolean) obj5).booleanValue()) ? false : true);
                            case 1:
                                int iIntValue = ((Integer) obj3).intValue();
                                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                                if (!zBooleanValue) {
                                    iIntValue = 0;
                                } else if (zBooleanValue2) {
                                    iIntValue++;
                                }
                                return Integer.valueOf(iIntValue);
                            default:
                                ResolvedNetworkType resolvedNetworkType = (ResolvedNetworkType) obj3;
                                Map map2 = (Map) obj4;
                                SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) obj5;
                                if (resolvedNetworkType instanceof ResolvedNetworkType.CarrierMergedNetworkType) {
                                    return ResolvedNetworkType.CarrierMergedNetworkType.iconGroupOverride;
                                }
                                SignalIcon$MobileIconGroup signalIcon$MobileIconGroup2 = (SignalIcon$MobileIconGroup) map2.get(resolvedNetworkType.getLookupKey());
                                return signalIcon$MobileIconGroup2 == null ? signalIcon$MobileIconGroup : signalIcon$MobileIconGroup2;
                        }
                    }
                });
                StateInit stateInitCombine6 = CombineKt.combine(stateInitCombine4, mobileConnectionRepositoryKairos2.isInService(), mobileConnectionRepositoryKairos2.getInflateSignalStrength(), new Function4() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        switch (i3) {
                            case 0:
                                return Boolean.valueOf((((Boolean) obj3).booleanValue() && !((Boolean) obj4).booleanValue() && ((Boolean) obj5).booleanValue()) ? false : true);
                            case 1:
                                int iIntValue = ((Integer) obj3).intValue();
                                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
                                if (!zBooleanValue) {
                                    iIntValue = 0;
                                } else if (zBooleanValue2) {
                                    iIntValue++;
                                }
                                return Integer.valueOf(iIntValue);
                            default:
                                ResolvedNetworkType resolvedNetworkType = (ResolvedNetworkType) obj3;
                                Map map2 = (Map) obj4;
                                SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) obj5;
                                if (resolvedNetworkType instanceof ResolvedNetworkType.CarrierMergedNetworkType) {
                                    return ResolvedNetworkType.CarrierMergedNetworkType.iconGroupOverride;
                                }
                                SignalIcon$MobileIconGroup signalIcon$MobileIconGroup2 = (SignalIcon$MobileIconGroup) map2.get(resolvedNetworkType.getLookupKey());
                                return signalIcon$MobileIconGroup2 == null ? signalIcon$MobileIconGroup : signalIcon$MobileIconGroup2;
                        }
                    }
                });
                State satelliteLevel = mobileConnectionRepositoryKairos2.getSatelliteLevel();
                mobileIconInteractorKairosImpl.cellularIcon = CombineKt.combine(stateInitCombine6, mobileConnectionRepositoryKairos2.getNumberOfLevels(), stateInitCombine5, mobileConnectionRepositoryKairos2.getCarrierNetworkChangeActive(), new Function5() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function5
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                        switch (i) {
                            case 0:
                                return new SignalIconModel.Cellular(((Integer) obj3).intValue(), ((Integer) obj4).intValue(), ((Boolean) obj5).booleanValue(), ((Boolean) obj6).booleanValue());
                            case 1:
                                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                                boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
                                boolean zBooleanValue4 = ((Boolean) obj6).booleanValue();
                                if (zBooleanValue) {
                                    zBooleanValue3 = false;
                                } else if (!zBooleanValue2) {
                                    zBooleanValue3 = zBooleanValue4;
                                }
                                return Boolean.valueOf(zBooleanValue3);
                            default:
                                boolean zBooleanValue5 = ((Boolean) obj3).booleanValue();
                                int iIntValue = ((Integer) obj4).intValue();
                                int iIntValue2 = ((Integer) obj5).intValue();
                                boolean zBooleanValue6 = ((Boolean) obj6).booleanValue();
                                if (!zBooleanValue5 && zBooleanValue6) {
                                    iIntValue = iIntValue2;
                                }
                                return Integer.valueOf(iIntValue);
                        }
                    }
                });
                mobileIconInteractorKairosImpl.satelliteIcon = StateKt.map(satelliteLevel, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (i) {
                            case 0:
                                int iIntValue = ((Integer) obj3).intValue();
                                Icon.Resource resourceFromSignalStrength = SatelliteIconModel.fromSignalStrength(iIntValue);
                                if (resourceFromSignalStrength == null) {
                                    resourceFromSignalStrength = SatelliteIconModel.fromSignalStrength(0);
                                    resourceFromSignalStrength.getClass();
                                }
                                return new SignalIconModel.Satellite(iIntValue, resourceFromSignalStrength);
                            default:
                                return Boolean.valueOf(((DataConnectionState) obj3) == DataConnectionState.Connected);
                        }
                    }
                });
                State stateIsNonTerrestrial = mobileConnectionRepositoryKairos2.isNonTerrestrial();
                MobileIconInteractorKairosImpl$$ExternalSyntheticLambda5 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda5 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda5();
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda5.f$0 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                StateInit stateInitFlatMap = StateKt.flatMap(stateIsNonTerrestrial, mobileIconInteractorKairosImpl$$ExternalSyntheticLambda5);
                MobileIconInteractorKairosImpl$$ExternalSyntheticLambda6 mobileIconInteractorKairosImpl$$ExternalSyntheticLambda63 = new MobileIconInteractorKairosImpl$$ExternalSyntheticLambda6(i);
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda63.f$0 = stateInitFlatMap;
                mobileIconInteractorKairosImpl$$ExternalSyntheticLambda63.f$1 = mobileIconInteractorKairosImpl;
                VarHandle.storeStoreFence();
                mobileIconInteractorKairosImpl.onActivated(mobileIconInteractorKairosImpl$$ExternalSyntheticLambda63);
                mobileIconInteractorKairosImpl.signalLevelIcon = stateInitFlatMap;
                VarHandle.storeStoreFence();
                mobileIconInteractorKairosImpl.activate((BuildScope) obj);
                return mobileIconInteractorKairosImpl;
        }
    }
}
