package com.android.systemui.kairos.internal;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.EventsLoop;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.SwitchKt;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.InitializedLazyImpl;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class EvalScopeImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EvalScopeImpl f$0;

    public /* synthetic */ EvalScopeImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        char c;
        int i;
        NameData fullNameTag5;
        NameData fullNameTag6;
        int i2 = this.$r8$classId;
        EvalScopeImpl evalScopeImpl = this.f$0;
        switch (i2) {
            case 0:
                NameData fullNameTag7 = NameTaggingDisabled.INSTANCE;
                EventsLoop eventsLoop = new EventsLoop();
                KProperty[] kPropertyArr = EvalScopeImpl.$$delegatedProperties;
                KProperty kProperty = kPropertyArr[0];
                EventsInit eventsInitMapCheap = EventsKt.mapCheap(eventsLoop, new EvalScopeImpl$$ExternalSyntheticLambda3());
                EvalScopeImpl$$ExternalSyntheticLambda0 evalScopeImpl$$ExternalSyntheticLambda0 = new EvalScopeImpl$$ExternalSyntheticLambda0(1);
                evalScopeImpl$$ExternalSyntheticLambda0.f$0 = evalScopeImpl;
                VarHandle.storeStoreFence();
                NameData nameData = TaggingKt.toNameData(PartialNameTag.m2300boximpl(evalScopeImpl$$ExternalSyntheticLambda0), "TransactionScope.now");
                String[] strArr = {"switchedIn"};
                boolean z = TaggingKt.TaggingEnabled;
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
                String[] strArr2 = {"always"};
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
                StateSource stateSource = new StateSource(new InitializedLazyImpl(new EventsInit(new Init(fullNameTag2, new InitKt$constInit$1(EvalScopeImplKt.alwaysImpl)))), fullNameTag);
                String[] strArr3 = {"calm"};
                if (!z) {
                    fullNameTag3 = fullNameTag7;
                } else if (fullNameTag instanceof NameTaggingDisabled) {
                    fullNameTag3 = fullNameTag;
                } else {
                    if (!(fullNameTag instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr3)), ((FullNameTag) fullNameTag).operatorName);
                }
                String[] strArr4 = {"newValues"};
                if (!z) {
                    fullNameTag4 = fullNameTag7;
                    c = 0;
                    i = 1;
                } else if (fullNameTag3 instanceof NameTaggingDisabled) {
                    c = 0;
                    i = 1;
                    fullNameTag4 = fullNameTag3;
                } else {
                    if (!(fullNameTag3 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c = 0;
                    i = 1;
                    fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr4)), ((FullNameTag) fullNameTag3).operatorName);
                }
                StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(stateSource);
                EvalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1 evalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1 = new EvalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1();
                evalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1.$nameData$inlined = fullNameTag4;
                evalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
                evalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1.$switchOff$inlined = eventsInitMapCheap;
                VarHandle.storeStoreFence();
                String[] strArr5 = {"newValues", "cached"};
                if (!z) {
                    fullNameTag5 = fullNameTag7;
                } else if (fullNameTag3 instanceof NameTaggingDisabled) {
                    fullNameTag5 = fullNameTag3;
                } else {
                    if (!(fullNameTag3 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr5)), ((FullNameTag) fullNameTag3).operatorName);
                }
                PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1Cached = PullNodesKt.cached(evalScopeImpl$now_delegate$lambda$8$$inlined$activatedStateSource$1, fullNameTag5);
                String[] strArr6 = {"toSingletonMap"};
                if (!z) {
                    fullNameTag6 = fullNameTag7;
                } else if (fullNameTag3 instanceof NameTaggingDisabled) {
                    fullNameTag6 = fullNameTag3;
                } else {
                    if (!(fullNameTag3 instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr6)), ((FullNameTag) fullNameTag3).operatorName);
                }
                DemuxImpl DemuxImpl = DemuxKt.DemuxImpl(fullNameTag3, new StateImplKt$distinctChanges$$inlined$filterPresentImpl$1(fullNameTag6, pullNodesKt$cached$$inlined$EventsImplCheap$1Cached), Integer.valueOf(i), new SingletonMapK.Factory());
                Unit unit = Unit.INSTANCE;
                DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1 demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey = DemuxImpl.eventsForKey(unit);
                String[] strArr7 = {"activateState"};
                if (z) {
                    if (fullNameTag instanceof NameTaggingDisabled) {
                        fullNameTag7 = fullNameTag;
                    } else {
                        if (!(fullNameTag instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fullNameTag7 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr7)), ((FullNameTag) fullNameTag).operatorName);
                    }
                }
                Output output = new Output(fullNameTag7, new StateImplKt$activatedStateSource$$inlined$OneShot$1(demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey, stateSource));
                output.result = unit;
                evalScopeImpl.scheduleOutput(output);
                EventsInit eventsInitSwitchEvents = SwitchKt.switchEvents(new StateInit(new Init(nameData, new InitKt$constInit$1(new StateImpl(fullNameTag, demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey, stateSource)))), nameData);
                KProperty kProperty2 = kPropertyArr[c];
                eventsLoop.setLoopback(eventsInitSwitchEvents);
                KProperty kProperty3 = kPropertyArr[c];
                return eventsLoop;
            default:
                return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m("now(epoch=", ")", evalScopeImpl.$$delegate_0.epoch);
        }
    }
}
