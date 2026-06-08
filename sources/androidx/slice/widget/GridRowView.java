package androidx.slice.widget;

import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.slice.CornerDrawable;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceQuery;
import androidx.slice.widget.GridContent;
import com.android.systemui.volume.VolumePanelDialog$$ExternalSyntheticLambda1;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class GridRowView extends SliceChildView implements View.OnClickListener, View.OnTouchListener {
    public final View mForeground;
    public GridContent mGridContent;
    public final int mGutter;
    public final int mIconSize;
    public final int mLargeImageHeight;
    public final int[] mLoc;
    public boolean mMaxCellUpdateScheduled;
    public int mMaxCells;
    public final AnonymousClass2 mMaxCellsUpdater;
    public int mRowCount;
    public int mRowIndex;
    public final int mSmallImageMinWidth;
    public final int mSmallImageSize;
    public final int mTextPadding;
    public final LinearLayout mViewContainer;

    /* JADX INFO: renamed from: androidx.slice.widget.GridRowView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ GridRowView this$0;
        public /* synthetic */ Date val$date;
        public /* synthetic */ boolean val$isDatePicker;
        public /* synthetic */ SliceItem val$pickerItem;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(this.val$date);
            if (this.val$isDatePicker) {
                Context context = this.this$0.getContext();
                GridRowView gridRowView = this.this$0;
                SliceItem sliceItem = this.val$pickerItem;
                DateSetListener dateSetListener = new DateSetListener();
                dateSetListener.this$0 = gridRowView;
                dateSetListener.mActionItem = sliceItem;
                VarHandle.storeStoreFence();
                new DatePickerDialog(context, R.style.DialogTheme, dateSetListener, calendar.get(1), calendar.get(2), calendar.get(5)).show();
                return;
            }
            Context context2 = this.this$0.getContext();
            GridRowView gridRowView2 = this.this$0;
            SliceItem sliceItem2 = this.val$pickerItem;
            TimeSetListener timeSetListener = new TimeSetListener();
            timeSetListener.this$0 = gridRowView2;
            timeSetListener.mActionItem = sliceItem2;
            VarHandle.storeStoreFence();
            new TimePickerDialog(context2, R.style.DialogTheme, timeSetListener, calendar.get(11), calendar.get(12), false).show();
        }
    }

    /* JADX INFO: renamed from: androidx.slice.widget.GridRowView$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ GridRowView this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            GridRowView gridRowView = this.this$0;
            gridRowView.mMaxCells = gridRowView.getMaxCells();
            this.this$0.populateViews();
            this.this$0.getViewTreeObserver().removeOnPreDrawListener(this);
            this.this$0.mMaxCellUpdateScheduled = false;
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DateSetListener implements DatePickerDialog.OnDateSetListener {
        public SliceItem mActionItem;
        public /* synthetic */ GridRowView this$0;

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(i, i2, i3);
            Date time = calendar.getTime();
            SliceItem sliceItem = this.mActionItem;
            if (sliceItem != null) {
                try {
                    sliceItem.fireActionInternal(this.this$0.getContext(), new Intent().addFlags(268435456).putExtra("android.app.slice.extra.RANGE_VALUE", time.getTime()));
                    VolumePanelDialog$$ExternalSyntheticLambda1 volumePanelDialog$$ExternalSyntheticLambda1 = this.this$0.mObserver;
                } catch (PendingIntent.CanceledException e) {
                    Log.e("GridRowView", "PendingIntent for slice cannot be sent", e);
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TimeSetListener implements TimePickerDialog.OnTimeSetListener {
        public SliceItem mActionItem;
        public /* synthetic */ GridRowView this$0;

        @Override // android.app.TimePickerDialog.OnTimeSetListener
        public final void onTimeSet(TimePicker timePicker, int i, int i2) {
            Date time = Calendar.getInstance().getTime();
            time.setHours(i);
            time.setMinutes(i2);
            SliceItem sliceItem = this.mActionItem;
            if (sliceItem != null) {
                try {
                    sliceItem.fireActionInternal(this.this$0.getContext(), new Intent().addFlags(268435456).putExtra("android.app.slice.extra.RANGE_VALUE", time.getTime()));
                    VolumePanelDialog$$ExternalSyntheticLambda1 volumePanelDialog$$ExternalSyntheticLambda1 = this.this$0.mObserver;
                } catch (PendingIntent.CanceledException e) {
                    Log.e("GridRowView", "PendingIntent for slice cannot be sent", e);
                }
            }
        }
    }

    public GridRowView(Context context, AttributeSet attributeSet) {
        super(context);
        this.mLoc = new int[2];
        this.mMaxCells = -1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMaxCellsUpdater = anonymousClass2;
        Resources resources = getContext().getResources();
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.mViewContainer = linearLayout;
        linearLayout.setOrientation(0);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(16);
        this.mIconSize = resources.getDimensionPixelSize(R.dimen.abc_slice_icon_size);
        this.mSmallImageSize = resources.getDimensionPixelSize(R.dimen.abc_slice_small_image_size);
        this.mLargeImageHeight = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_image_only_height);
        this.mSmallImageMinWidth = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_image_min_width);
        this.mGutter = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_gutter);
        this.mTextPadding = resources.getDimensionPixelSize(R.dimen.abc_slice_grid_text_padding);
        View view = new View(getContext());
        this.mForeground = view;
        addView(view, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void addCell(androidx.slice.widget.GridContent.CellContent r27, int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 801
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.GridRowView.addCell(androidx.slice.widget.GridContent$CellContent, int, int):void");
    }

    public final boolean addPickerItem(SliceItem sliceItem, ViewGroup viewGroup, int i, boolean z) {
        SliceItem sliceItemFindSubtype = SliceQuery.findSubtype(sliceItem, "long", "millis");
        if (sliceItemFindSubtype == null) {
            return false;
        }
        long j = sliceItemFindSubtype.getLong();
        TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.abc_slice_title, (ViewGroup) null);
        if (this.mSliceStyle != null) {
            textView.setTextSize(0, r4.mGridTitleSize);
            textView.setTextColor(this.mSliceStyle.mTitleColor);
        }
        Date date = new Date(j);
        SliceItem sliceItemFind = SliceQuery.find(sliceItem, "text", "title");
        if (sliceItemFind != null) {
            textView.setText((CharSequence) sliceItemFind.mObj);
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$date = date;
        anonymousClass1.val$isDatePicker = z;
        anonymousClass1.val$pickerItem = sliceItem;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(anonymousClass1);
        viewGroup.setClickable(true);
        viewGroup.setBackground(SliceViewUtil.getDrawable(android.R.attr.selectableItemBackgroundBorderless, getContext()));
        viewGroup.addView(textView);
        textView.setPadding(0, i, 0, 0);
        return true;
    }

    public final int determinePadding(SliceItem sliceItem) {
        SliceStyle sliceStyle;
        if (sliceItem == null) {
            return 0;
        }
        if ("image".equals(sliceItem.mFormat)) {
            return this.mTextPadding;
        }
        if (("text".equals(sliceItem.mFormat) || "long".equals(sliceItem.mFormat)) && (sliceStyle = this.mSliceStyle) != null) {
            return sliceStyle.mVerticalGridTextPadding;
        }
        return 0;
    }

    public final int getExtraBottomPadding() {
        SliceStyle sliceStyle;
        GridContent gridContent = this.mGridContent;
        if (gridContent == null || !gridContent.mAllImages || this.mRowIndex != this.mRowCount - 1 || (sliceStyle = this.mSliceStyle) == null) {
            return 0;
        }
        return sliceStyle.mGridBottomPadding;
    }

    public final int getMaxCells() {
        GridContent gridContent = this.mGridContent;
        if (gridContent == null || !gridContent.isValid() || getWidth() == 0) {
            return -1;
        }
        if (this.mGridContent.mGridContent.size() <= 1) {
            return 1;
        }
        GridContent gridContent2 = this.mGridContent;
        int i = gridContent2.mLargestImageMode;
        return getWidth() / ((i != 2 ? i != 4 ? this.mSmallImageMinWidth : gridContent2.getFirstImageSize(getContext()).x : this.mLargeImageHeight) + this.mGutter);
    }

    public final void makeEntireGridClickable(boolean z) {
        this.mViewContainer.setOnTouchListener(z ? this : null);
        this.mViewContainer.setOnClickListener(z ? this : null);
        this.mForeground.setBackground(z ? SliceViewUtil.getDrawable(android.R.attr.selectableItemBackground, getContext()) : null);
        this.mViewContainer.setClickable(z);
        setClickable(z);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SliceItem sliceItemFind;
        Pair pair = (Pair) view.getTag();
        SliceItem sliceItem = (SliceItem) pair.first;
        if (sliceItem == null || (sliceItemFind = SliceQuery.find(sliceItem, "action", (String) null)) == null) {
            return;
        }
        try {
            sliceItemFind.fireActionInternal(null, null);
        } catch (PendingIntent.CanceledException e) {
            Log.e("GridRowView", "PendingIntent for slice cannot be sent", e);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int height = this.mGridContent.getHeight(this.mSliceStyle, this.mViewPolicy) + this.mInsetTop + this.mInsetBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(height, 1073741824);
        this.mViewContainer.getLayoutParams().height = height;
        super.onMeasure(i, iMakeMeasureSpec);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.mForeground.getLocationOnScreen(this.mLoc);
        this.mForeground.getBackground().setHotspot((int) (motionEvent.getRawX() - this.mLoc[0]), (int) (motionEvent.getRawY() - this.mLoc[1]));
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mForeground.setPressed(true);
        } else if (actionMasked == 3 || actionMasked == 1 || actionMasked == 2) {
            this.mForeground.setPressed(false);
        }
        return false;
    }

    public final void populateViews() {
        ViewGroup viewGroup;
        TextView textView;
        GridContent gridContent = this.mGridContent;
        if (gridContent == null || !gridContent.isValid()) {
            resetView();
            return;
        }
        if (scheduleMaxCellsUpdate()) {
            return;
        }
        if (this.mGridContent.getLayoutDir() != -1) {
            setLayoutDirection(this.mGridContent.getLayoutDir());
        }
        if (this.mGridContent.mPrimaryAction != null) {
            this.mViewContainer.setTag(new Pair(this.mGridContent.mPrimaryAction, new EventInfo(2, 3, 1, this.mRowIndex)));
            makeEntireGridClickable(true);
        }
        SliceItem sliceItem = this.mGridContent.mContentDescr;
        CharSequence charSequence = sliceItem != null ? (CharSequence) sliceItem.mObj : null;
        if (charSequence != null) {
            this.mViewContainer.setContentDescription(charSequence);
        }
        GridContent gridContent2 = this.mGridContent;
        ArrayList arrayList = gridContent2.mGridContent;
        int i = gridContent2.mLargestImageMode;
        if (i == 2 || i == 4) {
            this.mViewContainer.setGravity(48);
        } else {
            this.mViewContainer.setGravity(16);
        }
        int i2 = this.mMaxCells;
        boolean z = this.mGridContent.mSeeMoreItem != null;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (this.mViewContainer.getChildCount() >= i2) {
                int size = arrayList.size() - i2;
                if (z) {
                    LinearLayout linearLayout = this.mViewContainer;
                    View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 1);
                    this.mViewContainer.removeView(childAt);
                    SliceItem sliceItem2 = this.mGridContent.mSeeMoreItem;
                    int childCount = this.mViewContainer.getChildCount();
                    int i4 = this.mMaxCells;
                    if (("slice".equals(sliceItem2.mFormat) || "action".equals(sliceItem2.mFormat)) && Arrays.asList(sliceItem2.getSlice().mItems).size() > 0) {
                        addCell(new GridContent.CellContent(sliceItem2), childCount, i4);
                        return;
                    }
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                    if (this.mGridContent.mAllImages) {
                        viewGroup = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_slice_grid_see_more_overlay, (ViewGroup) this.mViewContainer, false);
                        viewGroup.addView(childAt, 0, new FrameLayout.LayoutParams(-1, -1));
                        textView = (TextView) viewGroup.findViewById(R.id.text_see_more_count);
                        viewGroup.findViewById(R.id.overlay_see_more).setBackground(new CornerDrawable(SliceViewUtil.getDrawable(android.R.attr.colorForeground, getContext()), this.mSliceStyle.mImageCornerRadius));
                    } else {
                        viewGroup = (LinearLayout) layoutInflaterFrom.inflate(R.layout.abc_slice_grid_see_more, (ViewGroup) this.mViewContainer, false);
                        textView = (TextView) viewGroup.findViewById(R.id.text_see_more_count);
                        TextView textView2 = (TextView) viewGroup.findViewById(R.id.text_see_more);
                        if (this.mSliceStyle != null && this.mRowStyle != null) {
                            textView2.setTextSize(0, r12.mGridTitleSize);
                            RowStyle rowStyle = this.mRowStyle;
                            Integer num = rowStyle.mTitleColor;
                            textView2.setTextColor(num != null ? num.intValue() : rowStyle.mSliceStyle.mTitleColor);
                        }
                    }
                    this.mViewContainer.addView(viewGroup, new LinearLayout.LayoutParams(0, -1, 1.0f));
                    textView.setText(getResources().getString(R.string.abc_slice_more_content, Integer.valueOf(size)));
                    EventInfo eventInfo = new EventInfo(2, 4, 1, this.mRowIndex);
                    eventInfo.actionPosition = 2;
                    eventInfo.actionIndex = childCount;
                    eventInfo.actionCount = i4;
                    viewGroup.setTag(new Pair(sliceItem2, eventInfo));
                    viewGroup.setOnClickListener(this);
                    viewGroup.setBackground(SliceViewUtil.getDrawable(android.R.attr.selectableItemBackgroundBorderless, getContext()));
                    viewGroup.setClickable(true);
                    return;
                }
                return;
            }
            addCell((GridContent.CellContent) arrayList.get(i3), i3, Math.min(arrayList.size(), i2));
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void resetView() {
        if (this.mMaxCellUpdateScheduled) {
            this.mMaxCellUpdateScheduled = false;
            getViewTreeObserver().removeOnPreDrawListener(this.mMaxCellsUpdater);
        }
        this.mViewContainer.removeAllViews();
        setLayoutDirection(2);
        makeEntireGridClickable(false);
    }

    public final boolean scheduleMaxCellsUpdate() {
        GridContent gridContent = this.mGridContent;
        if (gridContent == null || !gridContent.isValid()) {
            return true;
        }
        if (getWidth() != 0) {
            this.mMaxCells = getMaxCells();
            return false;
        }
        this.mMaxCellUpdateScheduled = true;
        getViewTreeObserver().addOnPreDrawListener(this.mMaxCellsUpdater);
        return true;
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setInsets(int i, int i2, int i3, int i4) {
        SliceStyle sliceStyle;
        super.setInsets(i, i2, i3, i4);
        LinearLayout linearLayout = this.mViewContainer;
        GridContent gridContent = this.mGridContent;
        linearLayout.setPadding(i, ((gridContent == null || !gridContent.mAllImages || this.mRowIndex != 0 || (sliceStyle = this.mSliceStyle) == null) ? 0 : sliceStyle.mGridTopPadding) + i2, i3, getExtraBottomPadding() + i4);
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setSliceItem(SliceContent sliceContent, boolean z, int i, int i2, VolumePanelDialog$$ExternalSyntheticLambda1 volumePanelDialog$$ExternalSyntheticLambda1) {
        SliceStyle sliceStyle;
        resetView();
        this.mObserver = volumePanelDialog$$ExternalSyntheticLambda1;
        this.mRowIndex = i;
        this.mRowCount = i2;
        this.mGridContent = (GridContent) sliceContent;
        if (!scheduleMaxCellsUpdate()) {
            populateViews();
        }
        LinearLayout linearLayout = this.mViewContainer;
        int i3 = this.mInsetStart;
        int i4 = this.mInsetTop;
        GridContent gridContent = this.mGridContent;
        linearLayout.setPadding(i3, ((gridContent == null || !gridContent.mAllImages || this.mRowIndex != 0 || (sliceStyle = this.mSliceStyle) == null) ? 0 : sliceStyle.mGridTopPadding) + i4, this.mInsetEnd, getExtraBottomPadding() + this.mInsetBottom);
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setTint(int i) {
        this.mTintColor = i;
        if (this.mGridContent != null) {
            resetView();
            populateViews();
        }
    }

    public GridRowView(Context context) {
        this(context, null);
    }
}
