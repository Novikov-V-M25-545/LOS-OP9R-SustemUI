package androidx.slice.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import androidx.slice.view.R$styleable;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliceStyle {
    public Context mContext;
    public int mDefaultRowStyleRes;
    public boolean mExpandToAvailableHeight;
    public int mGridAllImagesHeight;
    public int mGridBigPicMaxHeight;
    public int mGridBottomPadding;
    public int mGridImageTextHeight;
    public int mGridMaxHeight;
    public int mGridMinHeight;
    public int mGridRawImageTextHeight;
    public int mGridSubtitleSize;
    public int mGridTitleSize;
    public int mGridTopPadding;
    public int mHeaderSubtitleSize;
    public int mHeaderTitleSize;
    public boolean mHideHeaderRow;
    public float mImageCornerRadius;
    public int mListLargeHeight;
    public int mListMinScrollHeight;
    public SparseArray mResourceToRowStyle;
    public int mRowInlineRangeHeight;
    public int mRowMaxHeight;
    public int mRowMinHeight;
    public int mRowRangeHeight;
    public int mRowSelectionHeight;
    public int mRowSingleTextWithRangeHeight;
    public int mRowSingleTextWithSelectionHeight;
    public int mRowTextWithRangeHeight;
    public int mRowTextWithSelectionHeight;
    public int mSubtitleColor;
    public int mSubtitleSize;
    public int mTintColor;
    public int mTitleColor;
    public int mTitleSize;
    public int mVerticalGridTextPadding;
    public int mVerticalHeaderTextPadding;
    public int mVerticalTextPadding;

    public final DisplayedListItems getListItemsForNonScrollingList(ListContent listContent, int i, SliceViewPolicy sliceViewPolicy) {
        int i2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = listContent.mRowItems;
        if (arrayList2 == null || arrayList2.size() == 0) {
            return new DisplayedListItems(0, arrayList);
        }
        boolean zShouldSkipFirstListItem = shouldSkipFirstListItem(listContent.mRowItems);
        int size = listContent.mRowItems.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = 0;
                break;
            }
            SliceContent sliceContent = (SliceContent) listContent.mRowItems.get(i3);
            if (i3 != 0 || !zShouldSkipFirstListItem) {
                int height = sliceContent.getHeight(this, sliceViewPolicy);
                if (i > 0 && i4 + height > i) {
                    i2 = size - i3;
                    break;
                }
                i4 += height;
                arrayList.add(sliceContent);
            }
            i3++;
        }
        int i5 = zShouldSkipFirstListItem ? 1 : 2;
        if (listContent.mSeeMoreContent != null && arrayList.size() >= i5 && i2 > 0) {
            int height2 = listContent.mSeeMoreContent.getHeight(this, sliceViewPolicy) + i4;
            while (height2 > i && arrayList.size() >= i5) {
                int size2 = arrayList.size() - 1;
                height2 -= ((SliceContent) arrayList.get(size2)).getHeight(this, sliceViewPolicy);
                arrayList.remove(size2);
                i2++;
            }
            if (arrayList.size() >= i5) {
                arrayList.add(listContent.mSeeMoreContent);
            }
        }
        if (arrayList.size() == 0) {
            arrayList.add((SliceContent) listContent.mRowItems.get(0));
        }
        return new DisplayedListItems(i2, arrayList);
    }

    public final int getListItemsHeight(List list, SliceViewPolicy sliceViewPolicy) {
        if (list == null) {
            return 0;
        }
        int height = 0;
        for (int i = 0; i < list.size(); i++) {
            SliceContent sliceContent = (SliceContent) list.get(i);
            if (i != 0 || !shouldSkipFirstListItem(list)) {
                height = sliceContent.getHeight(this, sliceViewPolicy) + height;
            }
        }
        return height;
    }

    public final RowStyle getRowStyle() {
        int i = this.mDefaultRowStyleRes;
        if (i == 0) {
            Context context = this.mContext;
            RowStyle rowStyle = new RowStyle();
            rowStyle.mTitleItemStartPadding = -1;
            rowStyle.mTitleItemEndPadding = -1;
            rowStyle.mContentStartPadding = -1;
            rowStyle.mContentEndPadding = -1;
            rowStyle.mTitleStartPadding = -1;
            rowStyle.mTitleEndPadding = -1;
            rowStyle.mSubContentStartPadding = -1;
            rowStyle.mSubContentEndPadding = -1;
            rowStyle.mEndItemStartPadding = -1;
            rowStyle.mEndItemEndPadding = -1;
            rowStyle.mBottomDividerStartPadding = -1;
            rowStyle.mBottomDividerEndPadding = -1;
            rowStyle.mActionDividerHeight = -1;
            rowStyle.mSeekBarInlineWidth = -1;
            rowStyle.mProgressBarInlineWidth = -1;
            rowStyle.mProgressBarStartPadding = -1;
            rowStyle.mProgressBarEndPadding = -1;
            rowStyle.mTextActionPadding = -1;
            rowStyle.mIconSize = -1;
            rowStyle.mDisableRecyclerViewItemAnimator = false;
            rowStyle.mSliceStyle = this;
            rowStyle.mImageSize = context.getResources().getDimensionPixelSize(R.dimen.abc_slice_small_image_size);
            VarHandle.storeStoreFence();
            return rowStyle;
        }
        RowStyle rowStyle2 = (RowStyle) this.mResourceToRowStyle.get(i);
        if (rowStyle2 != null) {
            return rowStyle2;
        }
        Context context2 = this.mContext;
        RowStyle rowStyle3 = new RowStyle();
        rowStyle3.mTitleItemStartPadding = -1;
        rowStyle3.mTitleItemEndPadding = -1;
        rowStyle3.mContentStartPadding = -1;
        rowStyle3.mContentEndPadding = -1;
        rowStyle3.mTitleStartPadding = -1;
        rowStyle3.mTitleEndPadding = -1;
        rowStyle3.mSubContentStartPadding = -1;
        rowStyle3.mSubContentEndPadding = -1;
        rowStyle3.mEndItemStartPadding = -1;
        rowStyle3.mEndItemEndPadding = -1;
        rowStyle3.mBottomDividerStartPadding = -1;
        rowStyle3.mBottomDividerEndPadding = -1;
        rowStyle3.mActionDividerHeight = -1;
        rowStyle3.mSeekBarInlineWidth = -1;
        rowStyle3.mProgressBarInlineWidth = -1;
        rowStyle3.mProgressBarStartPadding = -1;
        rowStyle3.mProgressBarEndPadding = -1;
        rowStyle3.mTextActionPadding = -1;
        rowStyle3.mIconSize = -1;
        rowStyle3.mDisableRecyclerViewItemAnimator = false;
        rowStyle3.mSliceStyle = this;
        TypedArray typedArrayObtainStyledAttributes = context2.getTheme().obtainStyledAttributes(i, R$styleable.RowStyle);
        try {
            rowStyle3.mTitleItemStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(22, -1.0f);
            rowStyle3.mTitleItemEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(21, -1.0f);
            rowStyle3.mContentStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(4, -1.0f);
            rowStyle3.mContentEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(3, -1.0f);
            rowStyle3.mTitleStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(23, -1.0f);
            rowStyle3.mTitleEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(20, -1.0f);
            rowStyle3.mSubContentStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(15, -1.0f);
            rowStyle3.mSubContentEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(14, -1.0f);
            rowStyle3.mEndItemStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(7, -1.0f);
            rowStyle3.mEndItemEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(6, -1.0f);
            rowStyle3.mBottomDividerStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
            rowStyle3.mBottomDividerEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
            rowStyle3.mActionDividerHeight = (int) typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
            rowStyle3.mSeekBarInlineWidth = (int) typedArrayObtainStyledAttributes.getDimension(13, -1.0f);
            rowStyle3.mProgressBarInlineWidth = (int) typedArrayObtainStyledAttributes.getDimension(11, -1.0f);
            rowStyle3.mProgressBarStartPadding = (int) typedArrayObtainStyledAttributes.getDimension(12, -1.0f);
            rowStyle3.mProgressBarEndPadding = (int) typedArrayObtainStyledAttributes.getDimension(10, -1.0f);
            rowStyle3.mTextActionPadding = (int) typedArrayObtainStyledAttributes.getDimension(17, 10.0f);
            rowStyle3.mIconSize = (int) typedArrayObtainStyledAttributes.getDimension(8, -1.0f);
            rowStyle3.mDisableRecyclerViewItemAnimator = typedArrayObtainStyledAttributes.getBoolean(5, false);
            rowStyle3.mImageSize = (int) typedArrayObtainStyledAttributes.getDimension(9, context2.getResources().getDimensionPixelSize(R.dimen.abc_slice_small_image_size));
            rowStyle3.mTintColor = typedArrayObtainStyledAttributes.hasValue(18) ? Integer.valueOf(typedArrayObtainStyledAttributes.getColor(18, 0)) : null;
            rowStyle3.mTitleColor = typedArrayObtainStyledAttributes.hasValue(19) ? Integer.valueOf(typedArrayObtainStyledAttributes.getColor(19, 0)) : null;
            rowStyle3.mSubtitleColor = typedArrayObtainStyledAttributes.hasValue(16) ? Integer.valueOf(typedArrayObtainStyledAttributes.getColor(16, 0)) : null;
            typedArrayObtainStyledAttributes.recycle();
            VarHandle.storeStoreFence();
            this.mResourceToRowStyle.put(i, rowStyle3);
            return rowStyle3;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final boolean shouldSkipFirstListItem(List list) {
        return this.mHideHeaderRow && list.size() > 1 && (list.get(0) instanceof RowContent) && ((RowContent) list.get(0)).mIsHeader;
    }
}
