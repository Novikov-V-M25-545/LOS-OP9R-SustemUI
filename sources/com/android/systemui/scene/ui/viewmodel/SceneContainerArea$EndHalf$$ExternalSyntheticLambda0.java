package com.android.systemui.scene.ui.viewmodel;

import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.scene.ui.viewmodel.SceneContainerArea;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SceneContainerArea$EndHalf$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LayoutDirection layoutDirection = (LayoutDirection) obj;
        switch (this.$r8$classId) {
            case 0:
                return layoutDirection == LayoutDirection.Ltr ? SceneContainerArea.Resolved.RightHalf.INSTANCE : SceneContainerArea.Resolved.LeftHalf.INSTANCE;
            case 1:
                return SceneContainerArea.Resolved.BottomEdge.INSTANCE;
            case 2:
                return layoutDirection == LayoutDirection.Ltr ? SceneContainerArea.Resolved.LeftHalf.INSTANCE : SceneContainerArea.Resolved.RightHalf.INSTANCE;
            case 3:
                return layoutDirection == LayoutDirection.Ltr ? SceneContainerArea.Resolved.TopEdgeRightHalf.INSTANCE : SceneContainerArea.Resolved.TopEdgeLeftHalf.INSTANCE;
            default:
                return layoutDirection == LayoutDirection.Ltr ? SceneContainerArea.Resolved.TopEdgeLeftHalf.INSTANCE : SceneContainerArea.Resolved.TopEdgeRightHalf.INSTANCE;
        }
    }
}
