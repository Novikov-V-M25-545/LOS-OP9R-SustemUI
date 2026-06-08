package com.android.systemui.controls.ui;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.service.controls.Control;
import android.service.controls.templates.ControlTemplate;
import android.service.controls.templates.TemperatureControlTemplate;
import android.service.controls.templates.ToggleTemplate;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ToggleBehavior implements Behavior {
    public Control control;
    public ControlViewHolder cvh;
    public ToggleTemplate template;

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ToggleBehavior$initialize$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ControlViewHolder $cvh;
        public /* synthetic */ ToggleBehavior this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ControlViewHolder controlViewHolder = this.$cvh;
            ControlActionCoordinatorImpl controlActionCoordinatorImpl = controlViewHolder.controlActionCoordinator;
            ToggleTemplate toggleTemplate = this.this$0.template;
            if (toggleTemplate == null) {
                toggleTemplate = null;
            }
            String templateId = toggleTemplate.getTemplateId();
            ToggleTemplate toggleTemplate2 = this.this$0.template;
            controlActionCoordinatorImpl.toggle(controlViewHolder, templateId, (toggleTemplate2 != null ? toggleTemplate2 : null).isChecked());
        }
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public final void bind(ControlWithState controlWithState, int i) {
        ToggleTemplate toggleTemplate;
        Control control = controlWithState.control;
        control.getClass();
        this.control = control;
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
        ControlTemplate controlTemplate = control2.getControlTemplate();
        if (controlTemplate instanceof ToggleTemplate) {
            toggleTemplate = (ToggleTemplate) controlTemplate;
        } else {
            if (!(controlTemplate instanceof TemperatureControlTemplate)) {
                Log.e("ControlsUiController", "Unsupported template type: " + controlTemplate);
                return;
            }
            toggleTemplate = (ToggleTemplate) ((TemperatureControlTemplate) controlTemplate).getTemplate();
        }
        this.template = toggleTemplate;
        ControlViewHolder controlViewHolder2 = this.cvh;
        if (controlViewHolder2 == null) {
            controlViewHolder2 = null;
        }
        Drawable drawableFindDrawableByLayerId = ((LayerDrawable) controlViewHolder2.layout.getBackground()).findDrawableByLayerId(R.id.clip_layer);
        if (drawableFindDrawableByLayerId == null) {
            drawableFindDrawableByLayerId = null;
        }
        drawableFindDrawableByLayerId.setLevel(10000);
        ToggleTemplate toggleTemplate2 = this.template;
        if (toggleTemplate2 == null) {
            toggleTemplate2 = null;
        }
        boolean zIsChecked = toggleTemplate2.isChecked();
        ControlViewHolder controlViewHolder3 = this.cvh;
        (controlViewHolder3 != null ? controlViewHolder3 : null).applyRenderInfo$frameworks__base__packages__SystemUI__android_common__SystemUI_core(i, zIsChecked, true);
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
