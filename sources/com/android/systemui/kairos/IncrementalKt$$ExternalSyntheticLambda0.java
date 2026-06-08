package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1;
import com.android.systemui.kairos.internal.DemuxKt;
import com.android.systemui.kairos.internal.DerivedMap;
import com.android.systemui.kairos.internal.EventsImpl;
import com.android.systemui.kairos.internal.IncrementalImpl;
import com.android.systemui.kairos.internal.IncrementalImplKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.internal.IncrementalImplKt$$ExternalSyntheticLambda1;
import com.android.systemui.kairos.internal.IncrementalImplKt$calmUpdates$$inlined$mapImpl$1;
import com.android.systemui.kairos.internal.IncrementalImplKt$calmUpdates$maybeChanges$1;
import com.android.systemui.kairos.internal.IncrementalImplKt$mapValuesImpl$$inlined$mapImpl$1;
import com.android.systemui.kairos.internal.NetworkScope;
import com.android.systemui.kairos.internal.PullNodesKt;
import com.android.systemui.kairos.internal.PullNodesKt$cached$$inlined$EventsImplCheap$1;
import com.android.systemui.kairos.internal.StateImpl;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IncrementalKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NameData f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ IncrementalKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        NameData fullNameTag6;
        NameData fullNameTag7;
        switch (this.$r8$classId) {
            case 0:
                NameData nameData = this.f$0;
                Incremental incremental = (Incremental) this.f$1;
                Function2 function2 = (Function2) this.f$2;
                IncrementalKt$$ExternalSyntheticLambda4 incrementalKt$$ExternalSyntheticLambda4 = new IncrementalKt$$ExternalSyntheticLambda4(1);
                incrementalKt$$ExternalSyntheticLambda4.f$0 = incremental;
                VarHandle.storeStoreFence();
                IncrementalKt$$ExternalSyntheticLambda6 incrementalKt$$ExternalSyntheticLambda6 = new IncrementalKt$$ExternalSyntheticLambda6();
                incrementalKt$$ExternalSyntheticLambda6.f$0 = function2;
                VarHandle.storeStoreFence();
                IncrementalImplKt$$ExternalSyntheticLambda0 incrementalImplKt$$ExternalSyntheticLambda0 = new IncrementalImplKt$$ExternalSyntheticLambda0();
                incrementalImplKt$$ExternalSyntheticLambda0.f$0 = incrementalKt$$ExternalSyntheticLambda6;
                VarHandle.storeStoreFence();
                DerivedMap derivedMap = new DerivedMap(nameData, incrementalKt$$ExternalSyntheticLambda4, incrementalImplKt$$ExternalSyntheticLambda0);
                String[] strArr = {"mappedPatches"};
                boolean z = TaggingKt.TaggingEnabled;
                NameData fullNameTag8 = NameTaggingDisabled.INSTANCE;
                if (!z) {
                    fullNameTag = fullNameTag8;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
                }
                IncrementalImplKt$$ExternalSyntheticLambda1 incrementalImplKt$$ExternalSyntheticLambda1 = new IncrementalImplKt$$ExternalSyntheticLambda1();
                incrementalImplKt$$ExternalSyntheticLambda1.f$0 = incrementalKt$$ExternalSyntheticLambda6;
                VarHandle.storeStoreFence();
                IncrementalImplKt$mapValuesImpl$$inlined$mapImpl$1 incrementalImplKt$mapValuesImpl$$inlined$mapImpl$1 = new IncrementalImplKt$mapValuesImpl$$inlined$mapImpl$1(0);
                incrementalImplKt$mapValuesImpl$$inlined$mapImpl$1.$nameData$inlined = fullNameTag;
                incrementalImplKt$mapValuesImpl$$inlined$mapImpl$1.$transform$inlined = incrementalImplKt$$ExternalSyntheticLambda1;
                incrementalImplKt$mapValuesImpl$$inlined$mapImpl$1.$incrementalImpl$inlined = incrementalKt$$ExternalSyntheticLambda4;
                VarHandle.storeStoreFence();
                String[] strArr2 = {"cached"};
                if (!z) {
                    fullNameTag2 = fullNameTag8;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag2 = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
                }
                PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1Cached = PullNodesKt.cached(incrementalImplKt$mapValuesImpl$$inlined$mapImpl$1, fullNameTag2);
                String[] strArr3 = {"maybeChanges"};
                if (!z) {
                    fullNameTag3 = fullNameTag8;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag3 = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3)), ((FullNameTag) nameData).operatorName);
                }
                IncrementalImplKt$calmUpdates$maybeChanges$1 incrementalImplKt$calmUpdates$maybeChanges$1 = new IncrementalImplKt$calmUpdates$maybeChanges$1(derivedMap);
                IncrementalImplKt$mapValuesImpl$$inlined$mapImpl$1 incrementalImplKt$mapValuesImpl$$inlined$mapImpl$12 = new IncrementalImplKt$mapValuesImpl$$inlined$mapImpl$1(1);
                incrementalImplKt$mapValuesImpl$$inlined$mapImpl$12.$nameData$inlined = fullNameTag3;
                incrementalImplKt$mapValuesImpl$$inlined$mapImpl$12.$transform$inlined = incrementalImplKt$calmUpdates$maybeChanges$1;
                incrementalImplKt$mapValuesImpl$$inlined$mapImpl$12.$incrementalImpl$inlined = pullNodesKt$cached$$inlined$EventsImplCheap$1Cached;
                VarHandle.storeStoreFence();
                String[] strArr4 = {"maybeChanges", "cached"};
                if (!z) {
                    fullNameTag4 = fullNameTag8;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag4 = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr4)), ((FullNameTag) nameData).operatorName);
                }
                PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1Cached2 = PullNodesKt.cached(incrementalImplKt$mapValuesImpl$$inlined$mapImpl$12, fullNameTag4);
                String[] strArr5 = {"calm"};
                if (!z) {
                    fullNameTag5 = fullNameTag8;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag5 = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr5)), ((FullNameTag) nameData).operatorName);
                }
                String[] strArr6 = {"toSingletonMap"};
                if (!z) {
                    fullNameTag6 = fullNameTag8;
                } else if (fullNameTag5 instanceof NameTaggingDisabled) {
                    fullNameTag6 = fullNameTag5;
                } else {
                    if (!(fullNameTag5 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag5, strArr6)), ((FullNameTag) fullNameTag5).operatorName);
                }
                DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1 demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey = DemuxKt.DemuxImpl(fullNameTag5, new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag6, pullNodesKt$cached$$inlined$EventsImplCheap$1Cached2, 2), 1, new SingletonMapK.Factory()).eventsForKey(Unit.INSTANCE);
                String[] strArr7 = {"incChanges"};
                if (!z) {
                    fullNameTag7 = fullNameTag8;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag7 = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag7 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr7)), ((FullNameTag) nameData).operatorName);
                }
                IncrementalImplKt$calmUpdates$$inlined$mapImpl$1 incrementalImplKt$calmUpdates$$inlined$mapImpl$1 = new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag7, demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey, 0);
                String[] strArr8 = {"incPatches"};
                if (z) {
                    if (nameData instanceof NameTaggingDisabled) {
                        fullNameTag8 = nameData;
                    } else {
                        if (!(nameData instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fullNameTag8 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr8)), ((FullNameTag) nameData).operatorName);
                    }
                }
                Pair pair = new Pair(new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag8, demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey, 1), incrementalImplKt$calmUpdates$$inlined$mapImpl$1);
                return new IncrementalImpl(nameData, (EventsImpl) pair.component2(), (EventsImpl) pair.component1(), derivedMap);
            default:
                StateInit stateInit = (StateInit) this.f$1;
                NameData nameData2 = this.f$0;
                EventsInit eventsInit = (EventsInit) this.f$2;
                NetworkScope networkScope = (NetworkScope) obj;
                StateImpl stateImpl = (StateImpl) stateInit.init.connect(networkScope);
                return new IncrementalImpl(nameData2, stateImpl.changes, (EventsImpl) EventsKt.getInit(eventsInit).connect(networkScope), stateImpl.store);
        }
    }
}
