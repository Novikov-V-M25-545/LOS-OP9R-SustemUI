package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.StateScopeImpl;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LocalNetwork$activateSpec$2$job$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LocalNetwork f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ CoalescingMutableEvents f$2;
    public /* synthetic */ NameData f$3;
    public /* synthetic */ Function1 f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LocalNetwork localNetwork = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        CoalescingMutableEvents coalescingMutableEvents = this.f$2;
        NameData fullNameTag = this.f$3;
        Function1 function1 = this.f$4;
        EvalScope evalScope = (EvalScope) obj;
        BuildScopeImpl buildScopeImplChildBuildScope = new BuildScopeImpl(localNetwork.nameData, evalScope.getEpoch(), new StateScopeImpl(localNetwork.nameData, evalScope.getEpoch(), evalScope, localNetwork.deathSignalLazy), coroutineScope).childBuildScope(coalescingMutableEvents, fullNameTag);
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (!(fullNameTag instanceof NameTaggingDisabled)) {
            if (!(fullNameTag instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
            LocalNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1 localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1 = new LocalNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1(1);
            localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1.$this_mapName = fullNameTag;
            VarHandle.storeStoreFence();
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1), ((FullNameTag) fullNameTag).operatorName);
        }
        LocalNetwork$$ExternalSyntheticLambda0 localNetwork$$ExternalSyntheticLambda0 = new LocalNetwork$$ExternalSyntheticLambda0(1);
        localNetwork$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        return BuildScopeKt.launchScope(buildScopeImplChildBuildScope, fullNameTag, EmptyCoroutineContext.INSTANCE, localNetwork$$ExternalSyntheticLambda0);
    }
}
