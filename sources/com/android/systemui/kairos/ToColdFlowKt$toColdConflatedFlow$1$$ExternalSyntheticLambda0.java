package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ NameData f$1;
    public /* synthetic */ ProducerScope f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NameData fullNameTag;
        NameData fullNameTag2;
        int i = this.$r8$classId;
        NameData fullNameTag3 = NameTaggingDisabled.INSTANCE;
        switch (i) {
            case 0:
                Events events = (Events) this.f$0;
                NameData nameData = this.f$1;
                ProducerScope producerScope = this.f$2;
                BuildScope buildScope = (BuildScope) obj;
                String[] strArr = {"sendOutput"};
                if (TaggingKt.TaggingEnabled) {
                    if (nameData instanceof NameTaggingDisabled) {
                        fullNameTag3 = nameData;
                    } else {
                        if (!(nameData instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
                    }
                }
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1(0);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1.f$0 = producerScope;
                VarHandle.storeStoreFence();
                return ((BuildScopeImpl) buildScope).observeSync(events, fullNameTag3, toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1);
            default:
                NameData fullNameTag4 = this.f$1;
                State state = (State) this.f$0;
                ProducerScope producerScope2 = this.f$2;
                BuildScope buildScope2 = (BuildScope) obj;
                String[] strArr2 = {"sendOutput"};
                if (!TaggingKt.TaggingEnabled) {
                    fullNameTag4 = fullNameTag3;
                } else if (!(fullNameTag4 instanceof NameTaggingDisabled)) {
                    if (!(fullNameTag4 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr2)), ((FullNameTag) fullNameTag4).operatorName);
                }
                ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1 toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda12 = new ToColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda1(1);
                toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda12.f$0 = producerScope2;
                VarHandle.storeStoreFence();
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope2;
                Events now = buildScopeImpl.getNow();
                String[] strArr3 = {"sampleNow"};
                boolean z = TaggingKt.TaggingEnabled;
                if (!z) {
                    fullNameTag = fullNameTag3;
                } else if (fullNameTag4 instanceof NameTaggingDisabled) {
                    fullNameTag = fullNameTag4;
                } else {
                    if (!(fullNameTag4 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr3)), ((FullNameTag) fullNameTag4).operatorName);
                }
                BuildScopeKt$$ExternalSyntheticLambda3 buildScopeKt$$ExternalSyntheticLambda3 = new BuildScopeKt$$ExternalSyntheticLambda3(0);
                buildScopeKt$$ExternalSyntheticLambda3.f$0 = state;
                VarHandle.storeStoreFence();
                EventsInit map = EventsKt.map(now, fullNameTag, buildScopeKt$$ExternalSyntheticLambda3);
                String[] strArr4 = {"currentOrNew"};
                if (!z) {
                    fullNameTag2 = fullNameTag3;
                } else if (fullNameTag4 instanceof NameTaggingDisabled) {
                    fullNameTag2 = fullNameTag4;
                } else {
                    if (!(fullNameTag4 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr4)), ((FullNameTag) fullNameTag4).operatorName);
                }
                String[] strArr5 = {"changes"};
                if (z) {
                    if (fullNameTag4 instanceof NameTaggingDisabled) {
                        fullNameTag3 = fullNameTag4;
                    } else {
                        if (!(fullNameTag4 instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag4, strArr5)), ((FullNameTag) fullNameTag4).operatorName);
                    }
                }
                return buildScopeImpl.observeSync(MergeKt.mergeWith(map, fullNameTag2, StateKt.changes(state, fullNameTag3), new BuildScopeKt$$ExternalSyntheticLambda4()), fullNameTag4, toColdFlowKt$toColdConflatedFlow$1$$ExternalSyntheticLambda12);
        }
    }
}
