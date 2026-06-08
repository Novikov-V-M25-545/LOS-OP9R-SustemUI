package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.content.res.TypedArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BadgedImageView;
import com.android.wm.shell.shared.TypefaceUtils$Companion;
import com.android.wm.shell.shared.TypefaceUtils$FontFamily;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleOverflowAdapter extends RecyclerView.Adapter {
    public List mBubbles;
    public Context mContext;
    public BubblePositioner mPositioner;
    public BubbleOverflowContainerView$$ExternalSyntheticLambda1 mPromoteBubbleFromOverflow;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public BadgedImageView iconView;
        public TextView textView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.mBubbles.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        Bubble bubble = (Bubble) ((ArrayList) this.mBubbles).get(i);
        BadgedImageView badgedImageView = viewHolder2.iconView;
        badgedImageView.setRenderedBubble(bubble);
        badgedImageView.removeDotSuppressionFlag(BadgedImageView.SuppressionFlag.FLYOUT_VISIBLE);
        BubbleOverflowAdapter$$ExternalSyntheticLambda0 bubbleOverflowAdapter$$ExternalSyntheticLambda0 = new BubbleOverflowAdapter$$ExternalSyntheticLambda0();
        bubbleOverflowAdapter$$ExternalSyntheticLambda0.f$0 = this;
        bubbleOverflowAdapter$$ExternalSyntheticLambda0.f$1 = bubble;
        VarHandle.storeStoreFence();
        badgedImageView.setOnClickListener(bubbleOverflowAdapter$$ExternalSyntheticLambda0);
        String string = bubble.mTitle;
        if (string == null) {
            string = this.mContext.getResources().getString(R.string.notification_bubble_title);
        }
        badgedImageView.setContentDescription(this.mContext.getResources().getString(R.string.bubble_content_description_single, string, bubble.mAppName));
        badgedImageView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.bubbles.BubbleOverflowAdapter.1
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, BubbleOverflowAdapter.this.mContext.getResources().getString(R.string.bubble_accessibility_action_add_back)));
            }
        });
        ShortcutInfo shortcutInfo = bubble.mShortcutInfo;
        viewHolder2.textView.setText(shortcutInfo != null ? shortcutInfo.getLabel() : bubble.mAppName);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.bubble_overflow_view, viewGroup, false);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(new int[]{android.R.attr.colorBackgroundFloating, android.R.attr.textColorPrimary});
        int iEnsureTextContrast = ContrastColorUtil.ensureTextContrast(typedArrayObtainStyledAttributes.getColor(1, DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT), typedArrayObtainStyledAttributes.getColor(0, -1), true);
        typedArrayObtainStyledAttributes.recycle();
        TextView textView = (TextView) linearLayout.findViewById(R.id.bubble_view_name);
        textView.setTextColor(iEnsureTextContrast);
        TypefaceUtils$Companion.setTypeface$default(textView, TypefaceUtils$FontFamily.GSF_LABEL_LARGE);
        BubblePositioner bubblePositioner = this.mPositioner;
        ViewHolder viewHolder = new ViewHolder(linearLayout);
        BadgedImageView badgedImageView = (BadgedImageView) linearLayout.findViewById(R.id.bubble_view);
        viewHolder.iconView = badgedImageView;
        badgedImageView.initialize(bubblePositioner);
        viewHolder.textView = (TextView) linearLayout.findViewById(R.id.bubble_view_name);
        return viewHolder;
    }
}
