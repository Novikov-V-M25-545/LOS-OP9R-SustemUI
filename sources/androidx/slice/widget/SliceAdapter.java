package androidx.slice.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.collection.ArrayMap;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.slice.ArrayUtils;
import androidx.slice.SliceItem;
import androidx.slice.core.SliceQuery;
import androidx.slice.widget.RowView;
import com.android.systemui.volume.VolumePanelDialog$$ExternalSyntheticLambda1;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliceAdapter extends RecyclerView.Adapter {
    public boolean mAllowTwoLines;
    public final Context mContext;
    public final IdGenerator mIdGen;
    public int mInsetBottom;
    public int mInsetEnd;
    public int mInsetStart;
    public int mInsetTop;
    public long mLastUpdated;
    public Set mLoadingActions;
    public SliceView mParent;
    public SliceViewPolicy mPolicy;
    public boolean mShowLastUpdated;
    public List mSliceActions;
    public VolumePanelDialog$$ExternalSyntheticLambda1 mSliceObserver;
    public SliceStyle mSliceStyle;
    public List mSlices;
    public TemplateView mTemplateView;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IdGenerator {
        public ArrayMap mCurrentIds;
        public long mNextLong;
        public ArrayMap mUsedIds;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SliceViewHolder extends RecyclerView.ViewHolder implements View.OnTouchListener, View.OnClickListener {
        public final SliceChildView mSliceChildView;

        public SliceViewHolder(View view) {
            super(view);
            this.mSliceChildView = view instanceof SliceChildView ? (SliceChildView) view : null;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SliceView sliceView = SliceAdapter.this.mParent;
            if (sliceView != null) {
                sliceView.mClickInfo = (int[]) view.getTag();
                SliceAdapter.this.mParent.performClick();
            }
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            ListContent listContent;
            TemplateView templateView = SliceAdapter.this.mTemplateView;
            if (templateView != null) {
                SliceView sliceView = templateView.mParent;
                if (sliceView != null && sliceView.mOnClickListener == null && ((listContent = sliceView.mListContent) == null || listContent.getShortcut(sliceView.getContext()) == null)) {
                    templateView.mForeground.setPressed(false);
                    return false;
                }
                templateView.mForeground.getLocationOnScreen(templateView.mLoc);
                templateView.mForeground.getBackground().setHotspot((int) (motionEvent.getRawX() - templateView.mLoc[0]), (int) (motionEvent.getRawY() - templateView.mLoc[1]));
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 0) {
                    templateView.mForeground.setPressed(true);
                    return false;
                }
                if (actionMasked == 3 || actionMasked == 1 || actionMasked == 2) {
                    templateView.mForeground.setPressed(false);
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SliceWrapper {
        public long mId;
        public SliceContent mItem;
        public int mType;
    }

    public SliceAdapter(Context context) {
        IdGenerator idGenerator = new IdGenerator();
        idGenerator.mNextLong = 0L;
        idGenerator.mCurrentIds = new ArrayMap(null);
        idGenerator.mUsedIds = new ArrayMap(null);
        VarHandle.storeStoreFence();
        this.mIdGen = idGenerator;
        this.mSlices = new ArrayList();
        this.mLoadingActions = new HashSet();
        this.mContext = context;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.mSlices.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return ((SliceWrapper) this.mSlices.get(i)).mId;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((SliceWrapper) this.mSlices.get(i)).mType;
    }

    public final void notifyHeaderChanged() {
        if (((ArrayList) this.mSlices).size() > 0) {
            notifyItemChanged(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        SliceViewHolder sliceViewHolder = (SliceViewHolder) viewHolder;
        SliceContent sliceContent = ((SliceWrapper) ((ArrayList) this.mSlices).get(i)).mItem;
        if (sliceViewHolder.mSliceChildView == null || sliceContent == null) {
            return;
        }
        RowStyle rowStyle = SliceAdapter.this.mSliceStyle.getRowStyle();
        sliceViewHolder.mSliceChildView.setOnClickListener(sliceViewHolder);
        sliceViewHolder.mSliceChildView.setOnTouchListener(sliceViewHolder);
        SliceChildView sliceChildView = sliceViewHolder.mSliceChildView;
        SliceAdapter sliceAdapter = SliceAdapter.this;
        sliceChildView.mLoadingListener = sliceAdapter;
        boolean z = sliceContent instanceof RowContent ? ((RowContent) sliceContent).mIsHeader : i == 0;
        sliceChildView.setLoadingActions(sliceAdapter.mLoadingActions);
        sliceViewHolder.mSliceChildView.setPolicy(SliceAdapter.this.mPolicy);
        SliceChildView sliceChildView2 = sliceViewHolder.mSliceChildView;
        Integer num = rowStyle.mTintColor;
        sliceChildView2.setTint(num != null ? num.intValue() : rowStyle.mSliceStyle.mTintColor);
        sliceViewHolder.mSliceChildView.setStyle(SliceAdapter.this.mSliceStyle, rowStyle);
        sliceViewHolder.mSliceChildView.setShowLastUpdated(z && SliceAdapter.this.mShowLastUpdated);
        sliceViewHolder.mSliceChildView.setLastUpdated(z ? SliceAdapter.this.mLastUpdated : -1L);
        int i2 = i == 0 ? SliceAdapter.this.mInsetTop : 0;
        int i3 = i == ((ArrayList) SliceAdapter.this.mSlices).size() - 1 ? SliceAdapter.this.mInsetBottom : 0;
        SliceChildView sliceChildView3 = sliceViewHolder.mSliceChildView;
        SliceAdapter sliceAdapter2 = SliceAdapter.this;
        sliceChildView3.setInsets(sliceAdapter2.mInsetStart, i2, sliceAdapter2.mInsetEnd, i3);
        sliceViewHolder.mSliceChildView.setAllowTwoLines(SliceAdapter.this.mAllowTwoLines);
        sliceViewHolder.mSliceChildView.setSliceActions(z ? SliceAdapter.this.mSliceActions : null);
        boolean z2 = z;
        sliceViewHolder.mSliceChildView.setSliceItem(sliceContent, z2, i, ((ArrayList) SliceAdapter.this.mSlices).size(), SliceAdapter.this.mSliceObserver);
        sliceViewHolder.mSliceChildView.setTag(new int[]{ListContent.getRowType(sliceContent, z2, SliceAdapter.this.mSliceActions), i});
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
        View gridRowView;
        if (i == 3) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.abc_slice_grid, (ViewGroup) null);
            gridRowView = viewInflate instanceof GridRowView ? (GridRowView) viewInflate : new GridRowView(this.mContext, null);
        } else if (i == 4) {
            gridRowView = LayoutInflater.from(this.mContext).inflate(R.layout.abc_slice_message, (ViewGroup) null);
        } else if (i != 5) {
            Context context = this.mContext;
            RowView rowView = new RowView(context);
            rowView.mToggles = new android.util.ArrayMap();
            rowView.mActions = new android.util.ArrayMap();
            rowView.mLoadingActions = new HashSet();
            RowView.AnonymousClass2 anonymousClass2 = new RowView.AnonymousClass2();
            anonymousClass2.this$0 = rowView;
            VarHandle.storeStoreFence();
            rowView.mRangeUpdater = anonymousClass2;
            RowView.AnonymousClass3 anonymousClass3 = new RowView.AnonymousClass3();
            anonymousClass3.this$0 = rowView;
            VarHandle.storeStoreFence();
            rowView.mSeekBarChangeListener = anonymousClass3;
            RowView.AnonymousClass4 anonymousClass4 = new RowView.AnonymousClass4();
            anonymousClass4.this$0 = rowView;
            VarHandle.storeStoreFence();
            rowView.mRatingBarChangeListener = anonymousClass4;
            rowView.mIconSize = rowView.getContext().getResources().getDimensionPixelSize(R.dimen.abc_slice_icon_size);
            rowView.mImageSize = rowView.getContext().getResources().getDimensionPixelSize(R.dimen.abc_slice_small_image_size);
            LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.abc_slice_small_template, (ViewGroup) rowView, false);
            rowView.mRootView = linearLayout;
            rowView.addView(linearLayout);
            rowView.mStartContainer = (LinearLayout) rowView.findViewById(R.id.icon_frame);
            LinearLayout linearLayout2 = (LinearLayout) rowView.findViewById(android.R.id.content);
            rowView.mContent = linearLayout2;
            rowView.mSubContent = (LinearLayout) rowView.findViewById(R.id.subcontent);
            rowView.mPrimaryText = (TextView) rowView.findViewById(android.R.id.title);
            rowView.mSecondaryText = (TextView) rowView.findViewById(android.R.id.summary);
            rowView.mLastUpdatedText = (TextView) rowView.findViewById(R.id.last_updated);
            rowView.mBottomDivider = rowView.findViewById(R.id.bottom_divider);
            rowView.mActionDivider = rowView.findViewById(R.id.action_divider);
            ProgressBar progressBar = (ProgressBar) rowView.findViewById(R.id.action_sent_indicator);
            rowView.mActionSpinner = progressBar;
            int colorAttr = SliceViewUtil.getColorAttr(R.attr.colorControlHighlight, rowView.getContext());
            Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
            if (indeterminateDrawable != null && colorAttr != 0) {
                indeterminateDrawable.setColorFilter(colorAttr, PorterDuff.Mode.MULTIPLY);
                progressBar.setProgressDrawable(indeterminateDrawable);
            }
            rowView.mEndContainer = (LinearLayout) rowView.findViewById(android.R.id.widget_frame);
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            rowView.setImportantForAccessibility(2);
            linearLayout2.setImportantForAccessibility(2);
            VarHandle.storeStoreFence();
            gridRowView = rowView;
        } else {
            gridRowView = LayoutInflater.from(this.mContext).inflate(R.layout.abc_slice_message_local, (ViewGroup) null);
        }
        gridRowView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new SliceViewHolder(gridRowView);
    }

    public final void onSliceActionLoading(SliceItem sliceItem, int i) {
        this.mLoadingActions.add(sliceItem);
        if (((ArrayList) this.mSlices).size() > i) {
            notifyItemChanged(i);
        } else {
            notifyDataSetChanged();
        }
    }

    public final void setSliceItems(List list) {
        if (list == null) {
            this.mLoadingActions.clear();
            this.mSlices.clear();
        } else {
            IdGenerator idGenerator = this.mIdGen;
            idGenerator.mUsedIds.clear();
            this.mSlices = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SliceContent sliceContent = (SliceContent) it.next();
                List list2 = this.mSlices;
                SliceWrapper sliceWrapper = new SliceWrapper();
                sliceWrapper.mItem = sliceContent;
                SliceItem sliceItem = sliceContent.mSliceItem;
                sliceWrapper.mType = "message".equals(sliceItem.mSubType) ? SliceQuery.findSubtype(sliceItem, (String) null, "source") != null ? 4 : 5 : ArrayUtils.contains(sliceItem.mHints, "horizontal") ? 3 : !ArrayUtils.contains(sliceItem.mHints, "list_item") ? 2 : 1;
                SliceItem sliceItem2 = sliceContent.mSliceItem;
                ArrayMap arrayMap = idGenerator.mUsedIds;
                ArrayMap arrayMap2 = idGenerator.mCurrentIds;
                String strValueOf = ("slice".equals(sliceItem2.mFormat) || "action".equals(sliceItem2.mFormat)) ? String.valueOf(Arrays.asList(sliceItem2.getSlice().mItems).size()) : sliceItem2.toString("");
                if (!arrayMap2.containsKey(strValueOf)) {
                    long j = idGenerator.mNextLong;
                    idGenerator.mNextLong = 1 + j;
                    arrayMap2.put(strValueOf, Long.valueOf(j));
                }
                long jLongValue = ((Long) arrayMap2.get(strValueOf)).longValue();
                Integer num = (Integer) arrayMap.get(strValueOf);
                int iIntValue = num != null ? num.intValue() : 0;
                arrayMap.put(strValueOf, Integer.valueOf(iIntValue + 1));
                sliceWrapper.mId = jLongValue + ((long) (iIntValue * 10000));
                VarHandle.storeStoreFence();
                list2.add(sliceWrapper);
            }
        }
        notifyDataSetChanged();
    }
}
