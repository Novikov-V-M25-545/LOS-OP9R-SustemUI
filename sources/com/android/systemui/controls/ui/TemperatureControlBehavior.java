package com.android.systemui.controls.ui;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.service.controls.Control;
import android.service.controls.templates.ControlTemplate;
import android.service.controls.templates.TemperatureControlTemplate;
import android.view.View;
import android.view.ViewGroup;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TemperatureControlBehavior implements Behavior {
    public Drawable clipLayer;
    public Control control;
    public ControlViewHolder cvh;
    public Behavior subBehavior;

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.TemperatureControlBehavior$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ TemperatureControlTemplate $template;
        public /* synthetic */ TemperatureControlBehavior this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ControlViewHolder controlViewHolder = this.this$0.cvh;
            ControlActionCoordinatorImpl controlActionCoordinatorImpl = (controlViewHolder != null ? controlViewHolder : null).controlActionCoordinator;
            if (controlViewHolder == null) {
                controlViewHolder = null;
            }
            String templateId = this.$template.getTemplateId();
            Control control = this.this$0.control;
            controlActionCoordinatorImpl.touch(controlViewHolder, templateId, control != null ? control : null);
        }
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public final void bind(ControlWithState controlWithState, int i) {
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
        ControlViewHolder controlViewHolder2 = this.cvh;
        if (controlViewHolder2 == null) {
            controlViewHolder2 = null;
        }
        this.clipLayer = ((LayerDrawable) controlViewHolder2.layout.getBackground()).findDrawableByLayerId(R.id.clip_layer);
        Control control2 = this.control;
        if (control2 == null) {
            control2 = null;
        }
        TemperatureControlTemplate temperatureControlTemplate = (TemperatureControlTemplate) control2.getControlTemplate();
        int currentActiveMode = temperatureControlTemplate.getCurrentActiveMode();
        ControlTemplate template = temperatureControlTemplate.getTemplate();
        if (!Intrinsics.areEqual(template, ControlTemplate.getNoTemplateObject()) && !Intrinsics.areEqual(template, ControlTemplate.getErrorTemplate())) {
            ControlViewHolder controlViewHolder3 = this.cvh;
            ControlViewHolder controlViewHolder4 = controlViewHolder3 != null ? controlViewHolder3 : null;
            Behavior behavior = this.subBehavior;
            if (controlViewHolder3 == null) {
                controlViewHolder3 = null;
            }
            Control control3 = this.control;
            if (control3 == null) {
                control3 = null;
            }
            int status = control3.getStatus();
            Control control4 = this.control;
            this.subBehavior = controlViewHolder4.bindBehavior(behavior, controlViewHolder3.findBehaviorClass(status, template, (control4 != null ? control4 : null).getDeviceType()), currentActiveMode);
            return;
        }
        boolean z = (currentActiveMode == 0 || currentActiveMode == 1) ? false : true;
        Drawable drawable = this.clipLayer;
        if (drawable == null) {
            drawable = null;
        }
        drawable.setLevel(z ? 10000 : 0);
        ControlViewHolder controlViewHolder5 = this.cvh;
        if (controlViewHolder5 == null) {
            controlViewHolder5 = null;
        }
        controlViewHolder5.applyRenderInfo$frameworks__base__packages__SystemUI__android_common__SystemUI_core(currentActiveMode, z, true);
        ControlViewHolder controlViewHolder6 = this.cvh;
        ViewGroup viewGroup = (controlViewHolder6 != null ? controlViewHolder6 : null).layout;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$template = temperatureControlTemplate;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(anonymousClass1);
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public final void initialize(ControlViewHolder controlViewHolder) {
        this.cvh = controlViewHolder;
    }
}
