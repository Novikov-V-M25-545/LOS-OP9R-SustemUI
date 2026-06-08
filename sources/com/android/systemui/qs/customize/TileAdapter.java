package com.android.systemui.qs.customize;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.customize.TileQueryHelper;
import com.android.systemui.qs.tileimpl.QSTileViewImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileAdapter extends RecyclerView.Adapter {
    public int mAccessibilityAction;
    public TileAdapterDelegate mAccessibilityDelegate;
    public int mAccessibilityFromIndex;
    public List mAllTiles;
    public AnonymousClass5 mCallbacks;
    public Context mContext;
    public Holder mCurrentDrag;
    public List mCurrentSpecs;
    public TileItemDecoration mDecoration;
    public int mEditIndex;
    public int mFocusIndex;
    public Handler mHandler;
    public QSHostAdapter mHost;
    public boolean mIsSmallLandscapeLockscreenEnabled;
    public ItemTouchHelper mItemTouchHelper;
    public MarginTileDecoration mMarginDecoration;
    public int mMinNumTiles;
    public int mMinTileViewHeight;
    public boolean mNeedsFocus;
    public int mNumColumns;
    public List mOtherTiles;
    public RecyclerView mRecyclerView;
    public AnonymousClass4 mSizeLookup;
    public TextView mTempTextView;
    public int mTileDividerIndex;
    public List mTiles;
    public UiEventLogger mUiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.qs.customize.TileAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ TileAdapter this$0;
        public /* synthetic */ Holder val$holder;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    TileAdapter.m2522$$Nest$mselectPosition(this.this$0, this.val$holder.getLayoutPosition());
                    break;
                default:
                    int layoutPosition = this.val$holder.getLayoutPosition();
                    if (layoutPosition != -1) {
                        TileAdapter tileAdapter = this.this$0;
                        if (tileAdapter.mAccessibilityAction != 0) {
                            TileAdapter.m2522$$Nest$mselectPosition(tileAdapter, layoutPosition);
                        }
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.customize.TileAdapter$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements View.OnLayoutChangeListener {
        public /* synthetic */ Holder val$holder;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.val$holder.mTileView.removeOnLayoutChangeListener(this);
            this.val$holder.mTileView.requestAccessibilityFocus();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Holder extends RecyclerView.ViewHolder {
        public QSTileViewImpl mTileView;

        public Holder(View view) {
            super(view);
            if (view instanceof FrameLayout) {
                QSTileViewImpl qSTileViewImpl = (QSTileViewImpl) ((FrameLayout) view).getChildAt(0);
                this.mTileView = qSTileViewImpl;
                qSTileViewImpl.icon.mAnimationEnabled = false;
                qSTileViewImpl.setTag(this);
                ViewCompat.setAccessibilityDelegate(qSTileViewImpl, TileAdapter.this.mAccessibilityDelegate);
            }
        }

        public final void stopDrag() {
            this.itemView.animate().setDuration(100L).scaleX(1.0f).scaleY(1.0f);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MarginTileDecoration extends RecyclerView.ItemDecoration {
        public int mHalfMargin;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            if (recyclerView.getLayoutManager() == null) {
                return;
            }
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            int i = ((GridLayoutManager.LayoutParams) view.getLayoutParams()).mSpanIndex;
            if (view instanceof TextView) {
                super.getItemOffsets(rect, view, recyclerView, state);
                return;
            }
            if (i != 0 && i != gridLayoutManager.mSpanCount - 1) {
                int i2 = this.mHalfMargin;
                rect.left = i2;
                rect.right = i2;
            } else {
                if (recyclerView.isLayoutRtl()) {
                    if (i == 0) {
                        rect.left = this.mHalfMargin;
                        rect.right = 0;
                        return;
                    } else {
                        rect.left = 0;
                        rect.right = this.mHalfMargin;
                        return;
                    }
                }
                if (i == 0) {
                    rect.left = 0;
                    rect.right = this.mHalfMargin;
                } else {
                    rect.left = this.mHalfMargin;
                    rect.right = 0;
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TileItemDecoration extends RecyclerView.ItemDecoration {
        public Drawable mDrawable;
        public /* synthetic */ TileAdapter this$0;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void onDraw(Canvas canvas, RecyclerView recyclerView) {
            TileAdapter tileAdapter = this.this$0;
            int childCount = recyclerView.getChildCount();
            int width = recyclerView.getWidth();
            int bottom = recyclerView.getBottom();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(childAt);
                if (childViewHolder != tileAdapter.mCurrentDrag && childViewHolder.getBindingAdapterPosition() != 0 && (childViewHolder.getBindingAdapterPosition() >= tileAdapter.mEditIndex || (childAt instanceof TextView))) {
                    int top = childAt.getTop();
                    WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                    this.mDrawable.setBounds(0, Math.round(childAt.getTranslationY()) + top, width, bottom);
                    this.mDrawable.draw(canvas);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mselectPosition, reason: not valid java name */
    public static void m2522$$Nest$mselectPosition(TileAdapter tileAdapter, int i) {
        if (tileAdapter.mAccessibilityAction == 1) {
            List list = tileAdapter.mTiles;
            int i2 = tileAdapter.mEditIndex;
            tileAdapter.mEditIndex = i2 - 1;
            list.remove(i2);
        }
        tileAdapter.mAccessibilityAction = 0;
        tileAdapter.move(tileAdapter.mAccessibilityFromIndex, i, false);
        tileAdapter.mFocusIndex = i;
        tileAdapter.mNeedsFocus = true;
        tileAdapter.notifyDataSetChanged();
    }

    public static String strip(TileQueryHelper.TileInfo tileInfo) {
        String str = tileInfo.spec;
        if (!str.startsWith("custom(")) {
            return str;
        }
        String strSubstring = str.substring(7, str.length() - 1);
        if (strSubstring.isEmpty()) {
            throw new IllegalArgumentException("Empty custom tile spec action");
        }
        return ComponentName.unflattenFromString(strSubstring).getPackageName();
    }

    public final void focusOnHolder(Holder holder) {
        QSTileViewImpl qSTileViewImpl = holder.mTileView;
        if (this.mNeedsFocus) {
            qSTileViewImpl.requestLayout();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.val$holder = holder;
            VarHandle.storeStoreFence();
            qSTileViewImpl.addOnLayoutChangeListener(anonymousClass3);
            this.mNeedsFocus = false;
            this.mFocusIndex = -1;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.mTiles).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            return 3;
        }
        if (this.mAccessibilityAction == 1 && i == this.mEditIndex - 1) {
            return 2;
        }
        if (i == this.mTileDividerIndex) {
            return 4;
        }
        return ((ArrayList) this.mTiles).get(i) == null ? 1 : 0;
    }

    public final void move(int i, int i2, boolean z) {
        if (i2 == i) {
            return;
        }
        List list = this.mTiles;
        list.add(i2, list.remove(i));
        if (z) {
            this.mObservable.notifyItemMoved(i, i2);
        }
        updateDividerLocations();
        int i3 = this.mEditIndex;
        if (i2 >= i3) {
            this.mUiEventLogger.log(QSEditEvent.QS_EDIT_REMOVE, 0, strip((TileQueryHelper.TileInfo) ((ArrayList) this.mTiles).get(i2)));
        } else if (i >= i3) {
            this.mUiEventLogger.log(QSEditEvent.QS_EDIT_ADD, 0, strip((TileQueryHelper.TileInfo) ((ArrayList) this.mTiles).get(i2)));
        } else {
            this.mUiEventLogger.log(QSEditEvent.QS_EDIT_MOVE, 0, strip((TileQueryHelper.TileInfo) ((ArrayList) this.mTiles).get(i2)));
        }
        saveSpecs(this.mHost);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        int i3 = this.mMinNumTiles;
        Holder holder = (Holder) viewHolder;
        QSTileViewImpl qSTileViewImpl = holder.mTileView;
        if (qSTileViewImpl != null) {
            qSTileViewImpl.setMinimumHeight(this.mMinTileViewHeight);
        }
        int i4 = holder.mItemViewType;
        int i5 = 1;
        if (i4 == 3) {
            View view = holder.itemView;
            boolean z = this.mAccessibilityAction == 0;
            view.setFocusable(z);
            view.setImportantForAccessibility(z ? 1 : 4);
            view.setFocusableInTouchMode(z);
            return;
        }
        if (i4 == 4) {
            holder.itemView.setVisibility(this.mTileDividerIndex < ((ArrayList) this.mTiles).size() - 1 ? 0 : 4);
            return;
        }
        if (i4 == 1) {
            Resources resources = this.mContext.getResources();
            ((TextView) holder.itemView.findViewById(R.id.title)).setText(this.mCurrentDrag == null ? resources.getString(com.android.wm.shell.R.string.drag_to_add_tiles) : (((ArrayList) this.mCurrentSpecs).size() <= i3 && this.mCurrentDrag.getBindingAdapterPosition() < this.mEditIndex) ? resources.getString(com.android.wm.shell.R.string.drag_to_remove_disabled, Integer.valueOf(i3)) : resources.getString(com.android.wm.shell.R.string.drag_to_remove_tiles));
            View view2 = holder.itemView;
            boolean z2 = this.mAccessibilityAction == 0;
            view2.setFocusable(z2);
            view2.setImportantForAccessibility(z2 ? 1 : 4);
            view2.setFocusableInTouchMode(z2);
            return;
        }
        if (i4 == 2) {
            qSTileViewImpl.setClickable(true);
            qSTileViewImpl.setFocusable(true);
            qSTileViewImpl.setFocusableInTouchMode(true);
            qSTileViewImpl.setVisibility(0);
            qSTileViewImpl.setImportantForAccessibility(1);
            qSTileViewImpl.setContentDescription(this.mContext.getString(com.android.wm.shell.R.string.accessibility_qs_edit_tile_add_to_position, Integer.valueOf(i)));
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(z ? 1 : 0);
            anonymousClass1.this$0 = this;
            anonymousClass1.val$holder = holder;
            VarHandle.storeStoreFence();
            qSTileViewImpl.setOnClickListener(anonymousClass1);
            focusOnHolder(holder);
            return;
        }
        TileQueryHelper.TileInfo tileInfo = (TileQueryHelper.TileInfo) ((ArrayList) this.mTiles).get(i);
        boolean z3 = i > 0 && i < this.mEditIndex;
        if (z3 && this.mAccessibilityAction == 1) {
            tileInfo.state.contentDescription = this.mContext.getString(com.android.wm.shell.R.string.accessibility_qs_edit_tile_add_to_position, Integer.valueOf(i));
        } else if (z3 && this.mAccessibilityAction == 2) {
            tileInfo.state.contentDescription = this.mContext.getString(com.android.wm.shell.R.string.accessibility_qs_edit_tile_move_to_position, Integer.valueOf(i));
        } else if (z3 || !((i2 = this.mAccessibilityAction) == 2 || i2 == 1)) {
            QSTile.State state = tileInfo.state;
            state.contentDescription = state.label;
        } else {
            tileInfo.state.contentDescription = this.mContext.getString(com.android.wm.shell.R.string.accessibilit_qs_edit_tile_add_move_invalid_position);
        }
        QSTile.State state2 = tileInfo.state;
        boolean z4 = tileInfo.isSystem;
        state2.expandedAccessibilityClassName = "";
        CustomizeTileView customizeTileView = (CustomizeTileView) qSTileViewImpl;
        Objects.requireNonNull(customizeTileView, "The holder must have a tileView");
        customizeTileView.handleStateChanged(tileInfo.state);
        customizeTileView.showAppLabel = i > this.mEditIndex && !z4;
        TextView textView = customizeTileView.secondaryLabel;
        TextView textView2 = textView != null ? textView : null;
        if (textView == null) {
            textView = null;
        }
        textView2.setVisibility((!customizeTileView.showAppLabel || TextUtils.isEmpty(textView.getText())) ? 8 : 0);
        z = i < this.mEditIndex || z4;
        customizeTileView.showSideView = z;
        if (!z) {
            ViewGroup viewGroup = customizeTileView.sideView;
            if (viewGroup == null) {
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
        }
        qSTileViewImpl.setSelected(true);
        qSTileViewImpl.setImportantForAccessibility(1);
        qSTileViewImpl.setClickable(true);
        qSTileViewImpl.setOnClickListener(null);
        qSTileViewImpl.setFocusable(true);
        qSTileViewImpl.setFocusableInTouchMode(true);
        qSTileViewImpl.setAccessibilityTraversalBefore(-1);
        if (this.mAccessibilityAction != 0) {
            qSTileViewImpl.setClickable(z3);
            qSTileViewImpl.setFocusable(z3);
            qSTileViewImpl.setFocusableInTouchMode(z3);
            if (z3) {
                AnonymousClass1 anonymousClass12 = new AnonymousClass1(i5);
                anonymousClass12.this$0 = this;
                anonymousClass12.val$holder = holder;
                VarHandle.storeStoreFence();
                qSTileViewImpl.setOnClickListener(anonymousClass12);
            }
        }
        if (i == this.mFocusIndex) {
            focusOnHolder(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int dimensionPixelSize = 0;
        if (i != 3) {
            if (i == 4) {
                return new Holder(layoutInflaterFrom.inflate(com.android.wm.shell.R.layout.qs_customize_tile_divider, viewGroup, false));
            }
            if (i == 1) {
                return new Holder(layoutInflaterFrom.inflate(com.android.wm.shell.R.layout.qs_customize_divider, viewGroup, false));
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(com.android.wm.shell.R.layout.qs_customize_tile_frame, viewGroup, false);
            frameLayout.setClipChildren(false);
            CustomizeTileView customizeTileView = new CustomizeTileView(context, false, null);
            customizeTileView.showSideView = true;
            frameLayout.addView(customizeTileView);
            return new Holder(frameLayout);
        }
        View viewInflate = layoutInflaterFrom.inflate(com.android.wm.shell.R.layout.qs_customize_header, viewGroup, false);
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(com.android.wm.shell.R.style.QSCustomizeToolbar, com.android.internal.R.styleable.Toolbar);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(27, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, R.styleable.View);
            dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(36, 0);
            typedArrayObtainStyledAttributes2.recycle();
        }
        viewInflate.setMinimumHeight(((resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.qs_brightness_margin_bottom) + (resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.qs_brightness_margin_top) + (resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.brightness_mirror_height) + resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.qs_panel_padding_top)))) - dimensionPixelSize) - resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.qs_tile_margin_top_bottom));
        return new Holder(viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView() {
        this.mRecyclerView = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        Holder holder = (Holder) viewHolder;
        holder.stopDrag();
        holder.itemView.clearAnimation();
        holder.itemView.setScaleX(1.0f);
        holder.itemView.setScaleY(1.0f);
        return true;
    }

    public final void recalcSpecs() {
        TileQueryHelper.TileInfo tileInfo;
        if (this.mCurrentSpecs == null || this.mAllTiles == null) {
            return;
        }
        this.mOtherTiles = new ArrayList(this.mAllTiles);
        this.mTiles.clear();
        this.mTiles.add(null);
        int i = 0;
        for (int i2 = 0; i2 < ((ArrayList) this.mCurrentSpecs).size(); i2++) {
            String str = (String) ((ArrayList) this.mCurrentSpecs).get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= ((ArrayList) this.mOtherTiles).size()) {
                    tileInfo = null;
                    break;
                } else {
                    if (((TileQueryHelper.TileInfo) ((ArrayList) this.mOtherTiles).get(i3)).spec.equals(str)) {
                        tileInfo = (TileQueryHelper.TileInfo) this.mOtherTiles.remove(i3);
                        break;
                    }
                    i3++;
                }
            }
            if (tileInfo != null) {
                this.mTiles.add(tileInfo);
            }
        }
        this.mTiles.add(null);
        while (i < ((ArrayList) this.mOtherTiles).size()) {
            TileQueryHelper.TileInfo tileInfo2 = (TileQueryHelper.TileInfo) ((ArrayList) this.mOtherTiles).get(i);
            if (tileInfo2.isSystem) {
                this.mOtherTiles.remove(i);
                this.mTiles.add(tileInfo2);
                i--;
            }
            i++;
        }
        this.mTileDividerIndex = ((ArrayList) this.mTiles).size();
        this.mTiles.add(null);
        this.mTiles.addAll(this.mOtherTiles);
        updateDividerLocations();
        notifyDataSetChanged();
    }

    public final void saveSpecs(QSHostAdapter qSHostAdapter) {
        ArrayList arrayList = new ArrayList();
        this.mNeedsFocus = false;
        if (this.mAccessibilityAction == 1) {
            List list = this.mTiles;
            int i = this.mEditIndex - 1;
            this.mEditIndex = i;
            list.remove(i);
            notifyDataSetChanged();
        }
        this.mAccessibilityAction = 0;
        for (int i2 = 1; i2 < ((ArrayList) this.mTiles).size() && ((ArrayList) this.mTiles).get(i2) != null; i2++) {
            arrayList.add(((TileQueryHelper.TileInfo) ((ArrayList) this.mTiles).get(i2)).spec);
        }
        qSHostAdapter.changeTilesByUser(arrayList);
        this.mCurrentSpecs = arrayList;
    }

    public final void updateDividerLocations() {
        this.mEditIndex = -1;
        this.mTileDividerIndex = ((ArrayList) this.mTiles).size();
        for (int i = 1; i < ((ArrayList) this.mTiles).size(); i++) {
            if (((ArrayList) this.mTiles).get(i) == null) {
                if (this.mEditIndex == -1) {
                    this.mEditIndex = i;
                } else {
                    this.mTileDividerIndex = i;
                }
            }
        }
        int size = ((ArrayList) this.mTiles).size() - 1;
        int i2 = this.mTileDividerIndex;
        if (size == i2) {
            notifyItemChanged(i2);
        }
    }
}
