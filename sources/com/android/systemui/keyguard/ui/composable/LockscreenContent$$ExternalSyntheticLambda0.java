package com.android.systemui.keyguard.ui.composable;

import com.android.systemui.keyguard.ui.composable.blueprint.ComposableLockscreenSceneBlueprint;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LockscreenContent$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LockscreenContent f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Set set = this.f$0.blueprints;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Object obj : set) {
            linkedHashMap.put(((ComposableLockscreenSceneBlueprint) obj).getId(), obj);
        }
        return linkedHashMap;
    }
}
