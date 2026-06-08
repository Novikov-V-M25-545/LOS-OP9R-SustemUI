package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.EventsKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalInit;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.StateKt$$ExternalSyntheticLambda4;
import com.android.systemui.kairos.SwitchKt;
import com.android.systemui.kairos.SwitchKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.SwitchKt$$ExternalSyntheticLambda1;
import com.android.systemui.kairos.SwitchKt$$ExternalSyntheticLambda2;
import com.android.systemui.kairos.SwitchKt$$ExternalSyntheticLambda3;
import com.android.systemui.kairos.SwitchKt$switchEvents$$inlined$mapImpl$1;
import com.android.systemui.kairos.SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$1;
import com.android.systemui.kairos.SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.MuxLifecycle;
import com.android.systemui.kairos.internal.MuxPromptKt;
import com.android.systemui.kairos.internal.MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1;
import com.android.systemui.kairos.internal.MuxPromptKt$switchPromptImplSingle$switchPromptImpl$2;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryKairosImpl;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileRepositorySwitcherKairos implements MobileConnectionsRepositoryKairos, KairosActivatable {
    public final /* synthetic */ KairosBuilderImpl $$delegate_0;
    public final StateInit activeMobileDataRepository;
    public final StateInit activeMobileDataSubscriptionId;
    public final EventsInit activeSubChangedInGroupEvent;
    public final StateInit defaultConnectionIsValidated;
    public final StateInit defaultDataSubId;
    public final StateInit defaultDataSubRatConfig;
    public final StateInit defaultMobileIconGroup;
    public final StateInit defaultMobileIconMapping;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass24 demoRepositoryFactory;
    public final StateInit hasCarrierMergedConnection;
    public final StateInit isAnySimSecure;
    public final State isDemoMode;
    public final StateInit isDeviceEmergencyCallCapable;
    public final StateInit isInEcmMode;
    public final IncrementalInit mobileConnectionsBySubId;
    public final StateInit mobileIsDefault;
    public final MobileConnectionsRepositoryKairosImpl realRepository;
    public final StateInit subscriptions;

    public MobileRepositorySwitcherKairos(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass24 anonymousClass24, DemoModeController demoModeController) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        NameData fullNameTag6;
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        this.$$delegate_0 = kairosBuilderImplKairosBuilder;
        this.realRepository = mobileConnectionsRepositoryKairosImpl;
        this.demoRepositoryFactory = anonymousClass24;
        final int i = 0;
        MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0 mobileRepositorySwitcherKairos$$ExternalSyntheticLambda0 = new MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0(i);
        mobileRepositorySwitcherKairos$$ExternalSyntheticLambda0.f$0 = demoModeController;
        VarHandle.storeStoreFence();
        this.isDemoMode = kairosBuilderImplKairosBuilder.buildState(mobileRepositorySwitcherKairos$$ExternalSyntheticLambda0);
        final int i2 = 1;
        MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0 mobileRepositorySwitcherKairos$$ExternalSyntheticLambda02 = new MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0(i2);
        mobileRepositorySwitcherKairos$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState = kairosBuilderImplKairosBuilder.buildState(mobileRepositorySwitcherKairos$$ExternalSyntheticLambda02);
        final int i3 = 14;
        StateInit map = StateKt.map(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i3) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("State.switchIncremental"), "State.switchIncremental");
        String[] strArr = {"transitions"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag7 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag7;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        EventsInit eventsInitTransitions = StateKt.transitions(map, fullNameTag);
        String[] strArr2 = {"makePatchFromDiff"};
        if (!z) {
            fullNameTag2 = fullNameTag7;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
        }
        SwitchKt$$ExternalSyntheticLambda1 switchKt$$ExternalSyntheticLambda1 = new SwitchKt$$ExternalSyntheticLambda1(0);
        EventsKt$$ExternalSyntheticLambda0 eventsKt$$ExternalSyntheticLambda0 = new EventsKt$$ExternalSyntheticLambda0(i2);
        eventsKt$$ExternalSyntheticLambda0.f$0 = switchKt$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        EventsInit eventsInitMapMaybe = EventsKt.mapMaybe(eventsInitTransitions, fullNameTag2, eventsKt$$ExternalSyntheticLambda0);
        String[] strArr3 = {"innerChangesPatch"};
        if (!z) {
            fullNameTag3 = fullNameTag7;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag3 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3)), ((FullNameTag) nameData).operatorName);
        }
        SwitchKt$$ExternalSyntheticLambda2 switchKt$$ExternalSyntheticLambda2 = new SwitchKt$$ExternalSyntheticLambda2();
        switchKt$$ExternalSyntheticLambda2.f$0 = nameData;
        switchKt$$ExternalSyntheticLambda2.f$1 = eventsInitMapMaybe;
        VarHandle.storeStoreFence();
        StateInit map2 = StateKt.map(map, fullNameTag3, switchKt$$ExternalSyntheticLambda2);
        String[] strArr4 = {"innerChanges"};
        if (!z) {
            fullNameTag4 = fullNameTag7;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag4 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr4)), ((FullNameTag) nameData).operatorName);
        }
        String[] strArr5 = {"patches"};
        if (!z) {
            fullNameTag5 = fullNameTag7;
        } else if (fullNameTag4 instanceof NameTaggingDisabled) {
            fullNameTag5 = fullNameTag4;
        } else {
            if (!(fullNameTag4 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr5)), ((FullNameTag) fullNameTag4).operatorName);
        }
        SwitchKt$$ExternalSyntheticLambda0 switchKt$$ExternalSyntheticLambda0 = new SwitchKt$$ExternalSyntheticLambda0(i2);
        SwitchKt$switchEvents$$inlined$mapImpl$1 switchKt$switchEvents$$inlined$mapImpl$1 = new SwitchKt$switchEvents$$inlined$mapImpl$1(i2);
        switchKt$switchEvents$$inlined$mapImpl$1.$nameData$inlined = fullNameTag5;
        switchKt$switchEvents$$inlined$mapImpl$1.$transform$inlined = switchKt$$ExternalSyntheticLambda0;
        switchKt$switchEvents$$inlined$mapImpl$1.$this_switchEvents$inlined = map2;
        VarHandle.storeStoreFence();
        String[] strArr6 = {"patches"};
        if (!z) {
            fullNameTag6 = fullNameTag7;
        } else if (fullNameTag4 instanceof NameTaggingDisabled) {
            fullNameTag6 = fullNameTag4;
        } else {
            if (!(fullNameTag4 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr6)), ((FullNameTag) fullNameTag4).operatorName);
        }
        SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$1 switchKt$switchEvents$$inlined$switchDeferredImplSingle$1 = new SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$1(i2);
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$1.$nameData$inlined = fullNameTag6;
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$1.$patches$inlined = switchKt$switchEvents$$inlined$mapImpl$1;
        VarHandle.storeStoreFence();
        SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2 switchKt$switchEvents$$inlined$switchDeferredImplSingle$2 = new SwitchKt$switchEvents$$inlined$switchDeferredImplSingle$2(i2);
        switchKt$switchEvents$$inlined$switchDeferredImplSingle$2.$this_switchEvents$inlined = map2;
        VarHandle.storeStoreFence();
        MuxLifecycle muxLifecycleSwitchPromptImpl = MuxPromptKt.switchPromptImpl(fullNameTag4, switchKt$switchEvents$$inlined$switchDeferredImplSingle$2, new MuxPromptKt$switchPromptImplSingle$switchPromptImpl$2(switchKt$switchEvents$$inlined$switchDeferredImplSingle$1), new SingletonMapK.Factory());
        String[] strArr7 = {"getResult"};
        if (z) {
            if (fullNameTag4 instanceof NameTaggingDisabled) {
                fullNameTag7 = fullNameTag4;
            } else {
                if (!(fullNameTag4 instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag7 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr7)), ((FullNameTag) fullNameTag4).operatorName);
            }
        }
        EventsInit eventsInit = new EventsInit(new Init(fullNameTag4, new InitKt$constInit$1(new MuxPromptKt$switchPromptImplSingle$$inlined$mapImpl$1(fullNameTag7, muxLifecycleSwitchPromptImpl))));
        StateInit stateInitFlatMap = StateKt.flatMap(map, nameData, new StateKt$$ExternalSyntheticLambda4());
        SwitchKt$$ExternalSyntheticLambda3 switchKt$$ExternalSyntheticLambda3 = new SwitchKt$$ExternalSyntheticLambda3();
        switchKt$$ExternalSyntheticLambda3.f$0 = stateInitFlatMap;
        switchKt$$ExternalSyntheticLambda3.f$1 = nameData;
        switchKt$$ExternalSyntheticLambda3.f$2 = eventsInit;
        VarHandle.storeStoreFence();
        this.mobileConnectionsBySubId = new IncrementalInit(new Init(nameData, switchKt$$ExternalSyntheticLambda3));
        this.subscriptions = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i2) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        final int i4 = 2;
        this.activeMobileDataSubscriptionId = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i4) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        final int i5 = 3;
        this.activeMobileDataRepository = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i5) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        final int i6 = 4;
        this.activeSubChangedInGroupEvent = SwitchKt.switchEvents(StateKt.map(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i6) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        }), TaggingKt.toNameData(TaggingKt.nameTag("State.switchEvents"), "State.switchEvents"));
        final int i7 = 5;
        this.defaultDataSubRatConfig = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i7) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        final int i8 = 6;
        this.defaultMobileIconMapping = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i8) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        final int i9 = 7;
        this.defaultMobileIconGroup = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i9) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        this.isDeviceEmergencyCallCapable = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        final int i10 = 8;
        this.isAnySimSecure = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i10) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        final int i11 = 9;
        this.defaultDataSubId = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i11) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        final int i12 = 10;
        this.mobileIsDefault = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i12) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        final int i13 = 11;
        this.hasCarrierMergedConnection = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i13) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        final int i14 = 12;
        this.defaultConnectionIsValidated = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i14) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
        final int i15 = 13;
        this.isInEcmMode = StateKt.flatMap(stateBuildState, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcherKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = (MobileConnectionsRepositoryKairos) obj2;
                switch (i15) {
                    case 0:
                        return mobileConnectionsRepositoryKairos.isDeviceEmergencyCallCapable();
                    case 1:
                        return mobileConnectionsRepositoryKairos.getSubscriptions();
                    case 2:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId();
                    case 3:
                        return mobileConnectionsRepositoryKairos.getActiveMobileDataRepository();
                    case 4:
                        return mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                    case 5:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig();
                    case 6:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconMapping();
                    case 7:
                        return mobileConnectionsRepositoryKairos.getDefaultMobileIconGroup();
                    case 8:
                        return mobileConnectionsRepositoryKairos.isAnySimSecure();
                    case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                        return mobileConnectionsRepositoryKairos.getDefaultDataSubId();
                    case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                        return mobileConnectionsRepositoryKairos.getMobileIsDefault();
                    case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                        return mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection();
                    case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                        return mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                    case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                        return mobileConnectionsRepositoryKairos.isInEcmMode();
                    default:
                        return mobileConnectionsRepositoryKairos.getMobileConnectionsBySubId();
                }
            }
        });
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State getActiveMobileDataRepository() {
        return this.activeMobileDataRepository;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State getActiveMobileDataSubscriptionId() {
        return this.activeMobileDataSubscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final Events getActiveSubChangedInGroupEvent() {
        return this.activeSubChangedInGroupEvent;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State getDefaultConnectionIsValidated() {
        return this.defaultConnectionIsValidated;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State getDefaultDataSubId() {
        return this.defaultDataSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State getDefaultDataSubRatConfig() {
        return this.defaultDataSubRatConfig;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State getDefaultMobileIconGroup() {
        return this.defaultMobileIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State getDefaultMobileIconMapping() {
        return this.defaultMobileIconMapping;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State getHasCarrierMergedConnection() {
        return this.hasCarrierMergedConnection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final Incremental getMobileConnectionsBySubId() {
        return this.mobileConnectionsBySubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State getSubscriptions() {
        return this.subscriptions;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State isAnySimSecure() {
        return this.isAnySimSecure;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State isDeviceEmergencyCallCapable() {
        return this.isDeviceEmergencyCallCapable;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public final State isInEcmMode() {
        return this.isInEcmMode;
    }

    public static /* synthetic */ void getActiveRepo$annotations() {
    }
}
