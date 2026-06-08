package com.android.keyguard;

import android.R;
import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.android.systemui.bouncer.shared.constants.PinBouncerConstants;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class PinShapeHintingView extends LinearLayout implements PinShapeInput {
    public final int mDotDiameter;
    public final int mPinLength;
    public final PinShapeAdapter mPinShapeAdapter;
    public int mPosition;

    public PinShapeHintingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        getContext().getColor(R.color.materialColorOnTertiaryFixedVariant);
        this.mPosition = 0;
        this.mPinShapeAdapter = new PinShapeAdapter(context);
        this.mPinLength = 6;
        this.mDotDiameter = context.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.password_shape_size);
        for (int i = 0; i < this.mPinLength; i++) {
            ImageView imageView = new ImageView(context, attributeSet);
            int i2 = this.mDotDiameter;
            imageView.setLayoutParams(new LinearLayout.LayoutParams(i2, i2));
            imageView.setImageResource(PinBouncerConstants.pinDotAvd);
            if (imageView.getDrawable() != null) {
                Drawable drawable = imageView.getDrawable();
                Context context2 = ((LinearLayout) this).mContext;
                int i3 = PinBouncerConstants.Color.digit;
                drawable.setTint(context2.getColor(R.color.materialColorOnTertiaryFixed));
            }
            addView(imageView);
        }
    }

    public static void setAnimatedDrawable(ImageView imageView, int i, int i2) {
        imageView.setImageResource(i);
        if (imageView.getDrawable() != null) {
            imageView.getDrawable().setTint(i2);
        }
        if (imageView.getDrawable() instanceof AnimatedVectorDrawable) {
            ((AnimatedVectorDrawable) imageView.getDrawable()).start();
        }
    }

    @Override // com.android.keyguard.PinShapeInput
    public final void append() {
        int i = this.mPosition;
        if (i == 6) {
            return;
        }
        ImageView imageView = (ImageView) getChildAt(i);
        int shape = this.mPinShapeAdapter.getShape(this.mPosition);
        Context context = ((LinearLayout) this).mContext;
        int i2 = PinBouncerConstants.Color.digit;
        setAnimatedDrawable(imageView, shape, context.getColor(R.color.materialColorOnTertiaryFixed));
        this.mPosition++;
    }

    @Override // com.android.keyguard.PinShapeInput
    public final void delete() {
        int i = this.mPosition;
        if (i == 0) {
            return;
        }
        int i2 = i - 1;
        this.mPosition = i2;
        ImageView imageView = (ImageView) getChildAt(i2);
        int i3 = PinBouncerConstants.pinDeleteAvd;
        Context context = ((LinearLayout) this).mContext;
        int i4 = PinBouncerConstants.Color.digit;
        setAnimatedDrawable(imageView, i3, context.getColor(R.color.materialColorOnTertiaryFixed));
    }

    @Override // com.android.keyguard.PinShapeInput
    public final void reset() {
        int i = this.mPosition;
        for (int i2 = 0; i2 < i; i2++) {
            delete();
        }
        this.mPosition = 0;
    }

    @Override // com.android.keyguard.PinShapeInput
    public final View getView() {
        return this;
    }

    @Override // com.android.keyguard.PinShapeInput
    public final void setDrawColor(int i) {
    }
}
