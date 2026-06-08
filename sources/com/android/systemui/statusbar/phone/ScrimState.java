package com.android.systemui.statusbar.phone;

import android.graphics.Color;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.dock.DockManager;
import com.android.systemui.scrim.ScrimView;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ScrimState {
    public static final /* synthetic */ ScrimState[] $VALUES;
    public static final ScrimState AOD;
    public static final ScrimState BOUNCER;
    public static final ScrimState BOUNCER_SCRIMMED;
    public static final ScrimState BRIGHTNESS_MIRROR;
    public static final ScrimState DREAMING;
    public static final ScrimState GLANCEABLE_HUB;
    public static final ScrimState GLANCEABLE_HUB_OVER_DREAM;
    public static final ScrimState KEYGUARD;
    public static final ScrimState OFF;
    public static final ScrimState PULSING;
    public static final ScrimState SHADE_LOCKED;
    public static final ScrimState UNINITIALIZED;
    public static final ScrimState UNLOCKED;
    float mAodFrontScrimAlpha;
    int mBackgroundColor;
    float mBehindAlpha;
    boolean mClipQsScrim;
    float mDefaultScrimAlpha;
    boolean mDisplayRequiresBlanking;
    DockManager mDockManager;
    DozeParameters mDozeParameters;
    float mFrontAlpha;
    boolean mKeyguardFadingAway;
    long mKeyguardFadingAwayDuration;
    float mNotifAlpha;
    boolean mOccludeAnimationPlaying;
    ScrimView mScrimBehind;
    float mScrimBehindAlphaKeyguard;
    ScrimView mScrimInFront;
    boolean mWakeLockScreenSensorActive;
    boolean mBlankScreen = false;
    long mAnimationDuration = 220;
    int mFrontTint = 0;
    int mBehindTint = 0;
    int mNotifTint = 0;
    int mBouncerSurfaceColor = 0;
    int mShadePanelColor = 0;
    int mNotificationScrimColor = 0;
    boolean mAnimateChange = true;
    protected float mNotifBlurRadius = 0.0f;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass1 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            int i = this.mBackgroundColor;
            this.mFrontTint = i;
            this.mBehindTint = i;
            this.mFrontAlpha = 1.0f;
            this.mBehindAlpha = 1.0f;
            if (scrimState == ScrimState.AOD) {
                this.mAnimateChange = false;
            } else {
                this.mAnimationDuration = 1000L;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$10, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass10 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            int i = this.mShadePanelColor;
            this.mBehindTint = i;
            this.mBehindAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i);
            int i2 = this.mNotificationScrimColor;
            this.mNotifTint = i2;
            this.mNotifAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i2);
            this.mFrontAlpha = 0.0f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setNotificationScrimColor(int i) {
            this.mNotificationScrimColor = i;
            this.mNotifTint = i;
            this.mNotifAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i);
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setShadePanelColor(int i) {
            this.mShadePanelColor = i;
            this.mBehindTint = i;
            this.mBehindAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$11, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass11 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mBehindTint = this.mBackgroundColor;
            this.mNotifTint = this.mNotificationScrimColor;
            this.mBehindAlpha = 0.0f;
            this.mNotifAlpha = 0.0f;
            this.mFrontAlpha = 0.0f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setNotificationScrimColor(int i) {
            this.mNotificationScrimColor = i;
            this.mNotifTint = i;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$12, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass12 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            int i = this.mShadePanelColor;
            this.mBehindTint = i;
            this.mBehindAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i);
            int i2 = this.mNotificationScrimColor;
            this.mNotifTint = i2;
            this.mNotifAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i2);
            this.mFrontAlpha = 0.0f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setNotificationScrimColor(int i) {
            this.mNotificationScrimColor = i;
            this.mNotifTint = i;
            this.mNotifAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i);
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setShadePanelColor(int i) {
            this.mShadePanelColor = i;
            this.mBehindTint = i;
            this.mBehindAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass2 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mBlankScreen = false;
            if (scrimState == ScrimState.AOD) {
                this.mAnimationDuration = 667L;
                if (this.mDisplayRequiresBlanking) {
                    this.mBlankScreen = true;
                }
            } else if (scrimState == ScrimState.KEYGUARD) {
                this.mAnimationDuration = 667L;
            } else {
                this.mAnimationDuration = 220L;
            }
            this.mBehindTint = this.mBackgroundColor;
            this.mNotifTint = this.mNotificationScrimColor;
            this.mBehindAlpha = this.mScrimBehindAlphaKeyguard;
            this.mNotifAlpha = 0.0f;
            this.mFrontAlpha = 0.0f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setNotificationScrimColor(int i) {
            this.mNotificationScrimColor = i;
            this.mNotifTint = i;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass3 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mBehindAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(this.mBouncerSurfaceColor);
            this.mNotifAlpha = 0.0f;
            int i = this.mBouncerSurfaceColor;
            this.mNotifTint = i;
            this.mBehindTint = i;
            this.mFrontAlpha = 0.0f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setBouncerSurfaceColor(int i) {
            this.mBouncerSurfaceColor = i;
            this.mNotifTint = i;
            this.mBehindTint = i;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass4 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            if (scrimState == ScrimState.SHADE_LOCKED || scrimState == ScrimState.UNLOCKED) {
                this.mBehindAlpha = scrimState.mBehindAlpha;
                this.mNotifAlpha = scrimState.mNotifAlpha;
            } else {
                this.mNotifAlpha = 0.0f;
                this.mBehindAlpha = 0.0f;
            }
            this.mFrontAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(this.mBouncerSurfaceColor);
            this.mFrontTint = this.mBouncerSurfaceColor;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final boolean shouldBlendWithMainColor() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass5 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            int i = this.mShadePanelColor;
            this.mBehindTint = i;
            this.mBehindAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i);
            int i2 = this.mNotificationScrimColor;
            this.mNotifTint = i2;
            this.mNotifAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i2);
            this.mFrontAlpha = 0.0f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setDefaultScrimAlpha(float f) {
            this.mDefaultScrimAlpha = f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setNotificationScrimColor(int i) {
            this.mNotificationScrimColor = i;
            this.mNotifTint = i;
            this.mNotifAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i);
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setShadePanelColor(int i) {
            this.mShadePanelColor = i;
            this.mBehindTint = i;
            this.mBehindAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass6 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mBehindAlpha = 0.0f;
            this.mFrontAlpha = 0.0f;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass7 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final boolean isLowPowerState() {
            return true;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            boolean alwaysOn = this.mDozeParameters.getAlwaysOn();
            boolean z = this.mDozeParameters.mIsQuickPickupEnabled;
            this.mDockManager.getClass();
            this.mBlankScreen = this.mDisplayRequiresBlanking;
            int i = this.mBackgroundColor;
            this.mFrontTint = i;
            this.mFrontAlpha = (alwaysOn || z) ? this.mAodFrontScrimAlpha : 1.0f;
            this.mBehindTint = i;
            this.mBehindAlpha = 0.0f;
            this.mAnimationDuration = 1000L;
            boolean z2 = false;
            if (scrimState == ScrimState.OFF) {
                this.mAnimateChange = false;
                return;
            }
            DozeParameters dozeParameters = this.mDozeParameters;
            if (dozeParameters.mControlScreenOffAnimation && !dozeParameters.shouldShowLightRevealScrim()) {
                z2 = true;
            }
            this.mAnimateChange = z2;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass8 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mFrontAlpha = this.mAodFrontScrimAlpha;
            int i = this.mBackgroundColor;
            this.mBehindTint = i;
            this.mFrontTint = i;
            this.mBlankScreen = this.mDisplayRequiresBlanking;
            this.mAnimationDuration = this.mWakeLockScreenSensorActive ? 1000L : 220L;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ScrimState$9, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    enum AnonymousClass9 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mBehindAlpha = this.mClipQsScrim ? 1.0f : 0.0f;
            this.mNotifAlpha = 0.0f;
            this.mFrontAlpha = 0.0f;
            this.mAnimationDuration = this.mKeyguardFadingAway ? this.mKeyguardFadingAwayDuration : 300L;
            ScrimState scrimState2 = ScrimState.AOD;
            this.mAnimateChange = (this.mOccludeAnimationPlaying || (scrimState == scrimState2 || scrimState == ScrimState.PULSING)) ? false : true;
            this.mFrontTint = 0;
            int i = this.mBackgroundColor;
            this.mBehindTint = i;
            this.mBlankScreen = false;
            if (!this.mDisplayRequiresBlanking || scrimState != scrimState2) {
                int i2 = this.mShadePanelColor;
                this.mBehindTint = i2;
                this.mBehindAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i2);
                int i3 = this.mNotificationScrimColor;
                this.mNotifTint = i3;
                this.mNotifAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i3);
                this.mFrontAlpha = 0.0f;
                return;
            }
            updateScrimColor(this.mScrimInFront, i);
            updateScrimColor(this.mScrimBehind, this.mBackgroundColor);
            int i4 = this.mBackgroundColor;
            this.mFrontTint = i4;
            this.mBehindTint = i4;
            this.mBlankScreen = true;
            if (this.mClipQsScrim) {
                updateScrimColor(this.mScrimBehind, i4);
            }
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setNotificationScrimColor(int i) {
            this.mNotificationScrimColor = i;
            this.mNotifTint = i;
            this.mNotifAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i);
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void setShadePanelColor(int i) {
            this.mShadePanelColor = i;
            this.mBehindTint = i;
            this.mBehindAlpha = ScrimState.m2581$$Nest$smgetColorAlpha(i);
        }
    }

    /* JADX INFO: renamed from: -$$Nest$smgetColorAlpha, reason: not valid java name */
    public static float m2581$$Nest$smgetColorAlpha(int i) {
        return Color.alpha(i) / 255.0f;
    }

    static {
        ScrimState scrimState = new ScrimState("UNINITIALIZED", 0);
        UNINITIALIZED = scrimState;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("OFF", 1);
        OFF = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("KEYGUARD", 2);
        KEYGUARD = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3("BOUNCER", 3);
        BOUNCER = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4("BOUNCER_SCRIMMED", 4);
        BOUNCER_SCRIMMED = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5("SHADE_LOCKED", 5);
        SHADE_LOCKED = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6("BRIGHTNESS_MIRROR", 6);
        BRIGHTNESS_MIRROR = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7("AOD", 7);
        AOD = anonymousClass7;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8("PULSING", 8);
        PULSING = anonymousClass8;
        AnonymousClass9 anonymousClass9 = new AnonymousClass9("UNLOCKED", 9);
        UNLOCKED = anonymousClass9;
        AnonymousClass10 anonymousClass10 = new AnonymousClass10("DREAMING", 10);
        DREAMING = anonymousClass10;
        AnonymousClass11 anonymousClass11 = new AnonymousClass11("GLANCEABLE_HUB", 11);
        GLANCEABLE_HUB = anonymousClass11;
        AnonymousClass12 anonymousClass12 = new AnonymousClass12("GLANCEABLE_HUB_OVER_DREAM", 12);
        GLANCEABLE_HUB_OVER_DREAM = anonymousClass12;
        $VALUES = new ScrimState[]{scrimState, anonymousClass1, anonymousClass2, anonymousClass3, anonymousClass4, anonymousClass5, anonymousClass6, anonymousClass7, anonymousClass8, anonymousClass9, anonymousClass10, anonymousClass11, anonymousClass12};
    }

    public ScrimState(String str, int i) {
    }

    public static ScrimState valueOf(String str) {
        return (ScrimState) Enum.valueOf(ScrimState.class, str);
    }

    public static ScrimState[] values() {
        return (ScrimState[]) $VALUES.clone();
    }

    public final float getBehindAlpha() {
        return this.mBehindAlpha;
    }

    public boolean isLowPowerState() {
        return this instanceof AnonymousClass1;
    }

    public void setBouncerSurfaceColor(int i) {
        this.mBouncerSurfaceColor = i;
    }

    public void setDefaultScrimAlpha(float f) {
        this.mDefaultScrimAlpha = f;
    }

    public void setNotificationScrimColor(int i) {
        this.mNotificationScrimColor = i;
    }

    public void setShadePanelColor(int i) {
        this.mShadePanelColor = i;
    }

    public boolean shouldBlendWithMainColor() {
        return !(this instanceof AnonymousClass7);
    }

    public final void updateScrimColor(ScrimView scrimView, int i) {
        TrackTracer.instantForGroup((int) 255.0f, "scrim", scrimView == this.mScrimInFront ? "front_scrim_alpha" : "back_scrim_alpha");
        TrackTracer.instantForGroup(Color.alpha(i), "scrim", scrimView == this.mScrimInFront ? "front_scrim_tint" : "back_scrim_tint");
        scrimView.setTint(i);
        scrimView.setViewAlpha(1.0f);
    }

    public void prepare(ScrimState scrimState) {
    }
}
