package com.android.systemui.shade;

import android.app.Fragment;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.shade.NotificationsQSContainerController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class NotificationsQuickSettingsContainer extends ConstraintLayout implements FragmentHostManager.FragmentListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Rect mBoundingBoxRect;
    public NotificationsQSContainerController.C07641 mConfigurationChangedListener;
    public Consumer mInsetsChangedListener;
    public int mLastQSPaddingBottom;
    public View mQSContainer;
    public Consumer mQSFragmentAttachedListener;
    public QS mQs;
    public View mQsFrame;
    public View mStackScroller;
    public final Rect mUpperRect;

    public NotificationsQuickSettingsContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInsetsChangedListener = new NotificationsQuickSettingsContainer$$ExternalSyntheticLambda0(0);
        this.mQSFragmentAttachedListener = new NotificationsQuickSettingsContainer$$ExternalSyntheticLambda0(1);
        this.mUpperRect = new Rect();
        this.mBoundingBoxRect = new Rect();
        ConstraintWidgetContainer constraintWidgetContainer = this.mLayoutWidget;
        int i = constraintWidgetContainer.mOptimizationLevel | 64;
        this.mOptimizationLevel = i;
        constraintWidgetContainer.mOptimizationLevel = i;
        LinearSystem.USE_DEPENDENCY_ORDERING = constraintWidgetContainer.optimizeFor(512);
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
            logMessageImpl.str1 = "NotificationsQuickSettingsContainer";
            logMessageImpl.int1 = motionEvent.getAction();
            logMessageImpl.long1 = motionEvent.getDownTime();
            logMessageImpl.bool1 = zDispatchTouchEvent;
            logBuffer.commit(logMessageObtain);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        this.mInsetsChangedListener.accept(windowInsets);
        return windowInsets;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        NotificationsQSContainerController.C07641 c07641 = this.mConfigurationChangedListener;
        if (c07641 != null) {
            c07641.accept(configuration);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mQsFrame = findViewById(R.id.qs_frame);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.fragments.FragmentHostManager.FragmentListener
    public final void onFragmentViewCreated(Fragment fragment) {
        QS qs = (QS) fragment;
        this.mQs = qs;
        this.mQSFragmentAttachedListener.accept(qs);
        this.mQSContainer = this.mQs.getView().findViewById(R.id.quick_settings_container);
        int i = this.mLastQSPaddingBottom;
        this.mLastQSPaddingBottom = i;
        QS qs2 = this.mQs;
        if (qs2 != null) {
            qs2.setQSContentPaddingBottom(i);
        }
    }
}
