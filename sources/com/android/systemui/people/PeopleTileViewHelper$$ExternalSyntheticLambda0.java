package com.android.systemui.people;

import android.app.people.PeopleSpaceTile;
import android.content.Context;
import android.text.TextUtils;
import android.util.SizeF;
import com.android.systemui.people.widget.PeopleTileKey;
import com.android.wm.shell.R;
import java.util.Locale;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PeopleTileViewHelper$$ExternalSyntheticLambda0 implements Function {
    public /* synthetic */ Context f$0;
    public /* synthetic */ PeopleSpaceTile f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ PeopleTileKey f$3;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Context context = this.f$0;
        PeopleSpaceTile peopleSpaceTile = this.f$1;
        int i = this.f$2;
        PeopleTileKey peopleTileKey = this.f$3;
        SizeF sizeF = (SizeF) obj;
        int width = (int) sizeF.getWidth();
        int height = (int) sizeF.getHeight();
        PeopleTileViewHelper peopleTileViewHelper = new PeopleTileViewHelper();
        peopleTileViewHelper.mContext = context;
        peopleTileViewHelper.mTile = peopleSpaceTile;
        peopleTileViewHelper.mKey = peopleTileKey;
        peopleTileViewHelper.mAppWidgetId = i;
        peopleTileViewHelper.mDensity = context.getResources().getDisplayMetrics().density;
        peopleTileViewHelper.mWidth = width;
        peopleTileViewHelper.mHeight = height;
        int i2 = 2;
        if (height < peopleTileViewHelper.getSizeInDp(R.dimen.required_height_for_large) || width < peopleTileViewHelper.getSizeInDp(R.dimen.required_width_for_large)) {
            if (height < peopleTileViewHelper.getSizeInDp(R.dimen.required_height_for_medium) || width < peopleTileViewHelper.getSizeInDp(R.dimen.required_width_for_medium)) {
                i2 = 0;
            } else {
                peopleTileViewHelper.mMediumVerticalPadding = Math.max(4, Math.min(Math.floorDiv(height - (peopleTileViewHelper.getLineHeightFromResource(R.dimen.name_text_size_for_medium_content) + (peopleTileViewHelper.getSizeInDp(R.dimen.avatar_size_for_medium) + 4)), 2), 16));
                i2 = 1;
            }
        }
        peopleTileViewHelper.mLayoutSize = i2;
        peopleTileViewHelper.mIsLeftToRight = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0;
        return peopleTileViewHelper.getViews();
    }
}
