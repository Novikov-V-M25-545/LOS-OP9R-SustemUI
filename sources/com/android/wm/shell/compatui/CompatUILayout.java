package com.android.wm.shell.compatui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class CompatUILayout extends LinearLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public CompatUIWindowManager mWindowManager;

    public CompatUILayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        ImageButton imageButton = (ImageButton) findViewById(R.id.size_compat_restart_button);
        CompatUILayout$$ExternalSyntheticLambda0 compatUILayout$$ExternalSyntheticLambda0 = new CompatUILayout$$ExternalSyntheticLambda0(0);
        compatUILayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(compatUILayout$$ExternalSyntheticLambda0);
        CompatUILayout$$ExternalSyntheticLambda1 compatUILayout$$ExternalSyntheticLambda1 = new CompatUILayout$$ExternalSyntheticLambda1();
        compatUILayout$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnLongClickListener(compatUILayout$$ExternalSyntheticLambda1);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.size_compat_hint);
        ((TextView) linearLayout.findViewById(R.id.compat_mode_hint_text)).setText(R.string.restart_button_description);
        CompatUILayout$$ExternalSyntheticLambda0 compatUILayout$$ExternalSyntheticLambda02 = new CompatUILayout$$ExternalSyntheticLambda0(1);
        compatUILayout$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(compatUILayout$$ExternalSyntheticLambda02);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        CompatUIWindowManager compatUIWindowManager = this.mWindowManager;
        WindowManager.LayoutParams windowLayoutParams = compatUIWindowManager.getWindowLayoutParams();
        SurfaceControlViewHost surfaceControlViewHost = compatUIWindowManager.mViewHost;
        if (surfaceControlViewHost == null) {
            return;
        }
        surfaceControlViewHost.relayout(windowLayoutParams);
        compatUIWindowManager.updateSurfacePosition();
    }

    public final void setViewVisibility(int i, boolean z) {
        View viewFindViewById = findViewById(i);
        int i2 = z ? 0 : 8;
        if (viewFindViewById.getVisibility() == i2) {
            return;
        }
        viewFindViewById.setVisibility(i2);
    }

    public CompatUILayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CompatUILayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public CompatUILayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
