package com.android.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.keyguard.PasswordTextView;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.res.R$styleable;
import com.android.wm.shell.R;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class NumPadKey extends ViewGroup implements NumPadAnimationListener {
    public static String[] sKlondike;
    public boolean mAnimationsEnabled;
    public final NumPadAnimator mAnimator;
    public BouncerHapticPlayer mBouncerHapticPlayer;
    public int mDigit;
    public final TextView mDigitText;
    public final TextView mKlondikeText;
    public final AnonymousClass1 mListener;
    public int mOrientation;
    public final PowerManager mPM;
    public PasswordTextView mTextView;
    public final int mTextViewResId;

    /* JADX INFO: renamed from: com.android.keyguard.NumPadKey$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ NumPadKey this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PasswordTextView.CharState charState;
            float f;
            boolean z;
            View viewFindViewById;
            NumPadKey numPadKey = this.this$0;
            if (numPadKey.mTextView == null && numPadKey.mTextViewResId > 0 && (viewFindViewById = numPadKey.getRootView().findViewById(this.this$0.mTextViewResId)) != null && (viewFindViewById instanceof PasswordTextView)) {
                this.this$0.mTextView = (PasswordTextView) viewFindViewById;
            }
            PasswordTextView passwordTextView = this.this$0.mTextView;
            if (passwordTextView != null && passwordTextView.isEnabled()) {
                NumPadKey numPadKey2 = this.this$0;
                PasswordTextView passwordTextView2 = numPadKey2.mTextView;
                char cForDigit = Character.forDigit(numPadKey2.mDigit, 10);
                CharSequence transformedText = passwordTextView2.getTransformedText();
                String strM = OpaqueKey$$ExternalSyntheticOutline0.m(new StringBuilder(), passwordTextView2.mText, cForDigit);
                passwordTextView2.mText = strM;
                int length = strM.length();
                if (length > passwordTextView2.mTextChars.size()) {
                    charState = new PasswordTextView.CharState();
                    charState.this$0 = passwordTextView2;
                    charState.currentTextTranslationY = 1.0f;
                    charState.removeEndListener = new AnimatorListenerAdapter() { // from class: com.android.keyguard.PasswordTextView.CharState.1
                        public boolean mCancelled;

                        public AnonymousClass1() {
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            this.mCancelled = true;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            if (this.mCancelled) {
                                return;
                            }
                            CharState charState2 = CharState.this;
                            charState2.this$0.mTextChars.remove(charState2);
                            CharState.cancelAnimator(CharState.this.textTranslateAnimator);
                            CharState.this.textTranslateAnimator = null;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            this.mCancelled = false;
                        }
                    };
                    charState.dotFinishListener = new AnimatorListenerAdapter() { // from class: com.android.keyguard.PasswordTextView.CharState.2
                        public final /* synthetic */ int $r8$classId;
                        public final /* synthetic */ CharState this$1;

                        public /* synthetic */ AnonymousClass2(CharState charState2, int i) {
                            i = i;
                            charState = charState2;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            switch (i) {
                                case 0:
                                    charState.dotAnimator = null;
                                    break;
                                case 1:
                                    charState.textAnimator = null;
                                    break;
                                case 2:
                                    charState.textTranslateAnimator = null;
                                    break;
                                default:
                                    charState.widthAnimator = null;
                                    break;
                            }
                        }
                    };
                    charState2.textFinishListener = new AnimatorListenerAdapter() { // from class: com.android.keyguard.PasswordTextView.CharState.2
                        public final /* synthetic */ int $r8$classId;
                        public final /* synthetic */ CharState this$1;

                        public /* synthetic */ AnonymousClass2(CharState charState2, int i) {
                            i = i;
                            charState = charState2;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            switch (i) {
                                case 0:
                                    charState.dotAnimator = null;
                                    break;
                                case 1:
                                    charState.textAnimator = null;
                                    break;
                                case 2:
                                    charState.textTranslateAnimator = null;
                                    break;
                                default:
                                    charState.widthAnimator = null;
                                    break;
                            }
                        }
                    };
                    charState2.textTranslateFinishListener = new AnimatorListenerAdapter() { // from class: com.android.keyguard.PasswordTextView.CharState.2
                        public final /* synthetic */ int $r8$classId;
                        public final /* synthetic */ CharState this$1;

                        public /* synthetic */ AnonymousClass2(CharState charState2, int i) {
                            i = i;
                            charState = charState2;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            switch (i) {
                                case 0:
                                    charState.dotAnimator = null;
                                    break;
                                case 1:
                                    charState.textAnimator = null;
                                    break;
                                case 2:
                                    charState.textTranslateAnimator = null;
                                    break;
                                default:
                                    charState.widthAnimator = null;
                                    break;
                            }
                        }
                    };
                    charState2.widthFinishListener = new AnimatorListenerAdapter() { // from class: com.android.keyguard.PasswordTextView.CharState.2
                        public final /* synthetic */ int $r8$classId;
                        public final /* synthetic */ CharState this$1;

                        public /* synthetic */ AnonymousClass2(CharState charState2, int i) {
                            i = i;
                            charState = charState2;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            switch (i) {
                                case 0:
                                    charState.dotAnimator = null;
                                    break;
                                case 1:
                                    charState.textAnimator = null;
                                    break;
                                case 2:
                                    charState.textTranslateAnimator = null;
                                    break;
                                default:
                                    charState.widthAnimator = null;
                                    break;
                            }
                        }
                    };
                    PasswordTextView.CharState.AnonymousClass6 anonymousClass6 = new PasswordTextView.CharState.AnonymousClass6(0);
                    anonymousClass6.this$1 = charState2;
                    VarHandle.storeStoreFence();
                    charState2.mDotSizeUpdater = anonymousClass6;
                    PasswordTextView.CharState.AnonymousClass6 anonymousClass62 = new PasswordTextView.CharState.AnonymousClass6(1);
                    anonymousClass62.this$1 = charState2;
                    VarHandle.storeStoreFence();
                    charState2.mTextSizeUpdater = anonymousClass62;
                    PasswordTextView.CharState.AnonymousClass6 anonymousClass63 = new PasswordTextView.CharState.AnonymousClass6(2);
                    anonymousClass63.this$1 = charState2;
                    VarHandle.storeStoreFence();
                    charState2.mTextTranslationUpdater = anonymousClass63;
                    PasswordTextView.CharState.AnonymousClass6 anonymousClass64 = new PasswordTextView.CharState.AnonymousClass6(3);
                    anonymousClass64.this$1 = charState2;
                    VarHandle.storeStoreFence();
                    charState2.mWidthUpdater = anonymousClass64;
                    PasswordTextView.CharState.AnonymousClass10 anonymousClass10 = new PasswordTextView.CharState.AnonymousClass10();
                    anonymousClass10.this$1 = charState2;
                    VarHandle.storeStoreFence();
                    charState2.dotSwapperRunnable = anonymousClass10;
                    VarHandle.storeStoreFence();
                    charState2.whichChar = cForDigit;
                    passwordTextView2.mTextChars.add(charState2);
                } else {
                    charState2 = (PasswordTextView.CharState) passwordTextView2.mTextChars.get(length - 1);
                    charState2.whichChar = cForDigit;
                }
                PasswordTextView passwordTextView3 = charState2.this$0;
                boolean z2 = passwordTextView3.mShowPassword;
                boolean z3 = !z2 && (charState2.dotAnimator == null || !charState2.dotAnimationIsGrowing);
                boolean z4 = z2 && (charState2.textAnimator == null || !charState2.textAnimationIsGrowing);
                boolean z5 = charState2.widthAnimator == null || !charState2.widthAnimationIsGrowing;
                if (z3) {
                    charState2.startDotAppearAnimation(0L);
                }
                if (z4) {
                    PasswordTextView.CharState.cancelAnimator(charState2.textAnimator);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(charState2.currentTextSizeFactor, 1.0f);
                    charState2.textAnimator = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.addUpdateListener(charState2.mTextSizeUpdater);
                    charState2.textAnimator.addListener(charState2.textFinishListener);
                    charState2.textAnimator.setInterpolator(passwordTextView3.mAppearInterpolator);
                    f = 160.0f;
                    z = z5;
                    charState2.textAnimator.setDuration((long) ((1.0f - charState2.currentTextSizeFactor) * 160.0f));
                    charState2.textAnimator.start();
                    charState2.textAnimationIsGrowing = true;
                    if (charState2.textTranslateAnimator == null) {
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                        charState2.textTranslateAnimator = valueAnimatorOfFloat2;
                        valueAnimatorOfFloat2.addUpdateListener(charState2.mTextTranslationUpdater);
                        charState2.textTranslateAnimator.addListener(charState2.textTranslateFinishListener);
                        charState2.textTranslateAnimator.setInterpolator(passwordTextView3.mAppearInterpolator);
                        charState2.textTranslateAnimator.setDuration(160L);
                        charState2.textTranslateAnimator.start();
                    }
                } else {
                    f = 160.0f;
                    z = z5;
                }
                if (z) {
                    PasswordTextView.CharState.cancelAnimator(charState2.widthAnimator);
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(charState2.currentWidthFactor, 1.0f);
                    charState2.widthAnimator = valueAnimatorOfFloat3;
                    valueAnimatorOfFloat3.addUpdateListener(charState2.mWidthUpdater);
                    charState2.widthAnimator.addListener(charState2.widthFinishListener);
                    charState2.widthAnimator.setDuration((long) ((1.0f - charState2.currentWidthFactor) * f));
                    charState2.widthAnimator.start();
                    charState2.widthAnimationIsGrowing = true;
                }
                if (passwordTextView3.mShowPassword) {
                    PasswordTextView.CharState.AnonymousClass10 anonymousClass102 = charState2.dotSwapperRunnable;
                    passwordTextView3.removeCallbacks(anonymousClass102);
                    charState2.isDotSwapPending = false;
                    passwordTextView3.postDelayed(anonymousClass102, 1300L);
                    charState2.isDotSwapPending = true;
                }
                if (length > 1) {
                    PasswordTextView.CharState charState2 = (PasswordTextView.CharState) passwordTextView2.mTextChars.get(length - 2);
                    boolean z6 = charState2.isDotSwapPending;
                    PasswordTextView.CharState.AnonymousClass10 anonymousClass103 = charState2.dotSwapperRunnable;
                    PasswordTextView passwordTextView4 = charState2.this$0;
                    if (z6) {
                        passwordTextView4.removeCallbacks(anonymousClass103);
                        charState2.isDotSwapPending = false;
                        ValueAnimator valueAnimator = charState2.textAnimator;
                        if (valueAnimator != null) {
                            long duration = (valueAnimator.getDuration() - charState2.textAnimator.getCurrentPlayTime()) + 100;
                            passwordTextView4.removeCallbacks(anonymousClass103);
                            charState2.isDotSwapPending = false;
                            passwordTextView4.postDelayed(anonymousClass103, duration);
                            charState2.isDotSwapPending = true;
                        } else {
                            charState2.startTextDisappearAnimation(0L);
                            charState2.startDotAppearAnimation(30L);
                        }
                    }
                }
                PinShapeInput pinShapeInput = passwordTextView2.mPinShapeInput;
                if (pinShapeInput != null) {
                    pinShapeInput.append();
                }
                BasePasswordTextView$UserActivityListener basePasswordTextView$UserActivityListener = passwordTextView2.mUserActivityListener;
                if (basePasswordTextView$UserActivityListener != null) {
                    basePasswordTextView$UserActivityListener.onUserActivity();
                }
                passwordTextView2.sendAccessibilityEventTypeViewTextChanged(((StringBuilder) transformedText).length(), 0, 1, transformedText);
            }
            this.this$0.mPM.userActivity(SystemClock.uptimeMillis(), false);
        }
    }

    public NumPadKey(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        this.mOrientation = configuration.orientation;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setTextEntryKey(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight = this.mDigitText.getMeasuredHeight();
        int measuredHeight2 = this.mKlondikeText.getMeasuredHeight();
        int height = (getHeight() / 2) - ((measuredHeight + measuredHeight2) / 2);
        int width = getWidth() / 2;
        int measuredWidth = width - (this.mDigitText.getMeasuredWidth() / 2);
        int i5 = measuredHeight + height;
        TextView textView = this.mDigitText;
        textView.layout(measuredWidth, height, textView.getMeasuredWidth() + measuredWidth, i5);
        int i6 = (int) (i5 - (measuredHeight2 * 0.35f));
        int measuredWidth2 = width - (this.mKlondikeText.getMeasuredWidth() / 2);
        TextView textView2 = this.mKlondikeText;
        textView2.layout(measuredWidth2, i6, textView2.getMeasuredWidth() + measuredWidth2, measuredHeight2 + i6);
        int i7 = i3 - i;
        int i8 = i4 - i2;
        NumPadAnimator numPadAnimator = this.mAnimator;
        if (numPadAnimator != null) {
            numPadAnimator.onLayout(i7, i8);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        int measuredWidth = getMeasuredWidth();
        if (this.mAnimator == null || this.mOrientation == 2) {
            measuredWidth = (int) (measuredWidth * 0.66f);
        }
        setMeasuredDimension(getMeasuredWidth(), measuredWidth);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        NumPadAnimator numPadAnimator;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            BouncerHapticPlayer bouncerHapticPlayer = this.mBouncerHapticPlayer;
            if (bouncerHapticPlayer != null) {
                MSDLPlayer mSDLPlayer = (MSDLPlayer) bouncerHapticPlayer.msdlPlayer.get();
                MSDLToken mSDLToken = MSDLToken.KEYPRESS_STANDARD;
                MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                mSDLPlayer.playToken(mSDLToken, null);
            } else {
                performHapticFeedback(1, 1);
            }
            NumPadAnimator numPadAnimator2 = this.mAnimator;
            if (numPadAnimator2 != null && this.mAnimationsEnabled) {
                numPadAnimator2.mExpandAnimatorSet.cancel();
                numPadAnimator2.mContractAnimatorSet.cancel();
                numPadAnimator2.mExpandAnimatorSet.start();
            }
        } else if ((actionMasked == 1 || actionMasked == 3) && (numPadAnimator = this.mAnimator) != null && this.mAnimationsEnabled) {
            numPadAnimator.mExpandAnimatorSet.cancel();
            numPadAnimator.mContractAnimatorSet.cancel();
            numPadAnimator.mContractAnimatorSet.start();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.android.keyguard.NumPadAnimationListener
    public final void setProgress(float f) {
        NumPadAnimator numPadAnimator = this.mAnimator;
        if (numPadAnimator != null) {
            numPadAnimator.setProgress(f);
        }
    }

    public final void updateText() {
        int i = this.mDigit;
        if (i >= 0) {
            this.mDigitText.setText(Integer.toString(i));
            setContentDescription(this.mDigitText.getText().toString());
            if (sKlondike == null) {
                sKlondike = getResources().getStringArray(R.array.lockscreen_num_pad_klondike);
            }
            String[] strArr = sKlondike;
            if (strArr != null) {
                int length = strArr.length;
                int i2 = this.mDigit;
                if (length > i2) {
                    String str = strArr[i2];
                    if (str.length() > 0) {
                        this.mKlondikeText.setText(str);
                    } else if (this.mKlondikeText.getVisibility() != 8) {
                        this.mKlondikeText.setVisibility(4);
                    }
                }
            }
        }
    }

    public NumPadKey(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.numPadKeyStyle);
    }

    public NumPadKey(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.layout.keyguard_num_pad_key);
    }

    public NumPadKey(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.mDigit = -1;
        this.mAnimationsEnabled = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mListener = anonymousClass1;
        setFocusable(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.NumPadKey, i, i2);
        try {
            this.mDigit = typedArrayObtainStyledAttributes.getInt(0, this.mDigit);
            this.mTextViewResId = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            typedArrayObtainStyledAttributes.recycle();
            setOnClickListener(anonymousClass1);
            this.mPM = (PowerManager) ((ViewGroup) this).mContext.getSystemService("power");
            ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(i2, (ViewGroup) this, true);
            TextView textView = (TextView) findViewById(R.id.digit_text);
            this.mDigitText = textView;
            textView.setText(Integer.toString(this.mDigit));
            this.mKlondikeText = (TextView) findViewById(R.id.klondike_text);
            updateText();
            Drawable background = getBackground();
            if (background instanceof GradientDrawable) {
                this.mAnimator = new NumPadAnimator(context, background.mutate(), R.style.NumPadKey, textView, null);
            } else {
                this.mAnimator = null;
            }
            textView.setTypeface(Typeface.create("variable-label-small-emphasized", 0));
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
