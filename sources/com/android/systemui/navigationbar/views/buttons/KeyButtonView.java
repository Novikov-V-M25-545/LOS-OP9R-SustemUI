package com.android.systemui.navigationbar.views.buttons;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.hardware.input.InputManagerGlobal;
import android.media.AudioManager;
import android.metrics.LogMaker;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.systemui.Dependency;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.res.R$styleable;
import com.android.systemui.shared.navigationbar.KeyButtonRipple;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class KeyButtonView extends ImageView implements ButtonInterface {
    public final AudioManager mAudioManager;
    public final AnonymousClass1 mCheckLongPress;
    public int mCode;
    public final int mContentDescriptionRes;
    public float mDarkIntensity;
    public long mDownTime;
    public boolean mGestureAborted;
    public boolean mHasOvalBg;
    public final InputManagerGlobal mInputManagerGlobal;
    public final LauncherProxyService mLauncherProxyService;
    boolean mLongClicked;
    public final MetricsLogger mMetricsLogger;
    public NavBarButtonClickLogger mNavBarButtonClickLogger;
    public View.OnClickListener mOnClickListener;
    public final Paint mOvalBgPaint;
    public final boolean mPlaySounds;
    public final KeyButtonRipple mRipple;
    public int mTouchDownX;
    public int mTouchDownY;
    public final UiEventLogger mUiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.buttons.KeyButtonView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ KeyButtonView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.isPressed()) {
                if (this.this$0.isLongClickable()) {
                    this.this$0.performLongClick();
                    this.this$0.mLongClicked = true;
                    return;
                }
                KeyButtonView keyButtonView = this.this$0;
                if (keyButtonView.mCode != 0) {
                    keyButtonView.sendEvent(0, 128);
                    this.this$0.sendAccessibilityEvent(2);
                }
                this.this$0.mLongClicked = true;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum NavBarButtonEvent implements UiEventLogger.UiEventEnum {
        NAVBAR_HOME_BUTTON_TAP(533),
        NAVBAR_BACK_BUTTON_TAP(534),
        NAVBAR_OVERVIEW_BUTTON_TAP(535),
        NAVBAR_IME_SWITCHER_BUTTON_TAP(923),
        NAVBAR_HOME_BUTTON_LONGPRESS(536),
        NAVBAR_BACK_BUTTON_LONGPRESS(537),
        NAVBAR_OVERVIEW_BUTTON_LONGPRESS(538),
        NAVBAR_IME_SWITCHER_BUTTON_LONGPRESS(1799),
        NONE(0);

        private final int mId;

        NavBarButtonEvent(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    public KeyButtonView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.android.systemui.navigationbar.views.buttons.ButtonInterface
    public final void abortCurrentGesture() {
        Log.d("b/63783866", "KeyButtonView.abortCurrentGesture");
        if (this.mCode != 0) {
            sendEvent(1, 32);
        }
        if (this.mCode == 3 && ((AssistManager) Dependency.sDependency.getDependencyInner(AssistManager.class)).shouldOverrideAssist(5)) {
            this.mRipple.mSpeedUpNextFade = true;
        }
        setPressed(false);
        this.mRipple.mHandler.removeCallbacksAndMessages(null);
        this.mGestureAborted = true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        if (this.mHasOvalBg) {
            float fMin = Math.min(getWidth(), getHeight());
            canvas2 = canvas;
            canvas2.drawOval(0.0f, 0.0f, fMin, fMin, this.mOvalBgPaint);
        } else {
            canvas2 = canvas;
        }
        super.draw(canvas2);
    }

    @Override // android.view.View
    public final boolean isClickable() {
        return this.mCode != 0 || super.isClickable();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i = this.mContentDescriptionRes;
        if (i != 0) {
            setContentDescription(((ImageView) this).mContext.getString(i));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, null));
            if (isLongClickable()) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, getId() == R.id.ime_switcher ? getContext().getText(android.R.string.invalidPuk) : null));
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        boolean zShouldShowSwipeUpUI = this.mLauncherProxyService.shouldShowSwipeUpUI();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mGestureAborted = false;
        }
        if (this.mGestureAborted) {
            setPressed(false);
            return false;
        }
        if (action == 0) {
            this.mDownTime = SystemClock.uptimeMillis();
            this.mLongClicked = false;
            setPressed(true);
            this.mTouchDownX = (int) motionEvent.getX();
            this.mTouchDownY = (int) motionEvent.getY();
            if (this.mCode != 0) {
                sendEvent(0, 0, this.mDownTime);
            } else {
                performHapticFeedback(1);
            }
            if (!zShouldShowSwipeUpUI) {
                playSoundEffect(0);
            }
            removeCallbacks(this.mCheckLongPress);
            postDelayed(this.mCheckLongPress, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 3.0f;
                if (Math.abs(x - this.mTouchDownX) > scaledTouchSlop || Math.abs(y - this.mTouchDownY) > scaledTouchSlop) {
                    setPressed(false);
                    removeCallbacks(this.mCheckLongPress);
                    return true;
                }
            } else if (action == 3) {
                setPressed(false);
                if (this.mCode != 0) {
                    sendEvent(1, 32);
                }
                removeCallbacks(this.mCheckLongPress);
                return true;
            }
            return true;
        }
        boolean z = isPressed() && !this.mLongClicked;
        setPressed(false);
        boolean z2 = SystemClock.uptimeMillis() - this.mDownTime > 150;
        if (zShouldShowSwipeUpUI) {
            if (z) {
                performHapticFeedback(1);
                playSoundEffect(0);
            }
        } else if (z2 && !this.mLongClicked) {
            performHapticFeedback(8);
        }
        if (this.mCode != 0) {
            if (z) {
                sendEvent(1, 0);
                sendAccessibilityEvent(1);
            } else {
                sendEvent(1, 32);
            }
        } else if (z && (onClickListener = this.mOnClickListener) != null) {
            onClickListener.onClick(this);
            sendAccessibilityEvent(1);
        }
        removeCallbacks(this.mCheckLongPress);
        return true;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i != 0) {
            jumpDrawablesToCurrentState();
        }
    }

    public final boolean performAccessibilityActionInternal(int i, Bundle bundle) {
        if (i == 16 && this.mCode != 0) {
            sendEvent(0, 0, SystemClock.uptimeMillis());
            sendEvent(1, 0);
            sendAccessibilityEvent(1);
            playSoundEffect(0);
            return true;
        }
        if (i != 32 || this.mCode == 0) {
            return super.performAccessibilityActionInternal(i, bundle);
        }
        sendEvent(0, 128);
        sendEvent(1, 0);
        sendAccessibilityEvent(2);
        return true;
    }

    @Override // android.view.View
    public final void playSoundEffect(int i) {
        if (this.mPlaySounds) {
            this.mAudioManager.playSoundEffect(i, ActivityManager.getCurrentUser());
        }
    }

    public final void sendEvent(int i, int i2) {
        sendEvent(i, i2, SystemClock.uptimeMillis());
    }

    @Override // com.android.systemui.navigationbar.views.buttons.ButtonInterface
    public final void setDarkIntensity(float f) {
        this.mDarkIntensity = f;
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ((KeyButtonDrawable) drawable).setDarkIntensity(f);
            invalidate();
        }
        KeyButtonRipple keyButtonRipple = this.mRipple;
        keyButtonRipple.getClass();
        keyButtonRipple.mDark = f >= 0.5f;
    }

    @Override // android.widget.ImageView, com.android.systemui.navigationbar.views.buttons.ButtonInterface
    public final void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (drawable == null) {
            return;
        }
        KeyButtonDrawable keyButtonDrawable = (KeyButtonDrawable) drawable;
        keyButtonDrawable.setDarkIntensity(this.mDarkIntensity);
        keyButtonDrawable.mState.getClass();
        this.mHasOvalBg = false;
        KeyButtonRipple keyButtonRipple = this.mRipple;
        keyButtonDrawable.mState.getClass();
        keyButtonRipple.mType = KeyButtonRipple.Type.ROUNDED_RECT;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.mOnClickListener = onClickListener;
    }

    public KeyButtonView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, InputManagerGlobal.getInstance(), new UiEventLoggerImpl());
    }

    public final void sendEvent(int i, int i2, long j) {
        NavBarButtonEvent navBarButtonEvent;
        this.mMetricsLogger.write(new LogMaker(931).setType(4).setSubtype(this.mCode).addTaggedData(933, Integer.valueOf(i)).addTaggedData(932, Integer.valueOf(i2)));
        int i3 = i2 & 128;
        boolean z = i3 != 0;
        NavBarButtonEvent navBarButtonEvent2 = NavBarButtonEvent.NONE;
        if ((i != 1 || !this.mLongClicked) && ((i != 0 || z) && (i2 & 32) == 0)) {
            int i4 = this.mCode;
            if (i4 == 3) {
                navBarButtonEvent = z ? NavBarButtonEvent.NAVBAR_HOME_BUTTON_LONGPRESS : NavBarButtonEvent.NAVBAR_HOME_BUTTON_TAP;
                NavBarButtonClickLogger navBarButtonClickLogger = this.mNavBarButtonClickLogger;
                if (navBarButtonClickLogger != null) {
                    LogBuffer logBuffer = navBarButtonClickLogger.buffer;
                    logBuffer.commit(logBuffer.obtain("NavBarButtonClick", LogLevel.DEBUG, new NavBarButtonClickLogger$$ExternalSyntheticLambda0(0), null));
                }
            } else if (i4 != 4) {
                navBarButtonEvent = i4 != 187 ? navBarButtonEvent2 : z ? NavBarButtonEvent.NAVBAR_OVERVIEW_BUTTON_LONGPRESS : NavBarButtonEvent.NAVBAR_OVERVIEW_BUTTON_TAP;
            } else {
                navBarButtonEvent = z ? NavBarButtonEvent.NAVBAR_BACK_BUTTON_LONGPRESS : NavBarButtonEvent.NAVBAR_BACK_BUTTON_TAP;
                NavBarButtonClickLogger navBarButtonClickLogger2 = this.mNavBarButtonClickLogger;
                if (navBarButtonClickLogger2 != null) {
                    LogBuffer logBuffer2 = navBarButtonClickLogger2.buffer;
                    logBuffer2.commit(logBuffer2.obtain("NavBarButtonClick", LogLevel.DEBUG, new NavBarButtonClickLogger$$ExternalSyntheticLambda0(2), null));
                }
            }
            if (navBarButtonEvent != navBarButtonEvent2) {
                this.mUiEventLogger.log(navBarButtonEvent);
            }
        }
        if (this.mCode == 4 && i2 != 128) {
            Log.i("KeyButtonView", "Back button event: " + KeyEvent.actionToString(i));
        }
        KeyEvent keyEvent = new KeyEvent(this.mDownTime, j, i, this.mCode, i3 != 0 ? 1 : 0, 0, -1, 0, i2 | 72, 257);
        int displayId = getDisplay() != null ? getDisplay().getDisplayId() : -1;
        if (displayId != -1) {
            keyEvent.setDisplayId(displayId);
        }
        this.mInputManagerGlobal.injectInputEvent(keyEvent, 0);
    }

    public KeyButtonView(Context context, AttributeSet attributeSet, int i, InputManagerGlobal inputManagerGlobal, UiEventLogger uiEventLogger) {
        super(context, attributeSet);
        this.mMetricsLogger = (MetricsLogger) Dependency.sDependency.getDependencyInner(MetricsLogger.class);
        this.mOvalBgPaint = new Paint(3);
        this.mHasOvalBg = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCheckLongPress = anonymousClass1;
        this.mUiEventLogger = uiEventLogger;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.KeyButtonView, i, 0);
        this.mCode = typedArrayObtainStyledAttributes.getInteger(1, 0);
        this.mPlaySounds = typedArrayObtainStyledAttributes.getBoolean(2, true);
        TypedValue typedValue = new TypedValue();
        if (typedArrayObtainStyledAttributes.getValue(0, typedValue)) {
            this.mContentDescriptionRes = typedValue.resourceId;
        }
        typedArrayObtainStyledAttributes.recycle();
        setClickable(true);
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
        KeyButtonRipple keyButtonRipple = new KeyButtonRipple(context, this);
        this.mRipple = keyButtonRipple;
        this.mLauncherProxyService = (LauncherProxyService) Dependency.sDependency.getDependencyInner(LauncherProxyService.class);
        this.mInputManagerGlobal = inputManagerGlobal;
        setBackground(keyButtonRipple);
        setWillNotDraw(false);
        forceHasOverlappingRendering(false);
    }
}
