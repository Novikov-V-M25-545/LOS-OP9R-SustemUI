package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.settingslib.widget.theme.R$styleable;
import com.android.wm.shell.R;
import com.google.android.material.button.MaterialButton;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CollapsableTextView extends ConstraintLayout {
    public final LinearLayout collapseButton;
    public final ImageView collapseButtonIcon;
    public final CollapseButtonResources collapseButtonResources;
    public final TextView collapseButtonText;
    public boolean isCollapsable;
    public boolean isCollapsed;
    public boolean isLearnMoreEnabled;
    public final LinkableTextView learnMoreTextView;
    public int minLines;
    public final TextView titleTextView;

    /* JADX INFO: renamed from: com.android.settingslib.widget.CollapsableTextView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ CollapsableTextView this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CollapsableTextView collapsableTextView = this.this$0;
            collapsableTextView.isCollapsed = !collapsableTextView.isCollapsed;
            collapsableTextView.updateView();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CollapseButtonResources {
        public Drawable collapseIcon;
        public String collapseText;
        public Drawable expandIcon;
        public String expandText;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CollapseButtonResources)) {
                return false;
            }
            CollapseButtonResources collapseButtonResources = (CollapseButtonResources) obj;
            return Intrinsics.areEqual(this.collapseIcon, collapseButtonResources.collapseIcon) && Intrinsics.areEqual(this.expandIcon, collapseButtonResources.expandIcon) && Intrinsics.areEqual(this.collapseText, collapseButtonResources.collapseText) && Intrinsics.areEqual(this.expandText, collapseButtonResources.expandText);
        }

        public final int hashCode() {
            return this.expandText.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.expandIcon.hashCode() + (this.collapseIcon.hashCode() * 31)) * 31, this.collapseText, 31);
        }

        public final String toString() {
            return "CollapseButtonResources(collapseIcon=" + this.collapseIcon + ", expandIcon=" + this.expandIcon + ", collapseText=" + this.collapseText + ", expandText=" + this.expandText + ")";
        }
    }

    public CollapsableTextView(Context context) {
        this(context, null, 0, 6, null);
    }

    public static void centerHorizontally(View view) {
        if (view instanceof MaterialButton) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ((MaterialButton) view).getLayoutParams();
            layoutParams.startToStart = 0;
            layoutParams.endToEnd = 0;
        } else if (view instanceof TextView) {
            TextView textView = (TextView) view;
            textView.setGravity(17);
            textView.setTextAlignment(4);
        } else {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.startToStart = 0;
            layoutParams2.endToEnd = 0;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        updateView();
    }

    public final void updateView() {
        if (this.isCollapsed) {
            ImageView imageView = this.collapseButtonIcon;
            if (imageView != null) {
                imageView.setImageDrawable(this.collapseButtonResources.expandIcon);
            }
            TextView textView = this.collapseButtonText;
            if (textView != null) {
                textView.setText(this.collapseButtonResources.expandText);
            }
            this.titleTextView.setMaxLines(this.minLines);
            this.titleTextView.setEllipsize(null);
            this.titleTextView.setScrollBarSize(0);
        } else {
            ImageView imageView2 = this.collapseButtonIcon;
            if (imageView2 != null) {
                imageView2.setImageDrawable(this.collapseButtonResources.collapseIcon);
            }
            TextView textView2 = this.collapseButtonText;
            if (textView2 != null) {
                textView2.setText(this.collapseButtonResources.collapseText);
            }
            this.titleTextView.setMaxLines(50);
            this.titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        }
        this.collapseButton.setVisibility((!this.isCollapsable || this.titleTextView.getLineCount() <= this.minLines) ? 8 : 0);
        this.learnMoreTextView.setVisibility((!this.isLearnMoreEnabled || this.isCollapsed) ? 8 : 0);
    }

    public CollapsableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ CollapsableTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public CollapsableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isCollapsable = true;
        this.minLines = 2;
        LayoutInflater.from(context).inflate(R.layout.settingslib_expressive_collapsable_textview, this);
        TextView textView = (TextView) findViewById(android.R.id.title);
        this.titleTextView = textView;
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.collapse_button);
        this.collapseButton = linearLayout;
        this.collapseButtonIcon = (ImageView) linearLayout.findViewById(android.R.id.icon1);
        this.collapseButtonText = (TextView) linearLayout.findViewById(android.R.id.text1);
        LinkableTextView linkableTextView = (LinkableTextView) findViewById(R.id.settingslib_expressive_learn_more);
        this.learnMoreTextView = linkableTextView;
        Drawable drawable = context.getDrawable(R.drawable.settingslib_expressive_icon_collapse);
        drawable.getClass();
        Drawable drawable2 = context.getDrawable(R.drawable.settingslib_expressive_icon_expand);
        drawable2.getClass();
        String string = context.getString(R.string.settingslib_expressive_text_collapse);
        String string2 = context.getString(R.string.settingslib_expressive_text_expand);
        CollapseButtonResources collapseButtonResources = new CollapseButtonResources();
        collapseButtonResources.collapseIcon = drawable;
        collapseButtonResources.expandIcon = drawable2;
        collapseButtonResources.collapseText = string;
        collapseButtonResources.expandText = string2;
        VarHandle.storeStoreFence();
        this.collapseButtonResources = collapseButtonResources;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(anonymousClass1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CollapsableTextView, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(0, 8388611);
        if (i2 == 1 || i2 == 16 || i2 == 17) {
            centerHorizontally(textView);
            centerHorizontally(linearLayout);
            centerHorizontally(linkableTextView);
        }
        this.isCollapsable = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.minLines = typedArrayObtainStyledAttributes.getInt(1, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
