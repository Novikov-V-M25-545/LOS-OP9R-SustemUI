package com.android.wm.shell.compatui.letterbox.roundedcorners;

import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.compatui.letterbox.LetterboxController;
import com.android.wm.shell.compatui.letterbox.LetterboxKey;
import com.android.wm.shell.compatui.letterbox.LetterboxUtils$Maps;
import com.android.wm.shell.compatui.letterbox.state.LetterboxTaskInfoRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RoundedCornersLetterboxController implements LetterboxController {
    public final ShellExecutor animExecutor;
    public final Map roundedCornersMap = new LinkedHashMap();
    public final RoundedCornersSurfaceBuilder roundedCornersSurfaceBuilder;
    public final LetterboxTaskInfoRepository taskRepository;

    public RoundedCornersLetterboxController(ShellExecutor shellExecutor, RoundedCornersSurfaceBuilder roundedCornersSurfaceBuilder, LetterboxTaskInfoRepository letterboxTaskInfoRepository) {
        this.animExecutor = shellExecutor;
        this.roundedCornersSurfaceBuilder = roundedCornersSurfaceBuilder;
        this.taskRepository = letterboxTaskInfoRepository;
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
        Map map = this.roundedCornersMap;
        int i = letterboxKey.taskId;
        LetterboxUtils$Maps.runOnItem$default(map, Integer.valueOf(i), new RoundedCornersLetterboxController$$ExternalSyntheticLambda0(), null, 4);
        this.roundedCornersMap.remove(Integer.valueOf(i));
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void dump() {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_APP_COMPAT, "%s: %s", new Object[]{"RoundedCornersLetterboxController", String.valueOf(this.roundedCornersMap)});
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
        Map map = this.roundedCornersMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.taskId);
        RoundedCornersLetterboxController$$ExternalSyntheticLambda1 roundedCornersLetterboxController$$ExternalSyntheticLambda1 = new RoundedCornersLetterboxController$$ExternalSyntheticLambda1();
        roundedCornersLetterboxController$$ExternalSyntheticLambda1.f$0 = rect2;
        VarHandle.storeStoreFence();
        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, roundedCornersLetterboxController$$ExternalSyntheticLambda1, null, 4);
    }

    @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
    public final void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
        Map map = this.roundedCornersMap;
        Integer numValueOf = Integer.valueOf(letterboxKey.taskId);
        RoundedCornersLetterboxController$$ExternalSyntheticLambda2 roundedCornersLetterboxController$$ExternalSyntheticLambda2 = new RoundedCornersLetterboxController$$ExternalSyntheticLambda2();
        roundedCornersLetterboxController$$ExternalSyntheticLambda2.f$0 = this;
        roundedCornersLetterboxController$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        LetterboxUtils$Maps.runOnItem$default(map, numValueOf, roundedCornersLetterboxController$$ExternalSyntheticLambda2, null, 4);
    }
}
