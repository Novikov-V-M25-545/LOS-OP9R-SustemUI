package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionRepositoryKairosImpl f$0;

    public /* synthetic */ MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MobileConnectionRepositoryKairosImpl mobileConnectionRepositoryKairosImpl = this.f$0;
        switch (i) {
            case 0:
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(14)), 0, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.satelliteLevel"));
            case 1:
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(12)), null, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.serviceState"));
            case 2:
                try {
                    return Integer.valueOf(mobileConnectionRepositoryKairosImpl.telephonyManager.getCdmaEnhancedRoamingIndicatorDisplayNumber());
                } catch (UnsupportedOperationException unused) {
                    return null;
                }
            case 3:
                EventsInit eventsInit = mobileConnectionRepositoryKairosImpl.telephonyPollingEvent;
                MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9 mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9 = new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9(1);
                mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9.f$0 = mobileConnectionRepositoryKairosImpl;
                VarHandle.storeStoreFence();
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(EventsKt.map(eventsInit, mobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda9), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.cdmaRoaming"));
            case 4:
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(13)), Boolean.valueOf(mobileConnectionRepositoryKairosImpl.telephonyManager.isDataConnectionAllowed()), TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.dataEnabled"));
            case 5:
                return StateKt.map(((BuildScopeImpl) ((BuildScope) obj)).stateScope.foldState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(10)), EmptySet.INSTANCE, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.isInEcmMode"), new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda33()), new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(11));
            case 6:
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(9)), null, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.displayInfo"));
            case 7:
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(20)), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.carrierRoamingNtnActive"));
            case 8:
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(17)), null, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.signalStrength"));
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(15)), DataConnectionState.Disconnected, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.dataConnectionState"));
            case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(18)), new DataActivityModel(false, false), TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.dataActivityDirection"));
            case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(19)), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.carrierNetworkChangeActive"));
            default:
                return ((BuildScopeImpl) ((BuildScope) obj)).stateScope.holdState(EventsKt.mapNotNull(mobileConnectionRepositoryKairosImpl.callbackEvents, new MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(21)), null, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.telephonyDisplayInfo"));
        }
    }
}
