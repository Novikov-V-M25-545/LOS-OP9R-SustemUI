package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.FilterKt;
import com.android.systemui.kairos.FilterKt$$ExternalSyntheticLambda1;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalInit;
import com.android.systemui.kairos.IncrementalKt;
import com.android.systemui.kairos.MergeKt$$ExternalSyntheticLambda1;
import com.android.systemui.kairos.MergeKt$$ExternalSyntheticLambda2;
import com.android.systemui.kairos.MergeKt$mergeEventsIncrementallyPromptly$$inlined$mapImpl$1;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.StateKt$$ExternalSyntheticLambda4;
import com.android.systemui.kairos.StateScopeKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.StateScopeKt$$ExternalSyntheticLambda2;
import com.android.systemui.kairos.StateScopeKt$$ExternalSyntheticLambda5;
import com.android.systemui.kairos.StateScopeKt$$ExternalSyntheticLambda6;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.InitKt$constInit$1;
import com.android.systemui.kairos.internal.MuxKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.internal.MuxKt$awaitValues$$inlined$mapImpl$1;
import com.android.systemui.kairos.internal.MuxLifecycle;
import com.android.systemui.kairos.internal.MuxPromptKt;
import com.android.systemui.kairos.internal.StateScopeImpl;
import com.android.systemui.kairos.internal.store.HashMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconsInteractorKairosImpl f$0;

    public /* synthetic */ MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        int i = this.$r8$classId;
        int i2 = 1;
        MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl = this.f$0;
        switch (i) {
            case 0:
                BuildScope buildScope = (BuildScope) obj;
                StateInit map = StateKt.map(mobileIconsInteractorKairosImpl.filteredSubscriptions, new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(6));
                Incremental mobileConnectionsBySubId = mobileIconsInteractorKairosImpl.mobileConnectionsRepo.getMobileConnectionsBySubId();
                MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10(2);
                mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10.f$0 = map;
                VarHandle.storeStoreFence();
                StateScopeImpl stateScopeImpl = ((BuildScopeImpl) buildScope).stateScope;
                NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("Incremental.filterIncrementally"), "Incremental.filterIncrementally");
                StateScopeKt$$ExternalSyntheticLambda0 stateScopeKt$$ExternalSyntheticLambda0 = new StateScopeKt$$ExternalSyntheticLambda0(i2);
                stateScopeKt$$ExternalSyntheticLambda0.f$0 = mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10;
                stateScopeKt$$ExternalSyntheticLambda0.f$1 = nameData;
                VarHandle.storeStoreFence();
                String[] strArr = {"transformValues"};
                boolean z = TaggingKt.TaggingEnabled;
                NameData fullNameTag5 = NameTaggingDisabled.INSTANCE;
                if (!z) {
                    fullNameTag = fullNameTag5;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
                }
                int i3 = 0;
                StateScopeKt$$ExternalSyntheticLambda2 stateScopeKt$$ExternalSyntheticLambda2 = new StateScopeKt$$ExternalSyntheticLambda2(i3);
                stateScopeKt$$ExternalSyntheticLambda2.f$0 = stateScopeKt$$ExternalSyntheticLambda0;
                VarHandle.storeStoreFence();
                IncrementalInit incrementalInitMapValues = IncrementalKt.mapValues(mobileConnectionsBySubId, fullNameTag, stateScopeKt$$ExternalSyntheticLambda2);
                String[] strArr2 = {"getChanges"};
                if (!z) {
                    fullNameTag2 = fullNameTag5;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag2 = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
                }
                IncrementalInit incrementalInitMapValues2 = IncrementalKt.mapValues(incrementalInitMapValues, fullNameTag2, new StateScopeKt$$ExternalSyntheticLambda5());
                String[] strArr3 = {"mergeChanges"};
                if (!z) {
                    fullNameTag3 = fullNameTag5;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag3 = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3)), ((FullNameTag) nameData).operatorName);
                }
                String[] strArr4 = {"patches"};
                if (!z) {
                    fullNameTag4 = fullNameTag5;
                } else if (fullNameTag3 instanceof NameTaggingDisabled) {
                    fullNameTag4 = fullNameTag3;
                } else {
                    if (!(fullNameTag3 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr4)), ((FullNameTag) fullNameTag3).operatorName);
                }
                MergeKt$$ExternalSyntheticLambda1 mergeKt$$ExternalSyntheticLambda1 = new MergeKt$$ExternalSyntheticLambda1();
                MergeKt$mergeEventsIncrementallyPromptly$$inlined$mapImpl$1 mergeKt$mergeEventsIncrementallyPromptly$$inlined$mapImpl$1 = new MergeKt$mergeEventsIncrementallyPromptly$$inlined$mapImpl$1();
                mergeKt$mergeEventsIncrementallyPromptly$$inlined$mapImpl$1.$nameData$inlined = fullNameTag4;
                mergeKt$mergeEventsIncrementallyPromptly$$inlined$mapImpl$1.$transform$inlined = mergeKt$$ExternalSyntheticLambda1;
                mergeKt$mergeEventsIncrementallyPromptly$$inlined$mapImpl$1.$this_mergeEventsIncrementallyPromptly$inlined = incrementalInitMapValues2;
                VarHandle.storeStoreFence();
                MergeKt$$ExternalSyntheticLambda2 mergeKt$$ExternalSyntheticLambda2 = new MergeKt$$ExternalSyntheticLambda2(i3);
                mergeKt$$ExternalSyntheticLambda2.f$0 = incrementalInitMapValues2;
                VarHandle.storeStoreFence();
                MergeKt$$ExternalSyntheticLambda2 mergeKt$$ExternalSyntheticLambda22 = new MergeKt$$ExternalSyntheticLambda2(i2);
                mergeKt$$ExternalSyntheticLambda22.f$0 = mergeKt$mergeEventsIncrementallyPromptly$$inlined$mapImpl$1;
                VarHandle.storeStoreFence();
                MuxLifecycle muxLifecycleSwitchPromptImpl = MuxPromptKt.switchPromptImpl(fullNameTag3, mergeKt$$ExternalSyntheticLambda2, mergeKt$$ExternalSyntheticLambda22, new HashMapK.Factory());
                String[] strArr5 = {"awaitValues"};
                if (z) {
                    if (fullNameTag3 instanceof NameTaggingDisabled) {
                        fullNameTag5 = fullNameTag3;
                    } else {
                        if (!(fullNameTag3 instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr5)), ((FullNameTag) fullNameTag3).operatorName);
                    }
                }
                MuxKt$$ExternalSyntheticLambda0 muxKt$$ExternalSyntheticLambda0 = new MuxKt$$ExternalSyntheticLambda0();
                MuxKt$awaitValues$$inlined$mapImpl$1 muxKt$awaitValues$$inlined$mapImpl$1 = new MuxKt$awaitValues$$inlined$mapImpl$1();
                muxKt$awaitValues$$inlined$mapImpl$1.$nameData$inlined = fullNameTag5;
                muxKt$awaitValues$$inlined$mapImpl$1.$transform$inlined = muxKt$$ExternalSyntheticLambda0;
                muxKt$awaitValues$$inlined$mapImpl$1.$this_awaitValues$inlined = muxLifecycleSwitchPromptImpl;
                VarHandle.storeStoreFence();
                EventsInit eventsInit = new EventsInit(new Init(fullNameTag3, new InitKt$constInit$1(muxKt$awaitValues$$inlined$mapImpl$1)));
                StateScopeKt$$ExternalSyntheticLambda6 stateScopeKt$$ExternalSyntheticLambda6 = new StateScopeKt$$ExternalSyntheticLambda6(i3);
                stateScopeKt$$ExternalSyntheticLambda6.f$0 = incrementalInitMapValues;
                VarHandle.storeStoreFence();
                IncrementalInit incrementalInitFoldStateMapIncrementally = stateScopeImpl.foldStateMapIncrementally(eventsInit, stateScopeImpl.deferredStateScope(stateScopeKt$$ExternalSyntheticLambda6), nameData);
                MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda102 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda10(i2);
                mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda102.f$0 = mobileIconsInteractorKairosImpl;
                VarHandle.storeStoreFence();
                return BuildScope.applyLatestSpecForKey$default(buildScope, IncrementalKt.mapValues(incrementalInitFoldStateMapIncrementally, mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda102), TaggingKt.nameTag("MobileIconsInteractorKairosImpl.icons"));
            default:
                BuildScope buildScope2 = (BuildScope) obj;
                MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos = mobileIconsInteractorKairosImpl.mobileConnectionsRepo;
                Events activeSubChangedInGroupEvent = mobileConnectionsRepositoryKairos.getActiveSubChangedInGroupEvent();
                State defaultConnectionIsValidated = mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated();
                NameData nameData2 = TaggingKt.toNameData(TaggingKt.nameTag("Events.filter(State)"), "Events.filter(State)");
                FilterKt$$ExternalSyntheticLambda1 filterKt$$ExternalSyntheticLambda1 = new FilterKt$$ExternalSyntheticLambda1();
                filterKt$$ExternalSyntheticLambda1.f$0 = defaultConnectionIsValidated;
                VarHandle.storeStoreFence();
                EventsInit eventsInitFilter = FilterKt.filter(activeSubChangedInGroupEvent, nameData2, filterKt$$ExternalSyntheticLambda1);
                PartialNameTag partialNameTagNameTag = TaggingKt.nameTag("MobileIconsInteractorKairos.forcingCellularValidationNewInnerState");
                MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(i2);
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope2;
                buildScopeImpl.getClass();
                StateInit stateInitFlatMap = StateKt.flatMap(buildScopeImpl.stateScope.holdState(BuildScopeKt.mapLatestBuild(buildScopeImpl, TaggingKt.toNameData(partialNameTagNameTag, "Events.mapLatestBuild"), eventsInitFilter, mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1), StateKt.stateOf(Boolean.FALSE), TaggingKt.nameTag("MobileIconsInteractorKairos.forcingCellularValidation")), TaggingKt.toNameData(TaggingKt.nameTag("State.flatten"), "State.flatten"), new StateKt$$ExternalSyntheticLambda4());
                DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope2, TaggingKt.nameTag("MobileIconsInteractorKairos.forcingCellularValidation::logDiffs"), stateInitFlatMap, mobileIconsInteractorKairosImpl.tableLogger, "Intr", "forcingValidation");
                return stateInitFlatMap;
        }
    }
}
