package com.android.keyguard;

import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Button;
import com.android.internal.util.EmergencyAffordanceManager;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class EmergencyButton extends Button {
    public int mDownX;
    public int mDownY;
    public final EmergencyAffordanceManager mEmergencyAffordanceManager;
    public final boolean mEnableEmergencyCallWhileSimLocked;
    public boolean mLongPressWasDragged;

    /* JADX INFO: renamed from: $r8$lambda$HEMKmkVNKF-XedRWg2uz8LyJ1f8, reason: not valid java name */
    public static boolean m863$r8$lambda$HEMKmkVNKFXedRWg2uz8LyJ1f8(EmergencyButton emergencyButton) {
        if (emergencyButton.getVisibility() != 0 || !TextUtils.equals(emergencyButton.getText(), ((Button) emergencyButton).mContext.getString(R.string.lockscreen_glogin_submit_button)) || emergencyButton.mLongPressWasDragged || !emergencyButton.mEmergencyAffordanceManager.needsEmergencyAffordance()) {
            return false;
        }
        emergencyButton.mEmergencyAffordanceManager.performEmergencyCall();
        return true;
    }

    public EmergencyButton(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (this.mEmergencyAffordanceManager.needsEmergencyAffordance()) {
            EmergencyButton$$ExternalSyntheticLambda0 emergencyButton$$ExternalSyntheticLambda0 = new EmergencyButton$$ExternalSyntheticLambda0();
            emergencyButton$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            setOnLongClickListener(emergencyButton$$ExternalSyntheticLambda0);
        }
        setTypeface(Typeface.create("variable-title-medium", 0));
        Drawable background = getBackground();
        int color = ((Button) this).mContext.getColor(R.color.materialColorSurfaceContainer);
        if (background != null) {
            background.setTint(color);
        } else {
            setBackgroundColor(color);
        }
        setTextColor(((Button) this).mContext.getColor(R.color.materialColorOnSurfaceVariant));
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getActionMasked() == 0) {
            this.mDownX = x;
            this.mDownY = y;
            this.mLongPressWasDragged = false;
        } else {
            int iAbs = Math.abs(x - this.mDownX);
            int iAbs2 = Math.abs(y - this.mDownY);
            int scaledTouchSlop = ViewConfiguration.get(((Button) this).mContext).getScaledTouchSlop();
            if (Math.abs(iAbs2) > scaledTouchSlop || Math.abs(iAbs) > scaledTouchSlop) {
                this.mLongPressWasDragged = true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public EmergencyButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mEnableEmergencyCallWhileSimLocked = ((Button) this).mContext.getResources().getBoolean(R.bool.config_fillSecondaryBuiltInDisplayCutout);
        this.mEmergencyAffordanceManager = new EmergencyAffordanceManager(context);
    }
}
