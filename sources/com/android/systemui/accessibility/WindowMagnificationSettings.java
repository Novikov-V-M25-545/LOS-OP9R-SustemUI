package com.android.systemui.accessibility;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.accessibility.common.MagnificationConstants;
import com.android.internal.accessibility.util.AccessibilityUtils;
import com.android.internal.graphics.SfVsyncFrameCallbackProvider;
import com.android.systemui.accessibility.AccessibilityLogger;
import com.android.systemui.accessibility.MagnificationGestureDetector;
import com.android.systemui.accessibility.MagnificationImpl;
import com.android.systemui.accessibility.MagnificationSettingsController;
import com.android.systemui.common.ui.view.SeekBarWithIconButtonsView;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.R;
import com.google.android.material.materialswitch.MaterialSwitch;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class WindowMagnificationSettings implements MagnificationGestureDetector.OnGestureListener {
    public final boolean mAllowDiagonalScrolling;
    public MaterialSwitch mAllowDiagonalScrollingSwitch;
    public LinearLayout mAllowDiagonalScrollingView;
    public final AnonymousClass5 mButtonClickListener;
    public final WindowMagnificationSettingsCallback mCallback;
    public final Context mContext;
    public Button mDoneButton;
    public Button mEditButton;
    public ImageButton mFullScreenButton;
    public final MagnificationGestureDetector mGestureDetector;
    public ImageButton mLargeButton;
    ContentObserver mMagnificationCapabilityObserver;
    ContentObserver mMagnifyKeyboardObserver;
    public MaterialSwitch mMagnifyKeyboardSwitch;
    public LinearLayout mMagnifyKeyboardView;
    ContentObserver mMagnifyTypingObserver;
    public MaterialSwitch mMagnifyTypingSwitch;
    public LinearLayout mMagnifyTypingView;
    public ImageButton mMediumButton;
    final WindowManager.LayoutParams mParams;
    public final AnonymousClass6 mScreenOffReceiver;
    public final SecureSettings mSecureSettings;
    public int mSeekBarMagnitude;
    public LinearLayout mSettingView;
    public final SfVsyncFrameCallbackProvider mSfVsyncFrameProvider;
    public ImageButton mSmallButton;
    public final WindowMagnificationSettings$$ExternalSyntheticLambda5 mWindowInsetChangeRunnable;
    public final WindowManager mWindowManager;
    public SeekBarWithIconButtonsView mZoomSeekbar;
    final Rect mDraggableWindowBounds = new Rect();
    public boolean mIsVisible = false;
    public boolean mSingleTapDetected = false;
    public int mLastSelectedButtonIndex = 2;
    public float mScale = 1.0f;
    public final AnonymousClass4 mPanelDelegate = new View.AccessibilityDelegate() { // from class: com.android.systemui.accessibility.WindowMagnificationSettings.4
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_up, WindowMagnificationSettings.this.mContext.getString(R.string.accessibility_control_move_up)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_down, WindowMagnificationSettings.this.mContext.getString(R.string.accessibility_control_move_down)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_left, WindowMagnificationSettings.this.mContext.getString(R.string.accessibility_control_move_left)));
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(R.id.accessibility_action_move_right, WindowMagnificationSettings.this.mContext.getString(R.string.accessibility_control_move_right)));
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Rect bounds = WindowMagnificationSettings.this.mWindowManager.getCurrentWindowMetrics().getBounds();
            if (i == R.id.accessibility_action_move_up) {
                WindowMagnificationSettings.this.moveButton$1(0, -bounds.height());
                return true;
            }
            if (i == R.id.accessibility_action_move_down) {
                WindowMagnificationSettings.this.moveButton$1(0, bounds.height());
                return true;
            }
            if (i == R.id.accessibility_action_move_left) {
                WindowMagnificationSettings.this.moveButton$1(-bounds.width(), 0);
                return true;
            }
            if (i != R.id.accessibility_action_move_right) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            WindowMagnificationSettings.this.moveButton$1(bounds.width(), 0);
            return true;
        }
    };

    /* JADX INFO: renamed from: com.android.systemui.accessibility.WindowMagnificationSettings$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends ContentObserver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ WindowMagnificationSettings this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(WindowMagnificationSettings windowMagnificationSettings, Handler handler, int i) {
            super(handler);
            this.$r8$classId = i;
            this.this$0 = windowMagnificationSettings;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    LinearLayout linearLayout = this.this$0.mSettingView;
                    WindowMagnificationSettings$1$$ExternalSyntheticLambda0 windowMagnificationSettings$1$$ExternalSyntheticLambda0 = new WindowMagnificationSettings$1$$ExternalSyntheticLambda0(0);
                    windowMagnificationSettings$1$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    linearLayout.post(windowMagnificationSettings$1$$ExternalSyntheticLambda0);
                    break;
                case 1:
                    LinearLayout linearLayout2 = this.this$0.mSettingView;
                    WindowMagnificationSettings$1$$ExternalSyntheticLambda0 windowMagnificationSettings$1$$ExternalSyntheticLambda02 = new WindowMagnificationSettings$1$$ExternalSyntheticLambda0(1);
                    windowMagnificationSettings$1$$ExternalSyntheticLambda02.f$0 = this;
                    VarHandle.storeStoreFence();
                    linearLayout2.post(windowMagnificationSettings$1$$ExternalSyntheticLambda02);
                    break;
                default:
                    LinearLayout linearLayout3 = this.this$0.mSettingView;
                    WindowMagnificationSettings$1$$ExternalSyntheticLambda0 windowMagnificationSettings$1$$ExternalSyntheticLambda03 = new WindowMagnificationSettings$1$$ExternalSyntheticLambda0(2);
                    windowMagnificationSettings$1$$ExternalSyntheticLambda03.f$0 = this;
                    VarHandle.storeStoreFence();
                    linearLayout3.post(windowMagnificationSettings$1$$ExternalSyntheticLambda03);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.WindowMagnificationSettings$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements View.OnClickListener {
        public /* synthetic */ WindowMagnificationSettings this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int id = view.getId();
            int i = 1;
            if (id == R.id.magnifier_small_button) {
                WindowMagnificationSettings.m929$$Nest$msetMagnifierSize(this.this$0, 1);
                return;
            }
            if (id == R.id.magnifier_medium_button) {
                WindowMagnificationSettings.m929$$Nest$msetMagnifierSize(this.this$0, 2);
                return;
            }
            if (id == R.id.magnifier_large_button) {
                WindowMagnificationSettings.m929$$Nest$msetMagnifierSize(this.this$0, 3);
                return;
            }
            if (id == R.id.magnifier_full_button) {
                WindowMagnificationSettings.m929$$Nest$msetMagnifierSize(this.this$0, 4);
                return;
            }
            if (id != R.id.magnifier_edit_button) {
                if (id == R.id.magnifier_done_button) {
                    this.this$0.hideSettingPanel(true);
                    return;
                }
                return;
            }
            WindowMagnificationSettings windowMagnificationSettings = this.this$0;
            MagnificationSettingsController magnificationSettingsController = ((MagnificationSettingsController.AnonymousClass1) windowMagnificationSettings.mCallback).this$0;
            MagnificationSettingsController.Callback callback = magnificationSettingsController.mSettingsControllerCallback;
            int i2 = magnificationSettingsController.mDisplayId;
            MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
            MagnificationImpl magnificationImpl = anonymousClass3.this$0;
            MagnificationImpl.AnonymousClass1 anonymousClass1 = magnificationImpl.mHandler;
            MagnificationImpl$$ExternalSyntheticLambda3 magnificationImpl$$ExternalSyntheticLambda3 = new MagnificationImpl$$ExternalSyntheticLambda3(i);
            magnificationImpl$$ExternalSyntheticLambda3.f$0 = anonymousClass3;
            magnificationImpl$$ExternalSyntheticLambda3.f$1 = i2;
            VarHandle.storeStoreFence();
            anonymousClass1.post(magnificationImpl$$ExternalSyntheticLambda3);
            AccessibilityLogger accessibilityLogger = magnificationImpl.mA11yLogger;
            accessibilityLogger.uiEventLogger.log(AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_SIZE_EDITING_ACTIVATED);
            windowMagnificationSettings.updateSelectedButton(0);
            windowMagnificationSettings.hideSettingPanel(true);
        }
    }

    /* JADX INFO: renamed from: -$$Nest$msetMagnifierSize, reason: not valid java name */
    public static void m929$$Nest$msetMagnifierSize(WindowMagnificationSettings windowMagnificationSettings, int i) {
        int i2 = 1;
        if (i == 4) {
            windowMagnificationSettings.transitToMagnificationMode(1);
        } else {
            if (i == 0) {
                return;
            }
            MagnificationSettingsController magnificationSettingsController = ((MagnificationSettingsController.AnonymousClass1) windowMagnificationSettings.mCallback).this$0;
            MagnificationSettingsController.Callback callback = magnificationSettingsController.mSettingsControllerCallback;
            int i3 = magnificationSettingsController.mDisplayId;
            MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
            MagnificationImpl magnificationImpl = anonymousClass3.this$0;
            MagnificationImpl.AnonymousClass1 anonymousClass1 = magnificationImpl.mHandler;
            MagnificationImpl$4$$ExternalSyntheticLambda4 magnificationImpl$4$$ExternalSyntheticLambda4 = new MagnificationImpl$4$$ExternalSyntheticLambda4(i2);
            magnificationImpl$4$$ExternalSyntheticLambda4.f$0 = anonymousClass3;
            magnificationImpl$4$$ExternalSyntheticLambda4.f$1 = i3;
            magnificationImpl$4$$ExternalSyntheticLambda4.f$2 = i;
            VarHandle.storeStoreFence();
            anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda4);
            AccessibilityLogger accessibilityLogger = magnificationImpl.mA11yLogger;
            accessibilityLogger.uiEventLogger.logWithPosition(AccessibilityLogger.MagnificationSettingsEvent.MAGNIFICATION_SETTINGS_WINDOW_SIZE_SELECTED, 0, (String) null, i);
            windowMagnificationSettings.transitToMagnificationMode(2);
        }
        windowMagnificationSettings.updateSelectedButton(i);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.android.systemui.accessibility.WindowMagnificationSettings$4] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.android.systemui.accessibility.WindowMagnificationSettings$6] */
    public WindowMagnificationSettings(Context context, WindowMagnificationSettingsCallback windowMagnificationSettingsCallback, SfVsyncFrameCallbackProvider sfVsyncFrameCallbackProvider, SecureSettings secureSettings, WindowManager windowManager) {
        int i = 0;
        int i2 = 2;
        this.mAllowDiagonalScrolling = false;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mButtonClickListener = anonymousClass5;
        this.mScreenOffReceiver = new BroadcastReceiver() { // from class: com.android.systemui.accessibility.WindowMagnificationSettings.6
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                WindowMagnificationSettings.this.hideSettingPanel(true);
            }
        };
        this.mContext = context;
        this.mWindowManager = windowManager;
        this.mSfVsyncFrameProvider = sfVsyncFrameCallbackProvider;
        this.mCallback = windowMagnificationSettingsCallback;
        this.mSecureSettings = secureSettings;
        int i3 = 1;
        this.mAllowDiagonalScrolling = secureSettings.getIntForUser(1, "accessibility_allow_diagonal_scrolling", -2) == 1;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2024, 8, -2);
        layoutParams.gravity = 8388659;
        layoutParams.accessibilityTitle = context.getString(android.R.string.android_upgrading_notification_title);
        layoutParams.layoutInDisplayCutoutMode = 3;
        this.mParams = layoutParams;
        WindowMagnificationSettings$$ExternalSyntheticLambda5 windowMagnificationSettings$$ExternalSyntheticLambda5 = new WindowMagnificationSettings$$ExternalSyntheticLambda5(0);
        windowMagnificationSettings$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mWindowInsetChangeRunnable = windowMagnificationSettings$$ExternalSyntheticLambda5;
        inflateView();
        this.mGestureDetector = new MagnificationGestureDetector(context, context.getMainThreadHandler(), this);
        this.mMagnificationCapabilityObserver = new AnonymousClass1(this, context.getMainThreadHandler(), i);
        this.mMagnifyTypingObserver = new AnonymousClass1(this, context.getMainThreadHandler(), i3);
        this.mMagnifyKeyboardObserver = new AnonymousClass1(this, context.getMainThreadHandler(), i2);
    }

    public final Rect getDraggableWindowBounds$1() {
        WindowMetrics currentWindowMetrics = this.mWindowManager.getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
        Rect rect = new Rect(currentWindowMetrics.getBounds());
        rect.offsetTo(0, 0);
        WindowManager.LayoutParams layoutParams = this.mParams;
        rect.inset(0, 0, layoutParams.width, layoutParams.height);
        rect.inset(insetsIgnoringVisibility);
        return rect;
    }

    public ViewGroup getSettingView() {
        return this.mSettingView;
    }

    public final void hideSettingPanel(boolean z) {
        if (this.mIsVisible) {
            ContentObserver contentObserver = this.mMagnificationCapabilityObserver;
            SecureSettings secureSettings = this.mSecureSettings;
            secureSettings.unregisterContentObserverSync(contentObserver);
            secureSettings.unregisterContentObserverSync(this.mMagnifyTypingObserver);
            secureSettings.unregisterContentObserverSync(this.mMagnifyKeyboardObserver);
            this.mWindowManager.removeView(this.mSettingView);
            this.mIsVisible = false;
            if (z) {
                WindowManager.LayoutParams layoutParams = this.mParams;
                layoutParams.x = 0;
                layoutParams.y = 0;
            }
            this.mContext.unregisterReceiver(this.mScreenOffReceiver);
            ((MagnificationSettingsController.AnonymousClass1) this.mCallback).onSettingsPanelVisibilityChanged(false);
        }
    }

    public final void inflateView() {
        LinearLayout linearLayout = (LinearLayout) View.inflate(this.mContext, R.layout.window_magnification_settings_view, null);
        this.mSettingView = linearLayout;
        linearLayout.setFocusable(true);
        this.mSettingView.setFocusableInTouchMode(true);
        LinearLayout linearLayout2 = this.mSettingView;
        WindowMagnificationSettings$$ExternalSyntheticLambda0 windowMagnificationSettings$$ExternalSyntheticLambda0 = new WindowMagnificationSettings$$ExternalSyntheticLambda0();
        windowMagnificationSettings$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout2.setOnTouchListener(windowMagnificationSettings$$ExternalSyntheticLambda0);
        this.mSettingView.setAccessibilityDelegate(this.mPanelDelegate);
        this.mSmallButton = (ImageButton) this.mSettingView.findViewById(R.id.magnifier_small_button);
        this.mMediumButton = (ImageButton) this.mSettingView.findViewById(R.id.magnifier_medium_button);
        this.mLargeButton = (ImageButton) this.mSettingView.findViewById(R.id.magnifier_large_button);
        this.mDoneButton = (Button) this.mSettingView.findViewById(R.id.magnifier_done_button);
        this.mEditButton = (Button) this.mSettingView.findViewById(R.id.magnifier_edit_button);
        this.mFullScreenButton = (ImageButton) this.mSettingView.findViewById(R.id.magnifier_full_button);
        SeekBarWithIconButtonsView seekBarWithIconButtonsView = (SeekBarWithIconButtonsView) this.mSettingView.findViewById(R.id.magnifier_zoom_slider);
        this.mZoomSeekbar = seekBarWithIconButtonsView;
        seekBarWithIconButtonsView.mSeekbar.setMax((int) ((MagnificationConstants.SCALE_MAX_VALUE - 1.0f) * seekBarWithIconButtonsView.mSeekBarChangeMagnitude));
        this.mSeekBarMagnitude = this.mZoomSeekbar.mSeekBarChangeMagnitude;
        setScaleSeekbar(this.mScale);
        SeekBarWithIconButtonsView seekBarWithIconButtonsView2 = this.mZoomSeekbar;
        ZoomSeekbarChangeListener zoomSeekbarChangeListener = new ZoomSeekbarChangeListener();
        zoomSeekbarChangeListener.this$0 = this;
        VarHandle.storeStoreFence();
        seekBarWithIconButtonsView2.mSeekBarListener.mOnSeekBarChangeListener = zoomSeekbarChangeListener;
        this.mAllowDiagonalScrollingView = (LinearLayout) this.mSettingView.findViewById(R.id.magnifier_horizontal_lock_view);
        MaterialSwitch materialSwitch = (MaterialSwitch) this.mSettingView.findViewById(R.id.magnifier_horizontal_lock_switch);
        this.mAllowDiagonalScrollingSwitch = materialSwitch;
        materialSwitch.setChecked(this.mAllowDiagonalScrolling);
        MaterialSwitch materialSwitch2 = this.mAllowDiagonalScrollingSwitch;
        WindowMagnificationSettings$$ExternalSyntheticLambda1 windowMagnificationSettings$$ExternalSyntheticLambda1 = new WindowMagnificationSettings$$ExternalSyntheticLambda1(0);
        windowMagnificationSettings$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        materialSwitch2.setOnCheckedChangeListener(windowMagnificationSettings$$ExternalSyntheticLambda1);
        this.mMagnifyTypingView = (LinearLayout) this.mSettingView.findViewById(R.id.magnifier_typing_view);
        MaterialSwitch materialSwitch3 = (MaterialSwitch) this.mSettingView.findViewById(R.id.magnifier_typing_switch);
        this.mMagnifyTypingSwitch = materialSwitch3;
        materialSwitch3.setChecked(isMagnifyTypingEnabled());
        MaterialSwitch materialSwitch4 = this.mMagnifyTypingSwitch;
        WindowMagnificationSettings$$ExternalSyntheticLambda1 windowMagnificationSettings$$ExternalSyntheticLambda12 = new WindowMagnificationSettings$$ExternalSyntheticLambda1(1);
        windowMagnificationSettings$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        materialSwitch4.setOnCheckedChangeListener(windowMagnificationSettings$$ExternalSyntheticLambda12);
        this.mMagnifyKeyboardView = (LinearLayout) this.mSettingView.findViewById(R.id.magnifier_keyboard_view);
        MaterialSwitch materialSwitch5 = (MaterialSwitch) this.mSettingView.findViewById(R.id.magnifier_keyboard_switch);
        this.mMagnifyKeyboardSwitch = materialSwitch5;
        materialSwitch5.setChecked(isMagnifyKeyboardEnabled());
        MaterialSwitch materialSwitch6 = this.mMagnifyKeyboardSwitch;
        WindowMagnificationSettings$$ExternalSyntheticLambda1 windowMagnificationSettings$$ExternalSyntheticLambda13 = new WindowMagnificationSettings$$ExternalSyntheticLambda1(2);
        windowMagnificationSettings$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        materialSwitch6.setOnCheckedChangeListener(windowMagnificationSettings$$ExternalSyntheticLambda13);
        ImageButton imageButton = this.mSmallButton;
        AnonymousClass5 anonymousClass5 = this.mButtonClickListener;
        imageButton.setOnClickListener(anonymousClass5);
        this.mMediumButton.setOnClickListener(anonymousClass5);
        this.mLargeButton.setOnClickListener(anonymousClass5);
        this.mDoneButton.setOnClickListener(anonymousClass5);
        this.mFullScreenButton.setOnClickListener(anonymousClass5);
        this.mEditButton.setOnClickListener(anonymousClass5);
        LinearLayout linearLayout3 = this.mSettingView;
        WindowMagnificationSettings$$ExternalSyntheticLambda4 windowMagnificationSettings$$ExternalSyntheticLambda4 = new WindowMagnificationSettings$$ExternalSyntheticLambda4();
        windowMagnificationSettings$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout3.setOnApplyWindowInsetsListener(windowMagnificationSettings$$ExternalSyntheticLambda4);
        updateSelectedButton(this.mLastSelectedButtonIndex);
    }

    public boolean isDiagonalScrollingEnabled() {
        return this.mAllowDiagonalScrolling;
    }

    public boolean isMagnifyKeyboardEnabled() {
        return this.mSecureSettings.getIntForUser(AccessibilityUtils.getMagnificationMagnifyKeyboardDefaultValue(this.mContext), "accessibility_magnification_magnify_nav_and_ime", -2) == 1;
    }

    public boolean isMagnifyTypingEnabled() {
        return this.mSecureSettings.getIntForUser(1, "accessibility_magnification_follow_typing_enabled", -2) == 1;
    }

    public final void moveButton$1(int i, int i2) {
        SfVsyncFrameCallbackProvider sfVsyncFrameCallbackProvider = this.mSfVsyncFrameProvider;
        WindowMagnificationSettings$$ExternalSyntheticLambda7 windowMagnificationSettings$$ExternalSyntheticLambda7 = new WindowMagnificationSettings$$ExternalSyntheticLambda7();
        windowMagnificationSettings$$ExternalSyntheticLambda7.f$0 = this;
        windowMagnificationSettings$$ExternalSyntheticLambda7.f$1 = i;
        windowMagnificationSettings$$ExternalSyntheticLambda7.f$2 = i2;
        VarHandle.storeStoreFence();
        sfVsyncFrameCallbackProvider.postFrameCallback(windowMagnificationSettings$$ExternalSyntheticLambda7);
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final boolean onDrag(View view, int i, int i2) {
        moveButton$1(i, i2);
        return true;
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final boolean onFinish() {
        if (!this.mSingleTapDetected) {
            showSettingPanel(true);
        }
        this.mSingleTapDetected = false;
        return true;
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final void onSingleTap(View view) {
        this.mSingleTapDetected = true;
    }

    public final void setScaleSeekbar(float f) {
        int max = (int) ((f - 1.0f) * this.mSeekBarMagnitude);
        if (max < 0) {
            max = 0;
        } else if (max > this.mZoomSeekbar.mSeekbar.getMax()) {
            max = this.mZoomSeekbar.mSeekbar.getMax();
        }
        this.mZoomSeekbar.setProgress(max);
    }

    public final void showSettingPanel(boolean z) {
        if (!this.mIsVisible) {
            updateUIControlsIfNeeded();
            updatePanelSize(this.mContext);
            this.mMagnifyTypingSwitch.setChecked(isMagnifyTypingEnabled());
            this.mSettingView.requestLayout();
            this.mMagnifyKeyboardSwitch.setChecked(isMagnifyKeyboardEnabled());
            this.mSettingView.requestLayout();
            setScaleSeekbar(this.mScale);
            if (z) {
                this.mDraggableWindowBounds.set(getDraggableWindowBounds$1());
                WindowManager.LayoutParams layoutParams = this.mParams;
                Rect rect = this.mDraggableWindowBounds;
                layoutParams.x = rect.right;
                layoutParams.y = rect.bottom;
            }
            this.mWindowManager.addView(this.mSettingView, this.mParams);
            ContentObserver contentObserver = this.mMagnificationCapabilityObserver;
            SecureSettings secureSettings = this.mSecureSettings;
            secureSettings.registerContentObserverForUserSync("accessibility_magnification_capability", contentObserver, -2);
            secureSettings.registerContentObserverForUserSync("accessibility_magnification_follow_typing_enabled", this.mMagnifyTypingObserver, -2);
            secureSettings.registerContentObserverForUserSync("accessibility_magnification_magnify_nav_and_ime", this.mMagnifyKeyboardObserver, -2);
            LinearLayout linearLayout = this.mSettingView;
            WindowMagnificationSettings$$ExternalSyntheticLambda5 windowMagnificationSettings$$ExternalSyntheticLambda5 = new WindowMagnificationSettings$$ExternalSyntheticLambda5(1);
            windowMagnificationSettings$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            linearLayout.post(windowMagnificationSettings$$ExternalSyntheticLambda5);
            this.mIsVisible = true;
            ((MagnificationSettingsController.AnonymousClass1) this.mCallback).onSettingsPanelVisibilityChanged(true);
        }
        this.mContext.registerReceiver(this.mScreenOffReceiver, new IntentFilter("android.intent.action.SCREEN_OFF"));
    }

    public final void transitToMagnificationMode(int i) {
        MagnificationSettingsController magnificationSettingsController = ((MagnificationSettingsController.AnonymousClass1) this.mCallback).this$0;
        MagnificationSettingsController.Callback callback = magnificationSettingsController.mSettingsControllerCallback;
        int i2 = magnificationSettingsController.mDisplayId;
        MagnificationImpl.AnonymousClass3 anonymousClass3 = (MagnificationImpl.AnonymousClass3) callback;
        MagnificationImpl.AnonymousClass1 anonymousClass1 = anonymousClass3.this$0.mHandler;
        MagnificationImpl$4$$ExternalSyntheticLambda4 magnificationImpl$4$$ExternalSyntheticLambda4 = new MagnificationImpl$4$$ExternalSyntheticLambda4(0);
        magnificationImpl$4$$ExternalSyntheticLambda4.f$0 = anonymousClass3;
        magnificationImpl$4$$ExternalSyntheticLambda4.f$1 = i2;
        magnificationImpl$4$$ExternalSyntheticLambda4.f$2 = i;
        VarHandle.storeStoreFence();
        anonymousClass1.post(magnificationImpl$4$$ExternalSyntheticLambda4);
    }

    public void updateButtonViewLayoutIfNeeded() {
        if (this.mIsVisible) {
            WindowManager.LayoutParams layoutParams = this.mParams;
            int i = layoutParams.x;
            Rect rect = this.mDraggableWindowBounds;
            layoutParams.x = MathUtils.constrain(i, rect.left, rect.right);
            WindowManager.LayoutParams layoutParams2 = this.mParams;
            int i2 = layoutParams2.y;
            Rect rect2 = this.mDraggableWindowBounds;
            layoutParams2.y = MathUtils.constrain(i2, rect2.top, rect2.bottom);
            this.mWindowManager.updateViewLayout(this.mSettingView, this.mParams);
        }
    }

    public final void updatePanelSize(Context context) {
        WindowMetrics currentWindowMetrics = this.mWindowManager.getCurrentWindowMetrics();
        int iWidth = currentWindowMetrics.getBounds().width();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.magnification_setting_button_done_width);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.magnification_setting_background_padding);
        this.mParams.width = Math.min(iWidth, (dimensionPixelSize2 * 2) + dimensionPixelSize);
        Rect rect = new Rect(currentWindowMetrics.getBounds());
        rect.inset(currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout()));
        int iHeight = rect.height();
        this.mSettingView.measure(View.MeasureSpec.makeMeasureSpec(this.mParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(iHeight, ConstraintSet.Layout.UNSET_GONE_MARGIN));
        this.mParams.height = this.mSettingView.getMeasuredHeight();
    }

    public final void updateSelectedButton(int i) {
        int i2 = this.mLastSelectedButtonIndex;
        if (i2 == 1) {
            this.mSmallButton.setSelected(false);
        } else if (i2 == 2) {
            this.mMediumButton.setSelected(false);
        } else if (i2 == 3) {
            this.mLargeButton.setSelected(false);
        } else if (i2 == 4) {
            this.mFullScreenButton.setSelected(false);
        }
        if (i == 1) {
            this.mSmallButton.setSelected(true);
        } else if (i == 2) {
            this.mMediumButton.setSelected(true);
        } else if (i == 3) {
            this.mLargeButton.setSelected(true);
        } else if (i == 4) {
            this.mFullScreenButton.setSelected(true);
        }
        this.mLastSelectedButtonIndex = i;
    }

    public final void updateUIControlsIfNeeded() {
        int i;
        SecureSettings secureSettings = this.mSecureSettings;
        int intForUser = secureSettings.getIntForUser(1, "accessibility_magnification_capability", -2);
        int i2 = this.mLastSelectedButtonIndex;
        Context context = this.mContext;
        SharedPreferences sharedPreferences = context.getSharedPreferences("window_magnification_preferences", 0);
        if (intForUser != 1) {
            if (intForUser == 2) {
                this.mEditButton.setVisibility(0);
                this.mAllowDiagonalScrollingView.setVisibility(0);
                this.mFullScreenButton.setVisibility(8);
                this.mMagnifyTypingView.setVisibility(0);
                this.mMagnifyKeyboardView.setVisibility(8);
                if (i2 == 4) {
                    String string = sharedPreferences.getString(String.valueOf(context.getResources().getConfiguration().smallestScreenWidthDp), null);
                    if (string != null) {
                        i = WindowMagnificationFrameSpec.deserialize(string).index;
                        i2 = i;
                    }
                    i2 = 2;
                }
            } else if (intForUser == 3) {
                int intForUser2 = secureSettings.getIntForUser(secureSettings.getIntForUser(1, "accessibility_magnification_capability", -2) == 2 ? 2 : 1, "accessibility_magnification_mode", -2);
                this.mFullScreenButton.setVisibility(0);
                if (intForUser2 == 1) {
                    this.mEditButton.setVisibility(4);
                    this.mAllowDiagonalScrollingView.setVisibility(8);
                    this.mMagnifyTypingView.setVisibility(0);
                    this.mMagnifyKeyboardView.setVisibility(0);
                } else {
                    this.mEditButton.setVisibility(0);
                    this.mAllowDiagonalScrollingView.setVisibility(0);
                    this.mMagnifyTypingView.setVisibility(0);
                    this.mMagnifyKeyboardView.setVisibility(8);
                    String string2 = sharedPreferences.getString(String.valueOf(context.getResources().getConfiguration().smallestScreenWidthDp), null);
                    if (string2 != null) {
                        i = WindowMagnificationFrameSpec.deserialize(string2).index;
                        i2 = i;
                    }
                    i2 = 2;
                }
            }
            updateSelectedButton(i2);
            this.mSettingView.requestLayout();
        }
        this.mFullScreenButton.setVisibility(0);
        this.mEditButton.setVisibility(4);
        this.mAllowDiagonalScrollingView.setVisibility(8);
        i2 = 4;
        updateSelectedButton(i2);
        this.mSettingView.requestLayout();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ZoomSeekbarChangeListener implements SeekBarWithIconButtonsView.OnSeekBarWithIconButtonsChangeListener {
        public /* synthetic */ WindowMagnificationSettings this$0;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                ((MagnificationSettingsController.AnonymousClass1) this.this$0.mCallback).onMagnifierScale((i / r0.mSeekBarMagnitude) + 1.0f, false);
            }
        }

        @Override // com.android.systemui.common.ui.view.SeekBarWithIconButtonsView.OnSeekBarWithIconButtonsChangeListener
        public final void onUserInteractionFinalized(SeekBar seekBar, int i) {
            float progress = seekBar.getProgress();
            ((MagnificationSettingsController.AnonymousClass1) this.this$0.mCallback).onMagnifierScale((progress / r0.mSeekBarMagnitude) + 1.0f, true);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    @Override // com.android.systemui.accessibility.MagnificationGestureDetector.OnGestureListener
    public final void onStart() {
    }
}
