package com.android.systemui.notifications.ui.composable;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackLayoutNode extends Modifier.Node implements LayoutModifierNode {
    public boolean constrainToMaxHeight;
    public float padding;
    public StackLayoutNode$stackHeightChangedListener$1 stackHeightChangedListener;
    public NotificationStackScrollLayout view;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM725getMaxHeightimpl;
        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(this.padding);
        this.view.getClass();
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
        if (this.constrainToMaxHeight && iMo52roundToPx0680j_4 > (iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j))) {
            iMo52roundToPx0680j_4 = iM725getMaxHeightimpl;
        }
        int i = iMo52roundToPx0680j_4;
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(j, 0, 0, i, i, 3, null));
        int i2 = placeableMo549measureBRTryo0.width;
        int i3 = placeableMo549measureBRTryo0.height;
        StackLayoutNode$$ExternalSyntheticLambda0 stackLayoutNode$$ExternalSyntheticLambda0 = new StackLayoutNode$$ExternalSyntheticLambda0();
        stackLayoutNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i2, i3, null, stackLayoutNode$$ExternalSyntheticLambda0, 4, null);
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
        NotificationStackScrollLayout notificationStackScrollLayout = this.view;
        String strM741toStringimpl = Dp.m741toStringimpl(this.padding);
        boolean z = this.constrainToMaxHeight;
        StringBuilder sb = new StringBuilder("StackLayoutNode(view=");
        sb.append(notificationStackScrollLayout);
        sb.append(" padding:");
        sb.append(strM741toStringimpl);
        sb.append(" constrainToMaxHeight:");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z, ")");
    }
}
