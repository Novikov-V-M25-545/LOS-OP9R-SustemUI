package com.android.systemui.qs;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.FontSizeUtils;
import com.android.systemui.qs.QSPanel;
import com.android.systemui.qs.QSPanelControllerBase;
import com.android.systemui.qs.tileimpl.QSTileViewImpl;
import com.android.wm.shell.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TileLayout extends ViewGroup implements QSPanel.QSTileLayout {
    public int mCellHeight;
    public int mCellMarginHorizontal;
    public int mCellMarginVertical;
    public int mCellWidth;
    public int mColumns;
    public int mEstimatedCellHeight;
    public Boolean mIsSmallLandscapeLockscreenEnabled;
    public int mLastTileBottom;
    public boolean mLessRows;
    public boolean mListening;
    public int mMaxAllowedRows;
    public int mMaxColumns;
    public int mMinRows;
    public ArrayList mRecords;
    public int mResourceCellHeight;
    public int mResourceCellHeightResId;
    public int mResourceColumns;
    public int mRows;
    public float mSquishinessFraction;
    public TextView mTempTextView;

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final void addTile(QSPanelControllerBase.TileRecord tileRecord) {
        this.mRecords.add(tileRecord);
        tileRecord.tile.setListening(this, this.mListening);
        QSTileViewImpl qSTileViewImpl = tileRecord.tileView;
        float f = this.mSquishinessFraction;
        if (qSTileViewImpl.squishinessFraction != f) {
            qSTileViewImpl.squishinessFraction = f;
            qSTileViewImpl.updateHeight();
        }
        addView(qSTileViewImpl);
    }

    public void estimateCellHeight() {
        FontSizeUtils.updateFontSize(this.mTempTextView, R.dimen.qs_tile_text_size);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.mTempTextView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        this.mEstimatedCellHeight = (((ViewGroup) this).mContext.getResources().getDimensionPixelSize(R.dimen.qs_tile_padding) * 2) + (this.mTempTextView.getMeasuredHeight() * 2);
    }

    public int getMaxColumns() {
        return this.mMaxColumns;
    }

    public int getMinRows() {
        return this.mMinRows;
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final int getNumVisibleTiles() {
        return this.mRecords.size();
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final int getTilesHeight() {
        return getPaddingBottom() + this.mLastTileBottom;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void layoutTileRecords(int i, boolean z) {
        boolean z2 = getLayoutDirection() == 1;
        this.mLastTileBottom = 0;
        int iMin = Math.min(i, this.mRows * this.mColumns);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < iMin) {
            if (i3 == this.mColumns) {
                i4++;
                i3 = 0;
            }
            QSPanelControllerBase.TileRecord tileRecord = (QSPanelControllerBase.TileRecord) this.mRecords.get(i2);
            int i5 = (int) (((this.mCellHeight * ((this.mSquishinessFraction * 0.9f) + 0.1f)) + this.mCellMarginVertical) * i4);
            int i6 = z2 ? (this.mColumns - i3) - 1 : i3;
            int paddingStart = getPaddingStart();
            int i7 = this.mCellWidth;
            int i8 = ((this.mCellMarginHorizontal + i7) * i6) + paddingStart;
            int i9 = i7 + i8;
            QSTileViewImpl qSTileViewImpl = tileRecord.tileView;
            int measuredHeight = qSTileViewImpl.getMeasuredHeight() + i5;
            if (z) {
                qSTileViewImpl.layout(i8, i5, i9, measuredHeight);
            } else {
                qSTileViewImpl.setLeftTopRightBottom(i8, i5, i9, measuredHeight);
            }
            qSTileViewImpl.position = i2;
            this.mLastTileBottom = i5 + ((int) (qSTileViewImpl.getMeasuredHeight() * ((this.mSquishinessFraction * 0.9f) + 0.1f)));
            i2++;
            i3++;
        }
    }

    public final void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfoInternal(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(new AccessibilityNodeInfo.CollectionInfo(this.mRecords.size(), 1, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        layoutTileRecords(this.mRecords.size(), true);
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
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = this.mRecords.size();
        int size2 = View.MeasureSpec.getSize(i);
        int paddingStart = (size2 - getPaddingStart()) - getPaddingEnd();
        if (View.MeasureSpec.getMode(i2) == 0) {
            this.mRows = ((size + r11) - 1) / this.mColumns;
        }
        int i3 = this.mColumns;
        this.mCellWidth = (paddingStart - (this.mCellMarginHorizontal * (i3 - 1))) / i3;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(this.mResourceCellHeight, this.mEstimatedCellHeight), 1073741824);
        ArrayList arrayList = this.mRecords;
        int size3 = arrayList.size();
        View view = this;
        int i4 = 0;
        while (i4 < size3) {
            Object obj = arrayList.get(i4);
            i4++;
            QSTileViewImpl qSTileViewImpl = ((QSPanelControllerBase.TileRecord) obj).tileView;
            if (qSTileViewImpl.getVisibility() != 8) {
                qSTileViewImpl.measure(View.MeasureSpec.makeMeasureSpec(this.mCellWidth, 1073741824), iMakeMeasureSpec);
                qSTileViewImpl.updateAccessibilityOrder(view);
                this.mCellHeight = qSTileViewImpl.getMeasuredHeight();
                view = qSTileViewImpl;
            }
        }
        int i5 = this.mCellHeight;
        int i6 = this.mCellMarginVertical;
        int i7 = ((i5 + i6) * this.mRows) - i6;
        setMeasuredDimension(size2, i7 >= 0 ? i7 : 0);
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((QSPanelControllerBase.TileRecord) obj).tile.setListening(this, false);
        }
        this.mRecords.clear();
        super.removeAllViews();
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final void removeTile(QSPanelControllerBase.TileRecord tileRecord) {
        this.mRecords.remove(tileRecord);
        tileRecord.tile.setListening(this, false);
        removeView(tileRecord.tileView);
    }

    public void setListening(boolean z, UiEventLogger uiEventLogger) {
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((QSPanelControllerBase.TileRecord) obj).tile.setListening(this, this.mListening);
        }
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final boolean setMaxColumns(int i) {
        this.mMaxColumns = i;
        return updateColumns();
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final boolean setMinRows(int i) {
        if (this.mMinRows == i) {
            return false;
        }
        this.mMinRows = i;
        updateResources();
        return true;
    }

    @Override // com.android.systemui.qs.QSPanel.QSTileLayout
    public final void setSquishinessFraction(float f) {
        if (Float.compare(this.mSquishinessFraction, f) == 0) {
            return;
        }
        this.mSquishinessFraction = f;
        int i = 0;
        layoutTileRecords(this.mRecords.size(), false);
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            QSTileViewImpl qSTileViewImpl = ((QSPanelControllerBase.TileRecord) obj).tileView;
            float f2 = this.mSquishinessFraction;
            if (qSTileViewImpl.squishinessFraction != f2) {
                qSTileViewImpl.squishinessFraction = f2;
                qSTileViewImpl.updateHeight();
            }
        }
    }

    public final boolean updateColumns() {
        int i = this.mColumns;
        int iMin = Math.min(this.mResourceColumns, this.mMaxColumns);
        this.mColumns = iMin;
        return i != iMin;
    }

    public abstract boolean updateMaxRows(int i);
}
