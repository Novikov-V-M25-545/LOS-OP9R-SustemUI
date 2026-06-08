package androidx.slice.widget;

import androidx.slice.ArrayUtils;
import androidx.slice.SliceItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RowContent extends SliceContent {
    public final ArrayList mEndItems;
    public boolean mIsHeader;
    public final int mLineCount;
    public final SliceItem mPrimaryAction;
    public final SliceItem mRange;
    public final SliceItem mSelection;
    public boolean mShowActionDivider;
    public boolean mShowBottomDivider;
    public boolean mShowTitleItems;
    public final SliceItem mStartItem;
    public final SliceItem mSubtitleItem;
    public final SliceItem mSummaryItem;
    public final SliceItem mTitleItem;
    public final ArrayList mToggleItems;

    /* JADX WARN: Removed duplicated region for block: B:40:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public RowContent(androidx.slice.SliceItem r12, int r13) {
        /*
            Method dump skipped, instruction units count: 679
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.RowContent.<init>(androidx.slice.SliceItem, int):void");
    }

    public static ArrayList filterInvalidItems(SliceItem sliceItem) {
        ArrayList arrayList = new ArrayList();
        for (SliceItem sliceItem2 : Arrays.asList(sliceItem.getSlice().mItems)) {
            if (isValidRowContent(sliceItem, sliceItem2)) {
                arrayList.add(sliceItem2);
            }
        }
        return arrayList;
    }

    public static boolean isValidRow(SliceItem sliceItem) {
        if (sliceItem == null) {
            return false;
        }
        if ("slice".equals(sliceItem.mFormat) || "action".equals(sliceItem.mFormat)) {
            List listAsList = Arrays.asList(sliceItem.getSlice().mItems);
            if (ArrayUtils.contains(sliceItem.mHints, "see_more") && listAsList.isEmpty()) {
                return true;
            }
            for (int i = 0; i < listAsList.size(); i++) {
                if (isValidRowContent(sliceItem, (SliceItem) listAsList.get(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isValidRowContent(SliceItem sliceItem, SliceItem sliceItem2) {
        if (sliceItem2.hasAnyHints("keywords", "ttl", "last_updated", "horizontal") || "content_description".equals(sliceItem2.mSubType) || "selection_option_key".equals(sliceItem2.mSubType) || "selection_option_value".equals(sliceItem2.mSubType)) {
            return false;
        }
        String str = sliceItem2.mFormat;
        if ("image".equals(str) || "text".equals(str) || "long".equals(str) || "action".equals(str) || "input".equals(str) || "slice".equals(str)) {
            return true;
        }
        return "int".equals(str) && "range".equals(sliceItem.mSubType);
    }

    @Override // androidx.slice.widget.SliceContent
    public final int getHeight(SliceStyle sliceStyle, SliceViewPolicy sliceViewPolicy) {
        int i;
        int i2;
        sliceStyle.getClass();
        int i3 = sliceViewPolicy.mMaxSmallHeight;
        if (i3 <= 0) {
            i3 = sliceStyle.mRowMaxHeight;
        }
        if (this.mRange != null) {
            if (((!this.mIsHeader || this.mShowTitleItems) ? this.mStartItem : null) != null) {
                return sliceStyle.mRowInlineRangeHeight;
            }
            int i4 = this.mLineCount;
            i = i4 == 0 ? 0 : i4 > 1 ? sliceStyle.mRowTextWithRangeHeight : sliceStyle.mRowSingleTextWithRangeHeight;
            i2 = sliceStyle.mRowRangeHeight;
        } else {
            if (this.mSelection == null) {
                return (this.mLineCount > 1 || this.mIsHeader) ? i3 : sliceStyle.mRowMinHeight;
            }
            i = this.mLineCount > 1 ? sliceStyle.mRowTextWithSelectionHeight : sliceStyle.mRowSingleTextWithSelectionHeight;
            i2 = sliceStyle.mRowSelectionHeight;
        }
        return i + i2;
    }

    public final SliceItem getInputRangeThumb() {
        SliceItem sliceItem = this.mRange;
        if (sliceItem == null) {
            return null;
        }
        List listAsList = Arrays.asList(sliceItem.getSlice().mItems);
        for (int i = 0; i < listAsList.size(); i++) {
            if ("image".equals(((SliceItem) listAsList.get(i)).mFormat)) {
                return (SliceItem) listAsList.get(i);
            }
        }
        return null;
    }

    public final boolean isDefaultSeeMore() {
        return "action".equals(this.mSliceItem.mFormat) && ArrayUtils.contains(this.mSliceItem.getSlice().mHints, "see_more") && Arrays.asList(this.mSliceItem.getSlice().mItems).isEmpty();
    }

    public final boolean isValid() {
        if (this.mSliceItem != null) {
            return (this.mStartItem == null && this.mPrimaryAction == null && this.mTitleItem == null && this.mSubtitleItem == null && this.mEndItems.size() <= 0 && this.mRange == null && this.mSelection == null && !isDefaultSeeMore()) ? false : true;
        }
        return false;
    }
}
