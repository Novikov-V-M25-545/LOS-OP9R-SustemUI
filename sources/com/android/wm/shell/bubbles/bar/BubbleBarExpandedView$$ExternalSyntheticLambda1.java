package com.android.wm.shell.bubbles.bar;

import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.launcher3.icons.BitmapInfo;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.bar.BubbleBarMenuView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleBarExpandedView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public /* synthetic */ BubbleBarExpandedView f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DrawableProvider$Companion$forInfo$1 drawableProvider$Companion$forInfo$1;
        BubbleBarMenuViewController bubbleBarMenuViewController = this.f$0.mMenuViewController;
        BubbleBarMenuView bubbleBarMenuView = bubbleBarMenuViewController.mMenuView;
        BubbleBarExpandedView bubbleBarExpandedView = bubbleBarMenuViewController.mRootView;
        int i = 1;
        if (bubbleBarMenuView == null || bubbleBarMenuViewController.mScrimView == null) {
            int i2 = 0;
            BubbleBarMenuView bubbleBarMenuView2 = (BubbleBarMenuView) LayoutInflater.from(bubbleBarMenuViewController.mContext).inflate(R.layout.bubble_bar_menu_view, (ViewGroup) bubbleBarExpandedView, false);
            bubbleBarMenuViewController.mMenuView = bubbleBarMenuView2;
            BubbleBarMenuViewController$$ExternalSyntheticLambda3 bubbleBarMenuViewController$$ExternalSyntheticLambda3 = new BubbleBarMenuViewController$$ExternalSyntheticLambda3(3);
            bubbleBarMenuViewController$$ExternalSyntheticLambda3.f$0 = bubbleBarMenuViewController;
            VarHandle.storeStoreFence();
            ViewGroup viewGroup = bubbleBarMenuView2.mBubbleSectionView;
            BubbleBarMenuView$$ExternalSyntheticLambda0 bubbleBarMenuView$$ExternalSyntheticLambda0 = new BubbleBarMenuView$$ExternalSyntheticLambda0();
            bubbleBarMenuView$$ExternalSyntheticLambda0.f$0 = bubbleBarMenuViewController$$ExternalSyntheticLambda3;
            VarHandle.storeStoreFence();
            viewGroup.setOnClickListener(bubbleBarMenuView$$ExternalSyntheticLambda0);
            bubbleBarMenuViewController.mMenuView.setElevation(2.0f);
            Bubble bubble = bubbleBarMenuViewController.mBubble;
            int i3 = 2;
            if (bubble != null) {
                BubbleBarMenuView bubbleBarMenuView3 = bubbleBarMenuViewController.mMenuView;
                bubbleBarMenuView3.getClass();
                Icon icon = bubble.mIcon;
                if (icon != null) {
                    bubbleBarMenuView3.mBubbleIconView.setImageIcon(icon);
                } else {
                    bubbleBarMenuView3.mBubbleIconView.setImageBitmap(bubble.mBubbleBitmap);
                }
                bubbleBarMenuView3.mBubbleTitleView.setText(bubble.mTitle);
                BubbleBarMenuView bubbleBarMenuView4 = bubbleBarMenuViewController.mMenuView;
                Bubble bubble2 = bubbleBarMenuViewController.mBubble;
                ArrayList arrayList = new ArrayList();
                Resources resources = bubbleBarMenuViewController.mContext.getResources();
                int color = bubbleBarMenuViewController.mContext.getColor(android.R.color.materialColorOnTertiaryFixed);
                if (bubble2.isChat()) {
                    DrawableProvider$Companion$forResource$1 drawableProvider$Companion$forResource$1 = new DrawableProvider$Companion$forResource$1();
                    drawableProvider$Companion$forResource$1.$resId = R.drawable.bubble_ic_stop_bubble;
                    VarHandle.storeStoreFence();
                    String string = resources.getString(R.string.bubbles_dont_bubble_conversation);
                    BubbleBarMenuViewController$$ExternalSyntheticLambda7 bubbleBarMenuViewController$$ExternalSyntheticLambda7 = new BubbleBarMenuViewController$$ExternalSyntheticLambda7(i2);
                    bubbleBarMenuViewController$$ExternalSyntheticLambda7.f$0 = bubbleBarMenuViewController;
                    bubbleBarMenuViewController$$ExternalSyntheticLambda7.f$1 = bubble2;
                    VarHandle.storeStoreFence();
                    arrayList.add(new BubbleBarMenuView.MenuAction(drawableProvider$Companion$forResource$1, string, color, bubbleBarMenuViewController$$ExternalSyntheticLambda7));
                    BitmapInfo bitmapInfo = bubble2.mRawBadgeBitmap;
                    if (bitmapInfo != null) {
                        drawableProvider$Companion$forInfo$1 = new DrawableProvider$Companion$forInfo$1();
                        drawableProvider$Companion$forInfo$1.$info = bitmapInfo;
                        VarHandle.storeStoreFence();
                    } else {
                        drawableProvider$Companion$forInfo$1 = null;
                    }
                    String string2 = resources.getString(R.string.bubbles_app_settings, bubble2.mAppName);
                    BubbleBarMenuViewController$$ExternalSyntheticLambda7 bubbleBarMenuViewController$$ExternalSyntheticLambda72 = new BubbleBarMenuViewController$$ExternalSyntheticLambda7(i);
                    bubbleBarMenuViewController$$ExternalSyntheticLambda72.f$0 = bubbleBarMenuViewController;
                    bubbleBarMenuViewController$$ExternalSyntheticLambda72.f$1 = bubble2;
                    VarHandle.storeStoreFence();
                    arrayList.add(new BubbleBarMenuView.MenuAction(drawableProvider$Companion$forInfo$1, string2, 0, bubbleBarMenuViewController$$ExternalSyntheticLambda72));
                }
                DrawableProvider$Companion$forResource$1 drawableProvider$Companion$forResource$12 = new DrawableProvider$Companion$forResource$1();
                drawableProvider$Companion$forResource$12.$resId = R.drawable.ic_remove_no_shadow;
                VarHandle.storeStoreFence();
                String string3 = resources.getString(R.string.bubble_dismiss_text);
                BubbleBarMenuViewController$$ExternalSyntheticLambda7 bubbleBarMenuViewController$$ExternalSyntheticLambda73 = new BubbleBarMenuViewController$$ExternalSyntheticLambda7(i3);
                bubbleBarMenuViewController$$ExternalSyntheticLambda73.f$0 = bubbleBarMenuViewController;
                bubbleBarMenuViewController$$ExternalSyntheticLambda73.f$1 = bubble2;
                VarHandle.storeStoreFence();
                arrayList.add(new BubbleBarMenuView.MenuAction(drawableProvider$Companion$forResource$12, string3, color, bubbleBarMenuViewController$$ExternalSyntheticLambda73));
                bubbleBarMenuView4.updateActions(arrayList);
            }
            View view2 = new View(bubbleBarMenuViewController.mContext);
            bubbleBarMenuViewController.mScrimView = view2;
            view2.setImportantForAccessibility(2);
            View view3 = bubbleBarMenuViewController.mScrimView;
            BubbleBarMenuViewController$$ExternalSyntheticLambda6 bubbleBarMenuViewController$$ExternalSyntheticLambda6 = new BubbleBarMenuViewController$$ExternalSyntheticLambda6();
            bubbleBarMenuViewController$$ExternalSyntheticLambda6.f$0 = bubbleBarMenuViewController;
            VarHandle.storeStoreFence();
            view3.setOnClickListener(bubbleBarMenuViewController$$ExternalSyntheticLambda6);
            bubbleBarExpandedView.addView(bubbleBarMenuViewController.mScrimView);
            bubbleBarExpandedView.addView(bubbleBarMenuViewController.mMenuView);
        }
        BubbleBarMenuViewController$$ExternalSyntheticLambda3 bubbleBarMenuViewController$$ExternalSyntheticLambda32 = new BubbleBarMenuViewController$$ExternalSyntheticLambda3(1);
        bubbleBarMenuViewController$$ExternalSyntheticLambda32.f$0 = bubbleBarMenuViewController;
        VarHandle.storeStoreFence();
        bubbleBarMenuViewController.runOnMenuIsMeasured(bubbleBarMenuViewController$$ExternalSyntheticLambda32);
    }
}
