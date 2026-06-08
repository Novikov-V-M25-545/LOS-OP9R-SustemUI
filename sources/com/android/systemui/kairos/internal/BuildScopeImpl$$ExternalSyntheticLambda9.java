package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.KeyedEvents;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda9 implements Function3 {
    public /* synthetic */ BuildScopeImpl f$0;
    public /* synthetic */ ContextScope f$1;
    public /* synthetic */ NameData f$2;
    public /* synthetic */ KeyedEvents f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyedEvents keyedEvents;
        Object objM2299boximpl;
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        BuildScopeImpl buildScopeImpl = this.f$0;
        ContextScope contextScope = this.f$1;
        NameData nameData = this.f$2;
        KeyedEvents keyedEvents2 = this.f$3;
        Map map = (Map) obj2;
        ((Integer) obj3).getClass();
        BuildScopeImpl buildScopeImplAccess$reenterBuildScope = BuildScopeImplKt.access$reenterBuildScope((EvalScope) obj, buildScopeImpl, contextScope);
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object key2 = entry.getKey();
            Maybe maybe = (Maybe) entry.getValue();
            if (maybe instanceof Maybe.Present) {
                Function1 function1 = (Function1) ((Maybe.Present) maybe).value;
                boolean z = TaggingKt.TaggingEnabled;
                int i = 1;
                NameData fullNameTag6 = NameTaggingDisabled.INSTANCE;
                if (!z) {
                    fullNameTag = fullNameTag6;
                } else if (nameData instanceof NameTaggingDisabled) {
                    fullNameTag = nameData;
                } else {
                    if (!(nameData instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
                    BuildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1 buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1 = new BuildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1(i);
                    buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1.$this_mapName = nameData;
                    buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1.$k$inlined = key2;
                    buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1.$this_run$inlined = buildScopeImplAccess$reenterBuildScope;
                    VarHandle.storeStoreFence();
                    fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, buildScopeImpl$applyLatestSpecForKey$lambda$16$lambda$15$lambda$14$$inlined$mapName$1), ((FullNameTag) nameData).operatorName);
                }
                EventsInit eventsInit = keyedEvents2.get(key2);
                String[] strArr = {"newEnd"};
                if (!z) {
                    fullNameTag2 = fullNameTag6;
                } else if (fullNameTag instanceof NameTaggingDisabled) {
                    fullNameTag2 = fullNameTag;
                } else {
                    if (!(fullNameTag instanceof FullNameTag)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag, strArr)), ((FullNameTag) fullNameTag).operatorName);
                }
                if (eventsInit.equals(EventsKt.emptyEvents)) {
                    keyedEvents = keyedEvents2;
                } else {
                    String[] strArr2 = {"onlyOne"};
                    if (!z) {
                        fullNameTag3 = fullNameTag6;
                    } else if (fullNameTag2 instanceof NameTaggingDisabled) {
                        fullNameTag3 = fullNameTag2;
                    } else {
                        if (!(fullNameTag2 instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr2)), ((FullNameTag) fullNameTag2).operatorName);
                    }
                    Events eventsNextOnlyUnsafe = StateScopeImplKt.nextOnlyUnsafe(eventsInit, fullNameTag3);
                    String[] strArr3 = {"turnOn"};
                    if (!z) {
                        keyedEvents = keyedEvents2;
                        fullNameTag4 = fullNameTag6;
                    } else if (fullNameTag2 instanceof NameTaggingDisabled) {
                        keyedEvents = keyedEvents2;
                        fullNameTag4 = fullNameTag2;
                    } else {
                        if (!(fullNameTag2 instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        keyedEvents = keyedEvents2;
                        fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr3)), ((FullNameTag) fullNameTag2).operatorName);
                    }
                    StateScopeImplKt$$ExternalSyntheticLambda0 stateScopeImplKt$$ExternalSyntheticLambda0 = new StateScopeImplKt$$ExternalSyntheticLambda0();
                    stateScopeImplKt$$ExternalSyntheticLambda0.f$0 = eventsInit;
                    VarHandle.storeStoreFence();
                    StateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1 stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1 = new StateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1(0);
                    stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$nameData$inlined = fullNameTag4;
                    stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$transform$inlined = stateScopeImplKt$$ExternalSyntheticLambda0;
                    stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$onlyOne$inlined = eventsNextOnlyUnsafe;
                    VarHandle.storeStoreFence();
                    String[] strArr4 = {"patches"};
                    if (!z) {
                        fullNameTag5 = fullNameTag6;
                    } else if (fullNameTag2 instanceof NameTaggingDisabled) {
                        fullNameTag5 = fullNameTag2;
                    } else {
                        if (!(fullNameTag2 instanceof FullNameTag)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr4)), ((FullNameTag) fullNameTag2).operatorName);
                    }
                    StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1 stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1 = new StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1(0);
                    stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1.$nameData$inlined = fullNameTag5;
                    stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1.$turnOn$inlined = stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1;
                    VarHandle.storeStoreFence();
                    MuxLifecycle muxLifecycleSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(fullNameTag2, new StateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$2(), new MuxDeferredKt$mergeNodes$switchNode$1(1, stateScopeImplKt$skipNextUnsafe$$inlined$switchDeferredImplSingle$1), new SingletonMapK.Factory());
                    String[] strArr5 = {"getResult"};
                    if (z) {
                        if (fullNameTag2 instanceof NameTaggingDisabled) {
                            fullNameTag6 = fullNameTag2;
                        } else {
                            if (!(fullNameTag2 instanceof FullNameTag)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr5)), ((FullNameTag) fullNameTag2).operatorName);
                        }
                    }
                    eventsInit = new EventsInit(new Init(fullNameTag2, new InitKt$constInit$1(new MuxDeferredKt$mergeNodes$$inlined$mapImpl$1(fullNameTag6, muxLifecycleSwitchDeferredImpl, 3))));
                }
                objM2299boximpl = Maybe.Present.m2299boximpl(function1.invoke(buildScopeImplAccess$reenterBuildScope.childBuildScope(eventsInit, fullNameTag)));
            } else {
                keyedEvents = keyedEvents2;
                if (!(maybe instanceof Maybe.Absent)) {
                    throw new NoWhenBranchMatchedException();
                }
                objM2299boximpl = Maybe.Absent.INSTANCE;
            }
            linkedHashMap.put(key, objM2299boximpl);
            keyedEvents2 = keyedEvents;
        }
        return linkedHashMap;
    }
}
