package com.android.wm.shell.bubbles.bar;

import android.view.View;
import android.widget.FrameLayout;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleExpandedViewManager$Companion$fromBubbleController$1;
import com.android.wm.shell.bubbles.BubbleLogger;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleBarMenuViewController$$ExternalSyntheticLambda7 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleBarMenuViewController f$0;
    public /* synthetic */ Bubble f$1;

    public /* synthetic */ BubbleBarMenuViewController$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                BubbleBarMenuViewController bubbleBarMenuViewController = this.f$0;
                Bubble bubble = this.f$1;
                bubbleBarMenuViewController.hideMenu(true);
                BubbleBarExpandedView.AnonymousClass4 anonymousClass4 = bubbleBarMenuViewController.mListener;
                if (anonymousClass4 != null) {
                    BubbleBarExpandedView bubbleBarExpandedView = anonymousClass4.this$0;
                    bubbleBarExpandedView.getClass();
                    bubbleBarExpandedView.bubbleLogger.log(bubble, BubbleLogger.Event.BUBBLE_BAR_APP_MENU_OPT_OUT);
                }
                break;
            case 1:
                BubbleBarMenuViewController bubbleBarMenuViewController2 = this.f$0;
                Bubble bubble2 = this.f$1;
                bubbleBarMenuViewController2.hideMenu(true);
                BubbleBarExpandedView.AnonymousClass4 anonymousClass42 = bubbleBarMenuViewController2.mListener;
                if (anonymousClass42 != null) {
                    BubbleBarExpandedView bubbleBarExpandedView2 = anonymousClass42.this$0;
                    ((BubbleExpandedViewManager$Companion$fromBubbleController$1) bubbleBarExpandedView2.mManager).$controller.collapseStack();
                    ((FrameLayout) bubbleBarExpandedView2).mContext.startActivityAsUser(bubble2.getSettingsIntent(((FrameLayout) bubbleBarExpandedView2).mContext), bubble2.mUser);
                    bubbleBarExpandedView2.bubbleLogger.log(bubble2, BubbleLogger.Event.BUBBLE_BAR_APP_MENU_GO_TO_SETTINGS);
                }
                break;
            default:
                BubbleBarMenuViewController bubbleBarMenuViewController3 = this.f$0;
                Bubble bubble3 = this.f$1;
                bubbleBarMenuViewController3.hideMenu(true);
                BubbleBarExpandedView.AnonymousClass4 anonymousClass43 = bubbleBarMenuViewController3.mListener;
                if (anonymousClass43 != null) {
                    BubbleBarExpandedView bubbleBarExpandedView3 = anonymousClass43.this$0;
                    BubbleController bubbleController = ((BubbleExpandedViewManager$Companion$fromBubbleController$1) bubbleBarExpandedView3.mManager).$controller;
                    bubbleController.mBubbleData.dismissBubbleWithKey(1, bubble3.mKey);
                    bubbleBarExpandedView3.bubbleLogger.log(bubble3, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_DISMISSED_APP_MENU);
                }
                break;
        }
    }
}
