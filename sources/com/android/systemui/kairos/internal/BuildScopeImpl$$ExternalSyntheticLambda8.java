package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.KeyedEvents;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda8 implements Function0 {
    public /* synthetic */ BuildScopeImpl f$0;
    public /* synthetic */ ContextScope f$1;
    public /* synthetic */ DeferredValue f$2;
    public /* synthetic */ KeyedEvents f$3;
    public /* synthetic */ NameData f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NameData fullNameTag;
        BuildScopeImpl buildScopeImpl = this.f$0;
        ContextScope contextScope = this.f$1;
        DeferredValue deferredValue = this.f$2;
        KeyedEvents keyedEvents = this.f$3;
        NameData nameData = this.f$4;
        BuildScopeImpl buildScopeImplAccess$reenterBuildScope = BuildScopeImplKt.access$reenterBuildScope(buildScopeImpl, buildScopeImpl, contextScope);
        Map map = (Map) deferredValue.unwrapped.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object key2 = entry.getKey();
            Function1 function1 = (Function1) entry.getValue();
            EventsInit eventsInit = keyedEvents.get(key2);
            if (!TaggingKt.TaggingEnabled) {
                fullNameTag = NameTaggingDisabled.INSTANCE;
            } else if (nameData instanceof NameTaggingDisabled) {
                fullNameTag = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
                BuildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1 buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1 = new BuildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1(0);
                buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1.$this_mapName = nameData;
                buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1.$k$inlined = key2;
                buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1.$this_run$inlined = buildScopeImplAccess$reenterBuildScope;
                VarHandle.storeStoreFence();
                fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1), ((FullNameTag) nameData).operatorName);
            }
            linkedHashMap.put(key, function1.invoke(buildScopeImplAccess$reenterBuildScope.childBuildScope(eventsInit, fullNameTag)));
        }
        return linkedHashMap;
    }
}
