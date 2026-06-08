package com.android.systemui.controls.ui;

import android.app.ActivityOptions;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Trace;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.wm.shell.R;
import com.android.wm.shell.taskview.TaskView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PanelTaskViewController$stateCallback$1$onInitialized$1 implements Runnable {
    public /* synthetic */ ActivityOptions $options;
    public /* synthetic */ PanelTaskViewController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        int dimensionPixelSize = this.this$0.activityContext.getResources().getDimensionPixelSize(R.dimen.controls_panel_corner_radius);
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = dimensionPixelSize;
        }
        TaskView taskView = this.this$0.taskView;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.setTint(0);
        taskView.setBackground(shapeDrawable);
        this.this$0.taskView.setClipToOutline(true);
        PanelTaskViewController panelTaskViewController = this.this$0;
        TaskView taskView2 = panelTaskViewController.taskView;
        taskView2.mTaskViewController.startActivity(taskView2.mTaskViewTaskController, panelTaskViewController.pendingIntent, panelTaskViewController.fillInIntent, this.$options, ConvenienceExtensionsKt.getBoundsOnScreen(taskView2));
        Trace.instant(4096L, "PanelTaskViewController - startActivity");
    }
}
