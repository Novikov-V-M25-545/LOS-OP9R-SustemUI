package com.android.wm.shell.bubbles;

import android.graphics.PointF;
import com.android.wm.shell.bubbles.BadgedImageView;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.animation.StackAnimationController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ Bubble f$1;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        int i = 0;
        int i2 = 1;
        switch (this.$r8$classId) {
            case 0:
                BubbleStackView bubbleStackView = this.f$0;
                Bubble bubble = this.f$1;
                bubbleStackView.mAfterFlyoutHidden = null;
                BubbleViewProvider bubbleViewProvider = bubbleStackView.mBubbleToExpandAfterFlyoutCollapse;
                if (bubbleViewProvider != null) {
                    BubbleData bubbleData = bubbleStackView.mBubbleData;
                    bubbleData.setSelectedBubbleInternal(bubbleViewProvider);
                    bubbleData.dispatchPendingChanges();
                    bubbleStackView.mBubbleData.setExpanded(true);
                    bubbleStackView.mBubbleToExpandAfterFlyoutCollapse = null;
                }
                BadgedImageView badgedImageView = bubble.mIconView;
                if (badgedImageView != null) {
                    badgedImageView.removeDotSuppressionFlag(BadgedImageView.SuppressionFlag.FLYOUT_VISIBLE);
                }
                bubbleStackView.updateTemporarilyInvisibleAnimation(false);
                break;
            default:
                BubbleStackView bubbleStackView2 = this.f$0;
                Bubble bubble2 = this.f$1;
                if (!bubbleStackView2.mIsExpanded && bubble2.mIconView != null) {
                    BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(9);
                    bubbleStackView$$ExternalSyntheticLambda0.f$0 = bubbleStackView2;
                    VarHandle.storeStoreFence();
                    if (bubbleStackView2.mFlyout.getVisibility() == 0) {
                        BubbleFlyoutView bubbleFlyoutView = bubbleStackView2.mFlyout;
                        Bubble.FlyoutMessage flyoutMessage = bubble2.mFlyoutMessage;
                        PointF pointF = bubbleStackView2.mStackAnimationController.mStackPosition;
                        boolean z = !bubble2.showDot();
                        float[] dotCenter = bubble2.mIconView.getDotCenter();
                        bubbleFlyoutView.mOnHide = bubbleStackView2.mAfterFlyoutHidden;
                        bubbleFlyoutView.mDotCenter = dotCenter;
                        BubbleFlyoutView$$ExternalSyntheticLambda0 bubbleFlyoutView$$ExternalSyntheticLambda0 = new BubbleFlyoutView$$ExternalSyntheticLambda0(i2);
                        bubbleFlyoutView$$ExternalSyntheticLambda0.f$0 = bubbleFlyoutView;
                        bubbleFlyoutView$$ExternalSyntheticLambda0.f$3 = flyoutMessage;
                        bubbleFlyoutView$$ExternalSyntheticLambda0.f$1 = pointF;
                        bubbleFlyoutView$$ExternalSyntheticLambda0.f$2 = z;
                        VarHandle.storeStoreFence();
                        bubbleFlyoutView.fade(false, pointF, z, bubbleFlyoutView$$ExternalSyntheticLambda0);
                    } else {
                        bubbleStackView2.mFlyout.setVisibility(4);
                        BubbleFlyoutView bubbleFlyoutView2 = bubbleStackView2.mFlyout;
                        Bubble.FlyoutMessage flyoutMessage2 = bubble2.mFlyoutMessage;
                        StackAnimationController stackAnimationController = bubbleStackView2.mStackAnimationController;
                        PointF pointF2 = stackAnimationController.mStackPosition;
                        boolean zIsStackOnLeftSide = stackAnimationController.isStackOnLeftSide();
                        BadgedImageView badgedImageView2 = bubble2.mIconView;
                        int i3 = badgedImageView2.mDotColor;
                        BubbleStackView$$ExternalSyntheticLambda5 bubbleStackView$$ExternalSyntheticLambda5 = bubbleStackView2.mAfterFlyoutHidden;
                        float[] dotCenter2 = badgedImageView2.getDotCenter();
                        boolean z2 = !bubble2.showDot();
                        int i4 = bubbleFlyoutView2.mPositioner.mBubbleSize;
                        bubbleFlyoutView2.mBubbleSize = i4;
                        float f = i4 * 0.228f;
                        bubbleFlyoutView2.mOriginalDotSize = f;
                        float f2 = (f * 1.0f) / 2.0f;
                        bubbleFlyoutView2.mNewDotRadius = f2;
                        bubbleFlyoutView2.mNewDotSize = f2 * 2.0f;
                        bubbleFlyoutView2.updateFlyoutMessage(flyoutMessage2);
                        bubbleFlyoutView2.mArrowPointingLeft = zIsStackOnLeftSide;
                        bubbleFlyoutView2.mDotColor = i3;
                        bubbleFlyoutView2.mOnHide = bubbleStackView$$ExternalSyntheticLambda5;
                        bubbleFlyoutView2.mDotCenter = dotCenter2;
                        bubbleFlyoutView2.setCollapsePercent(1.0f);
                        BubbleFlyoutView$$ExternalSyntheticLambda0 bubbleFlyoutView$$ExternalSyntheticLambda02 = new BubbleFlyoutView$$ExternalSyntheticLambda0(i);
                        bubbleFlyoutView$$ExternalSyntheticLambda02.f$0 = bubbleFlyoutView2;
                        bubbleFlyoutView$$ExternalSyntheticLambda02.f$1 = pointF2;
                        bubbleFlyoutView$$ExternalSyntheticLambda02.f$2 = z2;
                        bubbleFlyoutView$$ExternalSyntheticLambda02.f$3 = bubbleStackView$$ExternalSyntheticLambda0;
                        VarHandle.storeStoreFence();
                        bubbleFlyoutView2.post(bubbleFlyoutView$$ExternalSyntheticLambda02);
                    }
                    bubbleStackView2.mFlyout.bringToFront();
                    break;
                }
                break;
        }
    }
}
