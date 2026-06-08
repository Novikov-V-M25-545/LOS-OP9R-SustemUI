package com.android.systemui.statusbar;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.SystemProperties;
import android.os.Trace;
import android.text.format.DateFormat;
import android.util.FloatProperty;
import android.util.Log;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.compose.animation.scene.SceneKey;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.DejankUtils;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.util.kotlin.JavaAdapter;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Comparator;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarStateControllerImpl implements CallbackController, StatusBarStateController, CoreStartable {
    public static final AnonymousClass1 SET_DARK_AMOUNT_PROPERTY;
    public static final Comparator sComparator;
    public ValueAnimator mDarkAnimator;
    public float mDozeAmount;
    public float mDozeAmountTarget;
    public boolean mIsDozing;
    public boolean mIsDreaming;
    public boolean mIsExpanded;
    public final JavaAdapter mJavaAdapter;
    public boolean mKeyguardRequested;
    public final Lazy mKeyguardTransitionInteractorLazy;
    public int mLastState;
    public boolean mLeaveOpenOnKeyguardHide;
    public boolean mPulsing;
    public final Lazy mShadeInteractorLazy;
    public int mState;
    public final UiEventLogger mUiEventLogger;
    public int mUpcomingState;
    public View mView;
    public final ArrayList mListeners = new ArrayList();
    public int mHistoryIndex = 0;
    public final HistoricalState[] mHistoricalRecords = new HistoricalState[32];
    public Interpolator mDozeInterpolator = Interpolators.FAST_OUT_SLOW_IN;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.StatusBarStateControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends FloatProperty {
        @Override // android.util.Property
        public final Float get(Object obj) {
            return Float.valueOf(((StatusBarStateControllerImpl) obj).mDozeAmount);
        }

        @Override // android.util.FloatProperty
        public final void setValue(Object obj, float f) {
            ((StatusBarStateControllerImpl) obj).setDozeAmountInternal(f);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HistoricalState {
        public int mLastState;
        public int mNewState;
        public long mTimestamp;
        public boolean mUpcoming;

        public final String toString() {
            if (this.mTimestamp == 0) {
                return "Empty ".concat(HistoricalState.class.getSimpleName());
            }
            StringBuilder sb = new StringBuilder();
            if (this.mUpcoming) {
                sb.append("upcoming-");
            }
            sb.append("newState=");
            sb.append(this.mNewState);
            sb.append("(");
            sb.append(StatusBarState.toString(this.mNewState));
            sb.append(") lastState=");
            sb.append(this.mLastState);
            sb.append("(");
            sb.append(StatusBarState.toString(this.mLastState));
            sb.append(") timestamp=");
            sb.append(DateFormat.format("MM-dd HH:mm:ss", this.mTimestamp));
            return sb.toString();
        }
    }

    static {
        SystemProperties.getBoolean("persist.debug.immersive_apps", false);
        sComparator = Comparator.comparingInt(new StatusBarStateControllerImpl$$ExternalSyntheticLambda1());
        SET_DARK_AMOUNT_PROPERTY = new AnonymousClass1("mDozeAmount");
    }

    public StatusBarStateControllerImpl(UiEventLogger uiEventLogger, JavaAdapter javaAdapter, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7) {
        this.mUiEventLogger = uiEventLogger;
        this.mJavaAdapter = javaAdapter;
        this.mKeyguardTransitionInteractorLazy = lazy2;
        this.mShadeInteractorLazy = lazy3;
        for (int i = 0; i < 32; i++) {
            this.mHistoricalRecords[i] = new HistoricalState();
        }
    }

    public final void addListenerInternalLocked(StatusBarStateController.StateListener stateListener, int i) {
        ArrayList arrayList = this.mListeners;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((SysuiStatusBarStateController$RankedListener) obj).mListener.equals(stateListener)) {
                return;
            }
        }
        SysuiStatusBarStateController$RankedListener sysuiStatusBarStateController$RankedListener = new SysuiStatusBarStateController$RankedListener();
        sysuiStatusBarStateController$RankedListener.mListener = stateListener;
        sysuiStatusBarStateController$RankedListener.mRank = i;
        VarHandle.storeStoreFence();
        this.mListeners.add(sysuiStatusBarStateController$RankedListener);
        this.mListeners.sort(sComparator);
    }

    public ObjectAnimator createDarkAnimator() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, SET_DARK_AMOUNT_PROPERTY, this.mDozeAmountTarget);
        objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.start();
        return objectAnimatorOfFloat;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        HistoricalState[] historicalStateArr;
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "StatusBarStateController: ", " mState=");
        sbM.append(this.mState);
        sbM.append(" (");
        sbM.append(StatusBarState.toString(this.mState));
        sbM.append(")");
        printWriter.println(sbM.toString());
        printWriter.println(" mLastState=" + this.mLastState + " (" + StatusBarState.toString(this.mLastState) + ")");
        StringBuilder sbM2 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder(" mLeaveOpenOnKeyguardHide="), this.mLeaveOpenOnKeyguardHide, printWriter, " mKeyguardRequested="), this.mKeyguardRequested, printWriter, " mIsDozing="), this.mIsDozing, printWriter, " mIsDreaming="), this.mIsDreaming, printWriter, " mListeners{");
        sbM2.append(this.mListeners.size());
        sbM2.append("}=");
        printWriter.println(sbM2.toString());
        ArrayList arrayList = this.mListeners;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            printWriter.println("    " + ((SysuiStatusBarStateController$RankedListener) obj).mListener);
        }
        printWriter.println(" Historical states:");
        int i3 = 0;
        while (true) {
            historicalStateArr = this.mHistoricalRecords;
            if (i >= 32) {
                break;
            }
            if (historicalStateArr[i].mTimestamp != 0) {
                i3++;
            }
            i++;
        }
        for (int i4 = this.mHistoryIndex + 32; i4 >= ((this.mHistoryIndex + 32) - i3) + 1; i4 += -1) {
            printWriter.println("  (" + (((this.mHistoryIndex + 32) - i4) + 1) + ")" + historicalStateArr[i4 & 31]);
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public final float getDozeAmount() {
        return this.mDozeAmount;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public final int getState() {
        return this.mState;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public final boolean isDozing() {
        return this.mIsDozing;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public final boolean isDreaming() {
        return this.mIsDreaming;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public final boolean isExpanded() {
        return this.mIsExpanded;
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController
    public final boolean isPulsing() {
        return this.mPulsing;
    }

    public final void recordHistoricalState(int i, int i2, boolean z) {
        TrackTracer.instantForGroup(i, "statusBar", WeatherData.STATE_KEY);
        int i3 = (this.mHistoryIndex + 1) % 32;
        this.mHistoryIndex = i3;
        HistoricalState historicalState = this.mHistoricalRecords[i3];
        historicalState.mNewState = i;
        historicalState.mLastState = i2;
        historicalState.mTimestamp = System.currentTimeMillis();
        historicalState.mUpcoming = z;
    }

    public final void setDozeAmountInternal(float f) {
        if (Float.compare(f, this.mDozeAmount) == 0) {
            return;
        }
        this.mDozeAmount = f;
        float interpolation = this.mDozeInterpolator.getInterpolation(f);
        synchronized (this.mListeners) {
            try {
                DejankUtils.startDetectingBlockingIpcs("StatusBarStateControllerImpl#setDozeAmount");
                ArrayList arrayList = new ArrayList(this.mListeners);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((SysuiStatusBarStateController$RankedListener) obj).mListener.onDozeAmountChanged(this.mDozeAmount, interpolation);
                }
                DejankUtils.stopDetectingBlockingIpcs("StatusBarStateControllerImpl#setDozeAmount");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean setState(int i, boolean z) {
        if (i > 2 || i < 0) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Invalid state "));
        }
        int i2 = 0;
        if (!z && i == this.mState && i == this.mUpcomingState) {
            return false;
        }
        if (i != this.mUpcomingState) {
            Log.d("SbStateController", "setState: requested state " + StatusBarState.toString(i) + "!= upcomingState: " + StatusBarState.toString(this.mUpcomingState) + ". This usually means the status bar state transition was interrupted before the upcoming state could be applied.");
        }
        recordHistoricalState(i, this.mState, false);
        if (this.mState == 0 && i == 2) {
            Log.e("SbStateController", "Invalid state transition: SHADE -> SHADE_LOCKED", new Throwable());
        }
        synchronized (this.mListeners) {
            try {
                String str = "StatusBarStateControllerImpl#setState(" + i + ")";
                DejankUtils.startDetectingBlockingIpcs(str);
                ArrayList arrayList = new ArrayList(this.mListeners);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((SysuiStatusBarStateController$RankedListener) obj).mListener.onStatePreChange(this.mState, i);
                }
                this.mLastState = this.mState;
                this.mState = i;
                updateUpcomingState(i);
                UiEventLogger uiEventLogger = this.mUiEventLogger;
                int i4 = this.mState;
                uiEventLogger.log(i4 != 0 ? i4 != 1 ? i4 != 2 ? StatusBarStateEvent.STATUS_BAR_STATE_UNKNOWN : StatusBarStateEvent.STATUS_BAR_STATE_SHADE_LOCKED : StatusBarStateEvent.STATUS_BAR_STATE_KEYGUARD : StatusBarStateEvent.STATUS_BAR_STATE_SHADE);
                Trace.instantForTrack(4096L, "UI Events", "StatusBarState " + str);
                ArrayList arrayList2 = new ArrayList(this.mListeners);
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    Object obj2 = arrayList2.get(i5);
                    i5++;
                    ((SysuiStatusBarStateController$RankedListener) obj2).mListener.onStateChanged(this.mState);
                }
                ArrayList arrayList3 = new ArrayList(this.mListeners);
                int size3 = arrayList3.size();
                while (i2 < size3) {
                    Object obj3 = arrayList3.get(i2);
                    i2++;
                    ((SysuiStatusBarStateController$RankedListener) obj3).mListener.onStatePostChange();
                }
                DejankUtils.stopDetectingBlockingIpcs(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        KeyguardTransitionInteractor keyguardTransitionInteractor = (KeyguardTransitionInteractor) this.mKeyguardTransitionInteractorLazy.get();
        SceneKey sceneKey = Scenes.Communal;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(KeyguardState.GONE));
        StatusBarStateControllerImpl$$ExternalSyntheticLambda2 statusBarStateControllerImpl$$ExternalSyntheticLambda2 = new StatusBarStateControllerImpl$$ExternalSyntheticLambda2(0);
        statusBarStateControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapter javaAdapter = this.mJavaAdapter;
        JavaAdapter.alwaysCollectFlow(javaAdapter.backgroundScope, flowDistinctUntilChanged, statusBarStateControllerImpl$$ExternalSyntheticLambda2);
        StateFlow anyExpansion = ((ShadeInteractorImpl) ((ShadeInteractor) this.mShadeInteractorLazy.get())).baseShadeInteractor.getAnyExpansion();
        StatusBarStateControllerImpl$$ExternalSyntheticLambda2 statusBarStateControllerImpl$$ExternalSyntheticLambda22 = new StatusBarStateControllerImpl$$ExternalSyntheticLambda2(1);
        statusBarStateControllerImpl$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(anyExpansion, statusBarStateControllerImpl$$ExternalSyntheticLambda22);
    }

    public final void updateUpcomingState(int i) {
        if (this.mUpcomingState != i) {
            this.mUpcomingState = i;
            ArrayList arrayList = new ArrayList(this.mListeners);
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((SysuiStatusBarStateController$RankedListener) obj).mListener.onUpcomingStateChanged(this.mUpcomingState);
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(StatusBarStateController.StateListener stateListener) {
        synchronized (this.mListeners) {
            addListenerInternalLocked(stateListener, Integer.MAX_VALUE);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(StatusBarStateController.StateListener stateListener) {
        synchronized (this.mListeners) {
            ArrayList arrayList = this.mListeners;
            StatusBarStateControllerImpl$$ExternalSyntheticLambda0 statusBarStateControllerImpl$$ExternalSyntheticLambda0 = new StatusBarStateControllerImpl$$ExternalSyntheticLambda0();
            statusBarStateControllerImpl$$ExternalSyntheticLambda0.f$0 = stateListener;
            VarHandle.storeStoreFence();
            arrayList.removeIf(statusBarStateControllerImpl$$ExternalSyntheticLambda0);
        }
    }
}
