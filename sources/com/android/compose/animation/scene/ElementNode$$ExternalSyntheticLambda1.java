package com.android.compose.animation.scene;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LookaheadLayoutCoordinates;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.layout.LookaheadScopeKt;
import androidx.compose.ui.layout.Placeable;
import com.android.compose.animation.scene.Element;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ElementNode$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ ElementNode f$1;

    public /* synthetic */ ElementNode$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Placeable placeable = this.f$0;
                ElementNode elementNode = this.f$1;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                LayoutCoordinates coordinates = placementScope.getCoordinates();
                if (coordinates != null) {
                    LookaheadScope lookaheadScope = elementNode.layoutImpl._lookaheadScope;
                    lookaheadScope.getClass();
                    elementNode.getStateInContent().lastOffset = lookaheadScope.getLookaheadScopeCoordinates(placementScope).mo552localPositionOfR5De75A(coordinates, 0L);
                }
                placementScope.place(placeable, 0, 0, 0.0f);
                break;
            default:
                Placeable placeable2 = this.f$0;
                ElementNode elementNode2 = this.f$1;
                Placeable.PlacementScope placementScope2 = (Placeable.PlacementScope) obj;
                LayoutCoordinates coordinates2 = placementScope2.getCoordinates();
                if (coordinates2 != null) {
                    LookaheadScope lookaheadScope2 = elementNode2.layoutImpl._lookaheadScope;
                    lookaheadScope2.getClass();
                    Element.State stateInContent = elementNode2.getStateInContent();
                    LayoutCoordinates lookaheadScopeCoordinates = lookaheadScope2.getLookaheadScopeCoordinates(placementScope2);
                    lookaheadScope2.getClass();
                    Function2 function2 = LookaheadScopeKt.defaultPlacementApproachInProgress;
                    LayoutCoordinates lookaheadCoordinates = lookaheadScope2.toLookaheadCoordinates(lookaheadScopeCoordinates);
                    LayoutCoordinates lookaheadCoordinates2 = lookaheadScope2.toLookaheadCoordinates(coordinates2);
                    stateInContent.targetOffset$delegate.setValue(Offset.m379boximpl(lookaheadCoordinates instanceof LookaheadLayoutCoordinates ? ((LookaheadLayoutCoordinates) lookaheadCoordinates).mo553localPositionOfS_NoaFU(lookaheadCoordinates2, 0L, true) : lookaheadCoordinates2 instanceof LookaheadLayoutCoordinates ? ((LookaheadLayoutCoordinates) lookaheadCoordinates2).mo553localPositionOfS_NoaFU(lookaheadCoordinates, 0L, true) ^ (-9223372034707292160L) : lookaheadCoordinates.mo553localPositionOfS_NoaFU(lookaheadCoordinates, 0L, true)));
                }
                placementScope2.place(placeable2, 0, 0, 0.0f);
                break;
        }
        return unit;
    }
}
