package com.android.systemui.controls.ui;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.graphics.drawable.LayerDrawable;
import android.service.controls.Control;
import android.service.controls.templates.ControlTemplate;
import android.service.controls.templates.TemperatureControlTemplate;
import android.service.controls.templates.ThumbnailTemplate;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.utils.SafeIconLoader;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ThumbnailBehavior implements Behavior {
    public CanUseIconPredicate canUseIconPredicate;
    public Control control;
    public ControlViewHolder cvh;
    public SafeIconLoader safeIconLoader;
    public int shadowColor;
    public float shadowOffsetX;
    public float shadowOffsetY;
    public float shadowRadius;
    public ThumbnailTemplate template;

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ThumbnailBehavior$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ClipDrawable $clipLayer;
        public /* synthetic */ int $colorOffset;
        public /* synthetic */ ThumbnailBehavior this$0;

        /* JADX INFO: renamed from: com.android.systemui.controls.ui.ThumbnailBehavior$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RunnableC01111 implements Runnable {
            public /* synthetic */ ClipDrawable $clipLayer;
            public /* synthetic */ int $colorOffset;
            public /* synthetic */ Drawable $drawable;
            public /* synthetic */ ThumbnailBehavior this$0;

            @Override // java.lang.Runnable
            public final void run() {
                ControlViewHolder controlViewHolder = this.this$0.cvh;
                if (controlViewHolder == null) {
                    controlViewHolder = null;
                }
                float dimensionPixelSize = controlViewHolder.context.getResources().getDimensionPixelSize(R.dimen.control_corner_radius);
                Drawable drawable = this.$drawable;
                if (drawable != null) {
                    ClipDrawable clipDrawable = this.$clipLayer;
                    CornerDrawable cornerDrawable = new CornerDrawable(drawable);
                    cornerDrawable.cornerRadius = dimensionPixelSize;
                    Path path = new Path();
                    cornerDrawable.path = path;
                    RectF rectF = new RectF(cornerDrawable.getBounds());
                    path.reset();
                    path.addRoundRect(rectF, dimensionPixelSize, dimensionPixelSize, Path.Direction.CW);
                    VarHandle.storeStoreFence();
                    clipDrawable.setDrawable(cornerDrawable);
                }
                ClipDrawable clipDrawable2 = this.$clipLayer;
                ControlViewHolder controlViewHolder2 = this.this$0.cvh;
                if (controlViewHolder2 == null) {
                    controlViewHolder2 = null;
                }
                clipDrawable2.setColorFilter(new BlendModeColorFilter(controlViewHolder2.context.getResources().getColor(R.color.control_thumbnail_tint), BlendMode.LUMINOSITY));
                ThumbnailBehavior thumbnailBehavior = this.this$0;
                ControlViewHolder controlViewHolder3 = thumbnailBehavior.cvh;
                if (controlViewHolder3 == null) {
                    controlViewHolder3 = null;
                }
                ThumbnailTemplate thumbnailTemplate = thumbnailBehavior.template;
                controlViewHolder3.applyRenderInfo$frameworks__base__packages__SystemUI__android_common__SystemUI_core(this.$colorOffset, (thumbnailTemplate != null ? thumbnailTemplate : null).isActive(), true);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Drawable drawableLoadDrawableCheckingUriGrant;
            ThumbnailTemplate thumbnailTemplate = this.this$0.template;
            if (thumbnailTemplate == null) {
                thumbnailTemplate = null;
            }
            Icon thumbnail = thumbnailTemplate.getThumbnail();
            if (!((Boolean) this.this$0.canUseIconPredicate.invoke(thumbnail)).booleanValue()) {
                thumbnail = null;
            }
            if (thumbnail != null) {
                SafeIconLoader safeIconLoader = this.this$0.safeIconLoader;
                drawableLoadDrawableCheckingUriGrant = thumbnail.loadDrawableCheckingUriGrant(safeIconLoader.serviceContext, safeIconLoader.iUriGrantsManager, safeIconLoader.serviceUid, safeIconLoader.packageName);
            } else {
                drawableLoadDrawableCheckingUriGrant = null;
            }
            ThumbnailBehavior thumbnailBehavior = this.this$0;
            ControlViewHolder controlViewHolder = thumbnailBehavior.cvh;
            DelayableExecutor delayableExecutor = (controlViewHolder != null ? controlViewHolder : null).uiExecutor;
            ClipDrawable clipDrawable = this.$clipLayer;
            int i = this.$colorOffset;
            RunnableC01111 runnableC01111 = new RunnableC01111();
            runnableC01111.this$0 = thumbnailBehavior;
            runnableC01111.$drawable = drawableLoadDrawableCheckingUriGrant;
            runnableC01111.$clipLayer = clipDrawable;
            runnableC01111.$colorOffset = i;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(runnableC01111);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ThumbnailBehavior$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewOnClickListenerC06391 implements View.OnClickListener {
        public /* synthetic */ ControlViewHolder $cvh;
        public /* synthetic */ ThumbnailBehavior this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ControlViewHolder controlViewHolder = this.$cvh;
            ControlActionCoordinatorImpl controlActionCoordinatorImpl = controlViewHolder.controlActionCoordinator;
            ThumbnailTemplate thumbnailTemplate = this.this$0.template;
            if (thumbnailTemplate == null) {
                thumbnailTemplate = null;
            }
            String templateId = thumbnailTemplate.getTemplateId();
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
        Control control2 = this.control;
        if (control2 == null) {
            control2 = null;
        }
        ControlTemplate controlTemplate = control2.getControlTemplate();
        ThumbnailTemplate thumbnailTemplate = controlTemplate instanceof ThumbnailTemplate ? (ThumbnailTemplate) controlTemplate : null;
        if (thumbnailTemplate == null) {
            Control control3 = this.control;
            if (control3 == null) {
                control3 = null;
            }
            thumbnailTemplate = (ThumbnailTemplate) ((TemperatureControlTemplate) control3.getControlTemplate()).getTemplate();
        }
        this.template = thumbnailTemplate;
        ControlViewHolder controlViewHolder2 = this.cvh;
        if (controlViewHolder2 == null) {
            controlViewHolder2 = null;
        }
        ClipDrawable clipDrawable = (ClipDrawable) ((LayerDrawable) controlViewHolder2.layout.getBackground()).findDrawableByLayerId(R.id.clip_layer);
        ThumbnailTemplate thumbnailTemplate2 = this.template;
        if (thumbnailTemplate2 == null) {
            thumbnailTemplate2 = null;
        }
        clipDrawable.setLevel(thumbnailTemplate2.isActive() ? 10000 : 0);
        ThumbnailTemplate thumbnailTemplate3 = this.template;
        if (thumbnailTemplate3 == null) {
            thumbnailTemplate3 = null;
        }
        if (thumbnailTemplate3.isActive()) {
            ControlViewHolder controlViewHolder3 = this.cvh;
            if (controlViewHolder3 == null) {
                controlViewHolder3 = null;
            }
            controlViewHolder3.title.setVisibility(4);
            ControlViewHolder controlViewHolder4 = this.cvh;
            if (controlViewHolder4 == null) {
                controlViewHolder4 = null;
            }
            controlViewHolder4.subtitle.setVisibility(4);
            ControlViewHolder controlViewHolder5 = this.cvh;
            if (controlViewHolder5 == null) {
                controlViewHolder5 = null;
            }
            controlViewHolder5.status.setShadowLayer(this.shadowOffsetX, this.shadowOffsetY, this.shadowRadius, this.shadowColor);
            ControlViewHolder controlViewHolder6 = this.cvh;
            if (controlViewHolder6 == null) {
                controlViewHolder6 = null;
            }
            DelayableExecutor delayableExecutor = controlViewHolder6.bgExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$clipLayer = clipDrawable;
            anonymousClass1.$colorOffset = i;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
        } else {
            ControlViewHolder controlViewHolder7 = this.cvh;
            if (controlViewHolder7 == null) {
                controlViewHolder7 = null;
            }
            controlViewHolder7.title.setVisibility(0);
            ControlViewHolder controlViewHolder8 = this.cvh;
            if (controlViewHolder8 == null) {
                controlViewHolder8 = null;
            }
            controlViewHolder8.subtitle.setVisibility(0);
            ControlViewHolder controlViewHolder9 = this.cvh;
            if (controlViewHolder9 == null) {
                controlViewHolder9 = null;
            }
            controlViewHolder9.status.setShadowLayer(0.0f, 0.0f, 0.0f, this.shadowColor);
        }
        ControlViewHolder controlViewHolder10 = this.cvh;
        if (controlViewHolder10 == null) {
            controlViewHolder10 = null;
        }
        ThumbnailTemplate thumbnailTemplate4 = this.template;
        controlViewHolder10.applyRenderInfo$frameworks__base__packages__SystemUI__android_common__SystemUI_core(i, (thumbnailTemplate4 != null ? thumbnailTemplate4 : null).isActive(), true);
    }

    @Override // com.android.systemui.controls.ui.Behavior
    public final void initialize(ControlViewHolder controlViewHolder) {
        this.cvh = controlViewHolder;
        TypedValue typedValue = new TypedValue();
        controlViewHolder.context.getResources().getValue(R.dimen.controls_thumbnail_shadow_x, typedValue, true);
        this.shadowOffsetX = typedValue.getFloat();
        controlViewHolder.context.getResources().getValue(R.dimen.controls_thumbnail_shadow_y, typedValue, true);
        this.shadowOffsetY = typedValue.getFloat();
        controlViewHolder.context.getResources().getValue(R.dimen.controls_thumbnail_shadow_radius, typedValue, true);
        this.shadowRadius = typedValue.getFloat();
        this.shadowColor = controlViewHolder.context.getResources().getColor(R.color.control_thumbnail_shadow_color);
        ViewGroup viewGroup = controlViewHolder.layout;
        ViewOnClickListenerC06391 viewOnClickListenerC06391 = new ViewOnClickListenerC06391();
        viewOnClickListenerC06391.$cvh = controlViewHolder;
        viewOnClickListenerC06391.this$0 = this;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(viewOnClickListenerC06391);
    }
}
