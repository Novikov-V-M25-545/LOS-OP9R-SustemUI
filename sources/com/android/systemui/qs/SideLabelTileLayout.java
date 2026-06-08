package com.android.systemui.qs;

import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.systemui.flags.Flags;
import com.android.systemui.flags.RefactorFlag;
import com.android.systemui.flags.RefactorFlag$Companion$$ExternalSyntheticLambda0;
import com.android.systemui.flags.ReleasedFlag;
import com.android.systemui.util.Utils;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class SideLabelTileLayout extends TileLayout {
    public final boolean isSmallLandscapeLockscreenEnabled;

    public SideLabelTileLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mResourceCellHeightResId = R.dimen.qs_tile_height;
        int i = 1;
        this.mRows = 1;
        this.mRecords = new ArrayList();
        this.mMaxAllowedRows = 3;
        this.mMinRows = 1;
        this.mMaxColumns = 100;
        this.mSquishinessFraction = 1.0f;
        ReleasedFlag releasedFlag = Flags.LOCKSCREEN_ENABLE_LANDSCAPE;
        RefactorFlag$Companion$$ExternalSyntheticLambda0 refactorFlag$Companion$$ExternalSyntheticLambda0 = new RefactorFlag$Companion$$ExternalSyntheticLambda0(i);
        refactorFlag$Companion$$ExternalSyntheticLambda0.f$0 = releasedFlag;
        VarHandle.storeStoreFence();
        Boolean bool = (Boolean) new RefactorFlag(releasedFlag, refactorFlag$Companion$$ExternalSyntheticLambda0).isEnabled$delegate.getValue();
        bool.booleanValue();
        this.mIsSmallLandscapeLockscreenEnabled = bool;
        this.mLessRows = Settings.System.getInt(context.getContentResolver(), "qs_less_rows", 0) != 0 || Utils.useQsMediaPlayer(context);
        this.mTempTextView = new TextView(context);
        updateResources();
        RefactorFlag$Companion$$ExternalSyntheticLambda0 refactorFlag$Companion$$ExternalSyntheticLambda02 = new RefactorFlag$Companion$$ExternalSyntheticLambda0(i);
        refactorFlag$Companion$$ExternalSyntheticLambda02.f$0 = releasedFlag;
        VarHandle.storeStoreFence();
        this.isSmallLandscapeLockscreenEnabled = ((Boolean) new RefactorFlag(releasedFlag, refactorFlag$Companion$$ExternalSyntheticLambda02).isEnabled$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.qs.TileLayout
    public final boolean updateMaxRows(int i) {
        int i2 = this.mRows;
        int i3 = this.mMaxAllowedRows;
        this.mRows = i3;
        int i4 = this.mColumns;
        int i5 = ((i + i4) - 1) / i4;
        if (i3 > i5) {
            this.mRows = i5;
        }
        return i2 != this.mRows;
    }

    public boolean updateResources() {
        Resources resources = getResources();
        boolean z = true;
        this.mResourceColumns = Math.max(1, (this.mIsSmallLandscapeLockscreenEnabled.booleanValue() && ((ViewGroup) this).mContext.getResources().getBoolean(R.bool.is_small_screen_landscape)) ? resources.getInteger(R.integer.small_land_lockscreen_quick_settings_num_columns) : resources.getInteger(R.integer.quick_settings_num_columns));
        this.mResourceCellHeight = resources.getDimensionPixelSize(this.mResourceCellHeightResId);
        this.mCellMarginHorizontal = resources.getDimensionPixelSize(R.dimen.qs_tile_margin_horizontal);
        this.mCellMarginVertical = resources.getDimensionPixelSize(R.dimen.qs_tile_margin_vertical);
        int iMax = Math.max(1, (this.mIsSmallLandscapeLockscreenEnabled.booleanValue() && ((ViewGroup) this).mContext.getResources().getBoolean(R.bool.is_small_screen_landscape)) ? resources.getInteger(R.integer.small_land_lockscreen_quick_settings_max_rows) : resources.getInteger(R.integer.quick_settings_max_rows));
        this.mMaxAllowedRows = iMax;
        if (this.mLessRows) {
            this.mMaxAllowedRows = Math.max(this.mMinRows, iMax - 1);
        }
        this.mTempTextView.dispatchConfigurationChanged(((ViewGroup) this).mContext.getResources().getConfiguration());
        estimateCellHeight();
        if (updateColumns()) {
            requestLayout();
        } else {
            z = false;
        }
        this.mMaxAllowedRows = (this.isSmallLandscapeLockscreenEnabled && ((ViewGroup) this).mContext.getResources().getBoolean(R.bool.is_small_screen_landscape)) ? getContext().getResources().getInteger(R.integer.small_land_lockscreen_quick_settings_max_rows) : getContext().getResources().getInteger(R.integer.quick_settings_max_rows);
        return z;
    }
}
