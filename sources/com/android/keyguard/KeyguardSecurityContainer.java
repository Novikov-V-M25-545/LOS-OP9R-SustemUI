package com.android.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Trace;
import android.provider.Settings;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.util.Log;
import android.util.MathUtils;
import android.util.Property;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.settingslib.Utils;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.classifier.FalsingA11yDelegate;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.shade.DispatchTouchLogger;
import com.android.systemui.shade.DispatchTouchLogger$$ExternalSyntheticLambda0;
import com.android.systemui.shade.TouchLogger;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.policy.BaseUserSwitcherAdapter;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.data.source.UserRecord;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.android.systemui.user.legacyhelper.ui.LegacyUserUiHelper;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.util.settings.GlobalSettingsImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class KeyguardSecurityContainer extends ConstraintLayout {
    static final float MIN_BACK_SCALE = 0.9f;
    public int mActivePointerId;
    public AlertDialog mAlertDialog;
    public final AnonymousClass2 mBackCallback;
    public Executor mBgExecutor;
    public BouncerInteractor mBouncerInteractor;
    public int mCurrentMode;
    public boolean mDisappearAnimRunning;
    public final GestureDetector mDoubleTapDetector;
    public FalsingA11yDelegate mFalsingA11yDelegate;
    public FalsingManager mFalsingManager;
    public GlobalSettings mGlobalSettings;
    public boolean mIsAppearAnimationDelayed;
    public boolean mIsDragging;
    public boolean mIsInteractable;
    public float mLastTouchY;
    public final List mMotionEventListeners;
    KeyguardSecurityViewFlipper mSecurityViewFlipper;
    public final SpringAnimation mSpringAnimation;
    public float mStartTouchY;
    public KeyguardSecurityContainerController.AnonymousClass3 mSwipeListener;
    public boolean mSwipeUpToRetry;
    public boolean mTransparentModeEnabled;
    public UserSwitcherController mUserSwitcherController;
    public final VelocityTracker mVelocityTracker;
    public final ViewConfiguration mViewConfiguration;
    public KeyguardViewMediator.AnonymousClass5 mViewMediatorCallback;
    public ViewMode mViewMode;
    public int mWidth;
    public final AnonymousClass1 mWindowInsetsAnimationCallback;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum BouncerUiEvent implements UiEventLogger.UiEventEnum {
        UNKNOWN(0),
        BOUNCER_DISMISS_EXTENDED_ACCESS(413),
        BOUNCER_DISMISS_BIOMETRIC(414),
        BOUNCER_DISMISS_NONE_SECURITY(415),
        BOUNCER_DISMISS_PASSWORD(416),
        BOUNCER_DISMISS_SIM(417),
        BOUNCER_PASSWORD_SUCCESS(418),
        BOUNCER_PASSWORD_FAILURE(419);

        private final int mId;

        BouncerUiEvent(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultViewMode implements ViewMode {
        public KeyguardSecurityContainer mView;
        public KeyguardSecurityViewFlipper mViewFlipper;

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void init(KeyguardSecurityContainer keyguardSecurityContainer, GlobalSettings globalSettings, KeyguardSecurityViewFlipper keyguardSecurityViewFlipper, FalsingManager falsingManager, UserSwitcherController userSwitcherController, FalsingA11yDelegate falsingA11yDelegate, BouncerInteractor bouncerInteractor) {
            this.mView = keyguardSecurityContainer;
            this.mViewFlipper = keyguardSecurityViewFlipper;
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.connect(this.mViewFlipper.getId(), 6, 0, 6);
            constraintSet.connect(this.mViewFlipper.getId(), 7, 0, 7);
            constraintSet.connect(this.mViewFlipper.getId(), 4, 0, 4);
            constraintSet.connect(this.mViewFlipper.getId(), 3, 0, 3);
            constraintSet.constrainHeight(this.mViewFlipper.getId(), 0);
            constraintSet.constrainWidth(this.mViewFlipper.getId(), 0);
            constraintSet.applyTo(this.mView);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void onDestroy() {
            if (this.mView == null) {
                return;
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.mView);
            constraintSet.clear(this.mViewFlipper.getId());
            constraintSet.applyTo(this.mView);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DoubleTapListener extends GestureDetector.SimpleOnGestureListener {
        public DoubleTapListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            return KeyguardSecurityContainer.this.handleDoubleTap(motionEvent);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OneHandedViewMode extends SidedSecurityMode {
        public KeyguardSecurityContainer mView;
        public KeyguardSecurityViewFlipper mViewFlipper;

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void init(KeyguardSecurityContainer keyguardSecurityContainer, GlobalSettings globalSettings, KeyguardSecurityViewFlipper keyguardSecurityViewFlipper, FalsingManager falsingManager, UserSwitcherController userSwitcherController, FalsingA11yDelegate falsingA11yDelegate, BouncerInteractor bouncerInteractor) {
            super.mView = keyguardSecurityContainer;
            this.mGlobalSettings = globalSettings;
            this.mDefaultSideSetting = 0;
            this.mView = keyguardSecurityContainer;
            this.mViewFlipper = keyguardSecurityViewFlipper;
            updateSecurityViewLocation(isLeftAligned(), false);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void onDestroy() {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.mView);
            constraintSet.clear(this.mViewFlipper.getId());
            constraintSet.applyTo(this.mView);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void updatePositionByTouchX(float f) {
            boolean z = f <= ((float) this.mView.getWidth()) / 2.0f ? 1 : 0;
            GlobalSettings globalSettings = this.mGlobalSettings;
            globalSettings.getClass();
            Settings.Global.putString(((GlobalSettingsImpl) globalSettings).mContentResolver, "one_handed_keyguard_side", String.valueOf(!z));
            updateSecurityViewLocation(z, false);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void updateSecurityViewLocation() {
            updateSecurityViewLocation(isLeftAligned(), false);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.SidedSecurityMode
        public final void updateSecurityViewLocation(boolean z, boolean z2) {
            if (z2) {
                TransitionManager.beginDelayedTransition(this.mView, new KeyguardSecurityViewTransition());
            }
            ConstraintSet constraintSet = new ConstraintSet();
            if (z) {
                constraintSet.connect(this.mViewFlipper.getId(), 1, 0, 1);
            } else {
                constraintSet.connect(this.mViewFlipper.getId(), 2, 0, 2);
            }
            constraintSet.connect(this.mViewFlipper.getId(), 3, 0, 3);
            constraintSet.connect(this.mViewFlipper.getId(), 4, 0, 4);
            constraintSet.constrainPercentWidth(this.mViewFlipper.getId(), 0.5f);
            constraintSet.applyTo(this.mView);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class SidedSecurityMode implements ViewMode {
        public int mDefaultSideSetting;
        public GlobalSettings mGlobalSettings;
        public KeyguardSecurityContainer mView;

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void handleDoubleTap(MotionEvent motionEvent) {
            boolean zIsLeftAligned = isLeftAligned();
            if (isTouchOnTheOtherSideOfSecurity(motionEvent, zIsLeftAligned)) {
                boolean z = !zIsLeftAligned;
                GlobalSettings globalSettings = this.mGlobalSettings;
                globalSettings.getClass();
                Settings.Global.putString(((GlobalSettingsImpl) globalSettings).mContentResolver, "one_handed_keyguard_side", String.valueOf(zIsLeftAligned ? 1 : 0));
                SysUiStatsLog.write(63, !zIsLeftAligned ? 5 : 6);
                updateSecurityViewLocation(z, true);
            }
        }

        public final boolean isLeftAligned() {
            return this.mGlobalSettings.getInt(this.mDefaultSideSetting, "one_handed_keyguard_side") == 0;
        }

        public final boolean isTouchOnTheOtherSideOfSecurity(MotionEvent motionEvent, boolean z) {
            float x = motionEvent.getX();
            if (!z || x <= this.mView.getWidth() / 2.0f) {
                return !z && x < ((float) this.mView.getWidth()) / 2.0f;
            }
            return true;
        }

        public abstract void updateSecurityViewLocation(boolean z, boolean z2);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserSwitcherViewMode extends SidedSecurityMode {
        public Executor mBgExecutor;
        public FalsingA11yDelegate mFalsingA11yDelegate;
        public FalsingManager mFalsingManager;
        public KeyguardUserSwitcherPopupMenu mPopup;
        public Resources mResources;
        public KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2 mUserSwitchCallback;
        public TextView mUserSwitcher;
        public KeyguardSecurityContainerController$$ExternalSyntheticLambda3 mUserSwitcherCallback;
        public UserSwitcherController mUserSwitcherController;
        public ViewGroup mUserSwitcherViewGroup;
        public KeyguardSecurityContainer mView;
        public KeyguardSecurityViewFlipper mViewFlipper;

        public final void inflateUserSwitcher() {
            LayoutInflater.from(this.mView.getContext()).inflate(R.layout.keyguard_bouncer_user_switcher, (ViewGroup) this.mView, true);
            this.mUserSwitcherViewGroup = (ViewGroup) this.mView.findViewById(R.id.keyguard_bouncer_user_switcher);
            TextView textView = (TextView) this.mView.findViewById(R.id.user_switcher_header);
            this.mUserSwitcher = textView;
            textView.setTypeface(Typeface.create("variable-label-medium", 0));
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void init(KeyguardSecurityContainer keyguardSecurityContainer, GlobalSettings globalSettings, KeyguardSecurityViewFlipper keyguardSecurityViewFlipper, FalsingManager falsingManager, UserSwitcherController userSwitcherController, FalsingA11yDelegate falsingA11yDelegate, BouncerInteractor bouncerInteractor) {
            super.mView = keyguardSecurityContainer;
            this.mGlobalSettings = globalSettings;
            this.mDefaultSideSetting = 1;
            this.mView = keyguardSecurityContainer;
            this.mViewFlipper = keyguardSecurityViewFlipper;
            this.mFalsingManager = falsingManager;
            this.mUserSwitcherController = userSwitcherController;
            this.mResources = keyguardSecurityContainer.getContext().getResources();
            this.mFalsingA11yDelegate = falsingA11yDelegate;
            if (this.mUserSwitcherViewGroup == null) {
                inflateUserSwitcher();
                setupUserSwitcher();
                this.mUserSwitcherController.addUserSwitchCallback(this.mUserSwitchCallback);
            }
            updateSecurityViewLocation();
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void onDensityOrFontScaleChanged() {
            this.mView.removeView(this.mUserSwitcherViewGroup);
            this.mView.removeView(this.mUserSwitcher);
            inflateUserSwitcher();
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void onDestroy() {
            UserSwitcherController userSwitcherController = this.mUserSwitcherController;
            UserSwitcherInteractor.UserCallback userCallback = (UserSwitcherInteractor.UserCallback) userSwitcherController.callbackCompatMap.remove(this.mUserSwitchCallback);
            if (userCallback != null) {
                userSwitcherController.getMUserSwitcherInteractor().removeCallback(userCallback);
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.mView);
            constraintSet.clear(this.mUserSwitcherViewGroup.getId());
            constraintSet.clear(this.mViewFlipper.getId());
            constraintSet.applyTo(this.mView);
            this.mView.removeView(this.mUserSwitcherViewGroup);
            this.mView.removeView(this.mUserSwitcher);
            this.mUserSwitcher = null;
            this.mUserSwitcherViewGroup = null;
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void reloadColors() {
            TextView textView = (TextView) this.mView.findViewById(R.id.user_switcher_header);
            if (textView != null) {
                textView.setTextColor(Utils.getColorAttrDefaultColor(android.R.attr.textColorPrimary, 0, this.mView.getContext()));
                textView.setBackground(this.mView.getContext().getDrawable(R.drawable.bouncer_user_switcher_header_bg));
                ((LayerDrawable) textView.getBackground().mutate()).findDrawableByLayerId(R.id.user_switcher_key_down).setTintList(Utils.getColorAttr(android.R.attr.textColorPrimary, this.mView.getContext()));
            }
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void reset() {
            KeyguardUserSwitcherPopupMenu keyguardUserSwitcherPopupMenu = this.mPopup;
            if (keyguardUserSwitcherPopupMenu != null) {
                keyguardUserSwitcherPopupMenu.dismiss();
                this.mPopup = null;
            }
            setupUserSwitcher();
        }

        /* JADX WARN: Type inference failed for: r2v11, types: [com.android.keyguard.KeyguardSecurityContainer$UserSwitcherViewMode$2] */
        public final void setupUserSwitcher() {
            final UserRecord userRecord = (UserRecord) this.mUserSwitcherController.getMUserSwitcherInteractor().selectedUserRecord.$$delegate_0.getValue();
            if (userRecord == null) {
                Log.e("KeyguardSecurityView", "Current user in user switcher is null.");
                return;
            }
            if (this.mUserSwitcher == null) {
                Log.w("KeyguardSecurityView", "User switcher is not inflated, cannot setupUserSwitcher");
                return;
            }
            UserSwitcherController userSwitcherController = this.mUserSwitcherController;
            UserRecord userRecord2 = (UserRecord) userSwitcherController.getMUserSwitcherInteractor().selectedUserRecord.$$delegate_0.getValue();
            String userRecordName = userRecord2 != null ? LegacyUserUiHelper.getUserRecordName(userSwitcherController.applicationContext, userRecord2, userSwitcherController.getMUserSwitcherInteractor().isGuestUserAutoCreated, userSwitcherController.getMUserSwitcherInteractor().isGuestUserResetting) : null;
            int i = userRecord.info.id;
            KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0();
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            Executor executor = this.mBgExecutor;
            KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6();
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6.f$0 = this;
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6.f$1 = i;
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6.f$2 = keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            executor.execute(keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda6);
            this.mUserSwitcher.setText(userRecordName);
            KeyguardUserSwitcherAnchor keyguardUserSwitcherAnchor = (KeyguardUserSwitcherAnchor) this.mView.findViewById(R.id.user_switcher_anchor);
            keyguardUserSwitcherAnchor.setAccessibilityDelegate(this.mFalsingA11yDelegate);
            ?? r2 = new BaseUserSwitcherAdapter(this.mUserSwitcherController) { // from class: com.android.keyguard.KeyguardSecurityContainer.UserSwitcherViewMode.2
                @Override // android.widget.Adapter
                public final View getView(int i2, View view, ViewGroup viewGroup) {
                    Drawable drawable;
                    Drawable layerDrawable;
                    UserRecord userRecord3 = (UserRecord) ((ArrayList) getUsers()).get(i2);
                    FrameLayout frameLayout = (FrameLayout) view;
                    if (frameLayout == null) {
                        frameLayout = (FrameLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.keyguard_bouncer_user_switcher_item, viewGroup, false);
                    }
                    TextView textView = (TextView) frameLayout.getChildAt(0);
                    String userRecordName2 = LegacyUserUiHelper.getUserRecordName(viewGroup.getContext(), userRecord3, this.controller.getMUserSwitcherInteractor().isGuestUserAutoCreated, this.controller.getMUserSwitcherInteractor().isGuestUserResetting);
                    boolean z = userRecord3.isSwitchToEnabled;
                    textView.setText(userRecordName2);
                    if (userRecord3.picture != null) {
                        layerDrawable = new BitmapDrawable(userRecord3.picture);
                    } else {
                        Context context = frameLayout.getContext();
                        if (userRecord3.isCurrent && userRecord3.isGuest) {
                            drawable = context.getDrawable(R.drawable.ic_avatar_guest_user);
                        } else {
                            drawable = context.getDrawable(LegacyUserUiHelper.getUserSwitcherActionIconResourceId(userRecord3.isAddUser, userRecord3.isGuest, userRecord3.isAddSupervisedUser, userRecord3.isSignOut, false, userRecord3.isManageUsers));
                            if (drawable == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                        }
                        drawable.setTint(z ? Utils.getColorAttrDefaultColor(android.R.^attr-private.colorAccentPrimaryVariant, 0, context) : context.getResources().getColor(R.color.kg_user_switcher_restricted_avatar_icon_color, context.getTheme()));
                        Drawable drawable2 = context.getDrawable(R.drawable.user_avatar_bg);
                        drawable2.setTintBlendMode(BlendMode.DST);
                        drawable2.setTint(Utils.getColorAttrDefaultColor(android.R.^attr-private.colorSurfaceVariant, 0, context));
                        layerDrawable = new LayerDrawable(new Drawable[]{drawable2, drawable});
                    }
                    int dimensionPixelSize = frameLayout.getResources().getDimensionPixelSize(R.dimen.bouncer_user_switcher_item_icon_size);
                    int dimensionPixelSize2 = frameLayout.getResources().getDimensionPixelSize(R.dimen.bouncer_user_switcher_item_icon_padding);
                    layerDrawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                    textView.setCompoundDrawablePadding(dimensionPixelSize2);
                    textView.setCompoundDrawablesRelative(layerDrawable, null, null, null);
                    if (userRecord3 == userRecord) {
                        textView.setBackground(frameLayout.getContext().getDrawable(R.drawable.bouncer_user_switcher_item_selected_bg));
                    } else {
                        textView.setBackground(null);
                    }
                    textView.setSelected(userRecord3 == userRecord);
                    frameLayout.setEnabled(z);
                    frameLayout.setAlpha(frameLayout.isEnabled() ? 1.0f : 0.38f);
                    return frameLayout;
                }
            };
            KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1();
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1.f$0 = this;
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1.f$1 = keyguardUserSwitcherAnchor;
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1.f$2 = r2;
            VarHandle.storeStoreFence();
            keyguardUserSwitcherAnchor.setOnClickListener(keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda1);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void startAppearAnimation(KeyguardSecurityModel.SecurityMode securityMode) {
            ViewGroup viewGroup;
            if (securityMode == KeyguardSecurityModel.SecurityMode.Password || (viewGroup = this.mUserSwitcherViewGroup) == null) {
                return;
            }
            viewGroup.setAlpha(0.0f);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            int dimensionPixelSize = this.mView.getResources().getDimensionPixelSize(R.dimen.pin_view_trans_y_entry);
            valueAnimatorOfFloat.setInterpolator(Interpolators.STANDARD_DECELERATE);
            valueAnimatorOfFloat.setDuration(650L);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.keyguard.KeyguardSecurityContainer.UserSwitcherViewMode.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ViewGroup viewGroup2 = UserSwitcherViewMode.this.mUserSwitcherViewGroup;
                    if (viewGroup2 != null) {
                        viewGroup2.setAlpha(1.0f);
                        UserSwitcherViewMode.this.mUserSwitcherViewGroup.setTranslationY(0.0f);
                    }
                }
            });
            KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4();
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4.f$0 = this;
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4.f$1 = dimensionPixelSize;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda4);
            valueAnimatorOfFloat.start();
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void startDisappearAnimation(KeyguardSecurityModel.SecurityMode securityMode) {
            if (securityMode == KeyguardSecurityModel.SecurityMode.Password) {
                return;
            }
            int dimensionPixelSize = this.mResources.getDimensionPixelSize(R.dimen.disappear_y_translation);
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mViewFlipper, (Property<KeyguardSecurityViewFlipper, Float>) View.TRANSLATION_Y, dimensionPixelSize);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.mUserSwitcherViewGroup, (Property<ViewGroup, Float>) View.ALPHA, 0.0f);
            animatorSet.setInterpolator(Interpolators.STANDARD_ACCELERATE);
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            animatorSet.start();
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.ViewMode
        public final void updateSecurityViewLocation() {
            updateSecurityViewLocation(isLeftAligned(), false);
        }

        @Override // com.android.keyguard.KeyguardSecurityContainer.SidedSecurityMode
        public final void updateSecurityViewLocation(boolean z, boolean z2) {
            if (z2) {
                TransitionManager.beginDelayedTransition(this.mView, new KeyguardSecurityViewTransition());
            }
            int dimensionPixelSize = this.mResources.getDimensionPixelSize(R.dimen.bouncer_user_switcher_y_trans);
            int dimensionPixelSize2 = this.mResources.getDimensionPixelSize(R.dimen.bouncer_user_switcher_view_mode_view_flipper_bottom_margin);
            int dimensionPixelSize3 = this.mResources.getDimensionPixelSize(R.dimen.bouncer_user_switcher_view_mode_user_switcher_bottom_margin);
            if (this.mResources.getConfiguration().orientation == 1) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.connect(this.mUserSwitcherViewGroup.getId(), 3, 0, 3, dimensionPixelSize);
                constraintSet.connect(this.mUserSwitcherViewGroup.getId(), 4, this.mViewFlipper.getId(), 3, dimensionPixelSize3);
                constraintSet.connect(this.mViewFlipper.getId(), 3, this.mUserSwitcherViewGroup.getId(), 4);
                constraintSet.connect(this.mViewFlipper.getId(), 4, 0, 4, dimensionPixelSize2);
                constraintSet.centerHorizontally(this.mViewFlipper.getId(), 0);
                constraintSet.centerHorizontally(this.mUserSwitcherViewGroup.getId(), 0);
                constraintSet.setVerticalChainStyle(this.mViewFlipper.getId(), 0);
                constraintSet.setVerticalChainStyle(this.mUserSwitcherViewGroup.getId(), 0);
                constraintSet.constrainHeight(this.mUserSwitcherViewGroup.getId(), -2);
                constraintSet.constrainWidth(this.mUserSwitcherViewGroup.getId(), -2);
                constraintSet.constrainHeight(this.mViewFlipper.getId(), 0);
                constraintSet.applyTo(this.mView);
                return;
            }
            int id = z ? this.mViewFlipper.getId() : this.mUserSwitcherViewGroup.getId();
            int id2 = z ? this.mUserSwitcherViewGroup.getId() : this.mViewFlipper.getId();
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.connect(id, 6, 0, 6);
            constraintSet2.connect(id, 7, id2, 6);
            constraintSet2.connect(id2, 6, id, 7);
            constraintSet2.connect(id2, 7, 0, 7);
            constraintSet2.connect(this.mUserSwitcherViewGroup.getId(), 3, 0, 3);
            constraintSet2.connect(this.mUserSwitcherViewGroup.getId(), 4, 0, 4);
            constraintSet2.connect(this.mViewFlipper.getId(), 3, 0, 3);
            constraintSet2.connect(this.mViewFlipper.getId(), 4, 0, 4);
            constraintSet2.setHorizontalChainStyle(this.mUserSwitcherViewGroup.getId(), 0);
            constraintSet2.setHorizontalChainStyle(this.mViewFlipper.getId(), 0);
            constraintSet2.constrainHeight(this.mUserSwitcherViewGroup.getId(), 0);
            constraintSet2.constrainWidth(this.mUserSwitcherViewGroup.getId(), 0);
            constraintSet2.constrainWidth(this.mViewFlipper.getId(), 0);
            constraintSet2.constrainHeight(this.mViewFlipper.getId(), 0);
            constraintSet2.applyTo(this.mView);
        }
    }

    public KeyguardSecurityContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static String modeToString(int i) {
        if (i == -1) {
            return "Uninitialized";
        }
        if (i == 0) {
            return "Default";
        }
        if (i == 1) {
            return "OneHanded";
        }
        if (i == 2) {
            return "UserSwitcher";
        }
        throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "mode: ", " not supported"));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        KeyguardViewMediator.AnonymousClass5 anonymousClass5 = this.mViewMediatorCallback;
        if (anonymousClass5 != null) {
            Trace.beginSection("KeyguardViewMediator.mViewMediatorCallback#keyguardDoneDrawing");
            anonymousClass5.this$0.mHandler.sendEmptyMessage(8);
            Trace.endSection();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        DispatchTouchLogger dispatchTouchLogger = TouchLogger.touchLogger;
        if (dispatchTouchLogger != null) {
            LogBuffer logBuffer = dispatchTouchLogger.buffer;
            LogLevel logLevel = LogLevel.DEBUG;
            DispatchTouchLogger$$ExternalSyntheticLambda0 dispatchTouchLogger$$ExternalSyntheticLambda0 = new DispatchTouchLogger$$ExternalSyntheticLambda0();
            dispatchTouchLogger$$ExternalSyntheticLambda0.f$0 = dispatchTouchLogger;
            VarHandle.storeStoreFence();
            LogMessage logMessageObtain = logBuffer.obtain("systemui.shade.touch", logLevel, dispatchTouchLogger$$ExternalSyntheticLambda0, null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = "KeyguardSecurityView";
            logMessageImpl.int1 = motionEvent.getAction();
            logMessageImpl.long1 = motionEvent.getDownTime();
            logMessageImpl.bool1 = zDispatchTouchEvent;
            logBuffer.commit(logMessageObtain);
        }
        return zDispatchTouchEvent;
    }

    public boolean handleDoubleTap(MotionEvent motionEvent) {
        if (this.mIsDragging) {
            return false;
        }
        this.mViewMode.handleDoubleTap(motionEvent);
        return true;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        int iMax = Integer.max(windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).bottom, windowInsets.getInsets(WindowInsets.Type.ime()).bottom);
        int iMax2 = Integer.max(iMax, getContext().getResources().getDimensionPixelSize(R.dimen.keyguard_security_view_bottom_margin));
        if (!this.mDisappearAnimRunning) {
            setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), iMax2);
        }
        return windowInsets.inset(0, 0, 0, iMax);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mViewMode.updateSecurityViewLocation();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        GlobalSettings globalSettings;
        FalsingManager falsingManager;
        UserSwitcherController userSwitcherController;
        super.onFinishInflate();
        KeyguardSecurityViewFlipper keyguardSecurityViewFlipper = (KeyguardSecurityViewFlipper) findViewById(R.id.view_flipper);
        this.mSecurityViewFlipper = keyguardSecurityViewFlipper;
        if (keyguardSecurityViewFlipper == null || (globalSettings = this.mGlobalSettings) == null || (falsingManager = this.mFalsingManager) == null || (userSwitcherController = this.mUserSwitcherController) == null) {
            return;
        }
        this.mViewMode.init(this, globalSettings, keyguardSecurityViewFlipper, falsingManager, userSwitcherController, this.mFalsingA11yDelegate, this.mBouncerInteractor);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if (r3 != 3) goto L37;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.mIsInteractable
            r1 = 1
            if (r0 != 0) goto L6
            goto L3a
        L6:
            java.util.List r0 = r5.mMotionEventListeners
            java.util.stream.Stream r0 = r0.stream()
            com.android.keyguard.KeyguardSecurityContainer$$ExternalSyntheticLambda0 r2 = new com.android.keyguard.KeyguardSecurityContainer$$ExternalSyntheticLambda0
            r2.<init>(r1)
            r2.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            boolean r0 = r0.anyMatch(r2)
            r2 = 0
            if (r0 != 0) goto L26
            boolean r0 = super.onInterceptTouchEvent(r6)
            if (r0 == 0) goto L24
            goto L26
        L24:
            r0 = r2
            goto L27
        L26:
            r0 = r1
        L27:
            int r3 = r6.getActionMasked()
            if (r3 == 0) goto L7a
            if (r3 == r1) goto L77
            r4 = 2
            if (r3 == r4) goto L36
            r6 = 3
            if (r3 == r6) goto L77
            goto L76
        L36:
            boolean r3 = r5.mIsDragging
            if (r3 == 0) goto L3b
        L3a:
            return r1
        L3b:
            boolean r3 = r5.mSwipeUpToRetry
            if (r3 != 0) goto L40
            goto L54
        L40:
            com.android.keyguard.KeyguardSecurityViewFlipper r3 = r5.mSecurityViewFlipper
            com.android.keyguard.KeyguardInputView r3 = r3.getSecurityView()
            if (r3 == 0) goto L55
            com.android.keyguard.KeyguardSecurityViewFlipper r3 = r5.mSecurityViewFlipper
            com.android.keyguard.KeyguardInputView r3 = r3.getSecurityView()
            boolean r3 = r3.disallowInterceptTouch(r6)
            if (r3 == 0) goto L55
        L54:
            return r2
        L55:
            int r2 = r5.mActivePointerId
            int r2 = r6.findPointerIndex(r2)
            android.view.ViewConfiguration r3 = r5.mViewConfiguration
            int r3 = r3.getScaledTouchSlop()
            float r3 = (float) r3
            r4 = 1082130432(0x40800000, float:4.0)
            float r3 = r3 * r4
            r4 = -1
            if (r2 == r4) goto L76
            float r4 = r5.mStartTouchY
            float r6 = r6.getY(r2)
            float r4 = r4 - r6
            int r6 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r6 <= 0) goto L76
            r5.mIsDragging = r1
            return r1
        L76:
            return r0
        L77:
            r5.mIsDragging = r2
            return r0
        L7a:
            int r1 = r6.getActionIndex()
            float r2 = r6.getY(r1)
            r5.mStartTouchY = r2
            int r6 = r6.getPointerId(r1)
            r5.mActivePointerId = r6
            android.view.VelocityTracker r5 = r5.mVelocityTracker
            r5.clear()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardSecurityContainer.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        if (!z || this.mWidth == i5) {
            return;
        }
        this.mWidth = i5;
        this.mViewMode.updateSecurityViewLocation();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardSecurityContainer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void reloadBackgroundColor() {
        if (this.mTransparentModeEnabled) {
            setBackgroundColor(0);
        } else {
            setBackgroundColor(((ViewGroup) this).mContext.getColor(R.color.bouncer_fallback_bg));
        }
        invalidate();
    }

    public final void showAlmostAtWipeDialog(int i, int i2, int i3) {
        String string;
        if (i3 == 1) {
            string = ((ViewGroup) this).mContext.getString(R.string.kg_failed_attempts_almost_at_wipe, Integer.valueOf(i), Integer.valueOf(i2));
        } else if (i3 != 2) {
            string = i3 != 3 ? null : ((ViewGroup) this).mContext.getString(R.string.kg_failed_attempts_almost_at_erase_user, Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            DevicePolicyResourcesManager resources = ((DevicePolicyManager) ((ViewGroup) this).mContext.getSystemService(DevicePolicyManager.class)).getResources();
            KeyguardSecurityContainer$$ExternalSyntheticLambda2 keyguardSecurityContainer$$ExternalSyntheticLambda2 = new KeyguardSecurityContainer$$ExternalSyntheticLambda2();
            keyguardSecurityContainer$$ExternalSyntheticLambda2.f$0 = this;
            keyguardSecurityContainer$$ExternalSyntheticLambda2.f$1 = i;
            keyguardSecurityContainer$$ExternalSyntheticLambda2.f$2 = i2;
            VarHandle.storeStoreFence();
            string = resources.getString("SystemUi.KEYGUARD_DIALOG_FAILED_ATTEMPTS_ALMOST_ERASING_PROFILE", keyguardSecurityContainer$$ExternalSyntheticLambda2, Integer.valueOf(i), Integer.valueOf(i2));
        }
        showDialog(string);
    }

    public final void showDialog(String str) {
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        AlertDialog alertDialogCreate = new AlertDialog.Builder(((ViewGroup) this).mContext).setTitle((CharSequence) null).setMessage(str).setCancelable(false).setNeutralButton(R.string.ok, (DialogInterface.OnClickListener) null).create();
        this.mAlertDialog = alertDialogCreate;
        if (!(((ViewGroup) this).mContext instanceof Activity)) {
            alertDialogCreate.getWindow().setType(2009);
        }
        this.mAlertDialog.show();
    }

    public final void showWipeDialog(int i, int i2) {
        String string;
        if (i2 == 1) {
            string = ((ViewGroup) this).mContext.getString(R.string.kg_failed_attempts_now_wiping, Integer.valueOf(i));
        } else if (i2 != 2) {
            string = i2 != 3 ? null : ((ViewGroup) this).mContext.getString(R.string.kg_failed_attempts_now_erasing_user, Integer.valueOf(i));
        } else {
            DevicePolicyResourcesManager resources = ((DevicePolicyManager) ((ViewGroup) this).mContext.getSystemService(DevicePolicyManager.class)).getResources();
            KeyguardSecurityContainer$$ExternalSyntheticLambda3 keyguardSecurityContainer$$ExternalSyntheticLambda3 = new KeyguardSecurityContainer$$ExternalSyntheticLambda3();
            keyguardSecurityContainer$$ExternalSyntheticLambda3.f$0 = this;
            keyguardSecurityContainer$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            string = resources.getString("SystemUi.KEYGUARD_DIALOG_FAILED_ATTEMPTS_ERASING_PROFILE", keyguardSecurityContainer$$ExternalSyntheticLambda3, Integer.valueOf(i));
        }
        showDialog(string);
    }

    public final void updateChildren(float f, int i) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(i);
            childAt.setAlpha(f);
        }
    }

    public KeyguardSecurityContainer(Context context) {
        this(context, null, 0);
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [com.android.keyguard.KeyguardSecurityContainer$1] */
    public KeyguardSecurityContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTransparentModeEnabled = false;
        this.mVelocityTracker = VelocityTracker.obtain();
        this.mMotionEventListeners = new ArrayList();
        this.mLastTouchY = -1.0f;
        this.mActivePointerId = -1;
        this.mStartTouchY = -1.0f;
        this.mViewMode = new DefaultViewMode();
        this.mCurrentMode = -1;
        this.mWidth = -1;
        this.mWindowInsetsAnimationCallback = new WindowInsetsAnimation.Callback() { // from class: com.android.keyguard.KeyguardSecurityContainer.1
            public final Rect mInitialBounds = new Rect();
            public final Rect mFinalBounds = new Rect();

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                if (KeyguardSecurityContainer.this.mDisappearAnimRunning) {
                    InteractionJankMonitor.getInstance().end(20);
                    KeyguardSecurityContainer.this.setAlpha(0.0f);
                } else {
                    InteractionJankMonitor.getInstance().end(17);
                }
                KeyguardSecurityContainer.this.updateChildren(1.0f, 0);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                KeyguardSecurityContainer.this.mSecurityViewFlipper.getBoundsOnScreen(this.mInitialBounds);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
                boolean z = KeyguardSecurityContainer.this.mDisappearAnimRunning;
                float f = z ? -(this.mFinalBounds.bottom - this.mInitialBounds.bottom) : this.mInitialBounds.bottom - this.mFinalBounds.bottom;
                float f2 = z ? -((this.mFinalBounds.bottom - this.mInitialBounds.bottom) * 0.75f) : 0.0f;
                Iterator it = list.iterator();
                int iLerp = 0;
                float interpolatedFraction = 1.0f;
                while (it.hasNext()) {
                    WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) it.next();
                    if ((windowInsetsAnimation.getTypeMask() & WindowInsets.Type.ime()) != 0) {
                        interpolatedFraction = windowInsetsAnimation.getInterpolatedFraction();
                        iLerp += (int) MathUtils.lerp(f, f2, interpolatedFraction);
                    }
                }
                KeyguardSecurityContainer keyguardSecurityContainer = KeyguardSecurityContainer.this;
                KeyguardSecurityContainer.this.updateChildren(keyguardSecurityContainer.mDisappearAnimRunning ? 1.0f - interpolatedFraction : Math.max(interpolatedFraction, keyguardSecurityContainer.getAlpha()), iLerp);
                return windowInsets;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                KeyguardSecurityContainer keyguardSecurityContainer = KeyguardSecurityContainer.this;
                if (keyguardSecurityContainer.mDisappearAnimRunning) {
                    KeyguardInputView securityView = keyguardSecurityContainer.mSecurityViewFlipper.getSecurityView();
                    if (securityView != null) {
                        InteractionJankMonitor.getInstance().begin(securityView, 20);
                    }
                } else {
                    KeyguardInputView securityView2 = keyguardSecurityContainer.mSecurityViewFlipper.getSecurityView();
                    if (securityView2 != null) {
                        InteractionJankMonitor.getInstance().begin(securityView2, 17);
                    }
                }
                KeyguardSecurityContainer.this.mSecurityViewFlipper.getBoundsOnScreen(this.mFinalBounds);
                return bounds;
            }
        };
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBackCallback = anonymousClass2;
        this.mSpringAnimation = new SpringAnimation(this, DynamicAnimation.TRANSLATION_Y);
        this.mViewConfiguration = ViewConfiguration.get(context);
        this.mDoubleTapDetector = new GestureDetector(context, new DoubleTapListener());
        setPadding(getPaddingLeft(), getResources().getDimensionPixelSize(R.dimen.keyguard_security_container_padding_top) + getPaddingTop(), getPaddingRight(), getPaddingBottom());
        reloadBackgroundColor();
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSecurityContainer$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements OnBackAnimationCallback {
        public /* synthetic */ KeyguardSecurityContainer this$0;

        @Override // android.window.OnBackAnimationCallback
        public final void onBackCancelled() {
            KeyguardSecurityContainer keyguardSecurityContainer = this.this$0;
            keyguardSecurityContainer.setScaleX(1.0f);
            keyguardSecurityContainer.setScaleY(1.0f);
        }

        @Override // android.window.OnBackAnimationCallback
        public final void onBackProgressed(BackEvent backEvent) {
            float progress = ((1.0f - backEvent.getProgress()) * 0.100000024f) + 0.9f;
            KeyguardSecurityContainer keyguardSecurityContainer = this.this$0;
            float f = KeyguardSecurityContainer.MIN_BACK_SCALE;
            keyguardSecurityContainer.setScaleX(progress);
            keyguardSecurityContainer.setScaleY(progress);
        }

        @Override // android.window.OnBackInvokedCallback
        public final void onBackInvoked() {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ViewMode {
        void init(KeyguardSecurityContainer keyguardSecurityContainer, GlobalSettings globalSettings, KeyguardSecurityViewFlipper keyguardSecurityViewFlipper, FalsingManager falsingManager, UserSwitcherController userSwitcherController, FalsingA11yDelegate falsingA11yDelegate, BouncerInteractor bouncerInteractor);

        void onDestroy();

        default void handleDoubleTap(MotionEvent motionEvent) {
        }

        default void onDensityOrFontScaleChanged() {
        }

        default void reloadColors() {
        }

        default void reset() {
        }

        default void startAppearAnimation(KeyguardSecurityModel.SecurityMode securityMode) {
        }

        default void startDisappearAnimation(KeyguardSecurityModel.SecurityMode securityMode) {
        }

        default void updatePositionByTouchX(float f) {
        }

        default void updateSecurityViewLocation() {
        }
    }
}
