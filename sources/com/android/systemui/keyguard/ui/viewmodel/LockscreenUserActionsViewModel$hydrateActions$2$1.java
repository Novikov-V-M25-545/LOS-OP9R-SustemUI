package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.shade.ui.viewmodel.ShadeUserActionsKt;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LockscreenUserActionsViewModel$hydrateActions$2$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        LockscreenUserActionsViewModel$hydrateActions$2$1 lockscreenUserActionsViewModel$hydrateActions$2$1 = new LockscreenUserActionsViewModel$hydrateActions$2$1(4, (Continuation) obj4);
        lockscreenUserActionsViewModel$hydrateActions$2$1.Z$0 = zBooleanValue;
        lockscreenUserActionsViewModel$hydrateActions$2$1.Z$1 = zBooleanValue2;
        lockscreenUserActionsViewModel$hydrateActions$2$1.L$0 = (ShadeMode) obj3;
        return lockscreenUserActionsViewModel$hydrateActions$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair[] pairArrDualShadeActions;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        ShadeMode shadeMode = (ShadeMode) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        if (z2) {
            listBuilderCreateListBuilder.add(Swipe.Start.to(Scenes.Communal));
        }
        if (z) {
            listBuilderCreateListBuilder.add(Swipe.Up.to(Scenes.Gone));
        } else {
            Swipe swipe = Swipe.Up;
            OverlayKey overlayKey = Overlays.Bouncer;
            swipe.getClass();
            listBuilderCreateListBuilder.add(new Pair(swipe, new UserActionResult.ShowOverlay(overlayKey, null, 14)));
        }
        if (Intrinsics.areEqual(shadeMode, ShadeMode.Single.INSTANCE)) {
            pairArrDualShadeActions = ShadeUserActionsKt.singleShadeActions$default(3);
        } else if (Intrinsics.areEqual(shadeMode, ShadeMode.Split.INSTANCE)) {
            pairArrDualShadeActions = ShadeUserActionsKt.splitShadeActions();
        } else {
            if (!Intrinsics.areEqual(shadeMode, ShadeMode.Dual.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            pairArrDualShadeActions = ShadeUserActionsKt.dualShadeActions();
        }
        CollectionsKt__MutableCollectionsKt.addAll(listBuilderCreateListBuilder, pairArrDualShadeActions);
        ListBuilder listBuilderBuild = listBuilderCreateListBuilder.build();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listBuilderBuild, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        ListIterator listIterator = listBuilderBuild.listIterator(0);
        while (true) {
            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
            if (!itr.hasNext()) {
                return linkedHashMap;
            }
            Pair pair = (Pair) itr.next();
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
    }
}
