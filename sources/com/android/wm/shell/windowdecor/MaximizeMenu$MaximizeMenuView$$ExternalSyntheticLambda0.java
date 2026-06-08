package com.android.wm.shell.windowdecor;

import android.graphics.Rect;
import android.view.MotionEvent;
import com.android.wm.shell.windowdecor.MaximizeMenu;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MaximizeMenu$MaximizeMenuView$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MaximizeMenu.MaximizeMenuView f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        MaximizeMenu.MaximizeMenuView maximizeMenuView = this.f$0;
        MotionEvent motionEvent = (MotionEvent) obj;
        int action = motionEvent.getAction();
        if (action == 9) {
            Function1 function12 = maximizeMenuView.onMenuHoverListener;
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
            }
        } else if (action == 10 && (function1 = maximizeMenuView.onMenuHoverListener) != null) {
            function1.invoke(Boolean.FALSE);
        }
        Rect rect = maximizeMenuView.hoverTempRect;
        maximizeMenuView.snapButtonsLayout.getDrawingRect(rect);
        maximizeMenuView.rootView.offsetDescendantRectToMyCoords(maximizeMenuView.snapButtonsLayout, rect);
        if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                maximizeMenuView.updateSplitSnapSelection(MaximizeMenu.MaximizeMenuView.SnapToHalfSelection.NONE);
            } else if (motionEvent.getX() < rect.centerX()) {
                maximizeMenuView.updateSplitSnapSelection(MaximizeMenu.MaximizeMenuView.SnapToHalfSelection.LEFT);
            } else {
                maximizeMenuView.updateSplitSnapSelection(MaximizeMenu.MaximizeMenuView.SnapToHalfSelection.RIGHT);
            }
        }
        return Unit.INSTANCE;
    }
}
