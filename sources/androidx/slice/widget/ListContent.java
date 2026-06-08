package androidx.slice.widget;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.ArrayUtils;
import androidx.slice.Slice;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceAction;
import androidx.slice.core.SliceActionImpl;
import androidx.slice.core.SliceQuery;
import androidx.slice.widget.GridContent;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ListContent extends SliceContent {
    public final RowContent mHeaderContent;
    public final SliceActionImpl mPrimaryAction;
    public final ArrayList mRowItems;
    public final RowContent mSeeMoreContent;
    public final List mSliceActions;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.graphics.Point, androidx.core.graphics.drawable.IconCompat, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [androidx.slice.core.SliceActionImpl] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public ListContent(Slice slice) {
        ArrayList arrayList;
        ?? r2;
        SliceActionImpl sliceActionImpl;
        List list;
        List listAsList;
        ?? r3 = 0;
        if (slice != null) {
            init(new SliceItem(slice, "slice", (String) null, Arrays.asList(slice.mHints)));
            this.mRowIndex = -1;
        }
        this.mRowItems = new ArrayList();
        if (this.mSliceItem == null || slice == null) {
            return;
        }
        SliceItem sliceItemFind = SliceQuery.find(slice, "slice", "actions");
        List listFindAll = sliceItemFind != null ? SliceQuery.findAll(sliceItemFind, "slice", new String[]{"actions", "shortcut"}, null) : null;
        int i = 0;
        if (listFindAll != null) {
            arrayList = new ArrayList(listFindAll.size());
            for (int i2 = 0; i2 < listFindAll.size(); i2++) {
                arrayList.add(new SliceActionImpl((SliceItem) listFindAll.get(i2)));
            }
        } else {
            arrayList = null;
        }
        this.mSliceActions = arrayList;
        SliceItem sliceItemFind2 = SliceQuery.find(slice, "slice", (String[]) null, new String[]{"list_item", "shortcut", "actions", "keywords", "ttl", "last_updated", "horizontal", "selection_option"});
        sliceItemFind2 = (sliceItemFind2 == null || !"slice".equals(sliceItemFind2.mFormat) || sliceItemFind2.hasAnyHints("actions", "keywords", "see_more") || SliceQuery.find(sliceItemFind2, "text", (String) null) == null) ? null : sliceItemFind2;
        if (sliceItemFind2 != null) {
            RowContent rowContent = new RowContent(sliceItemFind2, 0);
            this.mHeaderContent = rowContent;
            this.mRowItems.add(rowContent);
        }
        SliceItem sliceItemFindTopLevelItem = SliceQuery.findTopLevelItem(slice, null, null, new String[]{"see_more"});
        if (sliceItemFindTopLevelItem == null || !"slice".equals(sliceItemFindTopLevelItem.mFormat)) {
            sliceItemFindTopLevelItem = null;
        } else {
            List listAsList2 = Arrays.asList(sliceItemFindTopLevelItem.getSlice().mItems);
            if (listAsList2.size() == 1 && "action".equals(((SliceItem) listAsList2.get(0)).mFormat)) {
                sliceItemFindTopLevelItem = (SliceItem) listAsList2.get(0);
            }
        }
        if (sliceItemFindTopLevelItem != null) {
            this.mSeeMoreContent = new RowContent(sliceItemFindTopLevelItem, -1);
        }
        List listAsList3 = Arrays.asList(slice.mItems);
        int i3 = 0;
        while (i3 < listAsList3.size()) {
            SliceItem sliceItem = (SliceItem) listAsList3.get(i3);
            String str = sliceItem.mFormat;
            if (sliceItem.hasAnyHints("actions", "see_more", "keywords", "ttl", "last_updated") || !("action".equals(str) || "slice".equals(str))) {
                list = listAsList3;
            } else {
                if (this.mHeaderContent == null && !ArrayUtils.contains(sliceItem.mHints, "list_item")) {
                    RowContent rowContent2 = new RowContent(sliceItem, i);
                    this.mHeaderContent = rowContent2;
                    this.mRowItems.add(i, rowContent2);
                } else if (ArrayUtils.contains(sliceItem.mHints, "list_item")) {
                    if (ArrayUtils.contains(sliceItem.mHints, "horizontal")) {
                        ArrayList arrayList2 = this.mRowItems;
                        GridContent gridContent = new GridContent(sliceItem, i3);
                        gridContent.mGridContent = new ArrayList();
                        gridContent.mLargestImageMode = 5;
                        gridContent.mFirstImage = r3;
                        gridContent.mFirstImageSize = r3;
                        SliceItem sliceItemFind3 = SliceQuery.find(sliceItem, (String) r3, "see_more");
                        gridContent.mSeeMoreItem = sliceItemFind3;
                        if (sliceItemFind3 != null && "slice".equals(sliceItemFind3.mFormat) && (listAsList = Arrays.asList(gridContent.mSeeMoreItem.getSlice().mItems)) != null && listAsList.size() > 0) {
                            gridContent.mSeeMoreItem = (SliceItem) listAsList.get(i);
                        }
                        gridContent.mPrimaryAction = SliceQuery.find(sliceItem, "slice", new String[]{"shortcut", "title"}, new String[]{"actions"});
                        gridContent.mAllImages = true;
                        if ("slice".equals(sliceItem.mFormat)) {
                            List listAsList4 = Arrays.asList(sliceItem.getSlice().mItems);
                            ArrayList arrayList3 = new ArrayList();
                            int i4 = i;
                            while (i4 < listAsList4.size()) {
                                SliceItem sliceItem2 = (SliceItem) listAsList4.get(i4);
                                List list2 = listAsList3;
                                boolean z = SliceQuery.find(sliceItem2, (String) null, "see_more") != null || sliceItem2.hasAnyHints("shortcut", "see_more", "keywords", "ttl", "last_updated", "overlay");
                                if ("content_description".equals(sliceItem2.mSubType)) {
                                    gridContent.mContentDescr = sliceItem2;
                                } else if (!z) {
                                    arrayList3.add(sliceItem2);
                                }
                                i4++;
                                listAsList3 = list2;
                            }
                            list = listAsList3;
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                SliceItem sliceItem3 = (SliceItem) arrayList3.get(i5);
                                if (!"content_description".equals(sliceItem3.mSubType)) {
                                    gridContent.processContent(new GridContent.CellContent(sliceItem3));
                                }
                            }
                        } else {
                            list = listAsList3;
                            gridContent.processContent(new GridContent.CellContent(sliceItem));
                        }
                        gridContent.isValid();
                        VarHandle.storeStoreFence();
                        arrayList2.add(gridContent);
                    } else {
                        list = listAsList3;
                        this.mRowItems.add(new RowContent(sliceItem, i3));
                    }
                }
                list = listAsList3;
            }
            i3++;
            listAsList3 = list;
            r3 = 0;
            i = 0;
        }
        if (this.mHeaderContent == null) {
            r2 = 1;
            r2 = 1;
            if (this.mRowItems.size() >= 1) {
                RowContent rowContent3 = (RowContent) this.mRowItems.get(0);
                this.mHeaderContent = rowContent3;
                rowContent3.mIsHeader = true;
            }
        } else {
            r2 = 1;
        }
        if (this.mRowItems.size() > 0 && (CascadingMenuPopup$$ExternalSyntheticOutline0.m(this.mRowItems, r2) instanceof GridContent)) {
            ((GridContent) CascadingMenuPopup$$ExternalSyntheticOutline0.m(this.mRowItems, r2)).mIsLastIndex = r2;
        }
        RowContent rowContent4 = this.mHeaderContent;
        SliceItem sliceItemFind4 = rowContent4 != null ? rowContent4.mPrimaryAction : null;
        if (sliceItemFind4 == null) {
            sliceActionImpl = 0;
            sliceItemFind4 = SliceQuery.find(this.mSliceItem, "action", new String[]{"shortcut", "title"}, (String[]) null);
        } else {
            sliceActionImpl = 0;
        }
        sliceItemFind4 = sliceItemFind4 == null ? SliceQuery.find(this.mSliceItem, "action", (String) sliceActionImpl) : sliceItemFind4;
        this.mPrimaryAction = sliceItemFind4 != null ? new SliceActionImpl(sliceItemFind4) : sliceActionImpl;
    }

    public static int getRowType(SliceContent sliceContent, boolean z, List list) {
        if (sliceContent != null) {
            if (sliceContent instanceof GridContent) {
                return 1;
            }
            RowContent rowContent = (RowContent) sliceContent;
            SliceItem sliceItem = rowContent.mPrimaryAction;
            SliceActionImpl sliceActionImpl = sliceItem != null ? new SliceActionImpl(sliceItem) : null;
            SliceItem sliceItem2 = rowContent.mRange;
            if (sliceItem2 != null) {
                return "action".equals(sliceItem2.mFormat) ? 4 : 5;
            }
            if (rowContent.mSelection != null) {
                return 6;
            }
            if (sliceActionImpl != null && sliceActionImpl.isToggle()) {
                return 3;
            }
            if (z && list != null) {
                for (int i = 0; i < list.size(); i++) {
                    if (((SliceAction) list.get(i)).isToggle()) {
                        return 3;
                    }
                }
            } else if (rowContent.mToggleItems.size() > 0) {
                return 3;
            }
        }
        return 0;
    }

    @Override // androidx.slice.widget.SliceContent
    public final int getHeight(SliceStyle sliceStyle, SliceViewPolicy sliceViewPolicy) {
        sliceStyle.getClass();
        sliceViewPolicy.getClass();
        int iMax = sliceViewPolicy.mMaxHeight;
        boolean z = sliceViewPolicy.mScrollable;
        int listItemsHeight = sliceStyle.getListItemsHeight(this.mRowItems, sliceViewPolicy);
        if (iMax > 0) {
            iMax = Math.max(this.mHeaderContent.getHeight(sliceStyle, sliceViewPolicy), iMax);
        }
        int i = iMax > 0 ? iMax : sliceStyle.mListLargeHeight;
        if (listItemsHeight - i >= sliceStyle.mListMinScrollHeight && !sliceStyle.mExpandToAvailableHeight) {
            listItemsHeight = i;
        } else if (iMax > 0) {
            listItemsHeight = Math.min(i, listItemsHeight);
        }
        return !z ? sliceStyle.getListItemsHeight(sliceStyle.getListItemsForNonScrollingList(this, listItemsHeight, sliceViewPolicy).mDisplayedItems, sliceViewPolicy) : listItemsHeight;
    }

    public final SliceActionImpl getShortcut(Context context) {
        SliceItem sliceItemFind;
        SliceItem sliceItemFind2;
        Intent launchIntentForPackage;
        SliceActionImpl sliceActionImpl = this.mPrimaryAction;
        if (sliceActionImpl != null) {
            return sliceActionImpl;
        }
        SliceItem sliceItem = this.mSliceItem;
        if (sliceItem != null) {
            SliceItem sliceItemFind3 = SliceQuery.find(sliceItem, "action", new String[]{"title", "shortcut"}, (String[]) null);
            if (sliceItemFind3 != null) {
                sliceItemFind = SliceQuery.find(sliceItemFind3, "image", "title");
                sliceItemFind2 = SliceQuery.find(sliceItemFind3, "text", (String) null);
            } else {
                sliceItemFind = null;
                sliceItemFind2 = null;
            }
            if (sliceItemFind3 == null) {
                sliceItemFind3 = SliceQuery.find(this.mSliceItem, "action", (String) null);
            }
            if (sliceItemFind == null) {
                sliceItemFind = SliceQuery.find(this.mSliceItem, "image", "title");
            }
            if (sliceItemFind2 == null) {
                sliceItemFind2 = SliceQuery.find(this.mSliceItem, "text", "title");
            }
            if (sliceItemFind == null) {
                sliceItemFind = SliceQuery.find(this.mSliceItem, "image", (String) null);
            }
            if (sliceItemFind2 == null) {
                sliceItemFind2 = SliceQuery.find(this.mSliceItem, "text", (String) null);
            }
            int imageMode = sliceItemFind != null ? SliceActionImpl.parseImageMode(sliceItemFind) : 5;
            if (context != null) {
                SliceItem sliceItemFind4 = SliceQuery.find(this.mSliceItem, "slice", (String) null);
                if (sliceItemFind4 != null) {
                    Uri uri = Uri.parse(sliceItemFind4.getSlice().mUri);
                    IconCompat iconCompat = sliceItemFind != null ? (IconCompat) sliceItemFind.mObj : null;
                    CharSequence applicationLabel = sliceItemFind2 != null ? (CharSequence) sliceItemFind2.mObj : null;
                    PackageManager packageManager = context.getPackageManager();
                    ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(uri.getAuthority(), 0);
                    ApplicationInfo applicationInfo = providerInfoResolveContentProvider != null ? providerInfoResolveContentProvider.applicationInfo : null;
                    if (applicationInfo != null) {
                        if (iconCompat == null) {
                            Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo);
                            if (applicationIcon instanceof BitmapDrawable) {
                                Bitmap bitmap = ((BitmapDrawable) applicationIcon).getBitmap();
                                PorterDuff.Mode mode = IconCompat.DEFAULT_TINT_MODE;
                                bitmap.getClass();
                                iconCompat = new IconCompat(1);
                                iconCompat.mObj1 = bitmap;
                            } else {
                                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                                Canvas canvas = new Canvas(bitmapCreateBitmap);
                                applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                                applicationIcon.draw(canvas);
                                PorterDuff.Mode mode2 = IconCompat.DEFAULT_TINT_MODE;
                                bitmapCreateBitmap.getClass();
                                IconCompat iconCompat2 = new IconCompat(1);
                                iconCompat2.mObj1 = bitmapCreateBitmap;
                                iconCompat = iconCompat2;
                            }
                            imageMode = 2;
                        }
                        if (applicationLabel == null) {
                            applicationLabel = packageManager.getApplicationLabel(applicationInfo);
                        }
                        if (sliceItemFind3 == null && (launchIntentForPackage = packageManager.getLaunchIntentForPackage(applicationInfo.packageName)) != null) {
                            PendingIntent activity = PendingIntent.getActivity(context, 0, launchIntentForPackage, 67108864);
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                            Slice slice = new Slice();
                            slice.mSpec = null;
                            slice.mItems = Slice.NO_ITEMS;
                            slice.mUri = null;
                            slice.mHints = strArr;
                            slice.mItems = (SliceItem[]) arrayList.toArray(new SliceItem[arrayList.size()]);
                            slice.mUri = uri.toString();
                            slice.mSpec = null;
                            sliceItemFind3 = new SliceItem(activity, slice, (String) null, new String[0]);
                        }
                    }
                    if (sliceItemFind3 == null) {
                        sliceItemFind3 = new SliceItem(PendingIntent.getActivity(context, 0, new Intent(), 67108864), (Slice) null, (String) null, (String[]) null);
                    }
                    if (applicationLabel != null && iconCompat != null) {
                        return new SliceActionImpl(sliceItemFind3.getAction(), iconCompat, imageMode, applicationLabel);
                    }
                }
            } else if (sliceItemFind != null && sliceItemFind3 != null && sliceItemFind2 != null) {
                return new SliceActionImpl(sliceItemFind3.getAction(), (IconCompat) sliceItemFind.mObj, imageMode, (CharSequence) sliceItemFind2.mObj);
            }
        }
        return null;
    }

    public final boolean isValid() {
        return this.mSliceItem != null && this.mRowItems.size() > 0;
    }
}
