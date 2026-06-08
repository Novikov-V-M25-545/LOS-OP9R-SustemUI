package com.android.systemui.notetask;

import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.UserHandle;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleController$BubblesImpl$$ExternalSyntheticLambda2;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskBubblesController$NoteTaskBubblesService$onBind$1$showOrHideNoteBubble$1 implements Consumer {
    public /* synthetic */ NoteTaskBubbleExpandBehavior $bubbleExpandBehavior;
    public /* synthetic */ Icon $icon;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ UserHandle $userHandle;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Bubbles bubbles = (Bubbles) obj;
        if (this.$bubbleExpandBehavior == NoteTaskBubbleExpandBehavior.KEEP_IF_EXPANDED) {
            if (((BubbleController.BubblesImpl) bubbles).isBubbleExpanded(Bubble.getNoteBubbleKeyForApp(this.$intent.getPackage(), this.$userHandle))) {
                return;
            }
        }
        Intent intent = this.$intent;
        UserHandle userHandle = this.$userHandle;
        Icon icon = this.$icon;
        BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubbles;
        ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
        BubbleController$BubblesImpl$$ExternalSyntheticLambda2 bubbleController$BubblesImpl$$ExternalSyntheticLambda2 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda2();
        bubbleController$BubblesImpl$$ExternalSyntheticLambda2.f$0 = bubblesImpl;
        bubbleController$BubblesImpl$$ExternalSyntheticLambda2.f$1 = intent;
        bubbleController$BubblesImpl$$ExternalSyntheticLambda2.f$2 = userHandle;
        bubbleController$BubblesImpl$$ExternalSyntheticLambda2.f$3 = icon;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda2);
    }
}
