package com.android.keyguard;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.android.systemui.res.R$styleable;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class PasswordTextView extends FrameLayout {
    public final Interpolator mAppearInterpolator;
    public final int mCharPadding;
    public final Interpolator mDisappearInterpolator;
    public final int mDotSize;
    public int mDrawColor;
    public final Paint mDrawPaint;
    public final int mGravity;
    public boolean mIsPinHinting;
    public PinShapeInput mPinShapeInput;
    public boolean mShowPassword;
    public String mText;
    public final ArrayList mTextChars;
    public int mTextHeightRaw;
    public boolean mUsePinShapes;
    public BasePasswordTextView$UserActivityListener mUserActivityListener;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CharState {
        public float currentDotSizeFactor;
        public float currentTextSizeFactor;
        public float currentTextTranslationY;
        public float currentWidthFactor;
        public boolean dotAnimationIsGrowing;
        public Animator dotAnimator;
        public AnonymousClass2 dotFinishListener;
        public AnonymousClass10 dotSwapperRunnable;
        public boolean isDotSwapPending;
        public AnonymousClass6 mDotSizeUpdater;
        public AnonymousClass6 mTextSizeUpdater;
        public AnonymousClass6 mTextTranslationUpdater;
        public AnonymousClass6 mWidthUpdater;
        public AnonymousClass1 removeEndListener;
        public boolean textAnimationIsGrowing;
        public ValueAnimator textAnimator;
        public AnonymousClass2 textFinishListener;
        public ValueAnimator textTranslateAnimator;
        public AnonymousClass2 textTranslateFinishListener;
        public /* synthetic */ PasswordTextView this$0;
        public char whichChar;
        public boolean widthAnimationIsGrowing;
        public ValueAnimator widthAnimator;
        public AnonymousClass2 widthFinishListener;

        /* JADX INFO: renamed from: com.android.keyguard.PasswordTextView$CharState$10, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass10 implements Runnable {
            public /* synthetic */ CharState this$1;

            @Override // java.lang.Runnable
            public final void run() {
                CharState charState = this.this$1;
                charState.startTextDisappearAnimation(0L);
                charState.startDotAppearAnimation(30L);
                this.this$1.isDotSwapPending = false;
            }
        }

        /* JADX INFO: renamed from: com.android.keyguard.PasswordTextView$CharState$6, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass6 implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ CharState this$1;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$1.currentDotSizeFactor = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        this.this$1.this$0.invalidate();
                        break;
                    case 1:
                        boolean zIsCharVisibleForA11y = this.this$1.isCharVisibleForA11y();
                        CharState charState = this.this$1;
                        float f = charState.currentTextSizeFactor;
                        charState.currentTextSizeFactor = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (zIsCharVisibleForA11y != this.this$1.isCharVisibleForA11y()) {
                            CharState charState2 = this.this$1;
                            charState2.currentTextSizeFactor = f;
                            CharSequence transformedText = charState2.this$0.getTransformedText();
                            this.this$1.currentTextSizeFactor = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            CharState charState3 = this.this$1;
                            int iIndexOf = charState3.this$0.mTextChars.indexOf(charState3);
                            if (iIndexOf >= 0) {
                                this.this$1.this$0.sendAccessibilityEventTypeViewTextChanged(iIndexOf, 1, 1, transformedText);
                            }
                        }
                        this.this$1.this$0.invalidate();
                        break;
                    case 2:
                        this.this$1.currentTextTranslationY = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        this.this$1.this$0.invalidate();
                        break;
                    default:
                        this.this$1.currentWidthFactor = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        this.this$1.this$0.invalidate();
                        break;
                }
            }
        }

        public static void cancelAnimator(Animator animator) {
            if (animator != null) {
                animator.cancel();
            }
        }

        public final boolean isCharVisibleForA11y() {
            return this.currentTextSizeFactor > 0.0f || (this.textAnimator != null && this.textAnimationIsGrowing);
        }

        public final void startDotAppearAnimation(long j) {
            AnonymousClass2 anonymousClass2 = this.dotFinishListener;
            AnonymousClass6 anonymousClass6 = this.mDotSizeUpdater;
            cancelAnimator(this.dotAnimator);
            PasswordTextView passwordTextView = this.this$0;
            if (passwordTextView.mShowPassword) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.currentDotSizeFactor, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(anonymousClass6);
                valueAnimatorOfFloat.setDuration((long) ((1.0f - this.currentDotSizeFactor) * 160.0f));
                valueAnimatorOfFloat.addListener(anonymousClass2);
                valueAnimatorOfFloat.setStartDelay(j);
                valueAnimatorOfFloat.start();
                this.dotAnimator = valueAnimatorOfFloat;
            } else {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.currentDotSizeFactor, 1.5f);
                valueAnimatorOfFloat2.addUpdateListener(anonymousClass6);
                valueAnimatorOfFloat2.setInterpolator(passwordTextView.mAppearInterpolator);
                valueAnimatorOfFloat2.setDuration(160L);
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.5f, 1.0f);
                valueAnimatorOfFloat3.addUpdateListener(anonymousClass6);
                valueAnimatorOfFloat3.setDuration(160L);
                valueAnimatorOfFloat3.addListener(anonymousClass2);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3);
                animatorSet.setStartDelay(j);
                animatorSet.start();
                this.dotAnimator = animatorSet;
            }
            this.dotAnimationIsGrowing = true;
        }

        public final void startRemoveAnimation(long j, long j2) {
            boolean z = (this.currentDotSizeFactor > 0.0f && this.dotAnimator == null) || (this.dotAnimator != null && this.dotAnimationIsGrowing);
            boolean z2 = (this.currentTextSizeFactor > 0.0f && this.textAnimator == null) || (this.textAnimator != null && this.textAnimationIsGrowing);
            boolean z3 = (this.currentWidthFactor > 0.0f && this.widthAnimator == null) || (this.widthAnimator != null && this.widthAnimationIsGrowing);
            if (z) {
                cancelAnimator(this.dotAnimator);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.currentDotSizeFactor, 0.0f);
                valueAnimatorOfFloat.addUpdateListener(this.mDotSizeUpdater);
                valueAnimatorOfFloat.addListener(this.dotFinishListener);
                valueAnimatorOfFloat.setInterpolator(this.this$0.mDisappearInterpolator);
                valueAnimatorOfFloat.setDuration((long) (Math.min(this.currentDotSizeFactor, 1.0f) * 160.0f));
                valueAnimatorOfFloat.setStartDelay(j);
                valueAnimatorOfFloat.start();
                this.dotAnimator = valueAnimatorOfFloat;
                this.dotAnimationIsGrowing = false;
            }
            if (z2) {
                startTextDisappearAnimation(j);
            }
            if (z3) {
                cancelAnimator(this.widthAnimator);
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.currentWidthFactor, 0.0f);
                this.widthAnimator = valueAnimatorOfFloat2;
                valueAnimatorOfFloat2.addUpdateListener(this.mWidthUpdater);
                this.widthAnimator.addListener(this.widthFinishListener);
                this.widthAnimator.addListener(this.removeEndListener);
                this.widthAnimator.setDuration((long) (this.currentWidthFactor * 160.0f));
                this.widthAnimator.setStartDelay(j2);
                this.widthAnimator.start();
                this.widthAnimationIsGrowing = false;
            }
        }

        public final void startTextDisappearAnimation(long j) {
            cancelAnimator(this.textAnimator);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.currentTextSizeFactor, 0.0f);
            this.textAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(this.mTextSizeUpdater);
            this.textAnimator.addListener(this.textFinishListener);
            this.textAnimator.setInterpolator(this.this$0.mDisappearInterpolator);
            this.textAnimator.setDuration((long) (this.currentTextSizeFactor * 160.0f));
            this.textAnimator.setStartDelay(j);
            this.textAnimator.start();
            this.textAnimationIsGrowing = false;
        }
    }

    public PasswordTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mText = "";
        this.mShowPassword = true;
        this.mUsePinShapes = false;
        this.mTextChars = new ArrayList();
        Paint paint = new Paint();
        this.mDrawPaint = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.View);
        try {
            boolean z = typedArrayObtainStyledAttributes.getBoolean(19, true);
            boolean z2 = typedArrayObtainStyledAttributes.getBoolean(20, true);
            setFocusable(z);
            setFocusableInTouchMode(z2);
            typedArrayObtainStyledAttributes.recycle();
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PasswordTextView);
            try {
                this.mTextHeightRaw = typedArrayObtainStyledAttributes.getInt(4, 0);
                this.mGravity = typedArrayObtainStyledAttributes.getInt(1, 17);
                this.mDotSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, getContext().getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.password_dot_size));
                this.mCharPadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, getContext().getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.password_char_padding));
                int color = typedArrayObtainStyledAttributes.getColor(0, -1);
                this.mDrawColor = color;
                paint.setColor(color);
                typedArrayObtainStyledAttributes.recycle();
                paint.setFlags(129);
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTypeface(Typeface.create(context.getString(R.string.config_keyguardComponent), 0));
                this.mAppearInterpolator = AnimationUtils.loadInterpolator(((FrameLayout) this).mContext, R.interpolator.linear_out_slow_in);
                this.mDisappearInterpolator = AnimationUtils.loadInterpolator(((FrameLayout) this).mContext, R.interpolator.fast_out_linear_in);
                AnimationUtils.loadInterpolator(((FrameLayout) this).mContext, R.interpolator.fast_out_slow_in);
                setWillNotDraw(false);
            } finally {
            }
        } finally {
        }
    }

    public final Rect getCharBounds() {
        this.mDrawPaint.setTextSize(this.mTextHeightRaw * getResources().getDisplayMetrics().scaledDensity);
        Rect rect = new Rect();
        this.mDrawPaint.getTextBounds("0", 0, 1, rect);
        return rect;
    }

    public final CharSequence getTransformedText() {
        int size = this.mTextChars.size();
        StringBuilder sb = new StringBuilder(size);
        for (int i = 0; i < size; i++) {
            CharState charState = (CharState) this.mTextChars.get(i);
            if (charState.dotAnimator == null || charState.dotAnimationIsGrowing) {
                sb.append(charState.isCharVisibleForA11y() ? charState.whichChar : (char) 8226);
            }
        }
        return sb;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        this.mTextHeightRaw = getContext().getResources().getInteger(com.android.wm.shell.R.integer.scaled_password_text_size);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width;
        if (this.mUsePinShapes) {
            super.onDraw(canvas);
            return;
        }
        int size = this.mTextChars.size();
        Rect charBounds = getCharBounds();
        int i = charBounds.right - charBounds.left;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            CharState charState = (CharState) this.mTextChars.get(i3);
            if (i3 != 0) {
                i2 = (int) ((this.mCharPadding * charState.currentWidthFactor) + i2);
            }
            i2 = (int) ((i * charState.currentWidthFactor) + i2);
        }
        float f = i2;
        int i4 = this.mGravity;
        float f2 = 2.0f;
        if ((i4 & 7) == 3) {
            width = ((i4 & 8388608) == 0 || getLayoutDirection() != 1) ? getPaddingLeft() : (getWidth() - getPaddingRight()) - f;
        } else {
            width = (getWidth() - getPaddingRight()) - f;
            float width2 = (getWidth() / 2.0f) - (f / 2.0f);
            if (width2 > 0.0f) {
                width = width2;
            }
        }
        int size2 = this.mTextChars.size();
        Rect charBounds2 = getCharBounds();
        int i5 = charBounds2.bottom - charBounds2.top;
        float paddingTop = getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
        canvas.clipRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        float f3 = charBounds2.right - charBounds2.left;
        int i6 = 0;
        while (i6 < size2) {
            CharState charState2 = (CharState) this.mTextChars.get(i6);
            PasswordTextView passwordTextView = charState2.this$0;
            float f4 = charState2.currentTextSizeFactor;
            boolean z = f4 > 0.0f;
            boolean z2 = charState2.currentDotSizeFactor > 0.0f;
            float f5 = f2;
            float f6 = charState2.currentWidthFactor * f3;
            if (z) {
                float f7 = i5;
                float f8 = (f7 * charState2.currentTextTranslationY * 0.8f) + ((f7 / f5) * f4) + paddingTop;
                canvas.save();
                canvas.translate((f6 / f5) + width, f8);
                float f9 = charState2.currentTextSizeFactor;
                canvas.scale(f9, f9);
                canvas.drawText(Character.toString(charState2.whichChar), 0.0f, 0.0f, passwordTextView.mDrawPaint);
                canvas.restore();
            }
            if (z2) {
                canvas.save();
                canvas.translate((f6 / f5) + width, paddingTop);
                canvas.drawCircle(0.0f, 0.0f, (passwordTextView.mDotSize / 2) * charState2.currentDotSizeFactor, passwordTextView.mDrawPaint);
                canvas.restore();
            }
            width += (passwordTextView.mCharPadding * charState2.currentWidthFactor) + f6;
            i6++;
            f2 = f5;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(EditText.class.getName());
        accessibilityEvent.setPassword(true);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getName());
        accessibilityNodeInfo.setPassword(true);
        accessibilityNodeInfo.setText(getTransformedText());
        accessibilityNodeInfo.setSelected(false);
        accessibilityNodeInfo.setEditable(true);
        accessibilityNodeInfo.setInputType(16);
    }

    public final void reset(boolean z, boolean z2) {
        BasePasswordTextView$UserActivityListener basePasswordTextView$UserActivityListener;
        CharSequence transformedText = getTransformedText();
        this.mText = "";
        if (z) {
            int size = this.mTextChars.size();
            int i = size - 1;
            int i2 = i / 2;
            int i3 = 0;
            while (i3 < size) {
                CharState charState = (CharState) this.mTextChars.get(i3);
                charState.startRemoveAnimation(Math.min(((long) (i3 <= i2 ? i3 * 2 : i - (((i3 - i2) - 1) * 2))) * 40, 200L), Math.min(40 * ((long) i), 200L) + 160);
                charState.this$0.removeCallbacks(charState.dotSwapperRunnable);
                charState.isDotSwapPending = false;
                i3++;
            }
        } else {
            this.mTextChars.clear();
        }
        if (z && (basePasswordTextView$UserActivityListener = this.mUserActivityListener) != null) {
            basePasswordTextView$UserActivityListener.onUserActivity();
        }
        PinShapeInput pinShapeInput = this.mPinShapeInput;
        if (pinShapeInput != null) {
            pinShapeInput.reset();
        }
        if (z2) {
            sendAccessibilityEventTypeViewTextChanged(0, ((StringBuilder) transformedText).length(), 0, transformedText);
        }
    }

    public final void sendAccessibilityEventTypeViewTextChanged(int i, int i2, int i3, CharSequence charSequence) {
        if (AccessibilityManager.getInstance(((FrameLayout) this).mContext).isEnabled()) {
            if (isFocused() || (isSelected() && isShown())) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16);
                accessibilityEventObtain.setFromIndex(i);
                accessibilityEventObtain.setRemovedCount(i2);
                accessibilityEventObtain.setAddedCount(i3);
                accessibilityEventObtain.setBeforeText(charSequence);
                CharSequence transformedText = getTransformedText();
                if (!TextUtils.isEmpty(transformedText)) {
                    accessibilityEventObtain.getText().add(transformedText);
                }
                accessibilityEventObtain.setPassword(true);
                sendAccessibilityEventUnchecked(accessibilityEventObtain);
            }
        }
    }

    public final void setIsPinHinting(boolean z) {
        PinShapeInput pinShapeInput = this.mPinShapeInput;
        if (pinShapeInput == null || this.mIsPinHinting != z) {
            this.mIsPinHinting = z;
            if (pinShapeInput != null) {
                removeView(pinShapeInput.getView());
                this.mPinShapeInput = null;
            }
            PinShapeInput pinShapeInput2 = z ? (PinShapeInput) LayoutInflater.from(((FrameLayout) this).mContext).inflate(com.android.wm.shell.R.layout.keyguard_pin_shape_hinting_view, (ViewGroup) null) : (PinShapeInput) LayoutInflater.from(((FrameLayout) this).mContext).inflate(com.android.wm.shell.R.layout.keyguard_pin_shape_non_hinting_view, (ViewGroup) null);
            this.mPinShapeInput = pinShapeInput2;
            addView(pinShapeInput2.getView());
        }
    }

    public PasswordTextView(Context context) {
        this(context, null);
    }

    public PasswordTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PasswordTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }
}
