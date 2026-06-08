package com.android.systemui.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import com.android.systemui.res.R$styleable;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class DelayableMarqueeTextView extends SafeMarqueeTextView {
    public final DelayableMarqueeTextView$enableMarquee$1 enableMarquee;
    public boolean marqueeBlocked;
    public final long marqueeDelay;
    public boolean wantsMarquee;

    public DelayableMarqueeTextView(Context context) {
        this(context, null, 0, 0, 14, null);
    }

    @Override // com.android.systemui.util.SafeMarqueeTextView
    public final void startMarquee() {
        if (isSelected()) {
            this.wantsMarquee = true;
            if (!this.marqueeBlocked) {
                super.startMarquee();
                return;
            }
            Handler handler = getHandler();
            if (handler == null || handler.hasCallbacks(this.enableMarquee)) {
                return;
            }
            postDelayed(this.enableMarquee, this.marqueeDelay);
        }
    }

    @Override // com.android.systemui.util.SafeMarqueeTextView
    public final void stopMarquee() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.enableMarquee);
        }
        this.wantsMarquee = false;
        this.marqueeBlocked = true;
        super.stopMarquee();
    }

    public DelayableMarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public DelayableMarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public DelayableMarqueeTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.marqueeDelay = 2000L;
        this.marqueeBlocked = true;
        DelayableMarqueeTextView$enableMarquee$1 delayableMarqueeTextView$enableMarquee$1 = new DelayableMarqueeTextView$enableMarquee$1();
        delayableMarqueeTextView$enableMarquee$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.enableMarquee = delayableMarqueeTextView$enableMarquee$1;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.DelayableMarqueeTextView, i, i2);
        this.marqueeDelay = typedArrayObtainStyledAttributes.getInteger(0, 2000);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* synthetic */ DelayableMarqueeTextView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
