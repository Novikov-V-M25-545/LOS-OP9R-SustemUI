package com.android.systemui.deviceentry.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.deviceentry.ui.viewmodel.DeviceEntryUdfpsAccessibilityOverlayViewModel;
import com.android.systemui.deviceentry.ui.viewmodel.UdfpsAccessibilityOverlayViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsAccessibilityOverlay extends View {
    public long mLastHoverEnterEventTime;
    public final long tapDurationThreshold;
    public UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlay$dispatchGenericMotionEvent$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ UdfpsAccessibilityOverlay this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.setImportantForAccessibility(2);
            this.this$0.setContentDescription(null);
        }
    }

    public /* synthetic */ UdfpsAccessibilityOverlay(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        CharSequence udfpsDirectionalFeedbackOnHoverEnterOrMove;
        if (this.udfpsAccessibilityOverlayViewModel != null) {
            if (motionEvent.getAction() == 9) {
                this.mLastHoverEnterEventTime = motionEvent.getEventTime();
            }
            if (motionEvent.getAction() == 9 || motionEvent.getAction() == 7) {
                boolean z = motionEvent.getEventTime() - this.mLastHoverEnterEventTime < 200;
                UdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel = this.udfpsAccessibilityOverlayViewModel;
                if ((udfpsAccessibilityOverlayViewModel != null ? udfpsAccessibilityOverlayViewModel : null) instanceof DeviceEntryUdfpsAccessibilityOverlayViewModel) {
                    if (udfpsAccessibilityOverlayViewModel == null) {
                        udfpsAccessibilityOverlayViewModel = null;
                    }
                    udfpsDirectionalFeedbackOnHoverEnterOrMove = udfpsAccessibilityOverlayViewModel.getUdfpsDirectionalFeedbackOnHoverEnterOrMove(motionEvent, z);
                } else {
                    if (udfpsAccessibilityOverlayViewModel == null) {
                        udfpsAccessibilityOverlayViewModel = null;
                    }
                    udfpsDirectionalFeedbackOnHoverEnterOrMove = udfpsAccessibilityOverlayViewModel.getUdfpsDirectionalFeedbackOnHoverEnterOrMove(motionEvent);
                }
                if (udfpsDirectionalFeedbackOnHoverEnterOrMove != null) {
                    setContentDescription(null);
                    setImportantForAccessibility(1);
                    setContentDescription(udfpsDirectionalFeedbackOnHoverEnterOrMove);
                }
            } else if (motionEvent.getAction() == 10) {
                long j = motionEvent.getEventTime() - this.mLastHoverEnterEventTime < this.tapDurationThreshold ? 600L : 0L;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = this;
                VarHandle.storeStoreFence();
                postDelayed(anonymousClass2, j);
                return true;
            }
        }
        return true;
    }

    public UdfpsAccessibilityOverlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLastHoverEnterEventTime = -1L;
        this.tapDurationThreshold = 600L;
        setAccessibilityLiveRegion(2);
        setImportantForAccessibility(2);
        setClickable(false);
    }
}
