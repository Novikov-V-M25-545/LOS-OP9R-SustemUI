package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.KairosActivatableKt;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsViewModelKairos$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ MobileIconsViewModelKairos f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ MobileIconInteractorKairosImpl f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MobileIconsViewModelKairos mobileIconsViewModelKairos = this.f$0;
        int i = this.f$1;
        MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = this.f$2;
        MobileIconsViewModelKairos$commonViewModel$1 mobileIconsViewModelKairos$commonViewModel$1 = new MobileIconsViewModelKairos$commonViewModel$1();
        mobileIconsViewModelKairos$commonViewModel$1.$subId = i;
        mobileIconsViewModelKairos$commonViewModel$1.$iconInteractor = mobileIconInteractorKairosImpl;
        mobileIconsViewModelKairos$commonViewModel$1.this$0 = mobileIconsViewModelKairos;
        VarHandle.storeStoreFence();
        int i2 = mobileIconsViewModelKairos$commonViewModel$1.$subId;
        MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl2 = mobileIconsViewModelKairos$commonViewModel$1.$iconInteractor;
        MobileIconsViewModelKairos mobileIconsViewModelKairos2 = mobileIconsViewModelKairos$commonViewModel$1.this$0;
        AirplaneModeInteractor airplaneModeInteractor = mobileIconsViewModelKairos2.airplaneModeInteractor;
        ConnectivityConstants connectivityConstants = mobileIconsViewModelKairos2.constants;
        MobileIconViewModelKairos mobileIconViewModelKairos = new MobileIconViewModelKairos();
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        mobileIconViewModelKairos.$$delegate_0 = kairosBuilderImplKairosBuilder;
        mobileIconViewModelKairos.subscriptionId = i2;
        mobileIconViewModelKairos.iconInteractor = mobileIconInteractorKairosImpl2;
        mobileIconViewModelKairos.airplaneModeInteractor = airplaneModeInteractor;
        mobileIconViewModelKairos.constants = connectivityConstants;
        final int i3 = 0;
        MobileIconViewModelKairos$$ExternalSyntheticLambda0 mobileIconViewModelKairos$$ExternalSyntheticLambda0 = new MobileIconViewModelKairos$$ExternalSyntheticLambda0(i3);
        mobileIconViewModelKairos$$ExternalSyntheticLambda0.f$0 = mobileIconViewModelKairos;
        VarHandle.storeStoreFence();
        mobileIconViewModelKairos.isAirplaneMode = kairosBuilderImplKairosBuilder.buildState(mobileIconViewModelKairos$$ExternalSyntheticLambda0);
        MobileIconViewModelKairos$$ExternalSyntheticLambda3 mobileIconViewModelKairos$$ExternalSyntheticLambda3 = new MobileIconViewModelKairos$$ExternalSyntheticLambda3();
        mobileIconViewModelKairos$$ExternalSyntheticLambda3.f$0 = mobileIconViewModelKairos;
        VarHandle.storeStoreFence();
        mobileIconViewModelKairos.satelliteProvider$delegate = LazyKt__LazyJVMKt.lazy(mobileIconViewModelKairos$$ExternalSyntheticLambda3);
        final int i4 = 1;
        MobileIconViewModelKairos$$ExternalSyntheticLambda0 mobileIconViewModelKairos$$ExternalSyntheticLambda02 = new MobileIconViewModelKairos$$ExternalSyntheticLambda0(i4);
        mobileIconViewModelKairos$$ExternalSyntheticLambda02.f$0 = mobileIconViewModelKairos;
        VarHandle.storeStoreFence();
        State stateBuildState = kairosBuilderImplKairosBuilder.buildState(mobileIconViewModelKairos$$ExternalSyntheticLambda02);
        final int i5 = 4;
        mobileIconViewModelKairos.isVisible = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj3;
                switch (i5) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i6 = 5;
        mobileIconViewModelKairos.icon = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj3;
                switch (i6) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i7 = 6;
        mobileIconViewModelKairos.contentDescription = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj3;
                switch (i7) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i8 = 7;
        mobileIconViewModelKairos.roaming = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj3;
                switch (i8) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i9 = 8;
        mobileIconViewModelKairos.networkTypeIcon = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj3;
                switch (i9) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        mobileIconViewModelKairos.networkTypeBackground = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj3;
                switch (i4) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i10 = 2;
        mobileIconViewModelKairos.activityInVisible = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj3;
                switch (i10) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        mobileIconViewModelKairos.activityOutVisible = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj3;
                switch (i3) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        final int i11 = 3;
        mobileIconViewModelKairos.activityContainerVisible = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconViewModelKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                MobileIconViewModelKairosCommon mobileIconViewModelKairosCommon = (MobileIconViewModelKairosCommon) obj3;
                switch (i11) {
                    case 0:
                        return mobileIconViewModelKairosCommon.getActivityOutVisible();
                    case 1:
                        return mobileIconViewModelKairosCommon.getNetworkTypeBackground();
                    case 2:
                        return mobileIconViewModelKairosCommon.getActivityInVisible();
                    case 3:
                        return mobileIconViewModelKairosCommon.getActivityContainerVisible();
                    case 4:
                        return mobileIconViewModelKairosCommon.isVisible();
                    case 5:
                        return mobileIconViewModelKairosCommon.getIcon();
                    case 6:
                        return mobileIconViewModelKairosCommon.getContentDescription();
                    case 7:
                        return mobileIconViewModelKairosCommon.getRoaming();
                    default:
                        return mobileIconViewModelKairosCommon.getNetworkTypeIcon();
                }
            }
        });
        VarHandle.storeStoreFence();
        mobileIconViewModelKairos.activate((BuildScope) obj);
        return mobileIconViewModelKairos;
    }
}
