package com.android.wm.shell.common;

import android.graphics.Rect;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Rect f$0;
    public /* synthetic */ Ref$ObjectRef f$1;
    public /* synthetic */ Rect f$2;

    public /* synthetic */ FloatingContentCoordinator$Companion$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Rect rect = this.f$0;
                Ref$ObjectRef ref$ObjectRef = this.f$1;
                List listPlus = CollectionsKt.plus((Collection) ref$ObjectRef.element, this.f$2);
                FloatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$1 floatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$1 = new FloatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$1();
                floatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$1.$findAbove$inlined = true;
                VarHandle.storeStoreFence();
                List<Rect> listSortedWith = CollectionsKt.sortedWith(listPlus, floatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$1);
                Rect rect2 = new Rect(rect);
                for (Rect rect3 : listSortedWith) {
                    if (!Rect.intersects(rect2, rect3)) {
                        return rect2;
                    }
                    rect2.offsetTo(rect2.left, rect3.top + (-rect.height()));
                }
                return rect2;
            default:
                Rect rect4 = this.f$0;
                Ref$ObjectRef ref$ObjectRef2 = this.f$1;
                List listPlus2 = CollectionsKt.plus((Collection) ref$ObjectRef2.element, this.f$2);
                FloatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$1 floatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$12 = new FloatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$1();
                floatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$12.$findAbove$inlined = false;
                VarHandle.storeStoreFence();
                List<Rect> listSortedWith2 = CollectionsKt.sortedWith(listPlus2, floatingContentCoordinator$Companion$findAreaForContentAboveOrBelow$$inlined$sortedBy$12);
                Rect rect5 = new Rect(rect4);
                for (Rect rect6 : listSortedWith2) {
                    if (!Rect.intersects(rect5, rect6)) {
                        return rect5;
                    }
                    rect5.offsetTo(rect5.left, rect6.top + rect6.height());
                }
                return rect5;
        }
    }
}
