package com.android.wm.shell.windowdecor.tiling;

import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTilingWindowDecoration$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DesktopTilingWindowDecoration f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ DesktopTilingWindowDecoration$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        WindowDecorationWrapper windowDecorationWrapper;
        WindowDecorationWrapper windowDecorationWrapper2;
        switch (this.$r8$classId) {
            case 0:
                DesktopTilingWindowDecoration desktopTilingWindowDecoration = this.f$0;
                boolean z = this.f$1;
                DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper = desktopTilingWindowDecoration.rightTaskResizingHelper;
                if (appResizingHelper != null && (windowDecorationWrapper = appResizingHelper.windowDecoration) != null) {
                    windowDecorationWrapper.updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge.NONE, z);
                }
                break;
            default:
                DesktopTilingWindowDecoration desktopTilingWindowDecoration2 = this.f$0;
                boolean z2 = this.f$1;
                DesktopTilingWindowDecoration.AppResizingHelper appResizingHelper2 = desktopTilingWindowDecoration2.leftTaskResizingHelper;
                if (appResizingHelper2 != null && (windowDecorationWrapper2 = appResizingHelper2.windowDecoration) != null) {
                    windowDecorationWrapper2.updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge.NONE, z2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
