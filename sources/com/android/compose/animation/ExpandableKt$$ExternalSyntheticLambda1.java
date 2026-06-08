package com.android.compose.animation;

import android.view.View;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExpandableKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableControllerImpl f$0;

    public /* synthetic */ ExpandableKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        ExpandableControllerImpl expandableControllerImpl = this.f$0;
        switch (i) {
            case 0:
                expandableControllerImpl.getClass();
                ExpandableControllerImpl$expandable$1 expandableControllerImpl$expandable$1 = expandableControllerImpl.expandable;
                MutableStateFlow mutableStateFlow = null;
                mutableStateFlow.getClass();
                mutableStateFlow.setValue(expandableControllerImpl$expandable$1);
                ExpandableKt$Expandable$lambda$3$lambda$2$$inlined$onDispose$1 expandableKt$Expandable$lambda$3$lambda$2$$inlined$onDispose$1 = new ExpandableKt$Expandable$lambda$3$lambda$2$$inlined$onDispose$1();
                expandableKt$Expandable$lambda$3$lambda$2$$inlined$onDispose$1.$controller$inlined = expandableControllerImpl;
                VarHandle.storeStoreFence();
                break;
            case 1:
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) obj;
                if (layoutCoordinates.isAttached()) {
                    expandableControllerImpl.boundsInComposeViewRoot$delegate.setValue(LayoutCoordinatesKt.findRootCoordinates(layoutCoordinates).localBoundingBoxOf(layoutCoordinates, true));
                }
                break;
            case 2:
                expandableControllerImpl.currentComposeViewInOverlay$delegate.setValue((View) obj);
                break;
            case 3:
                expandableControllerImpl.boundsInComposeViewRoot$delegate.setValue(LayoutCoordinatesKt.boundsInRoot((LayoutCoordinates) obj));
                break;
            default:
                LayoutCoordinates layoutCoordinates2 = (LayoutCoordinates) obj;
                if (layoutCoordinates2.isAttached()) {
                    expandableControllerImpl.boundsInComposeViewRoot$delegate.setValue(LayoutCoordinatesKt.findRootCoordinates(layoutCoordinates2).localBoundingBoxOf(layoutCoordinates2, true));
                }
                break;
        }
        return unit;
    }
}
