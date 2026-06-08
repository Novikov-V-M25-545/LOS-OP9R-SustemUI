package androidx.slice.widget;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.ArrayUtils;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceActionImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GridContent extends SliceContent {
    public boolean mAllImages;
    public IconCompat mFirstImage;
    public Point mFirstImageSize;
    public ArrayList mGridContent;
    public boolean mIsLastIndex;
    public int mLargestImageMode;
    public int mMaxCellLineCount;
    public SliceItem mPrimaryAction;
    public SliceItem mSeeMoreItem;
    public SliceItem mTitleItem;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CellContent {
        public final ArrayList mCellItems;
        public SliceItem mContentDescr;
        public final SliceItem mContentIntent;
        public IconCompat mImage;
        public int mImageCount;
        public int mImageMode;
        public SliceItem mOverlayItem;
        public SliceItem mPicker;
        public int mTextCount;
        public SliceItem mTitleItem;
        public final SliceItem mToggleItem;

        public CellContent(SliceItem sliceItem) {
            List listAsList;
            ArrayList arrayList = new ArrayList();
            this.mCellItems = arrayList;
            this.mImageMode = -1;
            String str = sliceItem.mFormat;
            if (ArrayUtils.contains(sliceItem.mHints, "shortcut") || !("slice".equals(str) || "action".equals(str))) {
                String str2 = sliceItem.mFormat;
                if (!"content_description".equals(sliceItem.mSubType) && !sliceItem.hasAnyHints("keywords", "ttl", "last_updated") && ("text".equals(str2) || "long".equals(str2) || "image".equals(str2))) {
                    arrayList.add(sliceItem);
                }
            } else {
                List listAsList2 = Arrays.asList(sliceItem.getSlice().mItems);
                Iterator it = listAsList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        listAsList = null;
                        break;
                    }
                    SliceItem sliceItem2 = (SliceItem) it.next();
                    if ("action".equals(sliceItem2.mFormat) || "slice".equals(sliceItem2.mFormat)) {
                        if (!"date_picker".equals(sliceItem2.mSubType) && !"time_picker".equals(sliceItem2.mSubType)) {
                            listAsList = Arrays.asList(sliceItem2.getSlice().mItems);
                            if (new SliceActionImpl(sliceItem2).isToggle()) {
                                this.mToggleItem = sliceItem2;
                            } else {
                                this.mContentIntent = (SliceItem) listAsList2.get(0);
                            }
                        }
                    }
                }
                if ("action".equals(str)) {
                    this.mContentIntent = sliceItem;
                }
                this.mTextCount = 0;
                this.mImageCount = 0;
                fillCellItems(listAsList2);
                if (this.mTextCount == 0 && this.mImageCount == 0 && listAsList != null) {
                    fillCellItems(listAsList);
                }
            }
            if (this.mPicker != null || this.mCellItems.size() <= 0) {
                return;
            }
            this.mCellItems.size();
        }

        public final void fillCellItems(List list) {
            for (int i = 0; i < list.size(); i++) {
                SliceItem sliceItem = (SliceItem) list.get(i);
                String str = sliceItem.mFormat;
                if (this.mPicker == null && ("date_picker".equals(sliceItem.mSubType) || "time_picker".equals(sliceItem.mSubType))) {
                    this.mPicker = sliceItem;
                } else if ("content_description".equals(sliceItem.mSubType)) {
                    this.mContentDescr = sliceItem;
                } else if (this.mTextCount < 2 && ("text".equals(str) || "long".equals(str))) {
                    SliceItem sliceItem2 = this.mTitleItem;
                    if (sliceItem2 == null || (!ArrayUtils.contains(sliceItem2.mHints, "title") && ArrayUtils.contains(sliceItem.mHints, "title"))) {
                        this.mTitleItem = sliceItem;
                    }
                    if (!ArrayUtils.contains(sliceItem.mHints, "overlay")) {
                        this.mTextCount++;
                        this.mCellItems.add(sliceItem);
                    } else if (this.mOverlayItem == null) {
                        this.mOverlayItem = sliceItem;
                    }
                } else if (this.mImageCount < 1 && "image".equals(sliceItem.mFormat)) {
                    this.mImageMode = SliceActionImpl.parseImageMode(sliceItem);
                    this.mImageCount++;
                    this.mImage = (IconCompat) sliceItem.mObj;
                    this.mCellItems.add(sliceItem);
                }
            }
        }
    }

    public final Point getFirstImageSize(Context context) {
        IconCompat iconCompat = this.mFirstImage;
        if (iconCompat == null) {
            return new Point(-1, -1);
        }
        if (this.mFirstImageSize == null) {
            Drawable drawableLoadDrawable = iconCompat.loadDrawable(context);
            this.mFirstImageSize = new Point(drawableLoadDrawable.getIntrinsicWidth(), drawableLoadDrawable.getIntrinsicHeight());
        }
        return this.mFirstImageSize;
    }

    @Override // androidx.slice.widget.SliceContent
    public final int getHeight(SliceStyle sliceStyle, SliceViewPolicy sliceViewPolicy) {
        int i = sliceStyle.mGridMinHeight;
        sliceViewPolicy.getClass();
        int i2 = 0;
        if (!isValid()) {
            return 0;
        }
        int i3 = this.mLargestImageMode;
        if (!this.mAllImages) {
            boolean z = this.mMaxCellLineCount > 1;
            boolean z2 = this.mFirstImage != null;
            boolean z3 = i3 == 0 || i3 == 5;
            if (i3 == 4) {
                i = ((z ? 2 : 1) * sliceStyle.mGridRawImageTextHeight) + getFirstImageSize(sliceStyle.mContext).y;
            } else if (z) {
                if (z2) {
                    i = sliceStyle.mGridMaxHeight;
                }
            } else if (!z3) {
                i = sliceStyle.mGridImageTextHeight;
            }
        } else if (this.mGridContent.size() == 1) {
            i = sliceStyle.mGridBigPicMaxHeight;
        } else if (i3 != 0) {
            i = i3 == 4 ? getFirstImageSize(sliceStyle.mContext).y : sliceStyle.mGridAllImagesHeight;
        }
        boolean z4 = this.mAllImages;
        int i4 = (z4 && this.mRowIndex == 0) ? sliceStyle.mGridTopPadding : 0;
        if (z4 && this.mIsLastIndex) {
            i2 = sliceStyle.mGridBottomPadding;
        }
        return i + i4 + i2;
    }

    public final boolean isValid() {
        return this.mSliceItem != null && this.mGridContent.size() > 0;
    }

    public final void processContent(CellContent cellContent) {
        IconCompat iconCompat;
        SliceItem sliceItem;
        if (cellContent.mPicker != null || (cellContent.mCellItems.size() > 0 && cellContent.mCellItems.size() <= 3)) {
            if (this.mTitleItem == null && (sliceItem = cellContent.mTitleItem) != null) {
                this.mTitleItem = sliceItem;
            }
            this.mGridContent.add(cellContent);
            if (cellContent.mCellItems.size() != 1 || !"image".equals(((SliceItem) cellContent.mCellItems.get(0)).mFormat)) {
                this.mAllImages = false;
            }
            this.mMaxCellLineCount = Math.max(this.mMaxCellLineCount, cellContent.mTextCount);
            if (this.mFirstImage == null && (iconCompat = cellContent.mImage) != null) {
                this.mFirstImage = iconCompat;
            }
            int i = this.mLargestImageMode;
            this.mLargestImageMode = i == 5 ? cellContent.mImageMode : Math.max(i, cellContent.mImageMode);
        }
    }
}
