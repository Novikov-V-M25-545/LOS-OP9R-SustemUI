package com.android.systemui.statusbar.notification.row.wrapper;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.service.notification.StatusBarNotification;
import android.util.ArraySet;
import android.util.Pools;
import android.view.NotificationHeaderView;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.internal.util.ContrastColorUtil;
import com.android.internal.widget.NotificationActionListLayout;
import com.android.systemui.Dependency;
import com.android.systemui.UiOffloadThread;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.ViewTransformationHelper;
import com.android.systemui.statusbar.notification.ImageTransformState;
import com.android.systemui.statusbar.notification.TransformState;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.HybridNotificationView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class NotificationTemplateViewWrapper extends NotificationHeaderViewWrapper {
    public NotificationActionListLayout mActions;
    public View mActionsContainer;
    public final boolean mAllowHideHeader;
    public boolean mCanHideHeader;
    final ArraySet mCancelledPendingIntents;
    public final int mFullHeaderTranslation;
    public float mHeaderTranslation;
    public ImageView mLeftIcon;
    public ProgressBar mProgressBar;
    public View mRemoteInputHistory;
    public ImageView mRightIcon;
    public View mSmartReplyContainer;
    public TextView mText;
    public TextView mTitle;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends ViewTransformationHelper.CustomTransformation {
        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean customTransformTarget(TransformState transformState, TransformState transformState2) {
            int[] laidOutLocationOnScreen = transformState2.getLaidOutLocationOnScreen();
            int[] laidOutLocationOnScreen2 = transformState.getLaidOutLocationOnScreen();
            transformState.mTransformationEndY = ((transformState2.mTransformedView.getHeight() + laidOutLocationOnScreen[1]) - laidOutLocationOnScreen2[1]) * 0.33f;
            return true;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean initTransformation(TransformState transformState, TransformState transformState2) {
            int[] laidOutLocationOnScreen = transformState2.getLaidOutLocationOnScreen();
            int[] laidOutLocationOnScreen2 = transformState.getLaidOutLocationOnScreen();
            transformState.mTransformedView.setTag(R.id.transformation_start_y_tag, Float.valueOf(((transformState2.mTransformedView.getHeight() + laidOutLocationOnScreen[1]) - laidOutLocationOnScreen2[1]) * 0.33f));
            return true;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean transformFrom(TransformState transformState, TransformableView transformableView, float f) {
            if (!(transformableView instanceof HybridNotificationView)) {
                return false;
            }
            TransformState currentState = ((HybridNotificationView) transformableView).mTransformationHelper.getCurrentState(1);
            CrossFadeHelper.fadeIn(transformState.mTransformedView, f, true);
            if (currentState != null) {
                transformState.transformViewFrom(currentState, 16, this, f);
                currentState.recycle();
            }
            return true;
        }

        @Override // com.android.systemui.statusbar.ViewTransformationHelper.CustomTransformation
        public final boolean transformTo(TransformState transformState, TransformableView transformableView, float f) {
            if (!(transformableView instanceof HybridNotificationView)) {
                return false;
            }
            TransformState currentState = ((HybridNotificationView) transformableView).mTransformationHelper.getCurrentState(1);
            CrossFadeHelper.fadeOut(transformState.mTransformedView, f, true);
            if (currentState != null) {
                transformState.transformViewTo(currentState, 16, this, f);
                currentState.recycle();
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class ActionPendingIntentCancellationHandler implements View.OnAttachStateChangeListener {
        public static UiOffloadThread sUiOffloadThread;
        public AnonymousClass1 mCancelListener;
        public NotificationTemplateViewWrapper$$ExternalSyntheticLambda0 mOnCancelledCallback;
        public PendingIntent mPendingIntent;
        public View mView;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.wrapper.NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements PendingIntent.CancelListener {
            public /* synthetic */ ActionPendingIntentCancellationHandler this$0;

            public final void onCanceled(PendingIntent pendingIntent) {
                View view = this.this$0.mView;
                NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0 notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0 = new NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0();
                notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0.f$0 = this;
                notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0.f$1 = pendingIntent;
                VarHandle.storeStoreFence();
                view.post(notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$1$$ExternalSyntheticLambda0);
            }
        }

        public static UiOffloadThread getUiOffloadThread() {
            if (sUiOffloadThread == null) {
                sUiOffloadThread = (UiOffloadThread) Dependency.sDependency.getDependencyInner(UiOffloadThread.class);
            }
            return sUiOffloadThread;
        }

        public static void resetUiOffloadThread() {
            sUiOffloadThread = null;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            UiOffloadThread uiOffloadThread = getUiOffloadThread();
            NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 = new NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0(0);
            notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            uiOffloadThread.mExecutorService.submit(notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            UiOffloadThread uiOffloadThread = getUiOffloadThread();
            NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 = new NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0(1);
            notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            uiOffloadThread.mExecutorService.submit(notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0);
        }

        public final void remove() {
            this.mView.removeOnAttachStateChangeListener(this);
            if (this.mView.getTag(R.id.pending_intent_listener_tag) == this) {
                this.mView.setTag(R.id.pending_intent_listener_tag, null);
            }
            UiOffloadThread uiOffloadThread = getUiOffloadThread();
            NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0 = new NotificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0(2);
            notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            uiOffloadThread.mExecutorService.submit(notificationTemplateViewWrapper$ActionPendingIntentCancellationHandler$$ExternalSyntheticLambda0);
        }
    }

    public NotificationTemplateViewWrapper(Context context, View view, ExpandableNotificationRow expandableNotificationRow) {
        super(context, view, expandableNotificationRow);
        this.mCancelledPendingIntents = new ArraySet();
        this.mAllowHideHeader = context.getResources().getBoolean(R.bool.heads_up_notification_hides_header);
        ViewTransformationHelper viewTransformationHelper = this.mTransformationHelper;
        viewTransformationHelper.mCustomTransformations.put(2, new AnonymousClass1());
        this.mFullHeaderTranslation = context.getResources().getDimensionPixelSize(android.R.dimen.notification_header_shrink_min_width) - Notification.Builder.getContentMarginTop(context, android.R.dimen.notification_2025_min_height);
    }

    public final void disableActionView(Button button) {
        if (button.isEnabled()) {
            button.setEnabled(false);
            ColorStateList textColors = button.getTextColors();
            int[] colors = textColors.getColors();
            int[] iArr = new int[colors.length];
            float f = this.mView.getResources().getFloat(android.R.dimen.notification_content_margin_start);
            for (int i = 0; i < colors.length; i++) {
                int i2 = colors[i];
                iArr[i] = ContrastColorUtil.compositeColors(Color.argb((int) (255.0f * f), Color.red(i2), Color.green(i2), Color.blue(i2)), resolveBackgroundColor());
            }
            button.setTextColor(new ColorStateList(textColors.getStates(), iArr));
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final int getExtraMeasureHeight() {
        View view = this.mRemoteInputHistory;
        if (view == null || view.getVisibility() == 8) {
            return 0;
        }
        return this.mRow.getContext().getResources().getDimensionPixelSize(R.dimen.remote_input_history_extra_height);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final int getHeaderTranslation(boolean z) {
        return (z && this.mCanHideHeader) ? this.mFullHeaderTranslation : (int) this.mHeaderTranslation;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper, com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public void onContentUpdated(ExpandableNotificationRow expandableNotificationRow) {
        ImageView imageView;
        Object obj;
        Bitmap bitmap;
        Icon largeIcon;
        Bitmap bitmap2;
        StatusBarNotification sbn = expandableNotificationRow.mEntryAdapter.getSbn();
        ImageView imageView2 = (ImageView) this.mView.findViewById(android.R.id.rtl);
        this.mRightIcon = imageView2;
        if (imageView2 != null) {
            Pools.SimplePool simplePool = ImageTransformState.sInstancePool;
            Notification notification = sbn.getNotification();
            if ((!notification.extras.getBoolean("android.showBigPictureWhenCollapsed") || !notification.isStyle(Notification.BigPictureStyle.class) || (largeIcon = Notification.BigPictureStyle.getPictureIcon(notification.extras)) == null) && (largeIcon = notification.getLargeIcon()) == null && (bitmap2 = notification.largeIcon) != null) {
                largeIcon = Icon.createWithBitmap(bitmap2);
            }
            imageView2.setTag(R.id.image_icon_tag, largeIcon);
            ImageView imageView3 = this.mRightIcon;
            Pools.SimplePool simplePool2 = TransformState.sInstancePool;
            imageView3.setTag(R.id.align_transform_end_tag, Boolean.TRUE);
        }
        ImageView imageView4 = (ImageView) this.mView.findViewById(android.R.id.layoutDirection);
        this.mLeftIcon = imageView4;
        if (imageView4 != null) {
            Pools.SimplePool simplePool3 = ImageTransformState.sInstancePool;
            Notification notification2 = sbn.getNotification();
            Icon largeIcon2 = notification2.getLargeIcon();
            if (largeIcon2 == null && (bitmap = notification2.largeIcon) != null) {
                largeIcon2 = Icon.createWithBitmap(bitmap);
            }
            imageView4.setTag(R.id.image_icon_tag, largeIcon2);
        }
        this.mTitle = (TextView) this.mView.findViewById(android.R.id.title);
        this.mText = (TextView) this.mView.findViewById(android.R.id.textCapCharacters);
        View viewFindViewById = this.mView.findViewById(android.R.id.progress);
        if (viewFindViewById instanceof ProgressBar) {
            this.mProgressBar = (ProgressBar) viewFindViewById;
        } else {
            this.mProgressBar = null;
        }
        this.mSmartReplyContainer = this.mView.findViewById(android.R.id.sms_short_code_detail_layout);
        this.mActionsContainer = this.mView.findViewById(android.R.id.action_mode_bar);
        this.mActions = this.mView.findViewById(android.R.id.action_menu_presenter);
        this.mRemoteInputHistory = this.mView.findViewById(android.R.id.notification_top_line);
        NotificationActionListLayout notificationActionListLayout = this.mActions;
        boolean z = false;
        if (notificationActionListLayout != null) {
            int childCount = notificationActionListLayout.getChildCount();
            ArraySet arraySet = new ArraySet(childCount);
            for (int i = 0; i < childCount; i++) {
                Button button = (Button) this.mActions.getChildAt(i);
                PendingIntent pendingIntent = (PendingIntent) button.getTag(android.R.id.permission_group);
                if (pendingIntent != null) {
                    int iIdentityHashCode = System.identityHashCode(pendingIntent.getTarget().asBinder());
                    arraySet.add(Integer.valueOf(iIdentityHashCode));
                    if (this.mCancelledPendingIntents.contains(Integer.valueOf(iIdentityHashCode))) {
                        disableActionView(button);
                    }
                }
                if (pendingIntent != null) {
                    NotificationTemplateViewWrapper$$ExternalSyntheticLambda0 notificationTemplateViewWrapper$$ExternalSyntheticLambda0 = new NotificationTemplateViewWrapper$$ExternalSyntheticLambda0();
                    notificationTemplateViewWrapper$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    ActionPendingIntentCancellationHandler actionPendingIntentCancellationHandler = new ActionPendingIntentCancellationHandler();
                    ActionPendingIntentCancellationHandler.AnonymousClass1 anonymousClass1 = new ActionPendingIntentCancellationHandler.AnonymousClass1();
                    anonymousClass1.this$0 = actionPendingIntentCancellationHandler;
                    VarHandle.storeStoreFence();
                    actionPendingIntentCancellationHandler.mCancelListener = anonymousClass1;
                    actionPendingIntentCancellationHandler.mPendingIntent = pendingIntent;
                    actionPendingIntentCancellationHandler.mView = button;
                    actionPendingIntentCancellationHandler.mOnCancelledCallback = notificationTemplateViewWrapper$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    button.addOnAttachStateChangeListener(actionPendingIntentCancellationHandler);
                    obj = actionPendingIntentCancellationHandler;
                    if (button.isAttachedToWindow()) {
                        actionPendingIntentCancellationHandler.onViewAttachedToWindow(button);
                        obj = actionPendingIntentCancellationHandler;
                    }
                } else {
                    obj = null;
                }
                ActionPendingIntentCancellationHandler actionPendingIntentCancellationHandler2 = (ActionPendingIntentCancellationHandler) button.getTag(R.id.pending_intent_listener_tag);
                if (actionPendingIntentCancellationHandler2 != null) {
                    actionPendingIntentCancellationHandler2.remove();
                }
                button.setTag(R.id.pending_intent_listener_tag, obj);
            }
            this.mCancelledPendingIntents.retainAll(arraySet);
        }
        super.onContentUpdated(expandableNotificationRow);
        if (this.mAllowHideHeader && this.mNotificationHeader != null && ((imageView = this.mRightIcon) == null || imageView.getVisibility() != 0)) {
            z = true;
        }
        this.mCanHideHeader = z;
        float f = expandableNotificationRow.mHeaderVisibleAmount;
        if (f != 1.0f) {
            setHeaderVisibleAmount(f);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final void setContentHeight(int i, int i2) {
        if (this.mActionsContainer != null) {
            this.mActionsContainer.setTranslationY((Math.max(i, i2) - this.mView.getHeight()) - getHeaderTranslation(false));
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public final void setHeaderVisibleAmount(float f) {
        float f2;
        NotificationHeaderView notificationHeaderView;
        if (!this.mCanHideHeader || (notificationHeaderView = this.mNotificationHeader) == null) {
            f2 = 0.0f;
        } else {
            notificationHeaderView.setAlpha(f);
            f2 = (1.0f - f) * this.mFullHeaderTranslation;
        }
        this.mHeaderTranslation = f2;
        this.mView.setTranslationY(f2);
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper
    public boolean shouldClipToRounding(boolean z) {
        View view;
        return (!z || (view = this.mActionsContainer) == null || view.getVisibility() == 8) ? false : true;
    }

    @Override // com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper
    public void updateTransformedTypes() {
        ViewTransformationHelper viewTransformationHelper = this.mTransformationHelper;
        super.updateTransformedTypes();
        TextView textView = this.mTitle;
        if (textView != null) {
            viewTransformationHelper.addTransformedView(textView, 1);
        }
        TextView textView2 = this.mText;
        if (textView2 != null) {
            viewTransformationHelper.addTransformedView(textView2, 2);
        }
        ImageView imageView = this.mRightIcon;
        if (imageView != null) {
            viewTransformationHelper.addTransformedView(imageView, 3);
        }
        ProgressBar progressBar = this.mProgressBar;
        if (progressBar != null) {
            viewTransformationHelper.addTransformedView(progressBar, 4);
        }
        addViewsTransformingToSimilar(this.mLeftIcon);
        addTransformedViews(this.mSmartReplyContainer);
    }
}
