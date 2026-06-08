package com.android.systemui.statusbar.notification;

import android.util.Pools;
import android.view.View;
import com.android.app.animation.Interpolators;
import com.android.internal.widget.IMessagingLayout;
import com.android.internal.widget.MessagingGroup;
import com.android.internal.widget.MessagingImageMessage;
import com.android.internal.widget.MessagingLinearLayout;
import com.android.internal.widget.MessagingPropertyAnimator;
import com.android.systemui.statusbar.ViewTransformationHelper;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MessagingLayoutTransformState extends TransformState {
    public static final Pools.SimplePool sInstancePool = new Pools.SimplePool(40);
    public HashMap mGroupMap;
    public IMessagingLayout mMessagingLayout;
    public float mRelativeTranslationOffset;

    public static ArrayList filterHiddenGroups(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        int i = 0;
        while (i < arrayList2.size()) {
            if (isGone((MessagingGroup) arrayList2.get(i))) {
                arrayList2.remove(i);
                i--;
            }
            i++;
        }
        return arrayList2;
    }

    public static boolean isGone(View view) {
        if (view == null || view.getVisibility() == 8 || view.getParent() == null || view.getWidth() == 0) {
            return true;
        }
        MessagingLinearLayout.LayoutParams layoutParams = view.getLayoutParams();
        return (layoutParams instanceof MessagingLinearLayout.LayoutParams) && layoutParams.hide;
    }

    public final void appear(View view, float f) {
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        TransformState transformStateCreateFrom = TransformState.createFrom(view, this.mTransformInfo);
        transformStateCreateFrom.appear(f, null);
        transformStateCreateFrom.recycle();
    }

    public final void disappear(View view, float f) {
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        TransformState transformStateCreateFrom = TransformState.createFrom(view, this.mTransformInfo);
        transformStateCreateFrom.disappear(f, null);
        transformStateCreateFrom.recycle();
    }

    @Override // com.android.systemui.statusbar.notification.TransformState
    public final void initFrom(View view, ViewTransformationHelper viewTransformationHelper) {
        super.initFrom(view, viewTransformationHelper);
        MessagingLinearLayout messagingLinearLayout = this.mTransformedView;
        if (messagingLinearLayout instanceof MessagingLinearLayout) {
            this.mMessagingLayout = messagingLinearLayout.getMessagingLayout();
            this.mRelativeTranslationOffset = view.getContext().getResources().getDisplayMetrics().density * 8.0f;
        }
    }

    @Override // com.android.systemui.statusbar.notification.TransformState
    public final void prepareFadeIn() {
        resetTransformedView();
        setVisible(true, false);
    }

    @Override // com.android.systemui.statusbar.notification.TransformState
    public final void recycle() {
        super.recycle();
        this.mGroupMap.clear();
        sInstancePool.release(this);
    }

    @Override // com.android.systemui.statusbar.notification.TransformState
    public final void reset() {
        super.reset();
        this.mMessagingLayout = null;
    }

    @Override // com.android.systemui.statusbar.notification.TransformState
    public final void resetTransformedView() {
        super.resetTransformedView();
        ArrayList messagingGroups = this.mMessagingLayout.getMessagingGroups();
        for (int i = 0; i < messagingGroups.size(); i++) {
            MessagingGroup messagingGroup = (MessagingGroup) messagingGroups.get(i);
            if (!isGone(messagingGroup)) {
                MessagingLinearLayout messageContainer = messagingGroup.getMessageContainer();
                for (int i2 = 0; i2 < messageContainer.getChildCount(); i2++) {
                    View childAt = messageContainer.getChildAt(i2);
                    if (!isGone(childAt)) {
                        TransformState transformStateCreateFrom = TransformState.createFrom(childAt, this.mTransformInfo);
                        transformStateCreateFrom.resetTransformedView();
                        transformStateCreateFrom.recycle();
                        TransformState.setClippingDeactivated(childAt, false);
                    }
                }
                TransformState transformStateCreateFrom2 = TransformState.createFrom(messagingGroup.getAvatar(), this.mTransformInfo);
                transformStateCreateFrom2.resetTransformedView();
                transformStateCreateFrom2.recycle();
                TransformState transformStateCreateFrom3 = TransformState.createFrom(messagingGroup.getSenderView(), this.mTransformInfo);
                transformStateCreateFrom3.resetTransformedView();
                transformStateCreateFrom3.recycle();
                MessagingImageMessage isolatedMessage = messagingGroup.getIsolatedMessage();
                if (isolatedMessage != null) {
                    TransformState transformStateCreateFrom4 = TransformState.createFrom(isolatedMessage, this.mTransformInfo);
                    transformStateCreateFrom4.resetTransformedView();
                    transformStateCreateFrom4.recycle();
                }
                TransformState.setClippingDeactivated(messagingGroup.getAvatar(), false);
                TransformState.setClippingDeactivated(messagingGroup.getSenderView(), false);
                messagingGroup.setTranslationY(0.0f);
                messagingGroup.getMessageContainer().setTranslationY(0.0f);
                messagingGroup.getSenderView().setTranslationY(0.0f);
            }
            messagingGroup.setClippingDisabled(false);
            messagingGroup.updateClipRect();
        }
        this.mMessagingLayout.setMessagingClippingDisabled(false);
    }

    @Override // com.android.systemui.statusbar.notification.TransformState
    public final void setVisible(boolean z, boolean z2) {
        super.setVisible(z, z2);
        resetTransformedView();
        ArrayList messagingGroups = this.mMessagingLayout.getMessagingGroups();
        for (int i = 0; i < messagingGroups.size(); i++) {
            MessagingGroup messagingGroup = (MessagingGroup) messagingGroups.get(i);
            if (!isGone(messagingGroup)) {
                MessagingLinearLayout messageContainer = messagingGroup.getMessageContainer();
                for (int i2 = 0; i2 < messageContainer.getChildCount(); i2++) {
                    setVisible(messageContainer.getChildAt(i2), z, z2);
                }
                setVisible(messagingGroup.getAvatar(), z, z2);
                setVisible(messagingGroup.getSenderView(), z, z2);
                MessagingImageMessage isolatedMessage = messagingGroup.getIsolatedMessage();
                if (isolatedMessage != null) {
                    setVisible(isolatedMessage, z, z2);
                }
            }
        }
    }

    public final int transformView(float f, boolean z, View view, View view2, boolean z2, boolean z3) {
        TransformState transformStateCreateFrom = TransformState.createFrom(view, this.mTransformInfo);
        if (z3) {
            transformStateCreateFrom.mDefaultInterpolator = Interpolators.LINEAR;
        }
        int i = 0;
        transformStateCreateFrom.mSameAsAny = z2 && !isGone(view2);
        if (z) {
            if (view2 != null) {
                TransformState transformStateCreateFrom2 = TransformState.createFrom(view2, this.mTransformInfo);
                if (isGone(view2)) {
                    if (!isGone(view)) {
                        transformStateCreateFrom.disappear(f, null);
                    }
                    transformStateCreateFrom.transformViewTo(transformStateCreateFrom2, 16, null, f);
                } else {
                    transformStateCreateFrom.transformViewTo(transformStateCreateFrom2, f);
                }
                i = transformStateCreateFrom.getLaidOutLocationOnScreen()[1] - transformStateCreateFrom2.getLaidOutLocationOnScreen()[1];
                transformStateCreateFrom2.recycle();
            } else {
                transformStateCreateFrom.disappear(f, null);
            }
        } else if (view2 != null) {
            TransformState transformStateCreateFrom3 = TransformState.createFrom(view2, this.mTransformInfo);
            if (isGone(view2)) {
                if (!isGone(view)) {
                    transformStateCreateFrom.appear(f, null);
                }
                transformStateCreateFrom.transformViewFrom(transformStateCreateFrom3, 16, null, f);
            } else {
                transformStateCreateFrom.transformViewFrom(transformStateCreateFrom3, f);
            }
            i = transformStateCreateFrom.getLaidOutLocationOnScreen()[1] - transformStateCreateFrom3.getLaidOutLocationOnScreen()[1];
            transformStateCreateFrom3.recycle();
        } else {
            transformStateCreateFrom.appear(f, null);
        }
        transformStateCreateFrom.recycle();
        return i;
    }

    @Override // com.android.systemui.statusbar.notification.TransformState
    public final void transformViewFrom(TransformState transformState, float f) {
        if (transformState instanceof MessagingLayoutTransformState) {
            transformViewInternal((MessagingLayoutTransformState) transformState, f, false);
        } else {
            super.transformViewFrom(transformState, f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void transformViewInternal(com.android.systemui.statusbar.notification.MessagingLayoutTransformState r25, float r26, boolean r27) {
        /*
            Method dump skipped, instruction units count: 779
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.MessagingLayoutTransformState.transformViewInternal(com.android.systemui.statusbar.notification.MessagingLayoutTransformState, float, boolean):void");
    }

    @Override // com.android.systemui.statusbar.notification.TransformState
    public final boolean transformViewTo(TransformState transformState, float f) {
        if (!(transformState instanceof MessagingLayoutTransformState)) {
            return super.transformViewTo(transformState, f);
        }
        transformViewInternal((MessagingLayoutTransformState) transformState, f, true);
        return true;
    }

    public final void setVisible(View view, boolean z, boolean z2) {
        if (isGone(view) || MessagingPropertyAnimator.isAnimatingAlpha(view)) {
            return;
        }
        TransformState transformStateCreateFrom = TransformState.createFrom(view, this.mTransformInfo);
        transformStateCreateFrom.setVisible(z, z2);
        transformStateCreateFrom.recycle();
    }
}
