package com.android.systemui.log.table;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.BuildScopeKt$$ExternalSyntheticLambda8;
import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DiffableExtensionsKairosKt {
    public static final void logBooleanDiffsForTable(BuildScope buildScope, PartialNameTag partialNameTag, State state, TableLogBuffer tableLogBuffer, String str, String str2) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda0 diffableExtensionsKairosKt$$ExternalSyntheticLambda0 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda0(1);
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$1 = str;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$2 = str2;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$3 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        ((BuildScopeImpl) buildScope).observe(state, EmptyCoroutineContext.INSTANCE, partialNameTag, diffableExtensionsKairosKt$$ExternalSyntheticLambda0);
    }

    public static final void logDiffsForTable(BuildScope buildScope, PartialNameTag partialNameTag, State state, TableLogBuffer tableLogBuffer, String str) {
        NameData fullNameTag;
        BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope;
        DeferredValue deferredValueSampleDeferred = buildScopeImpl.sampleDeferred(state);
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda3 diffableExtensionsKairosKt$$ExternalSyntheticLambda3 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda3();
        diffableExtensionsKairosKt$$ExternalSyntheticLambda3.f$0 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda3.f$1 = str;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda3.f$2 = deferredValueSampleDeferred;
        VarHandle.storeStoreFence();
        NameData nameData = TaggingKt.toNameData(partialNameTag, "BuildScope.effectSync");
        String[] strArr = {"launch"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        BuildScopeKt$$ExternalSyntheticLambda8 buildScopeKt$$ExternalSyntheticLambda8 = new BuildScopeKt$$ExternalSyntheticLambda8(1);
        buildScopeKt$$ExternalSyntheticLambda8.f$0 = nameData;
        buildScopeKt$$ExternalSyntheticLambda8.f$1 = diffableExtensionsKairosKt$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        BuildScopeKt.launchScope(buildScopeImpl, fullNameTag, EmptyCoroutineContext.INSTANCE, buildScopeKt$$ExternalSyntheticLambda8);
        EventsInit changes = StateKt.getChanges(state);
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda4 diffableExtensionsKairosKt$$ExternalSyntheticLambda4 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda4();
        diffableExtensionsKairosKt$$ExternalSyntheticLambda4.f$0 = state;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda4.f$1 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda4.f$2 = str;
        VarHandle.storeStoreFence();
        buildScopeImpl.observeSync(changes, partialNameTag, diffableExtensionsKairosKt$$ExternalSyntheticLambda4);
    }

    public static final void logIntDiffsForTable(BuildScope buildScope, PartialNameTag partialNameTag, State state, TableLogBuffer tableLogBuffer, String str, String str2) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda0 diffableExtensionsKairosKt$$ExternalSyntheticLambda0 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda0(0);
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$1 = str;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$2 = str2;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$3 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        ((BuildScopeImpl) buildScope).observe(state, EmptyCoroutineContext.INSTANCE, partialNameTag, diffableExtensionsKairosKt$$ExternalSyntheticLambda0);
    }

    public static final void logListDiffsForTable(BuildScope buildScope, PartialNameTag partialNameTag, State state, TableLogBuffer tableLogBuffer, String str, String str2) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda0 diffableExtensionsKairosKt$$ExternalSyntheticLambda0 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda0(2);
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$1 = str;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$2 = str2;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$3 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        ((BuildScopeImpl) buildScope).observe(state, EmptyCoroutineContext.INSTANCE, partialNameTag, diffableExtensionsKairosKt$$ExternalSyntheticLambda0);
    }

    public static void logStringDiffsForTable$default(BuildScope buildScope, PartialNameTag partialNameTag, StateInit stateInit, TableLogBuffer tableLogBuffer) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda5 diffableExtensionsKairosKt$$ExternalSyntheticLambda5 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda5();
        diffableExtensionsKairosKt$$ExternalSyntheticLambda5.f$0 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda5.f$3 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        ((BuildScopeImpl) buildScope).observe(stateInit, EmptyCoroutineContext.INSTANCE, partialNameTag, diffableExtensionsKairosKt$$ExternalSyntheticLambda5);
    }
}
