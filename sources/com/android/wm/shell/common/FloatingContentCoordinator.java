package com.android.wm.shell.common;

import android.graphics.Rect;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FloatingContentCoordinator {
    public Map allContentBounds;
    public boolean currentlyResolvingConflicts;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface FloatingContent {
        Rect getAllowedFloatingBoundsRegion();

        Rect getFloatingBoundsOnScreen();

        void moveToBounds(Rect rect);
    }

    public final void maybeMoveConflictingContent(FloatingContent floatingContent) {
        int i;
        boolean z = true;
        this.currentlyResolvingConflicts = true;
        Object obj = this.allContentBounds.get(floatingContent);
        obj.getClass();
        Rect rect = (Rect) obj;
        Map map = this.allContentBounds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            FloatingContent floatingContent2 = (FloatingContent) entry.getKey();
            Rect rect2 = (Rect) entry.getValue();
            if (!Intrinsics.areEqual(floatingContent2, floatingContent) && Rect.intersects(rect, rect2)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            int i2 = 0;
            if (!it.hasNext()) {
                this.currentlyResolvingConflicts = false;
                return;
            }
            Map.Entry entry2 = (Map.Entry) it.next();
            FloatingContent floatingContent3 = (FloatingContent) entry2.getKey();
            List listMinus = CollectionsKt.minus(CollectionsKt.minus(this.allContentBounds.values(), (Rect) entry2.getValue()), rect);
            Rect floatingBoundsOnScreen = floatingContent3.getFloatingBoundsOnScreen();
            Rect allowedFloatingBoundsRegion = floatingContent3.getAllowedFloatingBoundsRegion();
            boolean z2 = rect.centerY() < floatingBoundsOnScreen.centerY() ? z : false;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listMinus) {
                Rect rect3 = (Rect) obj2;
                int i3 = rect3.left;
                int i4 = floatingBoundsOnScreen.left;
                if ((i3 >= i4 && i3 <= floatingBoundsOnScreen.right) || ((i = rect3.right) <= floatingBoundsOnScreen.right && i >= i4)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj3 = arrayList.get(i5);
                i5++;
                if (((Rect) obj3).top < floatingBoundsOnScreen.top) {
                    arrayList2.add(obj3);
                } else {
                    arrayList3.add(obj3);
                }
            }
            Pair pair = new Pair(arrayList2, arrayList3);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = pair.component1();
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = pair.component2();
            FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0 floatingContentCoordinator$Companion$$ExternalSyntheticLambda0 = new FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0(i2);
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda0.f$0 = floatingBoundsOnScreen;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda0.f$1 = ref$ObjectRef;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda0.f$2 = rect;
            VarHandle.storeStoreFence();
            Lazy lazy = LazyKt__LazyJVMKt.lazy(floatingContentCoordinator$Companion$$ExternalSyntheticLambda0);
            FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0 floatingContentCoordinator$Companion$$ExternalSyntheticLambda02 = new FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0(1);
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda02.f$0 = floatingBoundsOnScreen;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda02.f$1 = ref$ObjectRef2;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda02.f$2 = rect;
            VarHandle.storeStoreFence();
            Lazy lazy2 = LazyKt__LazyJVMKt.lazy(floatingContentCoordinator$Companion$$ExternalSyntheticLambda02);
            FloatingContentCoordinator$Companion$$ExternalSyntheticLambda2 floatingContentCoordinator$Companion$$ExternalSyntheticLambda2 = new FloatingContentCoordinator$Companion$$ExternalSyntheticLambda2(0);
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda2.f$0 = allowedFloatingBoundsRegion;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda2.f$1 = lazy;
            VarHandle.storeStoreFence();
            Lazy lazy3 = LazyKt__LazyJVMKt.lazy(floatingContentCoordinator$Companion$$ExternalSyntheticLambda2);
            FloatingContentCoordinator$Companion$$ExternalSyntheticLambda2 floatingContentCoordinator$Companion$$ExternalSyntheticLambda22 = new FloatingContentCoordinator$Companion$$ExternalSyntheticLambda2(1);
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda22.f$0 = allowedFloatingBoundsRegion;
            floatingContentCoordinator$Companion$$ExternalSyntheticLambda22.f$1 = lazy2;
            VarHandle.storeStoreFence();
            Rect rect4 = (!(z2 && ((Boolean) LazyKt__LazyJVMKt.lazy(floatingContentCoordinator$Companion$$ExternalSyntheticLambda22).getValue()).booleanValue()) && (z2 || ((Boolean) lazy3.getValue()).booleanValue())) ? (Rect) lazy.getValue() : (Rect) lazy2.getValue();
            if (!allowedFloatingBoundsRegion.contains(rect4)) {
                rect4 = new Rect();
            }
            if (!rect4.isEmpty()) {
                floatingContent3.moveToBounds(rect4);
                this.allContentBounds.put(floatingContent3, floatingContent3.getFloatingBoundsOnScreen());
            }
            z = true;
        }
    }

    public final void onContentMoved(FloatingContent floatingContent) {
        if (this.currentlyResolvingConflicts) {
            return;
        }
        if (!this.allContentBounds.containsKey(floatingContent)) {
            Log.wtf("FloatingCoordinator", "Received onContentMoved call before onContentAdded! This should never happen.");
        } else {
            updateContentBounds();
            maybeMoveConflictingContent(floatingContent);
        }
    }

    public final void updateContentBounds() {
        for (FloatingContent floatingContent : this.allContentBounds.keySet()) {
            this.allContentBounds.put(floatingContent, floatingContent.getFloatingBoundsOnScreen());
        }
    }
}
