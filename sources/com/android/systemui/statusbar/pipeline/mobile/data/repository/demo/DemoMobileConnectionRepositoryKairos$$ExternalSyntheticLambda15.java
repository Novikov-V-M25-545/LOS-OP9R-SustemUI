package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.StateScopeKt$$ExternalSyntheticLambda2;
import com.android.systemui.kairos.StateScopeKt$$ExternalSyntheticLambda6;
import com.android.systemui.kairos.TransactionScopeKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.internal.StateScopeImpl;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DemoMobileConnectionRepositoryKairos f$0;

    public /* synthetic */ DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag;
        NameData fullNameTag2;
        int i = this.$r8$classId;
        DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos = this.f$0;
        switch (i) {
            case 0:
                BuildScope buildScope = (BuildScope) obj;
                State state = demoMobileConnectionRepositoryKairos.lastEvent;
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43(1);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43.f$0 = demoMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                StateScopeImpl stateScopeImpl = ((BuildScopeImpl) buildScope).stateScope;
                NameData nameData = TaggingKt.toNameData(TaggingKt.nameTag("State.mapTransactionally"), "State.mapTransactionally");
                String[] strArr = {"makeTransactional"};
                boolean z = TaggingKt.TaggingEnabled;
                NameData fullNameTag3 = NameTaggingDisabled.INSTANCE;
                if (!z) {
                    fullNameTag = fullNameTag3;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
                }
                StateScopeKt$$ExternalSyntheticLambda2 stateScopeKt$$ExternalSyntheticLambda2 = new StateScopeKt$$ExternalSyntheticLambda2(2);
                stateScopeKt$$ExternalSyntheticLambda2.f$0 = demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43;
                VarHandle.storeStoreFence();
                StateInit map = StateKt.map(state, fullNameTag, stateScopeKt$$ExternalSyntheticLambda2);
                String[] strArr2 = {"changes"};
                if (!z) {
                    fullNameTag2 = fullNameTag3;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag2 = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
                }
                EventsInit eventsInitChanges = StateKt.changes(map, fullNameTag2);
                String[] strArr3 = {"changesSampled"};
                if (z) {
                    if (nameData instanceof NameTaggingDisabled) {
                        fullNameTag3 = nameData;
                    } else {
                        if (!(nameData instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3)), ((FullNameTag) nameData).operatorName);
                    }
                }
                EventsInit map2 = EventsKt.map(eventsInitChanges, fullNameTag3, new TransactionScopeKt$$ExternalSyntheticLambda0());
                StateScopeKt$$ExternalSyntheticLambda6 stateScopeKt$$ExternalSyntheticLambda6 = new StateScopeKt$$ExternalSyntheticLambda6(1);
                stateScopeKt$$ExternalSyntheticLambda6.f$0 = map;
                VarHandle.storeStoreFence();
                StateInit stateInitHoldStateDeferred = stateScopeImpl.holdStateDeferred(map2, stateScopeImpl.evalScope.deferredTransactionScope(stateScopeKt$$ExternalSyntheticLambda6), nameData);
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(9);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logDiffsForTable(buildScope, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31), stateInitHoldStateDeferred, demoMobileConnectionRepositoryKairos.tableLogBuffer, "");
                return stateInitHoldStateDeferred;
            case 1:
                StateInit map3 = StateKt.map(demoMobileConnectionRepositoryKairos.lastEvent, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(17));
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(10);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312.f$0 = demoMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logIntDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda312), map3, demoMobileConnectionRepositoryKairos.tableLogBuffer, "", "defaultNumberOfLevels");
                return map3;
            default:
                BuildScope buildScope2 = (BuildScope) obj;
                StateInit map4 = StateKt.map(demoMobileConnectionRepositoryKairos.lastEvent, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(13));
                DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(1);
                demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313.f$0 = demoMobileConnectionRepositoryKairos;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope2, PartialNameTag.m2300boximpl(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda313), map4, demoMobileConnectionRepositoryKairos.tableLogBuffer, "", "inflate");
                return map4;
        }
    }
}
