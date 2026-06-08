package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.UserHandle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.datastore.preferences.protobuf.ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0;
import com.android.internal.graphics.ColorUtils;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.BubbleIconFactory;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.appinfo.BubbleAppInfo;
import com.android.wm.shell.bubbles.appinfo.BubbleAppInfoProvider;
import com.android.wm.shell.bubbles.appinfo.PackageManagerBubbleAppInfoProvider;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleViewInfoTask {
    public BubbleAppInfoProvider mAppInfoProvider;
    public Bubble mBubble;
    public Callback mCallback;
    public AtomicBoolean mCancelled;
    public WeakReference mContext;
    public WeakReference mExpandedViewManager;
    public AtomicBoolean mFinished;
    public BubbleIconFactory mIconFactory;
    public WeakReference mLayerView;
    public Executor mMainExecutor;
    public WeakReference mPositioner;
    public boolean mSkipInflation;
    public WeakReference mStackView;
    public AtomicBoolean mStarted;
    public WeakReference mTaskViewFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class BubbleViewInfo {
        public String appName;
        public BitmapInfo badgeBitmap;
        public BubbleBarExpandedView bubbleBarExpandedView;
        public Bitmap bubbleBitmap;
        public int dotColor;
        public BubbleExpandedView expandedView;
        public Bubble.FlyoutMessage flyoutMessage;
        public BadgedImageView imageView;
        public BitmapInfo rawBadgeBitmap;
        public ShortcutInfo shortcutInfo;
        public BubbleTaskView taskView;

        public static BubbleViewInfo populate(Context context, BubbleTaskViewFactory bubbleTaskViewFactory, BubblePositioner bubblePositioner, BubbleStackView bubbleStackView, BubbleIconFactory bubbleIconFactory, Bubble bubble, BubbleAppInfoProvider bubbleAppInfoProvider, boolean z) {
            BubbleViewInfo bubbleViewInfo = new BubbleViewInfo();
            if (!z && !bubble.isInflated()) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_BUBBLES, 8082017669105793175L, 0, String.valueOf(bubble.mKey));
                }
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
                BadgedImageView badgedImageView = (BadgedImageView) layoutInflaterFrom.inflate(R.layout.bubble_view, (ViewGroup) bubbleStackView, false);
                bubbleViewInfo.imageView = badgedImageView;
                badgedImageView.initialize(bubblePositioner);
                bubbleViewInfo.taskView = bubble.getOrCreateBubbleTaskView(bubbleTaskViewFactory);
                bubbleViewInfo.expandedView = (BubbleExpandedView) layoutInflaterFrom.inflate(R.layout.bubble_expanded_view, (ViewGroup) bubbleStackView, false);
            }
            Drawable drawableLoadDrawable = null;
            if (!BubbleViewInfoTask.m2609$$Nest$smpopulateCommonInfo(bubbleViewInfo, context, bubble, bubbleIconFactory, bubbleAppInfoProvider)) {
                return null;
            }
            Bubble.FlyoutMessage flyoutMessage = bubble.mFlyoutMessage;
            bubbleViewInfo.flyoutMessage = flyoutMessage;
            if (flyoutMessage != null) {
                Icon icon = flyoutMessage.senderIcon;
                if (icon != null) {
                    try {
                        if (icon.getType() == 4 || icon.getType() == 6) {
                            context.grantUriPermission(context.getPackageName(), icon.getUri(), 1);
                        }
                        drawableLoadDrawable = icon.loadDrawable(context);
                    } catch (Exception e) {
                        MotionLayout$$ExternalSyntheticOutline0.m("loadFlyoutDrawable failed: ", e.getMessage(), "FlyoutDrawableLoader");
                    }
                }
                flyoutMessage.senderAvatar = drawableLoadDrawable;
            }
            return bubbleViewInfo;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onBubbleViewsReady(Bubble bubble);
    }

    /* JADX INFO: renamed from: -$$Nest$smpopulateCommonInfo, reason: not valid java name */
    public static boolean m2609$$Nest$smpopulateCommonInfo(BubbleViewInfo bubbleViewInfo, Context context, Bubble bubble, BubbleIconFactory bubbleIconFactory, BubbleAppInfoProvider bubbleAppInfoProvider) {
        BubbleAppInfo bubbleAppInfo;
        ShortcutInfo shortcutInfo = bubble.mShortcutInfo;
        if (shortcutInfo != null) {
            bubbleViewInfo.shortcutInfo = shortcutInfo;
        }
        ((PackageManagerBubbleAppInfoProvider) bubbleAppInfoProvider).getClass();
        PackageManager packageManagerForUser = BubbleController.getPackageManagerForUser(bubble.mUser.getIdentifier(), context);
        Drawable drawableLoadDrawable = null;
        try {
            CharSequence applicationLabel = packageManagerForUser.getApplicationLabel(packageManagerForUser.getApplicationInfo(bubble.mPackageName, 795136));
            String string = applicationLabel != null ? applicationLabel.toString() : null;
            Drawable applicationIcon = packageManagerForUser.getApplicationIcon(bubble.mPackageName);
            UserHandle userHandle = bubble.mUser;
            bubbleAppInfo = new BubbleAppInfo();
            bubbleAppInfo.appName = string;
            bubbleAppInfo.appIcon = applicationIcon;
            bubbleAppInfo.user = userHandle;
            VarHandle.storeStoreFence();
        } catch (PackageManager.NameNotFoundException unused) {
            MotionLayout$$ExternalSyntheticOutline0.m("Unable to find package: ", bubble.mPackageName, "PackageManagerBubbleAppInfoProvider");
            bubbleAppInfo = null;
        }
        if (bubbleAppInfo == null) {
            return false;
        }
        Drawable drawable = bubbleAppInfo.appIcon;
        String str = bubbleAppInfo.appName;
        if (str != null) {
            bubbleViewInfo.appName = str;
        }
        try {
            ShortcutInfo shortcutInfo2 = bubbleViewInfo.shortcutInfo;
            Icon icon = bubble.mIcon;
            bubbleIconFactory.getClass();
            if (shortcutInfo2 != null) {
                drawableLoadDrawable = ((LauncherApps) context.getSystemService(LauncherApps.class)).getShortcutIconDrawable(shortcutInfo2, context.getResources().getConfiguration().densityDpi);
            } else if (icon != null) {
                if (icon.getType() == 4 || icon.getType() == 6) {
                    context.grantUriPermission(context.getPackageName(), icon.getUri(), 1);
                }
                drawableLoadDrawable = icon.loadDrawable(context);
            }
        } catch (Exception unused2) {
            Log.w("Bubbles", "Exception creating icon for the bubble: " + bubble.mKey);
        }
        if (drawableLoadDrawable == null) {
            drawableLoadDrawable = drawable;
        }
        BitmapInfo badgeBitmap = bubbleIconFactory.getBadgeBitmap(drawable, bubbleAppInfo.user, bubble.mIsImportantConversation);
        bubbleViewInfo.badgeBitmap = badgeBitmap;
        bubbleViewInfo.rawBadgeBitmap = bubble.mIsImportantConversation ? bubbleIconFactory.getBadgeBitmap(drawable, bubbleAppInfo.user, false) : badgeBitmap;
        BaseIconFactory.IconOptions iconOptions = new BaseIconFactory.IconOptions();
        iconOptions.setBitmapGenerationMode(1);
        iconOptions.extractedColor = 0;
        bubbleViewInfo.bubbleBitmap = bubbleIconFactory.createBadgedIconBitmap(drawableLoadDrawable, iconOptions).icon;
        bubbleViewInfo.dotColor = ColorUtils.blendARGB(badgeBitmap.color, -1, 0.54f);
        return true;
    }

    public final BubbleViewInfo loadViewInfo() {
        Bubble bubble = this.mBubble;
        BubbleController bubbleController = ((BubbleExpandedViewManager$Companion$fromBubbleController$1) ((BubbleExpandedViewManager) this.mExpandedViewManager.get())).$controller;
        if (this.mStackView.get() == null) {
            return null;
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_BUBBLES, 8956445472117109952L, 0, String.valueOf(bubble.mKey));
        }
        if (this.mLayerView.get() == null) {
            return BubbleViewInfo.populate((Context) this.mContext.get(), (BubbleTaskViewFactory) this.mTaskViewFactory.get(), (BubblePositioner) this.mPositioner.get(), (BubbleStackView) this.mStackView.get(), this.mIconFactory, this.mBubble, this.mAppInfoProvider, this.mSkipInflation);
        }
        Context context = (Context) this.mContext.get();
        BubbleTaskViewFactory bubbleTaskViewFactory = (BubbleTaskViewFactory) this.mTaskViewFactory.get();
        ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0.m(this.mLayerView.get());
        BubbleIconFactory bubbleIconFactory = this.mIconFactory;
        BubbleAppInfoProvider bubbleAppInfoProvider = this.mAppInfoProvider;
        boolean z = this.mSkipInflation;
        BubbleViewInfo bubbleViewInfo = new BubbleViewInfo();
        if (!z && !bubble.isInflated()) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_BUBBLES, -4859492011243720687L, 0, String.valueOf(bubble.mKey));
            }
            bubbleViewInfo.taskView = bubble.getOrCreateBubbleTaskView(bubbleTaskViewFactory);
            bubbleViewInfo.bubbleBarExpandedView = (BubbleBarExpandedView) LayoutInflater.from(context).inflate(R.layout.bubble_bar_expanded_view, (ViewGroup) null, false);
        }
        if (!m2609$$Nest$smpopulateCommonInfo(bubbleViewInfo, context, bubble, bubbleIconFactory, bubbleAppInfoProvider)) {
            return null;
        }
        bubbleViewInfo.flyoutMessage = bubble.mFlyoutMessage;
        return bubbleViewInfo;
    }

    public final void updateViewInfo(BubbleViewInfo bubbleViewInfo) {
        Bubble bubble = this.mBubble;
        if (bubbleViewInfo != null) {
            BubbleController bubbleController = ((BubbleExpandedViewManager$Companion$fromBubbleController$1) ((BubbleExpandedViewManager) this.mExpandedViewManager.get())).$controller;
            if (this.mStackView.get() != null) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_BUBBLES, -5831295297072777918L, 0, String.valueOf(bubble.mKey));
                }
                boolean zIsInflated = bubble.isInflated();
                String str = bubble.mKey;
                if (!zIsInflated) {
                    if (bubbleViewInfo.expandedView != null) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_BUBBLES, 6848726834197248998L, 0, String.valueOf(str));
                        }
                        bubbleViewInfo.expandedView.initialize((BubbleExpandedViewManager) this.mExpandedViewManager.get(), (BubbleStackView) this.mStackView.get(), (BubblePositioner) this.mPositioner.get(), false, bubbleViewInfo.taskView);
                    } else if (bubbleViewInfo.bubbleBarExpandedView != null) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_BUBBLES, -6935383456668109712L, 0, String.valueOf(str));
                        }
                        bubbleViewInfo.bubbleBarExpandedView.initialize((BubbleExpandedViewManager) this.mExpandedViewManager.get(), (BubblePositioner) this.mPositioner.get(), false, this.mBubble, bubbleViewInfo.taskView);
                    }
                }
                if (!bubble.isInflated()) {
                    bubble.mIconView = bubbleViewInfo.imageView;
                    bubble.mExpandedView = bubbleViewInfo.expandedView;
                    BubbleLog.d$default(4, "Bubble.setViewInfo() key=%s setting expanded view info to %s", new Object[]{str, bubbleViewInfo.bubbleBarExpandedView});
                    bubble.mBubbleBarExpandedView = bubbleViewInfo.bubbleBarExpandedView;
                }
                bubble.mShortcutInfo = bubbleViewInfo.shortcutInfo;
                String str2 = bubbleViewInfo.appName;
                bubble.mAppName = str2;
                if (bubble.mTitle == null) {
                    bubble.mTitle = str2;
                }
                bubble.mFlyoutMessage = bubbleViewInfo.flyoutMessage;
                bubble.mBadgeBitmap = bubbleViewInfo.badgeBitmap;
                bubble.mRawBadgeBitmap = bubbleViewInfo.rawBadgeBitmap;
                bubble.mBubbleBitmap = bubbleViewInfo.bubbleBitmap;
                bubble.mDotColor = bubbleViewInfo.dotColor;
                BubbleExpandedView bubbleExpandedView = bubble.mExpandedView;
                if (bubbleExpandedView != null) {
                    if (bubbleExpandedView.mStackView == null) {
                        Log.w("Bubbles", "Stack is null for bubble: " + bubble);
                    } else {
                        boolean bubble2 = bubbleExpandedView.mTaskViewListener.setBubble(bubble);
                        Bubble bubble3 = bubbleExpandedView.mBubble;
                        boolean z = bubble3 != null && str.equals(bubble3.mKey);
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, 7607960991883866700L, 60, String.valueOf(str), Boolean.valueOf(bubble2), Boolean.valueOf(z));
                        }
                        if (bubble2 || z) {
                            bubbleExpandedView.mBubble = bubble;
                            bubbleExpandedView.mManageButton.setContentDescription(bubbleExpandedView.getResources().getString(R.string.bubbles_settings_button_description, bubble.mAppName));
                            bubbleExpandedView.mManageButton.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.bubbles.BubbleExpandedView.7
                                public AnonymousClass7() {
                                }

                                @Override // android.view.View.AccessibilityDelegate
                                public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                                    BubbleExpandedView.this.mStackView.setupLocalMenu(accessibilityNodeInfo);
                                }
                            });
                            if (bubble2) {
                                Bubble bubble4 = bubbleExpandedView.mBubble;
                                if ((bubble4.mPendingIntent != null || bubble4.hasMetadataShortcutId()) && bubbleExpandedView.mTaskView != null) {
                                    bubbleExpandedView.setContentVisibility(false);
                                    bubbleExpandedView.mTaskView.setVisibility(0);
                                }
                            }
                            bubbleExpandedView.applyThemeAttrs();
                        } else {
                            Log.w("Bubbles", "Trying to update entry with different key, new bubble: " + str + " old bubble: " + str);
                        }
                    }
                }
                BubbleBarExpandedView bubbleBarExpandedView = bubble.mBubbleBarExpandedView;
                if (bubbleBarExpandedView != null) {
                    bubbleBarExpandedView.mBubble = bubble;
                    bubbleBarExpandedView.mBubbleTaskViewListener.setBubble(bubble);
                    bubbleBarExpandedView.mMenuViewController.mBubble = bubble;
                }
                BadgedImageView badgedImageView = bubble.mIconView;
                if (badgedImageView != null) {
                    badgedImageView.setRenderedBubble(bubble);
                }
                Callback callback = this.mCallback;
                if (callback != null) {
                    callback.onBubbleViewsReady(bubble);
                }
                if (bubble.isConvertingToBar()) {
                    bubble.mPreparingTransition.continueExpand();
                }
            }
        }
    }
}
