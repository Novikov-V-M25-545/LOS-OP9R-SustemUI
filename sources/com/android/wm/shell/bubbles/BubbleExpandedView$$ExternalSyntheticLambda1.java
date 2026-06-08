package com.android.wm.shell.bubbles;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.TouchDelegate;
import androidx.recyclerview.widget.RecyclerView;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BubbleExpandedView;
import com.android.wm.shell.bubbles.BubbleOverflowContainerView;
import com.android.wm.shell.shared.TypefaceUtils$Companion;
import com.android.wm.shell.shared.TypefaceUtils$FontFamily;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleExpandedView$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleExpandedView f$0;

    public /* synthetic */ BubbleExpandedView$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        BubbleExpandedView bubbleExpandedView = this.f$0;
        switch (i) {
            case 0:
                BubbleExpandedView.AnonymousClass1 anonymousClass1 = BubbleExpandedView.BOTTOM_CLIP_PROPERTY;
                int dimensionPixelSize = bubbleExpandedView.getResources().getDimensionPixelSize(R.dimen.bubble_manage_button_touch_area_height);
                Rect rect = new Rect();
                bubbleExpandedView.mManageButton.getHitRect(rect);
                int iHeight = (dimensionPixelSize - rect.height()) / 2;
                rect.top -= iHeight;
                rect.bottom += iHeight;
                bubbleExpandedView.setTouchDelegate(new TouchDelegate(rect, bubbleExpandedView.mManageButton));
                break;
            case 1:
                TaskView taskView = bubbleExpandedView.mTaskView;
                if (taskView != null) {
                    taskView.onLocationChanged();
                }
                break;
            default:
                BubbleOverflowContainerView bubbleOverflowContainerView = bubbleExpandedView.mOverflowView;
                bubbleOverflowContainerView.requestFocus();
                Resources resources = bubbleOverflowContainerView.getResources();
                int iRound = Math.round(bubbleOverflowContainerView.getWidth() / resources.getDimension(R.dimen.bubble_name_width));
                if (iRound <= 0) {
                    iRound = resources.getInteger(R.integer.bubbles_overflow_columns);
                }
                RecyclerView recyclerView = bubbleOverflowContainerView.mRecyclerView;
                bubbleOverflowContainerView.getContext();
                recyclerView.setLayoutManager(new BubbleOverflowContainerView.OverflowGridLayoutManager(iRound));
                if (bubbleOverflowContainerView.mRecyclerView.mItemDecorations.size() == 0) {
                    RecyclerView recyclerView2 = bubbleOverflowContainerView.mRecyclerView;
                    BubbleOverflowContainerView.OverflowItemDecoration overflowItemDecoration = new BubbleOverflowContainerView.OverflowItemDecoration();
                    overflowItemDecoration.this$0 = bubbleOverflowContainerView;
                    VarHandle.storeStoreFence();
                    recyclerView2.addItemDecoration(overflowItemDecoration);
                }
                Context context = bubbleOverflowContainerView.getContext();
                List list = bubbleOverflowContainerView.mOverflowBubbles;
                BubbleExpandedViewManager bubbleExpandedViewManager = bubbleOverflowContainerView.mExpandedViewManager;
                Objects.requireNonNull(bubbleExpandedViewManager);
                BubbleOverflowContainerView$$ExternalSyntheticLambda1 bubbleOverflowContainerView$$ExternalSyntheticLambda1 = new BubbleOverflowContainerView$$ExternalSyntheticLambda1();
                bubbleOverflowContainerView$$ExternalSyntheticLambda1.f$0 = bubbleExpandedViewManager;
                VarHandle.storeStoreFence();
                BubblePositioner bubblePositioner = bubbleOverflowContainerView.mPositioner;
                BubbleOverflowAdapter bubbleOverflowAdapter = new BubbleOverflowAdapter();
                bubbleOverflowAdapter.mContext = context;
                bubbleOverflowAdapter.mBubbles = list;
                bubbleOverflowAdapter.mPromoteBubbleFromOverflow = bubbleOverflowContainerView$$ExternalSyntheticLambda1;
                bubbleOverflowAdapter.mPositioner = bubblePositioner;
                bubbleOverflowContainerView.mAdapter = bubbleOverflowAdapter;
                bubbleOverflowContainerView.mRecyclerView.setAdapter(bubbleOverflowAdapter);
                bubbleOverflowContainerView.mOverflowBubbles.clear();
                bubbleOverflowContainerView.mOverflowBubbles.addAll(((BubbleExpandedViewManager$Companion$fromBubbleController$1) bubbleOverflowContainerView.mExpandedViewManager).$controller.mBubbleData.getOverflowBubbles());
                bubbleOverflowContainerView.mAdapter.notifyDataSetChanged();
                ((BubbleExpandedViewManager$Companion$fromBubbleController$1) bubbleOverflowContainerView.mExpandedViewManager).$controller.mOverflowListener = bubbleOverflowContainerView.mDataListener;
                bubbleOverflowContainerView.updateEmptyStateVisibility();
                Resources resources2 = bubbleOverflowContainerView.getResources();
                boolean z = (resources2.getConfiguration().uiMode & 48) == 32;
                bubbleOverflowContainerView.mHorizontalMargin = resources2.getDimensionPixelSize(R.dimen.bubble_overflow_item_padding_horizontal);
                bubbleOverflowContainerView.mVerticalMargin = resources2.getDimensionPixelSize(R.dimen.bubble_overflow_item_padding_vertical);
                RecyclerView recyclerView3 = bubbleOverflowContainerView.mRecyclerView;
                if (recyclerView3 != null) {
                    recyclerView3.invalidateItemDecorations();
                }
                bubbleOverflowContainerView.mEmptyStateImage.setImageDrawable(z ? resources2.getDrawable(R.drawable.bubble_ic_empty_overflow_dark) : resources2.getDrawable(R.drawable.bubble_ic_empty_overflow_light));
                bubbleOverflowContainerView.findViewById(R.id.bubble_overflow_container).setBackgroundColor(z ? resources2.getColor(R.color.bubbles_dark) : resources2.getColor(R.color.bubbles_light));
                int color = bubbleOverflowContainerView.getContext().getColor(android.R.color.materialColorSurfaceVariant);
                int color2 = bubbleOverflowContainerView.getContext().getColor(android.R.color.materialColorOnTertiaryFixed);
                bubbleOverflowContainerView.setBackgroundColor(color);
                bubbleOverflowContainerView.mEmptyStateTitle.setTextColor(color2);
                bubbleOverflowContainerView.mEmptyStateSubtitle.setTextColor(color2);
                TypefaceUtils$Companion.setTypeface$default(bubbleOverflowContainerView.mEmptyStateTitle, TypefaceUtils$FontFamily.GSF_BODY_MEDIUM_EMPHASIZED);
                TypefaceUtils$Companion.setTypeface$default(bubbleOverflowContainerView.mEmptyStateSubtitle, TypefaceUtils$FontFamily.GSF_BODY_MEDIUM);
                break;
        }
    }
}
