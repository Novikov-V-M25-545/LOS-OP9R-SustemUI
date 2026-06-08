package com.android.wm.shell.draganddrop;

import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.draganddrop.DragAndDropController;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragAndDropController$$ExternalSyntheticLambda9 implements BiConsumer {
    public /* synthetic */ DragAndDropController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        DragAndDropController dragAndDropController = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        String strM = TextUndoManager$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + "DragAndDropController");
        printWriter.println(strM + "listeners=" + dragAndDropController.mListeners.size());
        printWriter.println(strM.concat("Per display:"));
        for (int i = 0; i < dragAndDropController.mDisplayDropTargets.size(); i++) {
            DragAndDropController.PerDisplay perDisplay = (DragAndDropController.PerDisplay) dragAndDropController.mDisplayDropTargets.valueAt(i);
            perDisplay.getClass();
            String strConcat = strM.concat("  ");
            StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(strConcat, "displayId=");
            sbM.append(perDisplay.displayId);
            printWriter.println(sbM.toString());
            StringBuilder sb = new StringBuilder();
            sb.append(strConcat);
            sb.append("hasDrawn=");
            StringBuilder sbM2 = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb, perDisplay.hasDrawn, printWriter, strConcat, "isHandlingDrag="), perDisplay.isHandlingDrag, printWriter, strConcat, "activeDragCount=");
            sbM2.append(perDisplay.activeDragCount);
            printWriter.println(sbM2.toString());
            DragLayout dragLayout = (DragLayout) perDisplay.dragLayout;
            dragLayout.getClass();
            String strConcat2 = strConcat.concat("  ");
            printWriter.println(strConcat.concat("DragLayout:"));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strConcat2);
            sb2.append("mIsLeftRightSplitInPortrait=");
            StringBuilder sbM3 = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb2, dragLayout.mAllowLeftRightSplitInPortrait, printWriter, strConcat2, "mIsLeftRightSplit="), dragLayout.mIsLeftRightSplit, printWriter, strConcat2, "mDisplayMargin=");
            sbM3.append(dragLayout.mDisplayMargin);
            printWriter.println(sbM3.toString());
            printWriter.println(strConcat2 + "mDividerSize=" + dragLayout.mDividerSize);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(strConcat2);
            sb3.append("mIsShowing=");
            StringBuilder sbM4 = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb3, dragLayout.mIsShowing, printWriter, strConcat2, "mHasDropped="), dragLayout.mHasDropped, printWriter, strConcat2, "mCurrentTarget=");
            sbM4.append(dragLayout.mCurrentTarget);
            printWriter.println(sbM4.toString());
            printWriter.println(strConcat2 + "mInsets=" + dragLayout.mInsets);
            printWriter.println(strConcat2 + "mTouchableRegion=" + dragLayout.mTouchableRegion);
        }
    }
}
