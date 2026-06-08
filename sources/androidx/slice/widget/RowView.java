package androidx.slice.widget;

import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.ArrayUtils;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceActionImpl;
import androidx.slice.core.SliceQuery;
import com.android.systemui.volume.VolumePanelDialog$$ExternalSyntheticLambda1;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RowView extends SliceChildView implements View.OnClickListener, AdapterView.OnItemSelectedListener {
    public View mActionDivider;
    public ProgressBar mActionSpinner;
    public ArrayMap mActions;
    public boolean mAllowTwoLines;
    public View mBottomDivider;
    public LinearLayout mContent;
    public LinearLayout mEndContainer;
    public Handler mHandler;
    public List mHeaderActions;
    public int mIconSize;
    public int mImageSize;
    public boolean mIsHeader;
    public boolean mIsRangeSliding;
    public boolean mIsStarRating;
    public long mLastSentRangeUpdate;
    public TextView mLastUpdatedText;
    public Set mLoadingActions;
    public int mMeasuredRangeHeight;
    public TextView mPrimaryText;
    public View mRangeBar;
    public SliceItem mRangeItem;
    public int mRangeMaxValue;
    public int mRangeMinValue;
    public AnonymousClass2 mRangeUpdater;
    public boolean mRangeUpdaterRunning;
    public int mRangeValue;
    public AnonymousClass4 mRatingBarChangeListener;
    public LinearLayout mRootView;
    public SliceActionImpl mRowAction;
    public RowContent mRowContent;
    public int mRowIndex;
    public TextView mSecondaryText;
    public View mSeeMoreView;
    public AnonymousClass3 mSeekBarChangeListener;
    public SliceItem mSelectionItem;
    public ArrayList mSelectionOptionKeys;
    public ArrayList mSelectionOptionValues;
    public Spinner mSelectionSpinner;
    public boolean mShowActionSpinner;
    public LinearLayout mStartContainer;
    public SliceItem mStartItem;
    public LinearLayout mSubContent;
    public ArrayMap mToggles;

    /* JADX INFO: renamed from: androidx.slice.widget.RowView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ RowView this$0;
        public /* synthetic */ Button val$b;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            try {
                VolumePanelDialog$$ExternalSyntheticLambda1 volumePanelDialog$$ExternalSyntheticLambda1 = this.this$0.mObserver;
                RowView rowView = this.this$0;
                rowView.mRowContent.mSliceItem.fireActionInternal(rowView.getContext(), null);
                rowView.mShowActionSpinner = false;
                RowView rowView2 = this.this$0;
                if (rowView2.mShowActionSpinner) {
                    SliceAdapter sliceAdapter = rowView2.mLoadingListener;
                    if (sliceAdapter != null) {
                        sliceAdapter.onSliceActionLoading(rowView2.mRowContent.mSliceItem, rowView2.mRowIndex);
                    }
                    RowView rowView3 = this.this$0;
                    rowView3.mLoadingActions.add(rowView3.mRowContent.mSliceItem);
                    this.val$b.setVisibility(8);
                }
                this.this$0.updateActionSpinner();
            } catch (PendingIntent.CanceledException e) {
                Log.e("RowView", "PendingIntent for slice cannot be sent", e);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.slice.widget.RowView$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ RowView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.sendSliderValue();
            this.this$0.mRangeUpdaterRunning = false;
        }
    }

    /* JADX INFO: renamed from: androidx.slice.widget.RowView$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements SeekBar.OnSeekBarChangeListener {
        public /* synthetic */ RowView this$0;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            RowView rowView = this.this$0;
            rowView.mRangeValue = i + rowView.mRangeMinValue;
            long jCurrentTimeMillis = System.currentTimeMillis();
            RowView rowView2 = this.this$0;
            long j = rowView2.mLastSentRangeUpdate;
            if (j != 0 && jCurrentTimeMillis - j > 200) {
                rowView2.mRangeUpdaterRunning = false;
                rowView2.mHandler.removeCallbacks(rowView2.mRangeUpdater);
                this.this$0.sendSliderValue();
            } else {
                if (rowView2.mRangeUpdaterRunning) {
                    return;
                }
                rowView2.mRangeUpdaterRunning = true;
                rowView2.mHandler.postDelayed(rowView2.mRangeUpdater, 200L);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            this.this$0.mIsRangeSliding = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            RowView rowView = this.this$0;
            rowView.mIsRangeSliding = false;
            if (rowView.mRangeUpdaterRunning) {
                rowView.mRangeUpdaterRunning = false;
                rowView.mHandler.removeCallbacks(rowView.mRangeUpdater);
                RowView rowView2 = this.this$0;
                int progress = seekBar.getProgress();
                RowView rowView3 = this.this$0;
                rowView2.mRangeValue = progress + rowView3.mRangeMinValue;
                rowView3.sendSliderValue();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.slice.widget.RowView$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements RatingBar.OnRatingBarChangeListener {
        public /* synthetic */ RowView this$0;

        @Override // android.widget.RatingBar.OnRatingBarChangeListener
        public final void onRatingChanged(RatingBar ratingBar, float f, boolean z) {
            this.this$0.mRangeValue = Math.round(f + r6.mRangeMinValue);
            long jCurrentTimeMillis = System.currentTimeMillis();
            RowView rowView = this.this$0;
            long j = rowView.mLastSentRangeUpdate;
            if (j != 0 && jCurrentTimeMillis - j > 200) {
                rowView.mRangeUpdaterRunning = false;
                rowView.mHandler.removeCallbacks(rowView.mRangeUpdater);
                this.this$0.sendSliderValue();
            } else {
                if (rowView.mRangeUpdaterRunning) {
                    return;
                }
                rowView.mRangeUpdaterRunning = true;
                rowView.mHandler.postDelayed(rowView.mRangeUpdater, 200L);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DateSetListener implements DatePickerDialog.OnDateSetListener {
        public SliceItem mActionItem;
        public /* synthetic */ RowView this$0;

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
                    Log.e("RowView", "PendingIntent for slice cannot be sent", e);
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TimeSetListener implements TimePickerDialog.OnTimeSetListener {
        public SliceItem mActionItem;
        public /* synthetic */ RowView this$0;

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
                    Log.e("RowView", "PendingIntent for slice cannot be sent", e);
                }
            }
        }
    }

    public static void setViewSidePaddings(View view, int i, int i2) {
        boolean z = i < 0 && i2 < 0;
        if (view == null || z) {
            return;
        }
        if (i < 0) {
            i = view.getPaddingStart();
        }
        int paddingTop = view.getPaddingTop();
        if (i2 < 0) {
            i2 = view.getPaddingEnd();
        }
        view.setPaddingRelative(i, paddingTop, i2, view.getPaddingBottom());
    }

    public final void addAction(SliceActionImpl sliceActionImpl, int i, ViewGroup viewGroup, boolean z) {
        SliceActionView sliceActionView = new SliceActionView(getContext(), this.mRowStyle);
        viewGroup.addView(sliceActionView);
        if (viewGroup.getVisibility() == 8) {
            viewGroup.setVisibility(0);
        }
        boolean zIsToggle = sliceActionImpl.isToggle();
        EventInfo eventInfo = new EventInfo(2, !zIsToggle ? 1 : 0, zIsToggle ? 3 : 0, this.mRowIndex);
        if (z) {
            eventInfo.actionPosition = 0;
            eventInfo.actionIndex = 0;
            eventInfo.actionCount = 1;
        }
        sliceActionView.setAction(sliceActionImpl, eventInfo, this.mObserver, i, this.mLoadingListener);
        if (this.mLoadingActions.contains(sliceActionImpl.mSliceItem)) {
            if (sliceActionView.mProgressView == null) {
                ProgressBar progressBar = (ProgressBar) LayoutInflater.from(sliceActionView.getContext()).inflate(R.layout.abc_slice_progress_view, (ViewGroup) sliceActionView, false);
                sliceActionView.mProgressView = progressBar;
                sliceActionView.addView(progressBar);
            }
            Context context = sliceActionView.getContext();
            ProgressBar progressBar2 = sliceActionView.mProgressView;
            int colorAttr = SliceViewUtil.getColorAttr(R.attr.colorControlHighlight, context);
            Drawable indeterminateDrawable = progressBar2.getIndeterminateDrawable();
            if (indeterminateDrawable != null && colorAttr != 0) {
                indeterminateDrawable.setColorFilter(colorAttr, PorterDuff.Mode.MULTIPLY);
                progressBar2.setProgressDrawable(indeterminateDrawable);
            }
            sliceActionView.mActionView.setVisibility(8);
            sliceActionView.mProgressView.setVisibility(0);
        }
        if (zIsToggle) {
            this.mToggles.put(sliceActionImpl, sliceActionView);
        } else {
            this.mActions.put(sliceActionImpl, sliceActionView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0171 A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.widget.FrameLayout, androidx.slice.widget.RowView, androidx.slice.widget.SliceChildView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean addItem(androidx.slice.SliceItem r10, int r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.RowView.addItem(androidx.slice.SliceItem, int, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void addSubtitle(boolean r9) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.RowView.addSubtitle(boolean):void");
    }

    public final int getRowContentHeight() {
        int height = this.mRowContent.getHeight(this.mSliceStyle, this.mViewPolicy);
        if (this.mRangeBar != null && this.mStartItem == null) {
            height -= this.mSliceStyle.mRowRangeHeight;
        }
        return this.mSelectionSpinner != null ? height - this.mSliceStyle.mRowSelectionHeight : height;
    }

    public final void measureChildWithExactHeight(View view, int i, int i2) {
        measureChild(view, i, View.MeasureSpec.makeMeasureSpec(i2 + this.mInsetTop + this.mInsetBottom, 1073741824));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SliceActionView sliceActionView;
        SliceAdapter sliceAdapter;
        SliceActionImpl sliceActionImpl;
        SliceActionImpl sliceActionImpl2 = this.mRowAction;
        if (sliceActionImpl2 == null || sliceActionImpl2.mActionItem == null) {
            return;
        }
        if (sliceActionImpl2.getSubtype() != null) {
            String subtype = this.mRowAction.getSubtype();
            subtype.getClass();
            switch (subtype) {
                case "toggle":
                    sliceActionView = (SliceActionView) this.mToggles.get(this.mRowAction);
                    break;
                case "time_picker":
                    onClickPicker(false);
                    return;
                case "date_picker":
                    onClickPicker(true);
                    return;
                default:
                    sliceActionView = (SliceActionView) this.mActions.get(this.mRowAction);
                    break;
            }
        } else {
            sliceActionView = (SliceActionView) this.mActions.get(this.mRowAction);
        }
        if (sliceActionView != null && !(view instanceof SliceActionView)) {
            SliceActionImpl sliceActionImpl3 = sliceActionView.mSliceAction;
            if (sliceActionImpl3 == null) {
                return;
            }
            if (!sliceActionImpl3.isToggle()) {
                sliceActionView.sendActionInternal();
                return;
            } else {
                if (sliceActionView.mActionView == null || (sliceActionImpl = sliceActionView.mSliceAction) == null || !sliceActionImpl.isToggle()) {
                    return;
                }
                ((Checkable) sliceActionView.mActionView).toggle();
                return;
            }
        }
        if (this.mRowContent.mIsHeader) {
            performClick();
            return;
        }
        try {
            this.mRowAction.mActionItem.fireActionInternal(getContext(), null);
            this.mShowActionSpinner = false;
            if (this.mShowActionSpinner && (sliceAdapter = this.mLoadingListener) != null) {
                sliceAdapter.onSliceActionLoading(this.mRowAction.mSliceItem, this.mRowIndex);
                this.mLoadingActions.add(this.mRowAction.mSliceItem);
            }
            updateActionSpinner();
        } catch (PendingIntent.CanceledException e) {
            Log.e("RowView", "PendingIntent for slice cannot be sent", e);
        }
    }

    public final void onClickPicker(boolean z) {
        if (this.mRowAction == null) {
            return;
        }
        Log.d("ASDF", "ASDF" + z + ":" + this.mRowAction.mSliceItem);
        SliceItem sliceItemFindSubtype = SliceQuery.findSubtype(this.mRowAction.mSliceItem, "long", "millis");
        if (sliceItemFindSubtype == null) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(sliceItemFindSubtype.getLong()));
        if (z) {
            Context context = getContext();
            SliceItem sliceItem = this.mRowAction.mSliceItem;
            DateSetListener dateSetListener = new DateSetListener();
            dateSetListener.this$0 = this;
            dateSetListener.mActionItem = sliceItem;
            VarHandle.storeStoreFence();
            new DatePickerDialog(context, R.style.DialogTheme, dateSetListener, calendar.get(1), calendar.get(2), calendar.get(5)).show();
            return;
        }
        Context context2 = getContext();
        SliceItem sliceItem2 = this.mRowAction.mSliceItem;
        TimeSetListener timeSetListener = new TimeSetListener();
        timeSetListener.this$0 = this;
        timeSetListener.mActionItem = sliceItem2;
        VarHandle.storeStoreFence();
        new TimePickerDialog(context2, R.style.DialogTheme, timeSetListener, calendar.get(11), calendar.get(12), false).show();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.mSelectionItem == null || adapterView != this.mSelectionSpinner || i < 0 || i >= this.mSelectionOptionKeys.size()) {
            return;
        }
        try {
            this.mSelectionItem.fireActionInternal(getContext(), new Intent().addFlags(268435456).putExtra("android.app.slice.extra.SELECTION", (String) this.mSelectionOptionKeys.get(i)));
        } catch (PendingIntent.CanceledException e) {
            Log.e("RowView", "PendingIntent for slice cannot be sent", e);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        LinearLayout linearLayout = this.mRootView;
        linearLayout.layout(paddingLeft, this.mInsetTop, linearLayout.getMeasuredWidth() + paddingLeft, getRowContentHeight() + this.mInsetTop);
        if (this.mRangeBar != null && this.mStartItem == null) {
            int rowContentHeight = getRowContentHeight() + ((this.mSliceStyle.mRowRangeHeight - this.mMeasuredRangeHeight) / 2) + this.mInsetTop;
            int i5 = this.mMeasuredRangeHeight + rowContentHeight;
            View view = this.mRangeBar;
            view.layout(paddingLeft, rowContentHeight, view.getMeasuredWidth() + paddingLeft, i5);
            return;
        }
        if (this.mSelectionSpinner != null) {
            int rowContentHeight2 = getRowContentHeight() + this.mInsetTop;
            int measuredHeight = this.mSelectionSpinner.getMeasuredHeight() + rowContentHeight2;
            Spinner spinner = this.mSelectionSpinner;
            spinner.layout(paddingLeft, rowContentHeight2, spinner.getMeasuredWidth() + paddingLeft, measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMax;
        int rowContentHeight = getRowContentHeight();
        if (rowContentHeight != 0) {
            this.mRootView.setVisibility(0);
            measureChildWithExactHeight(this.mRootView, i, rowContentHeight);
            iMax = this.mRootView.getMeasuredWidth();
        } else {
            this.mRootView.setVisibility(8);
            iMax = 0;
        }
        View view = this.mRangeBar;
        if (view == null || this.mStartItem != null) {
            Spinner spinner = this.mSelectionSpinner;
            if (spinner != null) {
                measureChildWithExactHeight(spinner, i, this.mSliceStyle.mRowSelectionHeight);
                iMax = Math.max(iMax, this.mSelectionSpinner.getMeasuredWidth());
            }
        } else {
            measureChildWithExactHeight(view, i, this.mSliceStyle.mRowRangeHeight);
            this.mMeasuredRangeHeight = this.mRangeBar.getMeasuredHeight();
            iMax = Math.max(iMax, this.mRangeBar.getMeasuredWidth());
        }
        int iMax2 = Math.max(iMax + this.mInsetStart + this.mInsetEnd, getSuggestedMinimumWidth());
        RowContent rowContent = this.mRowContent;
        setMeasuredDimension(FrameLayout.resolveSizeAndState(iMax2, i, 0), (rowContent != null ? rowContent.getHeight(this.mSliceStyle, this.mViewPolicy) : 0) + this.mInsetTop + this.mInsetBottom);
    }

    public final void populateViews(boolean z) {
        ProgressBar progressBar;
        IconCompat iconCompat;
        Drawable drawableLoadDrawable;
        boolean z2 = z && this.mIsRangeSliding;
        if (!z2) {
            resetViewState();
        }
        if (this.mRowContent.getLayoutDir() != -1) {
            setLayoutDirection(this.mRowContent.getLayoutDir());
        }
        if (this.mRowContent.isDefaultSeeMore()) {
            Button button = (Button) LayoutInflater.from(getContext()).inflate(R.layout.abc_slice_row_show_more, (ViewGroup) this, false);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.val$b = button;
            VarHandle.storeStoreFence();
            button.setOnClickListener(anonymousClass1);
            int i = this.mTintColor;
            if (i != -1) {
                button.setTextColor(i);
            }
            this.mSeeMoreView = button;
            this.mRootView.addView(button);
            if (this.mLoadingActions.contains(this.mRowContent.mSliceItem)) {
                this.mShowActionSpinner = true;
                button.setVisibility(8);
                updateActionSpinner();
                return;
            }
            return;
        }
        SliceItem sliceItem = this.mRowContent.mContentDescr;
        CharSequence charSequence = sliceItem != null ? (CharSequence) sliceItem.mObj : null;
        if (charSequence != null) {
            this.mContent.setContentDescription(charSequence);
        }
        RowContent rowContent = this.mRowContent;
        boolean z3 = rowContent.mIsHeader;
        SliceItem sliceItem2 = (!z3 || rowContent.mShowTitleItems) ? rowContent.mStartItem : null;
        this.mStartItem = sliceItem2;
        boolean zAddItem = sliceItem2 != null && (!z3 || rowContent.mShowTitleItems);
        if (zAddItem) {
            zAddItem = addItem(sliceItem2, this.mTintColor, true);
        }
        this.mStartContainer.setVisibility(zAddItem ? 0 : 8);
        SliceItem sliceItem3 = this.mRowContent.mTitleItem;
        if (sliceItem3 != null) {
            this.mPrimaryText.setText(sliceItem3.getSanitizedText());
        }
        if (this.mSliceStyle != null) {
            this.mPrimaryText.setTextSize(0, this.mIsHeader ? r6.mHeaderTitleSize : r6.mTitleSize);
            TextView textView = this.mPrimaryText;
            RowStyle rowStyle = this.mRowStyle;
            Integer num = rowStyle.mTitleColor;
            textView.setTextColor(num != null ? num.intValue() : rowStyle.mSliceStyle.mTitleColor);
        }
        this.mPrimaryText.setVisibility(sliceItem3 != null ? 0 : 8);
        addSubtitle(sliceItem3 != null);
        this.mBottomDivider.setVisibility(this.mRowContent.mShowBottomDivider ? 0 : 8);
        SliceItem sliceItem4 = this.mRowContent.mPrimaryAction;
        if (sliceItem4 != null && sliceItem4 != this.mStartItem) {
            SliceActionImpl sliceActionImpl = new SliceActionImpl(sliceItem4);
            this.mRowAction = sliceActionImpl;
            if (sliceActionImpl.getSubtype() != null) {
                String subtype = this.mRowAction.getSubtype();
                subtype.getClass();
                switch (subtype) {
                    case "toggle":
                        addAction(this.mRowAction, this.mTintColor, this.mEndContainer, false);
                        setViewClickable(this.mRootView, true);
                        break;
                    case "time_picker":
                        setViewClickable(this.mRootView, true);
                        break;
                    case "date_picker":
                        setViewClickable(this.mRootView, true);
                        break;
                }
                return;
            }
        }
        SliceItem sliceItem5 = this.mRowContent.mRange;
        if (sliceItem5 != null) {
            if (this.mRowAction != null) {
                setViewClickable(this.mRootView, true);
            }
            this.mRangeItem = sliceItem5;
            SliceItem sliceItemFindSubtype = SliceQuery.findSubtype(sliceItem5, "int", "range_mode");
            if (sliceItemFindSubtype != null) {
                this.mIsStarRating = sliceItemFindSubtype.getInt() == 2;
            }
            if (!z2) {
                SliceItem sliceItemFindSubtype2 = SliceQuery.findSubtype(this.mRangeItem, "int", "min");
                int i2 = sliceItemFindSubtype2 != null ? sliceItemFindSubtype2.getInt() : 0;
                this.mRangeMinValue = i2;
                SliceItem sliceItemFindSubtype3 = SliceQuery.findSubtype(this.mRangeItem, "int", "max");
                int i3 = this.mIsStarRating ? 5 : 100;
                if (sliceItemFindSubtype3 != null) {
                    i3 = sliceItemFindSubtype3.getInt();
                }
                this.mRangeMaxValue = i3;
                SliceItem sliceItemFindSubtype4 = SliceQuery.findSubtype(this.mRangeItem, "int", "value");
                this.mRangeValue = sliceItemFindSubtype4 != null ? sliceItemFindSubtype4.getInt() - i2 : 0;
                if (this.mHandler == null) {
                    this.mHandler = new Handler();
                }
                if (this.mIsStarRating) {
                    RatingBar ratingBar = new RatingBar(getContext());
                    ((LayerDrawable) ratingBar.getProgressDrawable()).getDrawable(2).setColorFilter(this.mTintColor, PorterDuff.Mode.SRC_IN);
                    ratingBar.setStepSize(1.0f);
                    ratingBar.setNumStars(this.mRangeMaxValue);
                    ratingBar.setRating(this.mRangeValue);
                    ratingBar.setVisibility(0);
                    LinearLayout linearLayout = new LinearLayout(getContext());
                    linearLayout.setGravity(17);
                    linearLayout.setVisibility(0);
                    linearLayout.addView(ratingBar, new FrameLayout.LayoutParams(-2, -2));
                    addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
                    ratingBar.setOnRatingBarChangeListener(this.mRatingBarChangeListener);
                    this.mRangeBar = linearLayout;
                } else {
                    SliceItem sliceItemFindSubtype5 = SliceQuery.findSubtype(this.mRangeItem, "int", "range_mode");
                    boolean z4 = sliceItemFindSubtype5 != null && sliceItemFindSubtype5.getInt() == 1;
                    boolean zEquals = "action".equals(this.mRangeItem.mFormat);
                    boolean z5 = this.mStartItem == null;
                    if (!zEquals) {
                        if (z5) {
                            progressBar = new ProgressBar(getContext(), null, android.R.attr.progressBarStyleHorizontal);
                        } else {
                            progressBar = (ProgressBar) LayoutInflater.from(getContext()).inflate(R.layout.abc_slice_progress_inline_view, (ViewGroup) this, false);
                            RowStyle rowStyle2 = this.mRowStyle;
                            if (rowStyle2 != null) {
                                int i4 = rowStyle2.mProgressBarInlineWidth;
                                if (progressBar != null && i4 >= 0) {
                                    ViewGroup.LayoutParams layoutParams = progressBar.getLayoutParams();
                                    layoutParams.width = i4;
                                    progressBar.setLayoutParams(layoutParams);
                                }
                                RowStyle rowStyle3 = this.mRowStyle;
                                setViewSidePaddings(progressBar, rowStyle3.mProgressBarStartPadding, rowStyle3.mProgressBarEndPadding);
                            }
                        }
                        if (z4) {
                            progressBar.setIndeterminate(true);
                        }
                    } else if (z5) {
                        progressBar = new SeekBar(getContext());
                    } else {
                        progressBar = (SeekBar) LayoutInflater.from(getContext()).inflate(R.layout.abc_slice_seekbar_view, (ViewGroup) this, false);
                        RowStyle rowStyle4 = this.mRowStyle;
                        if (rowStyle4 != null) {
                            int i5 = rowStyle4.mSeekBarInlineWidth;
                            if (progressBar != null && i5 >= 0) {
                                ViewGroup.LayoutParams layoutParams2 = progressBar.getLayoutParams();
                                layoutParams2.width = i5;
                                progressBar.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                    Drawable indeterminateDrawable = z4 ? progressBar.getIndeterminateDrawable() : progressBar.getProgressDrawable();
                    int i6 = this.mTintColor;
                    if (i6 != -1 && indeterminateDrawable != null) {
                        indeterminateDrawable.setTint(i6);
                        if (z4) {
                            progressBar.setIndeterminateDrawable(indeterminateDrawable);
                        } else {
                            progressBar.setProgressDrawable(indeterminateDrawable);
                        }
                    }
                    progressBar.setMax(this.mRangeMaxValue - this.mRangeMinValue);
                    progressBar.setProgress(this.mRangeValue);
                    progressBar.setVisibility(0);
                    if (this.mStartItem == null) {
                        addView(progressBar, new FrameLayout.LayoutParams(-1, -2));
                    } else {
                        this.mSubContent.setVisibility(8);
                        this.mContent.addView(progressBar, 1);
                    }
                    this.mRangeBar = progressBar;
                    if (zEquals) {
                        SliceItem inputRangeThumb = this.mRowContent.getInputRangeThumb();
                        SeekBar seekBar = (SeekBar) this.mRangeBar;
                        if (inputRangeThumb != null && (iconCompat = (IconCompat) inputRangeThumb.mObj) != null && (drawableLoadDrawable = iconCompat.loadDrawable(getContext())) != null) {
                            seekBar.setThumb(drawableLoadDrawable);
                        }
                        Drawable thumb = seekBar.getThumb();
                        int i7 = this.mTintColor;
                        if (i7 != -1 && thumb != null) {
                            thumb.setTint(i7);
                            seekBar.setThumb(thumb);
                        }
                        seekBar.setOnSeekBarChangeListener(this.mSeekBarChangeListener);
                    }
                }
            }
            if (this.mStartItem == null) {
                return;
            }
        }
        SliceItem sliceItem6 = this.mRowContent.mSelection;
        if (sliceItem6 == null) {
            updateEndItems();
            updateActionSpinner();
            return;
        }
        this.mSelectionItem = sliceItem6;
        if (this.mHandler == null) {
            this.mHandler = new Handler();
        }
        this.mSelectionOptionKeys = new ArrayList();
        this.mSelectionOptionValues = new ArrayList();
        List listAsList = Arrays.asList(sliceItem6.getSlice().mItems);
        for (int i8 = 0; i8 < listAsList.size(); i8++) {
            SliceItem sliceItem7 = (SliceItem) listAsList.get(i8);
            if (ArrayUtils.contains(sliceItem7.mHints, "selection_option")) {
                SliceItem sliceItemFindSubtype6 = SliceQuery.findSubtype(sliceItem7, "text", "selection_option_key");
                SliceItem sliceItemFindSubtype7 = SliceQuery.findSubtype(sliceItem7, "text", "selection_option_value");
                if (sliceItemFindSubtype6 != null && sliceItemFindSubtype7 != null) {
                    this.mSelectionOptionKeys.add(((CharSequence) sliceItemFindSubtype6.mObj).toString());
                    this.mSelectionOptionValues.add(sliceItemFindSubtype7.getSanitizedText());
                }
            }
        }
        this.mSelectionSpinner = (Spinner) LayoutInflater.from(getContext()).inflate(R.layout.abc_slice_row_selection, (ViewGroup) this, false);
        ArrayAdapter arrayAdapter = new ArrayAdapter(getContext(), R.layout.abc_slice_row_selection_text, this.mSelectionOptionValues);
        arrayAdapter.setDropDownViewResource(R.layout.abc_slice_row_selection_dropdown_text);
        this.mSelectionSpinner.setAdapter((SpinnerAdapter) arrayAdapter);
        addView(this.mSelectionSpinner);
        this.mSelectionSpinner.setOnItemSelectedListener(this);
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void resetView() {
        this.mRowContent = null;
        this.mLoadingActions.clear();
        resetViewState();
    }

    public final void resetViewState() {
        this.mRootView.setVisibility(0);
        setLayoutDirection(2);
        setViewClickable(this.mRootView, false);
        setViewClickable(this.mContent, false);
        this.mStartContainer.removeAllViews();
        this.mEndContainer.removeAllViews();
        this.mEndContainer.setVisibility(8);
        this.mPrimaryText.setText((CharSequence) null);
        this.mSecondaryText.setText((CharSequence) null);
        this.mLastUpdatedText.setText((CharSequence) null);
        this.mLastUpdatedText.setVisibility(8);
        this.mToggles.clear();
        this.mActions.clear();
        this.mRowAction = null;
        this.mBottomDivider.setVisibility(8);
        this.mActionDivider.setVisibility(8);
        View view = this.mSeeMoreView;
        if (view != null) {
            this.mRootView.removeView(view);
            this.mSeeMoreView = null;
        }
        this.mIsRangeSliding = false;
        this.mRangeItem = null;
        this.mRangeMinValue = 0;
        this.mRangeMaxValue = 0;
        this.mRangeValue = 0;
        this.mLastSentRangeUpdate = 0L;
        this.mHandler = null;
        View view2 = this.mRangeBar;
        if (view2 != null) {
            if (this.mStartItem == null) {
                removeView(view2);
            } else {
                this.mContent.removeView(view2);
            }
            this.mRangeBar = null;
        }
        this.mSubContent.setVisibility(0);
        this.mStartItem = null;
        this.mActionSpinner.setVisibility(8);
        Spinner spinner = this.mSelectionSpinner;
        if (spinner != null) {
            removeView(spinner);
            this.mSelectionSpinner = null;
        }
        this.mSelectionItem = null;
    }

    public final void sendSliderValue() {
        if (this.mRangeItem == null) {
            return;
        }
        try {
            this.mLastSentRangeUpdate = System.currentTimeMillis();
            this.mRangeItem.fireActionInternal(getContext(), new Intent().addFlags(268435456).putExtra("android.app.slice.extra.RANGE_VALUE", this.mRangeValue));
        } catch (PendingIntent.CanceledException e) {
            Log.e("RowView", "PendingIntent for slice cannot be sent", e);
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setAllowTwoLines(boolean z) {
        this.mAllowTwoLines = z;
        if (this.mRowContent != null) {
            populateViews(true);
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setInsets(int i, int i2, int i3, int i4) {
        super.setInsets(i, i2, i3, i4);
        setPadding(i, i2, i3, i4);
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setLastUpdated(long j) {
        this.mLastUpdated = j;
        RowContent rowContent = this.mRowContent;
        if (rowContent != null) {
            SliceItem sliceItem = rowContent.mTitleItem;
            addSubtitle(sliceItem != null && TextUtils.isEmpty(sliceItem.getSanitizedText()));
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setLoadingActions(Set set) {
        if (set == null) {
            this.mLoadingActions.clear();
            this.mShowActionSpinner = false;
        } else {
            this.mLoadingActions = set;
        }
        updateEndItems();
        updateActionSpinner();
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setShowLastUpdated(boolean z) {
        this.mShowLastUpdated = z;
        if (this.mRowContent != null) {
            populateViews(true);
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setSliceActions(List list) {
        this.mHeaderActions = list;
        if (this.mRowContent != null) {
            updateEndItems();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    @Override // androidx.slice.widget.SliceChildView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSliceItem(androidx.slice.widget.SliceContent r5, boolean r6, int r7, int r8, com.android.systemui.volume.VolumePanelDialog$$ExternalSyntheticLambda1 r9) {
        /*
            r4 = this;
            r4.mObserver = r9
            androidx.slice.widget.RowContent r8 = r4.mRowContent
            r9 = 0
            if (r8 == 0) goto L90
            boolean r8 = r8.isValid()
            if (r8 == 0) goto L90
            androidx.slice.widget.RowContent r8 = r4.mRowContent
            r0 = 0
            if (r8 == 0) goto L51
            androidx.slice.SliceStructure r1 = new androidx.slice.SliceStructure
            androidx.slice.SliceItem r8 = r8.mSliceItem
            r1.<init>()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            androidx.slice.SliceStructure.getStructure(r8, r2)
            java.lang.String r2 = r2.toString()
            r1.mStructure = r2
            java.lang.String r2 = "action"
            java.lang.String r3 = r8.mFormat
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L43
            java.lang.String r2 = "slice"
            java.lang.String r3 = r8.mFormat
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L3d
            goto L43
        L3d:
            r1.mUri = r0
        L3f:
            java.lang.invoke.VarHandle.storeStoreFence()
            goto L50
        L43:
            androidx.slice.Slice r8 = r8.getSlice()
            java.lang.String r8 = r8.mUri
            android.net.Uri r8 = android.net.Uri.parse(r8)
            r1.mUri = r8
            goto L3f
        L50:
            r0 = r1
        L51:
            androidx.slice.SliceStructure r8 = new androidx.slice.SliceStructure
            androidx.slice.SliceItem r1 = r5.mSliceItem
            androidx.slice.Slice r1 = r1.getSlice()
            r8.<init>()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            androidx.slice.SliceStructure.getStructure(r1, r2)
            java.lang.String r2 = r2.toString()
            r8.mStructure = r2
            java.lang.String r1 = r1.mUri
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r8.mUri = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r2 = 1
            if (r0 == 0) goto L80
            boolean r8 = r0.equals(r8)
            if (r8 == 0) goto L80
            r8 = r2
            goto L81
        L80:
            r8 = r9
        L81:
            if (r0 == 0) goto L90
            android.net.Uri r0 = r0.mUri
            if (r0 == 0) goto L90
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L90
            if (r8 == 0) goto L90
            goto L91
        L90:
            r2 = r9
        L91:
            r4.mShowActionSpinner = r9
            r4.mIsHeader = r6
            androidx.slice.widget.RowContent r5 = (androidx.slice.widget.RowContent) r5
            r4.mRowContent = r5
            r4.mRowIndex = r7
            r4.populateViews(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.RowView.setSliceItem(androidx.slice.widget.SliceContent, boolean, int, int, com.android.systemui.volume.VolumePanelDialog$$ExternalSyntheticLambda1):void");
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setStyle(SliceStyle sliceStyle, RowStyle rowStyle) {
        this.mSliceStyle = sliceStyle;
        this.mRowStyle = rowStyle;
        if (sliceStyle != null) {
            setViewSidePaddings(this.mStartContainer, rowStyle.mTitleItemStartPadding, rowStyle.mTitleItemEndPadding);
            LinearLayout linearLayout = this.mContent;
            RowStyle rowStyle2 = this.mRowStyle;
            setViewSidePaddings(linearLayout, rowStyle2.mContentStartPadding, rowStyle2.mContentEndPadding);
            TextView textView = this.mPrimaryText;
            RowStyle rowStyle3 = this.mRowStyle;
            setViewSidePaddings(textView, rowStyle3.mTitleStartPadding, rowStyle3.mTitleEndPadding);
            LinearLayout linearLayout2 = this.mSubContent;
            RowStyle rowStyle4 = this.mRowStyle;
            setViewSidePaddings(linearLayout2, rowStyle4.mSubContentStartPadding, rowStyle4.mSubContentEndPadding);
            LinearLayout linearLayout3 = this.mEndContainer;
            RowStyle rowStyle5 = this.mRowStyle;
            setViewSidePaddings(linearLayout3, rowStyle5.mEndItemStartPadding, rowStyle5.mEndItemEndPadding);
            View view = this.mBottomDivider;
            RowStyle rowStyle6 = this.mRowStyle;
            int i = rowStyle6.mBottomDividerStartPadding;
            int i2 = rowStyle6.mBottomDividerEndPadding;
            boolean z = i < 0 && i2 < 0;
            if (view != null && !z) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (i >= 0) {
                    marginLayoutParams.setMarginStart(i);
                }
                if (i2 >= 0) {
                    marginLayoutParams.setMarginEnd(i2);
                }
                view.setLayoutParams(marginLayoutParams);
            }
            View view2 = this.mActionDivider;
            int i3 = this.mRowStyle.mActionDividerHeight;
            if (view2 != null && i3 >= 0) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                layoutParams.height = i3;
                view2.setLayoutParams(layoutParams);
            }
            RowStyle rowStyle7 = this.mRowStyle;
            Integer num = rowStyle7.mTintColor;
            if ((num != null ? num.intValue() : rowStyle7.mSliceStyle.mTintColor) != -1) {
                RowStyle rowStyle8 = this.mRowStyle;
                Integer num2 = rowStyle8.mTintColor;
                setTint(num2 != null ? num2.intValue() : rowStyle8.mSliceStyle.mTintColor);
            }
        }
    }

    @Override // androidx.slice.widget.SliceChildView
    public final void setTint(int i) {
        this.mTintColor = i;
        if (this.mRowContent != null) {
            populateViews(true);
        }
    }

    public final void setViewClickable(View view, boolean z) {
        view.setOnClickListener(z ? this : null);
        view.setBackground(z ? SliceViewUtil.getDrawable(android.R.attr.selectableItemBackground, getContext()) : null);
        view.setClickable(z);
    }

    public final void updateActionSpinner() {
        this.mActionSpinner.setVisibility(this.mShowActionSpinner ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateEndItems() {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.widget.RowView.updateEndItems():void");
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
