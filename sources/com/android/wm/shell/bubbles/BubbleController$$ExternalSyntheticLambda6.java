package com.android.wm.shell.bubbles;

import android.graphics.Point;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleTransitions.DraggedBubbleIconToFullscreen;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda6 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                BubbleController bubbleController = (BubbleController) this.f$0;
                BubbleController.UserBubbleData userBubbleData = (BubbleController.UserBubbleData) this.f$1;
                ShellExecutor shellExecutor = bubbleController.mMainExecutor;
                BubbleController$$ExternalSyntheticLambda17 bubbleController$$ExternalSyntheticLambda17 = new BubbleController$$ExternalSyntheticLambda17(0);
                bubbleController$$ExternalSyntheticLambda17.f$0 = bubbleController;
                bubbleController$$ExternalSyntheticLambda17.f$1 = (List) obj;
                bubbleController$$ExternalSyntheticLambda17.f$2 = userBubbleData;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(bubbleController$$ExternalSyntheticLambda17);
                break;
            case 1:
                BubbleController bubbleController2 = (BubbleController) this.f$0;
                BubbleStackView$$ExternalSyntheticLambda28 bubbleStackView$$ExternalSyntheticLambda28 = (BubbleStackView$$ExternalSyntheticLambda28) this.f$1;
                ShellExecutor shellExecutor2 = bubbleController2.mMainExecutor;
                BubbleController$$ExternalSyntheticLambda18 bubbleController$$ExternalSyntheticLambda18 = new BubbleController$$ExternalSyntheticLambda18(1);
                bubbleController$$ExternalSyntheticLambda18.f$0 = bubbleStackView$$ExternalSyntheticLambda28;
                bubbleController$$ExternalSyntheticLambda18.f$1 = (Boolean) obj;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor2).execute(bubbleController$$ExternalSyntheticLambda18);
                break;
            default:
                String str = (String) this.f$0;
                Point point = (Point) this.f$1;
                BubbleController bubbleController3 = (BubbleController) obj;
                Bubble bubbleInStackWithKey = bubbleController3.mBubbleData.getBubbleInStackWithKey(str);
                BubbleTransitions bubbleTransitions = bubbleController3.mBubbleTransitions;
                bubbleTransitions.getClass();
                bubbleTransitions.new DraggedBubbleIconToFullscreen(bubbleInStackWithKey, point, new BubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda1());
                break;
        }
    }
}
