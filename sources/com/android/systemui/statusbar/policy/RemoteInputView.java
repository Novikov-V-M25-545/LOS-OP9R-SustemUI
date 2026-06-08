package com.android.systemui.statusbar.policy;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Trace;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.ArraySet;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.util.Property;
import android.view.ContentInfo;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.AnimatorSet;
import androidx.core.animation.LinearInterpolator;
import androidx.core.animation.ObjectAnimator;
import androidx.core.animation.ValueAnimator;
import com.android.app.animation.InterpolatorsAndroidX;
import com.android.internal.graphics.ColorUtils;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.Dependency;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.notification.RemoteInputControllerLogger;
import com.android.systemui.statusbar.notification.RemoteInputControllerLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.RemoteInputEntryAdapter;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class RemoteInputView extends LinearLayout implements View.OnClickListener {
    public static final Object VIEW_TAG = new Object();
    public boolean mColorized;
    public GradientDrawable mContentBackground;
    public Rect mContentBackgroundBounds;
    public LinearLayout mContentView;
    public RemoteInputController mController;
    public ImageView mDelete;
    public ImageView mDeleteBg;
    public RemoteEditText mEditText;
    public final ArrayList mEditTextFocusChangeListeners;
    public final EditorActionHandler mEditorActionHandler;
    public int mLastBackgroundColor;
    public final ArrayList mOnSendListeners;
    public NotificationContentView$$ExternalSyntheticLambda1 mOnVisibilityChangedListener;
    public ProgressBar mProgressBar;
    public RemoteInputEntryAdapter mRemoteInputEntryAdapter;
    public boolean mRemoved;
    public boolean mResetting;
    public ExpandableNotificationRow mRow;
    public StatusBarNotification mSbn;
    public ImageButton mSendButton;
    public boolean mSending;
    public ViewRootImpl mTestableViewRootImpl;
    public final SendButtonTextWatcher mTextWatcher;
    public final Object mToken;
    public final UiEventLogger mUiEventLogger;
    public RemoteInputViewControllerImpl mViewController;
    public NotificationViewWrapper mWrapper;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.RemoteInputView$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends AnimatorListenerAdapter {
        public /* synthetic */ RemoteInputView this$0;
        public /* synthetic */ Runnable val$doAfterDefocus;
        public /* synthetic */ ViewGroup val$grandParent;

        @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationEnd$1(Animator animator) {
            RemoteInputView remoteInputView = this.this$0;
            Object obj = RemoteInputView.VIEW_TAG;
            ViewGroup.LayoutParams layoutParams = remoteInputView.getLayoutParams();
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = 0;
                remoteInputView.setLayoutParams(layoutParams2);
            }
            ViewGroup viewGroup = this.val$grandParent;
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
            }
            remoteInputView.setVisibility(8);
            remoteInputView.setAlpha(1.0f);
            NotificationViewWrapper notificationViewWrapper = remoteInputView.mWrapper;
            if (notificationViewWrapper != null) {
                notificationViewWrapper.setRemoteInputVisible(false);
            }
            Runnable runnable = this.val$doAfterDefocus;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.RemoteInputView$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ RemoteInputView this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    break;
                default:
                    RemoteInputView remoteInputView = this.this$0;
                    Object obj = RemoteInputView.VIEW_TAG;
                    remoteInputView.setFocusAnimationScaleY(1.0f);
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EditorActionHandler implements TextView.OnEditorActionListener {
        public /* synthetic */ RemoteInputView this$0;

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            int i2 = 0;
            boolean z = keyEvent == null && (i == 6 || i == 5 || i == 4);
            boolean z2 = keyEvent != null && KeyEvent.isConfirmKey(keyEvent.getKeyCode()) && keyEvent.getAction() == 0;
            if (!z && !z2) {
                return false;
            }
            if (this.this$0.mEditText.length() > 0 || this.this$0.mRemoteInputEntryAdapter.entry.remoteInputAttachment != null) {
                ArrayList arrayList = new ArrayList(this.this$0.mOnSendListeners);
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum NotificationRemoteInputEvent implements UiEventLogger.UiEventEnum {
        NOTIFICATION_REMOTE_INPUT_OPEN(795),
        NOTIFICATION_REMOTE_INPUT_CLOSE(796),
        NOTIFICATION_REMOTE_INPUT_SEND(797),
        NOTIFICATION_REMOTE_INPUT_FAILURE(798),
        NOTIFICATION_REMOTE_INPUT_ATTACH_IMAGE(825);

        private final int mId;

        NotificationRemoteInputEvent(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class RemoteEditText extends EditText {
        public static final /* synthetic */ int $r8$clinit = 0;
        public InputMethodManager mInputMethodManager;
        public final LightBarControllerImpl mLightBarController;
        public final RemoteInputView$RemoteEditText$$ExternalSyntheticLambda1 mOnBackInvokedCallback;
        public final RemoteInputView$RemoteEditText$$ExternalSyntheticLambda0 mOnReceiveContentListener;
        public RemoteInputView mRemoteInputView;
        public boolean mShowImeOnInputConnection;
        public final ArraySet mSupportedMimes;
        public UserHandle mUser;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.RemoteInputView$RemoteEditText$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ RemoteEditText this$0;

            @Override // java.lang.Runnable
            public final void run() {
                RemoteEditText remoteEditText = this.this$0;
                remoteEditText.mInputMethodManager.viewClicked(remoteEditText);
                RemoteEditText remoteEditText2 = this.this$0;
                remoteEditText2.mInputMethodManager.showSoftInput(remoteEditText2, 0);
            }
        }

        public RemoteEditText(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            RemoteInputView$RemoteEditText$$ExternalSyntheticLambda0 remoteInputView$RemoteEditText$$ExternalSyntheticLambda0 = new RemoteInputView$RemoteEditText$$ExternalSyntheticLambda0();
            remoteInputView$RemoteEditText$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mOnReceiveContentListener = remoteInputView$RemoteEditText$$ExternalSyntheticLambda0;
            this.mSupportedMimes = new ArraySet();
            RemoteInputView$RemoteEditText$$ExternalSyntheticLambda1 remoteInputView$RemoteEditText$$ExternalSyntheticLambda1 = new RemoteInputView$RemoteEditText$$ExternalSyntheticLambda1();
            remoteInputView$RemoteEditText$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mOnBackInvokedCallback = remoteInputView$RemoteEditText$$ExternalSyntheticLambda1;
            this.mLightBarController = (LightBarControllerImpl) Dependency.sDependency.getDependencyInner(LightBarControllerImpl.class);
        }

        public final void defocusIfNeeded(boolean z) {
            RemoteInputView remoteInputView;
            RemoteInputView remoteInputView2 = this.mRemoteInputView;
            if ((remoteInputView2 == null || !remoteInputView2.mRow.mChangingPosition) && !isTemporarilyDetached()) {
                if (isFocusable() && isEnabled()) {
                    setFocusableInTouchMode(false);
                    setFocusable(false);
                    setCursorVisible(false);
                    RemoteInputView remoteInputView3 = this.mRemoteInputView;
                    if (remoteInputView3 != null) {
                        remoteInputView3.onDefocus(z, true, null);
                    }
                    this.mShowImeOnInputConnection = false;
                    return;
                }
                return;
            }
            if (isTemporarilyDetached() && (remoteInputView = this.mRemoteInputView) != null) {
                remoteInputView.mRemoteInputEntryAdapter.entry.remoteInputText = getText();
            }
            RemoteInputView remoteInputView4 = this.mRemoteInputView;
            if (remoteInputView4 != null) {
                Object obj = RemoteInputView.VIEW_TAG;
                ViewRootImpl viewRootImpl = remoteInputView4.getViewRootImpl();
                if (viewRootImpl == null) {
                    return;
                }
                viewRootImpl.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(remoteInputView4.mEditText.mOnBackInvokedCallback);
            }
        }

        @Override // android.widget.TextView, android.view.View
        public final void getFocusedRect(Rect rect) {
            super.getFocusedRect(rect);
            int i = ((EditText) this).mScrollY;
            rect.top = i;
            rect.bottom = (((EditText) this).mBottom - ((EditText) this).mTop) + i;
        }

        @Override // android.widget.TextView, android.view.View
        public final boolean onCheckIsTextEditor() {
            RemoteInputView remoteInputView = this.mRemoteInputView;
            return (remoteInputView == null || !remoteInputView.mRemoved) && super.onCheckIsTextEditor();
        }

        @Override // android.widget.TextView
        public final void onCommitCompletion(CompletionInfo completionInfo) {
            clearComposingText();
            setText(completionInfo.getText());
            setSelection(getText().length());
        }

        @Override // android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            Context context;
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            try {
                Context context2 = ((EditText) this).mContext;
                context = context2.createPackageContextAsUser(context2.getPackageName(), 0, this.mUser);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("RemoteInput", "Unable to create user context:" + e.getMessage(), e);
                context = null;
            }
            if (this.mShowImeOnInputConnection && inputConnectionOnCreateInputConnection != null) {
                if (context == null) {
                    context = getContext();
                }
                InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService(InputMethodManager.class);
                this.mInputMethodManager = inputMethodManager;
                if (inputMethodManager != null) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = this;
                    VarHandle.storeStoreFence();
                    post(anonymousClass1);
                }
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            RemoteInputView remoteInputView = this.mRemoteInputView;
            if (remoteInputView != null) {
                Object obj = RemoteInputView.VIEW_TAG;
                ArrayList arrayList = new ArrayList(remoteInputView.mEditTextFocusChangeListeners);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((View.OnFocusChangeListener) obj2).onFocusChange(this, z);
                }
            }
            if (!z) {
                defocusIfNeeded(true);
            }
            RemoteInputView remoteInputView2 = this.mRemoteInputView;
            if (remoteInputView2 == null || remoteInputView2.mRemoved) {
                return;
            }
            LightBarControllerImpl lightBarControllerImpl = this.mLightBarController;
            if (lightBarControllerImpl.mDirectReplying == z) {
                return;
            }
            lightBarControllerImpl.mDirectReplying = z;
            lightBarControllerImpl.reevaluate();
        }

        @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
        public final boolean onKeyDown(int i, KeyEvent keyEvent) {
            if (i == 4) {
                return true;
            }
            return super.onKeyDown(i, keyEvent);
        }

        @Override // android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                defocusIfNeeded(true);
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
        public final boolean onKeyUp(int i, KeyEvent keyEvent) {
            if (i != 4) {
                return super.onKeyUp(i, keyEvent);
            }
            defocusIfNeeded(true);
            return true;
        }

        @Override // android.widget.TextView, android.view.View
        public final void onVisibilityChanged(View view, int i) {
            super.onVisibilityChanged(view, i);
            if (isShown()) {
                return;
            }
            defocusIfNeeded(false);
        }

        @Override // android.view.View
        public final boolean requestRectangleOnScreen(Rect rect) {
            requestRectangleOnScreen(rect, false, 0);
            return true;
        }

        public final boolean requestRectangleOnScreen(Rect rect, boolean z, int i) {
            super.requestRectangleOnScreen(rect, z, i);
            RemoteInputView remoteInputView = this.mRemoteInputView;
            RemoteInputController remoteInputController = remoteInputView.mController;
            ExpandableNotificationRow expandableNotificationRow = remoteInputView.mRow;
            NotificationStackScrollLayout notificationStackScrollLayout = remoteInputController.mDelegate.this$0.mView;
            if (notificationStackScrollLayout.mForcedScroll == expandableNotificationRow) {
                return true;
            }
            notificationStackScrollLayout.mForcedScroll = expandableNotificationRow;
            notificationStackScrollLayout.updateForcedScroll();
            return true;
        }
    }

    public RemoteInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mToken = new Object();
        this.mOnSendListeners = new ArrayList();
        this.mOnVisibilityChangedListener = null;
        this.mEditTextFocusChangeListeners = new ArrayList();
        SendButtonTextWatcher sendButtonTextWatcher = new SendButtonTextWatcher();
        sendButtonTextWatcher.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTextWatcher = sendButtonTextWatcher;
        EditorActionHandler editorActionHandler = new EditorActionHandler();
        editorActionHandler.this$0 = this;
        VarHandle.storeStoreFence();
        this.mEditorActionHandler = editorActionHandler;
        this.mUiEventLogger = (UiEventLogger) Dependency.sDependency.getDependencyInner(UiEventLogger.class);
        this.mLastBackgroundColor = getContext().getColor(R.color.materialColorTextPrimaryInverse);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchFinishTemporaryDetach() {
        if (isAttachedToWindow()) {
            RemoteEditText remoteEditText = this.mEditText;
            attachViewToParent(remoteEditText, 0, remoteEditText.getLayoutParams());
        } else {
            removeDetachedView(this.mEditText, false);
        }
        super.dispatchFinishTemporaryDetach();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchStartTemporaryDetach() {
        super.dispatchStartTemporaryDetach();
        int iIndexOfChild = indexOfChild(this.mEditText);
        if (iIndexOfChild != -1) {
            detachViewFromParent(iIndexOfChild);
        }
    }

    public final void focus() {
        this.mUiEventLogger.logWithInstanceId(NotificationRemoteInputEvent.NOTIFICATION_REMOTE_INPUT_OPEN, this.mSbn.getUid(), this.mSbn.getPackageName(), this.mSbn.getInstanceId());
        setVisibility(0);
        NotificationViewWrapper notificationViewWrapper = this.mWrapper;
        if (notificationViewWrapper != null) {
            notificationViewWrapper.setRemoteInputVisible(true);
        }
        RemoteEditText remoteEditText = this.mEditText;
        remoteEditText.setFocusableInTouchMode(true);
        remoteEditText.setFocusable(true);
        remoteEditText.setCursorVisible(true);
        remoteEditText.requestFocus();
        RemoteEditText remoteEditText2 = this.mEditText;
        remoteEditText2.mShowImeOnInputConnection = true;
        remoteEditText2.setText(this.mRemoteInputEntryAdapter.entry.remoteInputText);
        RemoteEditText remoteEditText3 = this.mEditText;
        remoteEditText3.setSelection(remoteEditText3.length());
        this.mEditText.requestFocus();
        RemoteInputController remoteInputController = this.mController;
        RemoteInputEntryAdapter remoteInputEntryAdapter = this.mRemoteInputEntryAdapter;
        Object obj = this.mToken;
        remoteInputController.getClass();
        Objects.requireNonNull(remoteInputEntryAdapter);
        Objects.requireNonNull(obj);
        boolean zPruneWeakThenRemoveAndContains = remoteInputController.pruneWeakThenRemoveAndContains(remoteInputEntryAdapter, (RemoteInputEntryAdapter) null, (Object) null);
        boolean zPruneWeakThenRemoveAndContains2 = remoteInputController.pruneWeakThenRemoveAndContains(remoteInputEntryAdapter, (RemoteInputEntryAdapter) null, obj);
        RemoteInputControllerLogger remoteInputControllerLogger = remoteInputController.mLogger;
        NotificationEntry notificationEntry = remoteInputEntryAdapter.entry;
        String str = notificationEntry.key;
        String notificationStyle = notificationEntry.getNotificationStyle();
        LogBuffer logBuffer = remoteInputControllerLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("RemoteInputControllerLog", LogLevel.DEBUG, new RemoteInputControllerLogger$$ExternalSyntheticLambda0(2), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = "RemoteInputView#focus";
        logMessageImpl.str3 = notificationStyle;
        logMessageImpl.bool1 = zPruneWeakThenRemoveAndContains;
        logMessageImpl.bool2 = zPruneWeakThenRemoveAndContains2;
        logBuffer.commit(logMessageObtain);
        if (!zPruneWeakThenRemoveAndContains2) {
            remoteInputController.mOpen.add(new Pair(new WeakReference(remoteInputEntryAdapter), obj));
        }
        if (!zPruneWeakThenRemoveAndContains) {
            remoteInputController.apply(remoteInputEntryAdapter, remoteInputController.pruneWeakThenRemoveAndContains(remoteInputEntryAdapter, (RemoteInputEntryAdapter) null, (Object) null));
        }
        setAttachment(this.mRemoteInputEntryAdapter.entry.remoteInputAttachment);
        updateSendButton();
        ViewRootImpl viewRootImpl = getViewRootImpl();
        if (viewRootImpl == null) {
            return;
        }
        viewRootImpl.getOnBackInvokedDispatcher().registerOnBackInvokedCallback(1000000, this.mEditText.mOnBackInvokedCallback);
    }

    public final ViewRootImpl getViewRootImpl() {
        ViewRootImpl viewRootImpl = this.mTestableViewRootImpl;
        return viewRootImpl != null ? viewRootImpl : super.getViewRootImpl();
    }

    public final boolean isActive() {
        return this.mEditText.isFocused() && this.mEditText.isEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setEditTextReferenceToSelf();
        this.mEditText.setOnEditorActionListener(this.mEditorActionHandler);
        this.mEditText.addTextChangedListener(this.mTextWatcher);
        if (this.mRow.mChangingPosition && getVisibility() == 0 && this.mEditText.isFocusable()) {
            this.mEditText.requestFocus();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.mSendButton) {
            ArrayList arrayList = new ArrayList(this.mOnSendListeners);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
        }
    }

    public void onDefocus(boolean z, boolean z2, Runnable runnable) {
        this.mController.removeRemoteInput(this.mRemoteInputEntryAdapter, this.mToken, "RemoteInputView#onDefocus");
        this.mRemoteInputEntryAdapter.entry.remoteInputText = this.mEditText.getText();
        if (!this.mRemoved) {
            ViewGroup viewGroup = (ViewGroup) getParent();
            ViewGroup viewGroup2 = (ViewGroup) getParent();
            View viewFindViewById = viewGroup2 == null ? null : viewGroup2.findViewById(R.id.action_mode_bar_stub);
            if (!z || viewGroup == null) {
                setVisibility(8);
                if (runnable != null) {
                    runnable.run();
                }
                NotificationViewWrapper notificationViewWrapper = this.mWrapper;
                if (notificationViewWrapper != null) {
                    notificationViewWrapper.setRemoteInputVisible(false);
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setAlpha(1.0f);
                }
            } else {
                ViewGroup viewGroup3 = (ViewGroup) viewGroup.getParent();
                int height = (viewFindViewById != null ? viewFindViewById.getHeight() : 0) - getHeight();
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.topMargin = height;
                    setLayoutParams(layoutParams2);
                }
                if (viewGroup3 != null) {
                    viewGroup3.setClipChildren(false);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                Property property = View.ALPHA;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, property, 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(83L);
                objectAnimatorOfFloat.setStartDelay(120L);
                LinearInterpolator linearInterpolator = InterpolatorsAndroidX.LINEAR;
                objectAnimatorOfFloat.setInterpolator(linearInterpolator);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.5f);
                RemoteInputView$$ExternalSyntheticLambda1 remoteInputView$$ExternalSyntheticLambda1 = new RemoteInputView$$ExternalSyntheticLambda1(1);
                remoteInputView$$ExternalSyntheticLambda1.f$0 = this;
                remoteInputView$$ExternalSyntheticLambda1.f$1 = valueAnimatorOfFloat;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addUpdateListener(remoteInputView$$ExternalSyntheticLambda1);
                valueAnimatorOfFloat.setDuration(360L);
                valueAnimatorOfFloat.setInterpolator(InterpolatorsAndroidX.FAST_OUT_SLOW_IN);
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(1);
                anonymousClass3.this$0 = this;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addListener(anonymousClass3);
                if (viewFindViewById == null) {
                    animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat);
                } else {
                    viewFindViewById.forceHasOverlappingRendering(false);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewFindViewById, property, 0.0f, 1.0f);
                    objectAnimatorOfFloat2.setDuration(83L);
                    objectAnimatorOfFloat2.setInterpolator(linearInterpolator);
                    objectAnimatorOfFloat2.setStartDelay(180L);
                    animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat, objectAnimatorOfFloat2);
                }
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = this;
                anonymousClass2.val$grandParent = viewGroup3;
                anonymousClass2.val$doAfterDefocus = runnable;
                VarHandle.storeStoreFence();
                animatorSet.addListener(anonymousClass2);
                if (viewFindViewById != null) {
                    viewFindViewById.setAlpha(0.0f);
                }
                animatorSet.start();
            }
        }
        ViewRootImpl viewRootImpl = getViewRootImpl();
        if (viewRootImpl != null) {
            viewRootImpl.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mEditText.mOnBackInvokedCallback);
        }
        if (z2) {
            this.mUiEventLogger.logWithInstanceId(NotificationRemoteInputEvent.NOTIFICATION_REMOTE_INPUT_CLOSE, this.mSbn.getUid(), this.mSbn.getPackageName(), this.mSbn.getInstanceId());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mEditText.removeTextChangedListener(this.mTextWatcher);
        this.mEditText.setOnEditorActionListener(null);
        this.mEditText.mRemoteInputView = null;
        if (this.mRow.mChangingPosition || isTemporarilyDetached()) {
            return;
        }
        ViewRootImpl viewRootImpl = getViewRootImpl();
        if (viewRootImpl != null) {
            viewRootImpl.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.mEditText.mOnBackInvokedCallback);
        }
        RemoteInputEntryAdapter remoteInputEntryAdapter = this.mRemoteInputEntryAdapter;
        remoteInputEntryAdapter.entry.mRemoteEditImeAnimatingAway = false;
        this.mController.removeRemoteInput(remoteInputEntryAdapter, this.mToken, "RemoteInputView#onDetachedFromWindow");
        RemoteInputController remoteInputController = this.mController;
        String str = this.mRow.mKey;
        Object obj = this.mToken;
        remoteInputController.getClass();
        Objects.requireNonNull(str);
        if (obj == null || remoteInputController.mSpinning.get(str) == obj) {
            remoteInputController.mSpinning.remove(str);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mProgressBar = (ProgressBar) findViewById(com.android.wm.shell.R.id.remote_input_progress);
        ImageButton imageButton = (ImageButton) findViewById(com.android.wm.shell.R.id.remote_input_send);
        this.mSendButton = imageButton;
        imageButton.setOnClickListener(this);
        this.mContentBackground = (GradientDrawable) ((LinearLayout) this).mContext.getDrawable(com.android.wm.shell.R.drawable.remote_input_view_text_bg).mutate();
        this.mDelete = (ImageView) findViewById(com.android.wm.shell.R.id.remote_input_delete);
        ImageView imageView = (ImageView) findViewById(com.android.wm.shell.R.id.remote_input_delete_bg);
        this.mDeleteBg = imageView;
        BlendMode blendMode = BlendMode.SRC_IN;
        imageView.setImageTintBlendMode(blendMode);
        this.mDelete.setImageTintBlendMode(blendMode);
        ImageView imageView2 = this.mDelete;
        RemoteInputView$$ExternalSyntheticLambda2 remoteInputView$$ExternalSyntheticLambda2 = new RemoteInputView$$ExternalSyntheticLambda2();
        remoteInputView$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        imageView2.setOnClickListener(remoteInputView$$ExternalSyntheticLambda2);
        LinearLayout linearLayout = (LinearLayout) findViewById(com.android.wm.shell.R.id.remote_input_content);
        this.mContentView = linearLayout;
        linearLayout.setBackground(this.mContentBackground);
        RemoteEditText remoteEditText = (RemoteEditText) findViewById(com.android.wm.shell.R.id.remote_input_text);
        this.mEditText = remoteEditText;
        remoteEditText.setFocusableInTouchMode(false);
        remoteEditText.setFocusable(false);
        remoteEditText.setCursorVisible(false);
        this.mEditText.setEnabled(false);
        this.mEditText.setWindowInsetsAnimationCallback(new WindowInsetsAnimation.Callback() { // from class: com.android.systemui.statusbar.policy.RemoteInputView.1
            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                super.onEnd(windowInsetsAnimation);
                if (windowInsetsAnimation.getTypeMask() == WindowInsets.Type.ime()) {
                    RemoteInputView remoteInputView = RemoteInputView.this;
                    boolean z = false;
                    remoteInputView.mRemoteInputEntryAdapter.entry.mRemoteEditImeAnimatingAway = false;
                    WindowInsets rootWindowInsets = remoteInputView.mEditText.getRootWindowInsets();
                    if (rootWindowInsets == null) {
                        Log.w("RemoteInput", "onEnd called on detached view", new Exception());
                    }
                    RemoteInputEntryAdapter remoteInputEntryAdapter = RemoteInputView.this.mRemoteInputEntryAdapter;
                    if (rootWindowInsets != null && rootWindowInsets.isVisible(WindowInsets.Type.ime())) {
                        z = true;
                    }
                    remoteInputEntryAdapter.entry.mRemoteEditImeVisible = z;
                    RemoteInputView remoteInputView2 = RemoteInputView.this;
                    RemoteInputEntryAdapter remoteInputEntryAdapter2 = remoteInputView2.mRemoteInputEntryAdapter;
                    if (remoteInputEntryAdapter2.entry.mRemoteEditImeVisible || remoteInputView2.mEditText.mShowImeOnInputConnection) {
                        return;
                    }
                    remoteInputView2.mController.removeRemoteInput(remoteInputEntryAdapter2, remoteInputView2.mToken, "RemoteInputView$WindowInsetAnimation#onEnd");
                }
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
                return windowInsets;
            }
        });
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mController.mDelegate.this$0;
            notificationStackScrollLayoutController.mView.cancelLongPress();
            notificationStackScrollLayoutController.mView.mDisallowDismissInThisMotion = true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setPivotY(getMeasuredHeight());
        Rect rect = this.mContentBackgroundBounds;
        if (rect != null) {
            this.mContentBackground.setBounds(rect);
        }
    }

    public final void onNotificationUpdateOrReset() {
        NotificationViewWrapper notificationViewWrapper;
        if (this.mProgressBar.getVisibility() == 0) {
            this.mProgressBar.setVisibility(4);
            this.mResetting = true;
            this.mSending = false;
            RemoteInputController remoteInputController = this.mController;
            String str = this.mRow.mKey;
            Object obj = this.mToken;
            remoteInputController.getClass();
            Objects.requireNonNull(str);
            if (obj == null || remoteInputController.mSpinning.get(str) == obj) {
                remoteInputController.mSpinning.remove(str);
            }
            RemoteInputView$$ExternalSyntheticLambda0 remoteInputView$$ExternalSyntheticLambda0 = new RemoteInputView$$ExternalSyntheticLambda0();
            remoteInputView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            onDefocus(true, false, remoteInputView$$ExternalSyntheticLambda0);
        }
        if (!isActive() || (notificationViewWrapper = this.mWrapper) == null) {
            return;
        }
        notificationViewWrapper.setRemoteInputVisible(true);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        if (this.mResetting && view == this.mEditText) {
            return false;
        }
        return super.onRequestSendAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        this.mEditText.setEnabled(z && !this.mSending);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this) {
            NotificationContentView$$ExternalSyntheticLambda1 notificationContentView$$ExternalSyntheticLambda1 = this.mOnVisibilityChangedListener;
            if (notificationContentView$$ExternalSyntheticLambda1 != null) {
                notificationContentView$$ExternalSyntheticLambda1.accept(Boolean.valueOf(i == 0));
            }
            if (i == 0 || this.mController.isRemoteInputActive$2()) {
                return;
            }
            RemoteEditText remoteEditText = this.mEditText;
            int i2 = RemoteEditText.$r8$clinit;
            remoteEditText.getClass();
            Trace.beginSection("RemoteEditText#hideIme");
            WindowInsetsController windowInsetsController = remoteEditText.getWindowInsetsController();
            if (windowInsetsController != null) {
                windowInsetsController.hide(WindowInsets.Type.ime());
            }
            Trace.endSection();
        }
    }

    public void setAttachment(ContentInfo contentInfo) {
        ContentInfo contentInfo2 = this.mRemoteInputEntryAdapter.entry.remoteInputAttachment;
        if (contentInfo2 != null && contentInfo2 != contentInfo) {
            contentInfo2.releasePermissions();
        }
        RemoteInputEntryAdapter remoteInputEntryAdapter = this.mRemoteInputEntryAdapter;
        remoteInputEntryAdapter.entry.remoteInputAttachment = contentInfo;
        if (contentInfo != null) {
            remoteInputEntryAdapter.entry.remoteInputUri = contentInfo.getClip().getItemAt(0).getUri();
            this.mRemoteInputEntryAdapter.entry.remoteInputMimeType = contentInfo.getClip().getDescription().getMimeType(0);
        }
        View viewFindViewById = findViewById(com.android.wm.shell.R.id.remote_input_content_container);
        ImageView imageView = (ImageView) findViewById(com.android.wm.shell.R.id.remote_input_attachment_image);
        imageView.setImageDrawable(null);
        if (contentInfo == null) {
            viewFindViewById.setVisibility(8);
            return;
        }
        imageView.setImageURI(contentInfo.getClip().getItemAt(0).getUri());
        if (imageView.getDrawable() == null) {
            viewFindViewById.setVisibility(8);
        } else {
            viewFindViewById.setVisibility(0);
            this.mUiEventLogger.logWithInstanceId(NotificationRemoteInputEvent.NOTIFICATION_REMOTE_INPUT_ATTACH_IMAGE, this.mSbn.getUid(), this.mSbn.getPackageName(), this.mSbn.getInstanceId());
        }
        updateSendButton();
    }

    public final void setBackgroundTintColor(int i, boolean z) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        int color;
        int defaultColor;
        int color2;
        if (z == this.mColorized && i == this.mLastBackgroundColor) {
            return;
        }
        this.mColorized = z;
        this.mLastBackgroundColor = i;
        int dimensionPixelSize = z ? ((LinearLayout) this).mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.remote_input_view_text_stroke) : 0;
        if (z) {
            boolean zIsColorDark = ContrastColorUtil.isColorDark(i);
            defaultColor = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
            color2 = zIsColorDark ? -1 : -16777216;
            if (!zIsColorDark) {
                defaultColor = -1;
            }
            colorStateList = new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{ColorUtils.setAlphaComponent(color2, 77), color2});
            colorStateList2 = new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{ColorUtils.setAlphaComponent(color2, 153), color2});
            color = ColorUtils.setAlphaComponent(color2, 153);
        } else {
            colorStateList = ((LinearLayout) this).mContext.getColorStateList(com.android.wm.shell.R.color.remote_input_send);
            colorStateList2 = ((LinearLayout) this).mContext.getColorStateList(com.android.wm.shell.R.color.remote_input_text);
            color = ((LinearLayout) this).mContext.getColor(com.android.wm.shell.R.color.remote_input_hint);
            defaultColor = colorStateList2.getDefaultColor();
            i = getContext().getColor(R.color.materialColorTextPrimaryInverse);
            color2 = getContext().getColor(R.color.materialColorTextSecondaryAndTertiaryInverse);
        }
        this.mEditText.setTextColor(colorStateList2);
        this.mEditText.setHintTextColor(color);
        if (this.mEditText.getTextCursorDrawable() != null) {
            this.mEditText.getTextCursorDrawable().setColorFilter(colorStateList.getDefaultColor(), PorterDuff.Mode.SRC_IN);
        }
        this.mContentBackground.setColor(i);
        this.mContentBackground.setStroke(dimensionPixelSize, colorStateList);
        this.mDelete.setImageTintList(ColorStateList.valueOf(defaultColor));
        this.mDeleteBg.setImageTintList(ColorStateList.valueOf(color2));
        this.mSendButton.setImageTintList(colorStateList);
        this.mProgressBar.setProgressTintList(colorStateList);
        this.mProgressBar.setIndeterminateTintList(colorStateList);
        this.mProgressBar.setSecondaryProgressTintList(colorStateList);
    }

    public void setEditTextReferenceToSelf() {
        this.mEditText.mRemoteInputView = this;
    }

    public final void setFocusAnimationScaleY(float f) {
        int height = (int) ((1.0f - f) * 0.5f * this.mContentView.getHeight());
        Rect rect = new Rect(0, height, this.mContentView.getWidth(), this.mContentView.getHeight() - height);
        this.mContentBackground.setBounds(rect);
        this.mContentView.setBackground(this.mContentBackground);
        if (f == 1.0f) {
            this.mContentBackgroundBounds = null;
        } else {
            this.mContentBackgroundBounds = rect;
        }
        setTranslationY(height);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSupportedMimeTypes(java.util.Collection r3) {
        /*
            r2 = this;
            com.android.systemui.statusbar.policy.RemoteInputView$RemoteEditText r2 = r2.mEditText
            if (r3 == 0) goto L19
            r2.getClass()
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L19
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.Object[] r0 = r3.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            com.android.systemui.statusbar.policy.RemoteInputView$RemoteEditText$$ExternalSyntheticLambda0 r1 = r2.mOnReceiveContentListener
            goto L1b
        L19:
            r0 = 0
            r1 = r0
        L1b:
            r2.setOnReceiveContentListener(r0, r1)
            android.util.ArraySet r0 = r2.mSupportedMimes
            r0.clear()
            android.util.ArraySet r2 = r2.mSupportedMimes
            r2.addAll(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.RemoteInputView.setSupportedMimeTypes(java.util.Collection):void");
    }

    public void setViewRootImpl(ViewRootImpl viewRootImpl) {
        this.mTestableViewRootImpl = viewRootImpl;
    }

    public final void updateSendButton() {
        this.mSendButton.setEnabled((this.mEditText.length() == 0 && this.mRemoteInputEntryAdapter.entry.remoteInputAttachment == null) ? false : true);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SendButtonTextWatcher implements TextWatcher {
        public /* synthetic */ RemoteInputView this$0;

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            RemoteInputView remoteInputView = this.this$0;
            Object obj = RemoteInputView.VIEW_TAG;
            remoteInputView.updateSendButton();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
