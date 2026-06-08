package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.Context;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.IndentingPrintWriter;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dumpable;
import com.android.systemui.KairosActivatable;
import com.android.systemui.KairosActivatableKt;
import com.android.systemui.KairosBuilderImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.EmptyEvents;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.EventsKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.GroupByKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.KeyedEvents;
import com.android.systemui.kairos.SelectorKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.StateSelector;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.impl.AirplaneModeRepositoryImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxyImpl;
import com.android.systemui.statusbar.pipeline.mobile.util.SubscriptionManagerProxyImpl;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileConnectionsRepositoryKairosImpl implements MobileConnectionsRepositoryKairos, Dumpable, KairosActivatable {
    public final /* synthetic */ KairosBuilderImpl $$delegate_0;
    public final StateInit activeMobileDataRepository;
    public final State activeMobileDataSubscriptionId;
    public final Events activeSubChangedInGroupEvent;
    public final CoroutineDispatcher bgDispatcher;
    public final EventsInit carrierConfigChangedEvent;
    public final StateSelector carrierMergedSelector;
    public final State carrierMergedSubId;
    public final Context context;
    public final State defaultConnectionIsValidated;
    public final State defaultConnections;
    public final State defaultDataSubId;
    public final State defaultDataSubRatConfig;
    public final State defaultMobileIconGroup;
    public final State defaultMobileIconMapping;
    public DumpCache dumpCache;
    public final State hasCarrierMergedConnection;
    public final State isAnySimSecure;
    public final State isDeviceEmergencyCallCapable;
    public final StateInit isInEcmMode;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final MobileInputLogger logger;
    public final CoroutineDispatcher mainDispatcher;
    public final Incremental mobileConnectionsBySubId;
    public final State mobileIsDefault;
    public final Lazy mobileRepoFactory;
    public final Events mobileSubscriptionsChangeEvent;
    public final Events serviceStateChangedEvent;
    public final SubscriptionManager subscriptionManager;
    public final SubscriptionManagerProxyImpl subscriptionManagerProxy;
    public final State subscriptions;
    public final State subscriptionsById;
    public final TableLogBuffer tableLogger;
    public final TelephonyManager telephonyManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DumpCache {
        public Map repos;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DumpCache) && Intrinsics.areEqual(this.repos, ((DumpCache) obj).repos);
        }

        public final int hashCode() {
            return this.repos.hashCode();
        }

        public final String toString() {
            return "DumpCache(repos=" + this.repos + ")";
        }
    }

    public MobileConnectionsRepositoryKairosImpl(ConnectivityRepositoryImpl connectivityRepositoryImpl, SubscriptionManager subscriptionManager, SubscriptionManagerProxyImpl subscriptionManagerProxyImpl, TelephonyManager telephonyManager, MobileInputLogger mobileInputLogger, TableLogBuffer tableLogBuffer, MobileMappingsProxyImpl mobileMappingsProxyImpl, BroadcastDispatcher broadcastDispatcher, Context context, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, AirplaneModeRepositoryImpl airplaneModeRepositoryImpl, WifiRepository wifiRepository, KeyguardUpdateMonitor keyguardUpdateMonitor, DumpManager dumpManager, Lazy lazy) {
        NameData fullNameTag;
        KairosBuilderImpl kairosBuilderImplKairosBuilder = KairosActivatableKt.kairosBuilder();
        this.$$delegate_0 = kairosBuilderImplKairosBuilder;
        this.subscriptionManager = subscriptionManager;
        this.subscriptionManagerProxy = subscriptionManagerProxyImpl;
        this.telephonyManager = telephonyManager;
        this.logger = mobileInputLogger;
        this.tableLogger = tableLogBuffer;
        this.context = context;
        this.bgDispatcher = coroutineDispatcher;
        this.mainDispatcher = coroutineDispatcher2;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mobileRepoFactory = lazy;
        dumpManager.registerNormalDumpable("MobileConnectionsRepositoryKairos", this);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0();
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0.f$0 = wifiRepository;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0.f$1 = this;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0.f$2 = airplaneModeRepositoryImpl;
        VarHandle.storeStoreFence();
        State stateBuildState = kairosBuilderImplKairosBuilder.buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0);
        this.carrierMergedSubId = stateBuildState;
        int i = 1;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(i);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        this.mobileSubscriptionsChangeEvent = kairosBuilderImplKairosBuilder.buildEvents(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3(i);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3.f$0 = broadcastDispatcher;
        VarHandle.storeStoreFence();
        this.serviceStateChangedEvent = kairosBuilderImplKairosBuilder.buildEvents(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda82 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(6);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        this.isDeviceEmergencyCallCapable = kairosBuilderImplKairosBuilder.buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda82);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda83 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(7);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda83.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState2 = kairosBuilderImplKairosBuilder.buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda83);
        this.subscriptions = stateBuildState2;
        this.subscriptionsById = StateKt.map(stateBuildState2, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(4));
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda84 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(8);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda84.f$0 = this;
        VarHandle.storeStoreFence();
        Incremental incrementalBuildIncremental = kairosBuilderImplKairosBuilder.buildIncremental(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda84);
        this.mobileConnectionsBySubId = incrementalBuildIncremental;
        int i2 = 3;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda85 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(i2);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda85.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState3 = kairosBuilderImplKairosBuilder.buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda85);
        StateInit map = StateKt.map(stateBuildState3, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(5));
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12(i2);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12.f$0 = map;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12);
        this.activeMobileDataSubscriptionId = map;
        this.activeMobileDataRepository = CombineKt.combine(map, incrementalBuildIncremental, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda1());
        int i3 = 0;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2(i3);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2.f$0 = broadcastDispatcher;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2.f$1 = this;
        VarHandle.storeStoreFence();
        this.defaultDataSubId = kairosBuilderImplKairosBuilder.buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda32 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3(i3);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda32.f$0 = broadcastDispatcher;
        VarHandle.storeStoreFence();
        Events eventsBuildEvents = kairosBuilderImplKairosBuilder.buildEvents(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda32);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(i3);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        EmptyEvents emptyEvents = EventsKt.emptyEvents;
        NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("Events.onEach"), "Events.onEach");
        EventsKt$$ExternalSyntheticLambda0 eventsKt$$ExternalSyntheticLambda0 = new EventsKt$$ExternalSyntheticLambda0(i3);
        eventsKt$$ExternalSyntheticLambda0.f$0 = mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4;
        VarHandle.storeStoreFence();
        this.carrierConfigChangedEvent = EventsKt.map(eventsBuildEvents, nameData, eventsKt$$ExternalSyntheticLambda0);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda86 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(10);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda86.f$0 = this;
        VarHandle.storeStoreFence();
        this.defaultDataSubRatConfig = kairosBuilderImplKairosBuilder.buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda86);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6(i3);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6.f$0 = this;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6.f$1 = mobileMappingsProxyImpl;
        VarHandle.storeStoreFence();
        this.defaultMobileIconMapping = kairosBuilderImplKairosBuilder.buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda62 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6(i);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda62.f$0 = this;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda62.f$1 = mobileMappingsProxyImpl;
        VarHandle.storeStoreFence();
        this.defaultMobileIconGroup = kairosBuilderImplKairosBuilder.buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda62);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda87 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(i3);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda87.f$0 = this;
        VarHandle.storeStoreFence();
        this.isAnySimSecure = kairosBuilderImplKairosBuilder.buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda87);
        int i4 = 2;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3(i4);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33.f$0 = connectivityRepositoryImpl;
        VarHandle.storeStoreFence();
        State stateBuildState4 = kairosBuilderImplKairosBuilder.buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33);
        this.defaultConnections = stateBuildState4;
        StateInit map2 = StateKt.map(stateBuildState4, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(i3));
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda122 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12(i3);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda122.f$0 = map2;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda122.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda122);
        this.mobileIsDefault = map2;
        StateInit map3 = StateKt.map(stateBuildState, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(i));
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda123 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12(i);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda123.f$0 = map3;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda123.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda123);
        this.hasCarrierMergedConnection = map3;
        StateInit map4 = StateKt.map(stateBuildState4, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(i4));
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda124 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12(i4);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda124.f$0 = map4;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda124.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda124);
        this.defaultConnectionIsValidated = map4;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda88 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(i4);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda88.f$0 = this;
        VarHandle.storeStoreFence();
        this.activeSubChangedInGroupEvent = kairosBuilderImplKairosBuilder.buildEvents(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda88);
        StateInit map5 = StateKt.map(stateBuildState3, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(i2));
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(i);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        this.isInEcmMode = StateKt.flatMap(map5, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42);
        NameData nameData2 = TaggingKt.toNameData(TaggingKt.nameTag("State.selector"), "State.selector");
        String[] strArr = {"changes"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag2 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag2;
        } else if (nameData2 instanceof NameTaggingDisabled) {
            fullNameTag = nameData2;
        } else {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr)), ((FullNameTag) nameData2).operatorName);
        }
        EventsInit eventsInitChanges = StateKt.changes(stateBuildState, fullNameTag);
        String[] strArr2 = {"changesOnAndOff"};
        if (z) {
            if (nameData2 instanceof NameTaggingDisabled) {
                fullNameTag2 = nameData2;
            } else {
                if (!(nameData2 instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr2)), ((FullNameTag) nameData2).operatorName);
            }
        }
        SelectorKt$$ExternalSyntheticLambda0 selectorKt$$ExternalSyntheticLambda0 = new SelectorKt$$ExternalSyntheticLambda0();
        selectorKt$$ExternalSyntheticLambda0.f$0 = stateBuildState;
        VarHandle.storeStoreFence();
        KeyedEvents keyedEventsGroupByKey = GroupByKt.groupByKey(EventsKt.map(eventsInitChanges, fullNameTag2, selectorKt$$ExternalSyntheticLambda0), nameData2, null);
        StateSelector stateSelector = new StateSelector();
        stateSelector.upstream = stateBuildState;
        stateSelector.groupedChanges = keyedEventsGroupByKey;
        VarHandle.storeStoreFence();
        this.carrierMergedSelector = stateSelector;
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        FullMobileConnectionRepositoryKairos fullMobileConnectionRepositoryKairos;
        FullMobileConnectionRepositoryKairos.DumpCache dumpCache;
        DumpCache dumpCache2 = this.dumpCache;
        if (dumpCache2 == null) {
            return;
        }
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, " ");
        indentingPrintWriter.println("Connection cache:");
        indentingPrintWriter.increaseIndent();
        for (Map.Entry entry : dumpCache2.repos.entrySet()) {
            indentingPrintWriter.println(((Number) entry.getKey()).intValue() + ": " + ((MobileConnectionRepositoryKairos) entry.getValue()));
        }
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.println("Connections (" + dumpCache2.repos.size() + " total):");
        indentingPrintWriter.increaseIndent();
        for (MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos : dumpCache2.repos.values()) {
            if ((mobileConnectionRepositoryKairos instanceof FullMobileConnectionRepositoryKairos) && (dumpCache = (fullMobileConnectionRepositoryKairos = (FullMobileConnectionRepositoryKairos) mobileConnectionRepositoryKairos).dumpCache) != null) {
                MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos2 = dumpCache.activeRepo;
                IndentingPrintWriter indentingPrintWriter2 = new IndentingPrintWriter(indentingPrintWriter, "  ");
                indentingPrintWriter2.println("MobileConnectionRepository[" + fullMobileConnectionRepositoryKairos.subId + "]");
                indentingPrintWriter2.increaseIndent();
                indentingPrintWriter2.println("carrierMerged=" + dumpCache.isCarrierMerged);
                indentingPrintWriter2.print("Type (cellular or carrier merged): ");
                if (mobileConnectionRepositoryKairos2 instanceof CarrierMergedConnectionRepositoryKairos) {
                    indentingPrintWriter2.println("Carrier merged");
                } else if (mobileConnectionRepositoryKairos2 instanceof MobileConnectionRepositoryKairosImpl) {
                    indentingPrintWriter2.println("Cellular");
                }
                indentingPrintWriter2.increaseIndent();
                indentingPrintWriter2.println("Provider: " + mobileConnectionRepositoryKairos2);
                indentingPrintWriter2.decreaseIndent();
                indentingPrintWriter2.decreaseIndent();
            }
        }
        indentingPrintWriter.decreaseIndent();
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

    public final void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }
}
