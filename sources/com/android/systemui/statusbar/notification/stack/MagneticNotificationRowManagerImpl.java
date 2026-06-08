package com.android.systemui.statusbar.notification.stack;

import android.os.VibrationAttributes;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.notification.TopBottomRoundness;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationRowLogger;
import com.android.systemui.statusbar.notification.row.NotificationRowLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.InteractionProperties;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MagneticNotificationRowManagerImpl {
    public static final List MAGNETIC_TRANSLATION_MULTIPLIERS;
    public static final List ROUNDNESS_MULTIPLIERS;
    public static final VibrationAttributes VIBRATION_ATTRIBUTES_PIPELINING;
    public final DirectionEstimator detachDirectionEstimator;
    public final SpringForce detachForce;
    public final List detachedRoundnessSet;
    public float dismissVelocity;
    public long lastVibrationTime;
    public final NotificationRowLogger logger;
    public float magneticAttachThreshold;
    public NotificationStackScrollLayoutController.AnonymousClass8 magneticSwipeInfoProvider;
    public final MSDLPlayer msdlPlayer;
    public final NotificationRoundnessManager notificationRoundnessManager;
    public final NotificationTargetsHelperImpl notificationTargetsHelper;
    public final SpringForce snapForce;
    public final float swipedRowMultiplier;
    public final SystemClock systemClock;
    public State currentState = State.IDLE;
    public List currentMagneticListeners = EmptyList.INSTANCE;
    public float magneticDetachThreshold = Float.POSITIVE_INFINITY;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DirectionEstimator {
        public boolean acceptTranslations;
        public int bufferHead;
        public float direction;
        public float[] kernel;
        public float[] translationBuffer;

        public final void recordTranslation(float f) {
            if (this.acceptTranslations) {
                float[] fArr = this.translationBuffer;
                int i = this.bufferHead;
                fArr[i] = f;
                this.bufferHead = (i + 1) % 10;
            }
        }

        public final void reset() {
            this.direction = 0.0f;
            float[] fArr = this.translationBuffer;
            Arrays.fill(fArr, 0, fArr.length, 0.0f);
            this.acceptTranslations = true;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class State {
        public static final /* synthetic */ State[] $VALUES;
        public static final State DETACHED;
        public static final State IDLE;
        public static final State PULLING;
        public static final State TARGETS_SET;

        static {
            State state = new State("IDLE", 0);
            IDLE = state;
            State state2 = new State("TARGETS_SET", 1);
            TARGETS_SET = state2;
            State state3 = new State("PULLING", 2);
            PULLING = state3;
            State state4 = new State("DETACHED", 3);
            DETACHED = state4;
            State[] stateArr = {state, state2, state3, state4};
            $VALUES = stateArr;
            EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    static {
        Float fValueOf = Float.valueOf(0.04f);
        Float fValueOf2 = Float.valueOf(0.12f);
        Float fValueOf3 = Float.valueOf(0.5f);
        MAGNETIC_TRANSLATION_MULTIPLIERS = Arrays.asList(fValueOf, fValueOf2, fValueOf3, fValueOf2, fValueOf);
        Float fValueOf4 = Float.valueOf(0.7f);
        Float fValueOf5 = Float.valueOf(0.9f);
        ROUNDNESS_MULTIPLIERS = Arrays.asList(fValueOf3, fValueOf4, fValueOf5, Float.valueOf(1.0f), fValueOf5, fValueOf4, fValueOf3);
        VIBRATION_ATTRIBUTES_PIPELINING = new VibrationAttributes.Builder().setUsage(18).setFlags(8).build();
    }

    public MagneticNotificationRowManagerImpl(MSDLPlayer mSDLPlayer, VibratorHelper vibratorHelper, NotificationTargetsHelperImpl notificationTargetsHelperImpl, NotificationRoundnessManager notificationRoundnessManager, NotificationRowLogger notificationRowLogger, SystemClock systemClock) {
        this.msdlPlayer = mSDLPlayer;
        this.notificationTargetsHelper = notificationTargetsHelperImpl;
        this.notificationRoundnessManager = notificationRoundnessManager;
        this.logger = notificationRowLogger;
        this.systemClock = systemClock;
        SpringForce springForce = new SpringForce();
        springForce.setStiffness(800.0f);
        springForce.setDampingRatio(0.95f);
        this.detachForce = springForce;
        SpringForce springForce2 = new SpringForce();
        springForce2.setStiffness(550.0f);
        springForce2.setDampingRatio(0.6f);
        this.snapForce = springForce2;
        List list = MAGNETIC_TRANSLATION_MULTIPLIERS;
        this.swipedRowMultiplier = ((Number) list.get(list.size() / 2)).floatValue();
        DirectionEstimator directionEstimator = new DirectionEstimator();
        directionEstimator.translationBuffer = new float[10];
        float[] fArr = new float[10];
        int i = 0;
        for (int i2 = 0; i2 < 10; i2++) {
            fArr[i2] = (((float) Math.cos((r8 / 10.0f) * 3.1415927f)) * (-0.45f)) + 0.55f;
        }
        directionEstimator.kernel = fArr;
        directionEstimator.acceptTranslations = true;
        VarHandle.storeStoreFence();
        this.detachDirectionEstimator = directionEstimator;
        int size = ROUNDNESS_MULTIPLIERS.size();
        ArrayList arrayList = new ArrayList(size);
        while (i < size) {
            List list2 = ROUNDNESS_MULTIPLIERS;
            arrayList.add(i == (list2.size() / 2) - 1 ? new TopBottomRoundness(0.0f, 1.0f) : i == list2.size() / 2 ? new TopBottomRoundness(1.0f, 1.0f) : i == (list2.size() / 2) + 1 ? new TopBottomRoundness(1.0f, 0.0f) : new TopBottomRoundness(0.0f, 0.0f));
            i++;
        }
        this.detachedRoundnessSet = arrayList;
    }

    public static MagneticRowListener swipedListener(List list) {
        return (MagneticRowListener) CollectionsKt.getOrNull(list.size() / 2, list);
    }

    public final void onDensityChange(float f) {
        this.magneticDetachThreshold = 72 * f;
        this.magneticAttachThreshold = 56 * f;
        this.dismissVelocity = f * 500;
    }

    public final void pullTargets(float f, boolean z) {
        int i = 0;
        for (Object obj : this.currentMagneticListeners) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            MagneticRowListener magneticRowListener = (MagneticRowListener) obj;
            if (magneticRowListener != null) {
                float fFloatValue = (z && ((ExpandableView.AnonymousClass2) magneticRowListener).this$0.canExpandableViewBeDismissed()) ? ((Number) MAGNETIC_TRANSLATION_MULTIPLIERS.get(i)).floatValue() * f : ((Number) MAGNETIC_TRANSLATION_MULTIPLIERS.get(i)).floatValue() * f * 0.65f;
                ExpandableView expandableView = ((ExpandableView.AnonymousClass2) magneticRowListener).this$0;
                SpringAnimation springAnimation = expandableView.mMagneticAnimator;
                if (springAnimation.mRunning) {
                    springAnimation.animateToFinalPosition(fFloatValue);
                } else {
                    expandableView.setTranslation(fFloatValue);
                }
            }
            i = i2;
        }
        float f2 = f * this.swipedRowMultiplier;
        ((SystemClockImpl) this.systemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.lastVibrationTime < 60) {
            return;
        }
        this.lastVibrationTime = jElapsedRealtime;
        float fPow = (float) Math.pow((z ? 0.2f : 0.4f) * ((float) Math.pow(Math.abs(f2) / this.magneticDetachThreshold, 1.27f)), 1.1235955f);
        if (fPow > 1.0f) {
            fPow = 1.0f;
        }
        this.msdlPlayer.playToken(MSDLToken.DRAG_INDICATOR_CONTINUOUS, new InteractionProperties.DynamicVibrationScale(fPow, VIBRATION_ATTRIBUTES_PIPELINING));
    }

    public final void resetRoundness() {
        this.notificationRoundnessManager.setViewsAffectedBySwipe(EmptyList.INSTANCE);
    }

    public final void setCurrentState(State state) {
        String str;
        LogBuffer logBuffer = this.logger.buffer;
        MagneticRowListener magneticRowListenerSwipedListener = swipedListener(this.currentMagneticListeners);
        if (magneticRowListenerSwipedListener != null) {
            ExpandableView expandableView = ((ExpandableView.AnonymousClass2) magneticRowListenerSwipedListener).this$0;
            str = expandableView instanceof ExpandableNotificationRow ? ((ExpandableNotificationRow) expandableView).mLoggingKey : "null";
        } else {
            str = null;
        }
        String strValueOf = String.valueOf(str);
        if (strValueOf.equals("null")) {
            State state2 = this.currentState;
            LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.ERROR, new NotificationRowLogger$$ExternalSyntheticLambda0(3), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = state2.name();
            logMessageImpl.str2 = state.name();
            logBuffer.commit(logMessageObtain);
        } else {
            State state3 = this.currentState;
            LogMessage logMessageObtain2 = logBuffer.obtain("NotifRow", LogLevel.DEBUG, new NotificationRowLogger$$ExternalSyntheticLambda0(16), null);
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.str1 = strValueOf;
            logMessageImpl2.str2 = state3.name();
            logMessageImpl2.str3 = state.name();
            logBuffer.commit(logMessageObtain2);
        }
        this.currentState = state;
    }

    public final void snapNeighborsBack(Float f) {
        int i = 0;
        for (Object obj : this.currentMagneticListeners) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            MagneticRowListener magneticRowListener = (MagneticRowListener) obj;
            if (magneticRowListener != null && i != this.currentMagneticListeners.size() / 2) {
                Float fValueOf = f != null ? Float.valueOf(f.floatValue() * ((Number) MAGNETIC_TRANSLATION_MULTIPLIERS.get(i)).floatValue()) : null;
                ExpandableView.AnonymousClass2 anonymousClass2 = (ExpandableView.AnonymousClass2) magneticRowListener;
                anonymousClass2.cancelMagneticAnimations();
                float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
                ExpandableView expandableView = anonymousClass2.this$0;
                expandableView.cancelTranslationAnimations();
                SpringAnimation springAnimation = expandableView.mMagneticAnimator;
                springAnimation.mSpring = this.snapForce;
                springAnimation.mVelocity = fFloatValue;
                springAnimation.animateToFinalPosition(0.0f);
            }
            i = i2;
        }
    }

    public final void updateRoundness(float f, boolean z) {
        float fCoerceIn = RangesKt.coerceIn(Math.abs(this.swipedRowMultiplier * f) / this.magneticDetachThreshold, 0.0f, 0.8f);
        List list = ROUNDNESS_MULTIPLIERS;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            float fFloatValue = ((Number) obj).floatValue() * fCoerceIn;
            arrayList.add(i == 0 ? new TopBottomRoundness(1, 0.0f, fFloatValue) : i == ROUNDNESS_MULTIPLIERS.size() - 1 ? new TopBottomRoundness(2, fFloatValue, 0.0f) : new TopBottomRoundness(fFloatValue, fFloatValue));
            i = i2;
        }
        this.notificationRoundnessManager.setRoundnessForAffectedViews(arrayList, z);
    }
}
