package com.android.wm.shell.bubbles.bar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.TypefaceUtils$Companion;
import com.android.wm.shell.shared.TypefaceUtils$FontFamily;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class BubbleBarMenuView extends LinearLayout {
    public static final /* synthetic */ int $r8$clinit = 0;
    public ViewGroup mActionsSectionView;
    public ImageView mBubbleDismissIconView;
    public ImageView mBubbleIconView;
    public ViewGroup mBubbleSectionView;
    public TextView mBubbleTitleView;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MenuAction {
        public final DrawableProvider mIcon;
        public final View.OnClickListener mOnClick;
        public final int mTint;
        public final String mTitle;

        public MenuAction(DrawableProvider drawableProvider, String str, int i, View.OnClickListener onClickListener) {
            this.mIcon = drawableProvider;
            this.mTitle = str;
            this.mTint = i;
            this.mOnClick = onClickListener;
        }
    }

    public BubbleBarMenuView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final float getAlpha() {
        return this.mBubbleSectionView.getAlpha();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mBubbleSectionView = (ViewGroup) findViewById(R.id.bubble_bar_manage_menu_bubble_section);
        this.mActionsSectionView = (ViewGroup) findViewById(R.id.bubble_bar_manage_menu_actions_section);
        this.mBubbleIconView = (ImageView) findViewById(R.id.bubble_bar_manage_menu_bubble_icon);
        TextView textView = (TextView) findViewById(R.id.bubble_bar_manage_menu_bubble_title);
        this.mBubbleTitleView = textView;
        TypefaceUtils$Companion.setTypeface$default(textView, TypefaceUtils$FontFamily.GSF_TITLE_MEDIUM);
        this.mBubbleDismissIconView = (ImageView) findViewById(R.id.bubble_bar_manage_menu_dismiss_icon);
        this.mActionsSectionView.getBackground().setTint(((LinearLayout) this).mContext.getColor(android.R.color.materialColorSurfaceVariant));
        this.mBubbleDismissIconView.setImageTintList(ColorStateList.valueOf(((LinearLayout) this).mContext.getColor(android.R.color.materialColorOnTertiaryFixed)));
        this.mBubbleSectionView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarMenuView.1
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, BubbleBarMenuView.this.getResources().getString(R.string.bubble_accessibility_action_collapse_menu)));
            }
        });
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        this.mBubbleSectionView.setAlpha(f);
        this.mActionsSectionView.setAlpha(f);
    }

    public final void updateActions(ArrayList arrayList) {
        this.mActionsSectionView.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(((LinearLayout) this).mContext);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            MenuAction menuAction = (MenuAction) obj;
            BubbleBarMenuItemView bubbleBarMenuItemView = (BubbleBarMenuItemView) layoutInflaterFrom.inflate(R.layout.bubble_bar_menu_item, this.mActionsSectionView, false);
            DrawableProvider drawableProvider = menuAction.mIcon;
            String str = menuAction.mTitle;
            int i2 = menuAction.mTint;
            Drawable drawable = drawableProvider == null ? null : drawableProvider.getDrawable(bubbleBarMenuItemView.getContext());
            if (i2 == 0) {
                bubbleBarMenuItemView.mTextView.setTextColor(bubbleBarMenuItemView.getContext().getColor(android.R.color.materialColorOnTertiaryFixed));
            } else {
                if (drawable != null) {
                    bubbleBarMenuItemView.getClass();
                    drawable.mutate();
                    drawable.setTint(i2);
                }
                bubbleBarMenuItemView.mTextView.setTextColor(i2);
            }
            bubbleBarMenuItemView.mImageView.setImageDrawable(drawable);
            bubbleBarMenuItemView.mTextView.setText(str);
            bubbleBarMenuItemView.setOnClickListener(menuAction.mOnClick);
            this.mActionsSectionView.addView(bubbleBarMenuItemView);
        }
    }

    public BubbleBarMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BubbleBarMenuView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public BubbleBarMenuView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
