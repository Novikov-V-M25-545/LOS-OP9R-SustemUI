package com.android.systemui.media.taptotransfer.receiver;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import com.android.settingslib.Utils;
import com.android.systemui.surfaceeffects.ripple.RippleShader;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttReceiverRippleController {
    public Context context;
    public float maxRippleHeight;
    public float maxRippleWidth;
    public MediaTttReceiverLogger mediaTttReceiverLogger;
    public WindowManager windowManager;

    /* JADX INFO: renamed from: com.android.systemui.media.taptotransfer.receiver.MediaTttReceiverRippleController$expandRipple$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ boolean $isIconRipple;
        public /* synthetic */ MediaTttReceiverRippleController this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (view == null) {
                return;
            }
            ReceiverChipRippleView receiverChipRippleView = (ReceiverChipRippleView) view;
            if (this.$isIconRipple) {
                MediaTttReceiverRippleController.access$layoutIconRipple(this.this$0, receiverChipRippleView);
            } else {
                this.this$0.layoutRipple(receiverChipRippleView, false);
            }
            receiverChipRippleView.invalidate();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.taptotransfer.receiver.MediaTttReceiverRippleController$expandRipple$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public /* synthetic */ boolean $isIconRipple;
        public /* synthetic */ MediaTttReceiverRippleController this$0;

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            ReceiverChipRippleView receiverChipRippleView = (ReceiverChipRippleView) view;
            if (this.$isIconRipple) {
                MediaTttReceiverRippleController.access$layoutIconRipple(this.this$0, receiverChipRippleView);
            } else {
                this.this$0.layoutRipple(receiverChipRippleView, false);
            }
            MediaTttReceiverLogger mediaTttReceiverLogger = this.this$0.mediaTttReceiverLogger;
            int i = ReceiverChipRippleView.$r8$clinit;
            receiverChipRippleView.duration = 333L;
            receiverChipRippleView.isStarted = true;
            ReceiverChipRippleView$expandRipple$1 receiverChipRippleView$expandRipple$1 = new ReceiverChipRippleView$expandRipple$1();
            receiverChipRippleView$expandRipple$1.$logger = mediaTttReceiverLogger;
            receiverChipRippleView$expandRipple$1.this$0 = receiverChipRippleView;
            VarHandle.storeStoreFence();
            receiverChipRippleView.startRipple(receiverChipRippleView$expandRipple$1);
            mediaTttReceiverLogger.logRippleAnimationStart(receiverChipRippleView.getId(), "expand");
            receiverChipRippleView.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            view.setVisibility(8);
        }
    }

    public static final void access$layoutIconRipple(MediaTttReceiverRippleController mediaTttReceiverRippleController, ReceiverChipRippleView receiverChipRippleView) {
        Rect bounds = mediaTttReceiverRippleController.windowManager.getCurrentWindowMetrics().getBounds();
        float fHeight = bounds.height();
        float fWidth = bounds.width();
        float dimensionPixelSize = mediaTttReceiverRippleController.context.getResources().getDimensionPixelSize(R.dimen.media_ttt_icon_size_receiver) * 0.8f;
        RippleShader rippleShader = receiverChipRippleView.rippleShader;
        if (rippleShader == null) {
            rippleShader = null;
        }
        RippleShader.RippleSize rippleSize = rippleShader.rippleSize;
        rippleSize.setSizeAtProgresses(rippleSize.initialSize, new RippleShader.SizeAtProgress(1.0f, dimensionPixelSize, dimensionPixelSize));
        receiverChipRippleView.setCenter(fWidth * 0.5f, (fHeight - (mediaTttReceiverRippleController.context.getResources().getDimensionPixelSize(R.dimen.media_ttt_icon_size_receiver) * 0.5f)) - mediaTttReceiverRippleController.context.getResources().getDimensionPixelSize(R.dimen.media_ttt_receiver_icon_bottom_margin));
        receiverChipRippleView.setColor(ColorStateList.valueOf(Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColorAccent, 0, mediaTttReceiverRippleController.context)).withLStar(95.0f).getDefaultColor(), 70);
    }

    public final void expandRipple(ReceiverChipRippleView receiverChipRippleView, boolean z) {
        if (receiverChipRippleView.animator.isRunning()) {
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$isIconRipple = z;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        receiverChipRippleView.addOnLayoutChangeListener(anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$isIconRipple = z;
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        receiverChipRippleView.addOnAttachStateChangeListener(anonymousClass2);
    }

    public final void layoutRipple(ReceiverChipRippleView receiverChipRippleView, boolean z) {
        Rect bounds = this.windowManager.getCurrentWindowMetrics().getBounds();
        float fHeight = bounds.height();
        float fWidth = bounds.width();
        if (z) {
            this.maxRippleHeight = fHeight * 2.0f;
            this.maxRippleWidth = 2.0f * fWidth;
        } else {
            this.maxRippleHeight = this.context.getResources().getDimensionPixelSize(R.dimen.media_ttt_icon_size_receiver) * 4.0f;
            this.maxRippleWidth = this.context.getResources().getDimensionPixelSize(R.dimen.media_ttt_icon_size_receiver) * 4.0f;
        }
        float f = this.maxRippleWidth;
        float f2 = this.maxRippleHeight;
        RippleShader rippleShader = receiverChipRippleView.rippleShader;
        if (rippleShader == null) {
            rippleShader = null;
        }
        RippleShader.RippleSize rippleSize = rippleShader.rippleSize;
        rippleSize.setSizeAtProgresses(rippleSize.initialSize, new RippleShader.SizeAtProgress(1.0f, f, f2));
        receiverChipRippleView.setCenter(fWidth * 0.5f, fHeight);
        receiverChipRippleView.setColor(ColorStateList.valueOf(Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColorAccent, 0, this.context)).withLStar(95.0f).getDefaultColor(), 70);
    }
}
