package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import com.android.app.viewcapture.data.ViewNode;
import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.BuildScopeKt$$ExternalSyntheticLambda13;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.FilterKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalInit;
import com.android.systemui.kairos.IncrementalKt;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.StateScopeKt;
import com.android.systemui.kairos.SwitchKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileConnectionsRepositoryKairosImpl f$0;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag;
        int i = this.$r8$classId;
        int i2 = 4;
        MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl = this.f$0;
        switch (i) {
            case 0:
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
                State state = buildScopeImpl.toState(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MobileConnectionsRepositoryKairosImpl$isAnySimSecure$1$1(mobileConnectionsRepositoryKairosImpl, null)), mobileConnectionsRepositoryKairosImpl.mainDispatcher), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.isAnySimSecure"));
                DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScopeImpl, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.isAnySimSecure::logDiffs"), state, mobileConnectionsRepositoryKairosImpl.tableLogger, "Repo", "isAnySimSecure");
                return state;
            case 1:
                Flow flowFlowOn = FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MobileConnectionsRepositoryKairosImpl$mobileSubscriptionsChangeEvent$1$1(mobileConnectionsRepositoryKairosImpl, null)), mobileConnectionsRepositoryKairosImpl.bgDispatcher);
                PartialNameTag partialNameTagNameTag = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.mobileSubscriptionsChangeEvent");
                BuildScopeImpl buildScopeImpl2 = (BuildScopeImpl) ((BuildScope) obj);
                buildScopeImpl2.getClass();
                return BuildScopeKt.toEvents(buildScopeImpl2, TaggingKt.toNameData(partialNameTagNameTag, "Flow.toEvents"), flowFlowOn);
            case 2:
                EventsInit eventsInitMapNotNull = EventsKt.mapNotNull(StateKt.transitions(mobileConnectionsRepositoryKairosImpl.activeMobileDataSubscriptionId, TaggingKt.toNameData(TaggingKt.nameTag("State.transitions"), "State.transitions")), new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(6));
                PartialNameTag partialNameTagNameTag2 = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.activeSubChangedInGroupEvent");
                MobileConnectionsRepositoryKairosImpl$activeSubChangedInGroupEvent$1$2 mobileConnectionsRepositoryKairosImpl$activeSubChangedInGroupEvent$1$2 = new MobileConnectionsRepositoryKairosImpl$activeSubChangedInGroupEvent$1$2(mobileConnectionsRepositoryKairosImpl, null);
                BuildScopeImpl buildScopeImpl3 = (BuildScopeImpl) ((BuildScope) obj);
                buildScopeImpl3.getClass();
                NameData nameData = TaggingKt.toNameData(partialNameTagNameTag2, "Events.mapAsyncLatest");
                String[] strArr = {"mapLatestBuild"};
                boolean z = TaggingKt.TaggingEnabled;
                NameData fullNameTag2 = NameTaggingDisabled.INSTANCE;
                if (!z) {
                    fullNameTag = fullNameTag2;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
                }
                BuildScopeKt$$ExternalSyntheticLambda13 buildScopeKt$$ExternalSyntheticLambda13 = new BuildScopeKt$$ExternalSyntheticLambda13();
                buildScopeKt$$ExternalSyntheticLambda13.f$0 = nameData;
                buildScopeKt$$ExternalSyntheticLambda13.f$1 = mobileConnectionsRepositoryKairosImpl$activeSubChangedInGroupEvent$1$2;
                VarHandle.storeStoreFence();
                Events eventsMapLatestBuild = BuildScopeKt.mapLatestBuild(buildScopeImpl3, fullNameTag, eventsInitMapNotNull, buildScopeKt$$ExternalSyntheticLambda13);
                String[] strArr2 = {"holdState"};
                if (z) {
                    if (nameData instanceof NameTaggingDisabled) {
                        fullNameTag2 = nameData;
                    } else {
                        if (!(nameData instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
                    }
                }
                return FilterKt.filterNotNull(SwitchKt.switchEvents(StateScopeKt.holdState(buildScopeImpl3, fullNameTag2, eventsMapLatestBuild, EventsKt.emptyEvents), nameData));
            case 3:
                return ((BuildScopeImpl) ((BuildScope) obj)).scanToState(FlowKt.flowOn(FlowKt.callbackFlow(new MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1(mobileConnectionsRepositoryKairosImpl, null)), mobileConnectionsRepositoryKairosImpl.bgDispatcher), new Pair(null, EmptySet.INSTANCE), TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.telephonyManagerState"));
            case 4:
                PartialNameTag partialNameTagNameTag3 = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.doAnyModemsSupportEmergencyCalls");
                return BuildScopeKt.asyncEvent((BuildScope) obj, TaggingKt.toNameData(partialNameTagNameTag3, "BuildScope.asyncEvent"), new MobileConnectionsRepositoryKairosImpl$isDeviceEmergencyCallCapable$1$1$1(mobileConnectionsRepositoryKairosImpl, null));
            case 5:
                PartialNameTag partialNameTagNameTag4 = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.fetchSubscriptionModels");
                return BuildScopeKt.asyncEvent((BuildScope) obj, TaggingKt.toNameData(partialNameTagNameTag4, "BuildScope.asyncEvent"), new MobileConnectionsRepositoryKairosImpl$subscriptions$1$1$1(mobileConnectionsRepositoryKairosImpl, null));
            case 6:
                BuildScope buildScope = (BuildScope) obj;
                Events events = mobileConnectionsRepositoryKairosImpl.serviceStateChangedEvent;
                PartialNameTag partialNameTagNameTag5 = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.isDeviceEmergencyCallCapable::rebuildOn");
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(i2);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8.f$0 = mobileConnectionsRepositoryKairosImpl;
                VarHandle.storeStoreFence();
                State stateHoldState = ((BuildScopeImpl) buildScope).stateScope.holdState(SwitchKt.switchEvents(BuildScopeKt.rebuildOn(buildScope, events, partialNameTagNameTag5, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8), TaggingKt.toNameData(TaggingKt.nameTag("State.switchEvents"), "State.switchEvents")), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.isDeviceEmergencyCallCapable"));
                DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.isDeviceEmergencyCallCapable::logDiffs"), stateHoldState, mobileConnectionsRepositoryKairosImpl.tableLogger, "Repo", "deviceEmergencyOnly");
                return stateHoldState;
            case 7:
                BuildScope buildScope2 = (BuildScope) obj;
                EventsInit eventsInitMergeLeft = MergeKt.mergeLeft(mobileConnectionsRepositoryKairosImpl.mobileSubscriptionsChangeEvent, StateKt.getChanges(mobileConnectionsRepositoryKairosImpl.carrierMergedSubId));
                PartialNameTag partialNameTagNameTag6 = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.subscriptions::rebuildOn");
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda82 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(5);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda82.f$0 = mobileConnectionsRepositoryKairosImpl;
                VarHandle.storeStoreFence();
                State stateHoldState2 = ((BuildScopeImpl) buildScope2).stateScope.holdState(SwitchKt.switchEvents(BuildScopeKt.rebuildOn(buildScope2, eventsInitMergeLeft, partialNameTagNameTag6, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda82), TaggingKt.toNameData(TaggingKt.nameTag("State.switchEvents"), "State.switchEvents")), EmptyList.INSTANCE, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.subscriptions"));
                DiffableExtensionsKairosKt.logListDiffsForTable(buildScope2, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.subscriptions::logDiffs"), stateHoldState2, mobileConnectionsRepositoryKairosImpl.tableLogger, "Repo", "subscriptions");
                return stateHoldState2;
            case 8:
                BuildScope buildScope3 = (BuildScope) obj;
                Incremental incrementalAsIncremental$default = IncrementalKt.asIncremental$default(StateKt.map(mobileConnectionsRepositoryKairosImpl.subscriptionsById, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(10)));
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(3);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4.f$0 = mobileConnectionsRepositoryKairosImpl;
                VarHandle.storeStoreFence();
                IncrementalInit incrementalInitApplyLatestSpecForKey$default = BuildScope.applyLatestSpecForKey$default(buildScope3, IncrementalKt.mapValues(incrementalAsIncremental$default, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4), TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.mobileConnectionsBySubId"));
                PartialNameTag partialNameTagNameTag7 = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.dumpCache");
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(4);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42.f$0 = mobileConnectionsRepositoryKairosImpl;
                VarHandle.storeStoreFence();
                ((BuildScopeImpl) buildScope3).observe(incrementalInitApplyLatestSpecForKey$default, EmptyCoroutineContext.INSTANCE, partialNameTagNameTag7, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42);
                return incrementalInitApplyLatestSpecForKey$default;
            case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                MobileMappings.Config config = MobileMappings.Config.readConfig(mobileConnectionsRepositoryKairosImpl.context);
                PartialNameTag partialNameTagNameTag8 = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultDataSubRatConfig");
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2(1);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2.f$1 = mobileConnectionsRepositoryKairosImpl;
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2.f$0 = config;
                VarHandle.storeStoreFence();
                BuildScopeKt.effect((BuildScope) obj, TaggingKt.toNameData(partialNameTagNameTag8, "BuildScope.effect"), EmptyCoroutineContext.INSTANCE, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2);
                return config;
            default:
                EventsInit eventsInitMergeLeft2 = MergeKt.mergeLeft(StateKt.getChanges(mobileConnectionsRepositoryKairosImpl.defaultDataSubId), mobileConnectionsRepositoryKairosImpl.carrierConfigChangedEvent);
                PartialNameTag partialNameTagNameTag9 = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultDataSubRatConfig::rebuildOn");
                MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda83 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda8(9);
                mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda83.f$0 = mobileConnectionsRepositoryKairosImpl;
                VarHandle.storeStoreFence();
                return BuildScopeKt.rebuildOn((BuildScope) obj, eventsInitMergeLeft2, partialNameTagNameTag9, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda83);
        }
    }
}
