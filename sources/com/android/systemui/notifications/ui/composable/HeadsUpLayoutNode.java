package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpLayoutNode extends Modifier.Node implements LayoutModifierNode {
    public HeadsUpLayoutNode$headsUpHeightChangedListener$1 headsUpHeightChangedListener;
    public NotificationStackScrollLayout view;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        this.view.getClass();
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(j, 0, 0, 0, 0, 3, null));
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        HeadsUpLayoutNode$$ExternalSyntheticLambda0 headsUpLayoutNode$$ExternalSyntheticLambda0 = new HeadsUpLayoutNode$$ExternalSyntheticLambda0();
        headsUpLayoutNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, headsUpLayoutNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.view.getClass();
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.view.getClass();
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public final String toString() {
        return "HeadsUpLayoutNode(view=" + this.view + ")";
    }
}
