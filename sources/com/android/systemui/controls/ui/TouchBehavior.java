package com.android.systemui.controls.ui;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.service.controls.Control;
import android.service.controls.templates.ControlTemplate;
import android.service.controls.templates.StatelessTemplate;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TouchBehavior implements Behavior {
    public Control control;
    public ControlViewHolder cvh;
    public int lastColorOffset;
    public boolean statelessTouch;
    public ControlTemplate template;

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.TouchBehavior$initialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ControlViewHolder $cvh;
        public /* synthetic */ TouchBehavior this$0;

        /* JADX INFO: renamed from: com.android.systemui.controls.ui.TouchBehavior$initialize$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RunnableC01121 implements Runnable {
            public /* synthetic */ ControlViewHolder $cvh;
            public /* synthetic */ TouchBehavior this$0;

            @Override // java.lang.Runnable
            public final void run() {
                TouchBehavior touchBehavior = this.this$0;
                touchBehavior.statelessTouch = false;
                ControlViewHolder controlViewHolder = this.$cvh;
                boolean enabled$1 = touchBehavior.getEnabled$1();
                int i = this.this$0.lastColorOffset;
                Set set = ControlViewHolder.FORCE_PANEL_DEVICES;
                controlViewHolder.applyRenderInfo$frameworks__base__packages__SystemUI__android_common__SystemUI_core(i, enabled$1, true);
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ControlViewHolder controlViewHolder = this.$cvh;
            ControlActionCoordinatorImpl controlActionCoordinatorImpl = controlViewHolder.controlActionCoordinator;
            ControlTemplate controlTemplate = this.this$0.template;
            if (controlTemplate == null) {
                controlTemplate = null;
            }
            String templateId = controlTemplate.getTemplateId();
            Control control = this.this$0.control;
            if (control == null) {
                control = null;
            }
            controlActionCoordinatorImpl.touch(controlViewHolder, templateId, control);
            TouchBehavior touchBehavior = this.this$0;
            ControlTemplate controlTemplate2 = touchBehavior.template;
            if ((controlTemplate2 != null ? controlTemplate2 : null) instanceof StatelessTemplate) {
                touchBehavior.statelessTouch = true;
                this.$cvh.applyRenderInfo$frameworks__base__packages__SystemUI__android_common__SystemUI_core(this.this$0.lastColorOffset, touchBehavior.getEnabled$1(), true);
                ControlViewHolder controlViewHolder2 = this.$cvh;
                DelayableExecutor delayableExecutor = controlViewHolder2.uiExecutor;
                TouchBehavior touchBehavior2 = this.this$0;
                RunnableC01121 runnableC01121 = new RunnableC01121();
                runnableC01121.this$0 = touchBehavior2;
                runnableC01121.$cvh = controlViewHolder2;
                VarHandle.storeStoreFence();
                delayableExecutor.executeDelayed(runnableC01121, 3000L);
            }
        }
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public final void bind(ControlWithState controlWithState, int i) {
        Control control = controlWithState.control;
        control.getClass();
        this.control = control;
        this.lastColorOffset = i;
        ControlViewHolder controlViewHolder = this.cvh;
        if (controlViewHolder == null) {
            controlViewHolder = null;
        }
        CharSequence statusText = control.getStatusText();
        Set set = ControlViewHolder.FORCE_PANEL_DEVICES;
        controlViewHolder.setStatusText(statusText, false);
        Control control2 = this.control;
        if (control2 == null) {
            control2 = null;
        }
        this.template = control2.getControlTemplate();
        ControlViewHolder controlViewHolder2 = this.cvh;
        if (controlViewHolder2 == null) {
            controlViewHolder2 = null;
        }
        Drawable drawableFindDrawableByLayerId = ((LayerDrawable) controlViewHolder2.layout.getBackground()).findDrawableByLayerId(R.id.clip_layer);
        if (drawableFindDrawableByLayerId == null) {
            drawableFindDrawableByLayerId = null;
        }
        drawableFindDrawableByLayerId.setLevel(getEnabled$1() ? 10000 : 0);
        ControlViewHolder controlViewHolder3 = this.cvh;
        (controlViewHolder3 != null ? controlViewHolder3 : null).applyRenderInfo$frameworks__base__packages__SystemUI__android_common__SystemUI_core(i, getEnabled$1(), true);
    }

    public final boolean getEnabled$1() {
        return this.lastColorOffset > 0 || this.statelessTouch;
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public final void initialize(ControlViewHolder controlViewHolder) {
        this.cvh = controlViewHolder;
        ViewGroup viewGroup = controlViewHolder.layout;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$cvh = controlViewHolder;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(anonymousClass1);
    }
}
