package com.android.systemui.accessibility.floatingmenu;

import android.content.res.Resources;
import android.os.Handler;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.accessibility.dialog.AccessibilityTarget;
import com.android.internal.util.Preconditions;
import com.android.systemui.util.PluralMessageFormaterKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuView$$ExternalSyntheticLambda1 implements Observer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MenuView f$0;

    public /* synthetic */ MenuView$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        int i = this.$r8$classId;
        MenuView menuView = this.f$0;
        switch (i) {
            case 0:
                MenuFadeEffectInfo menuFadeEffectInfo = (MenuFadeEffectInfo) obj;
                MenuAnimationController menuAnimationController = menuView.mMenuAnimationController;
                boolean z2 = menuFadeEffectInfo.isFadeEffectEnabled;
                float f = menuFadeEffectInfo.opacity;
                menuAnimationController.mIsFadeEffectEnabled = z2;
                Handler handler = menuAnimationController.mHandler;
                handler.removeCallbacksAndMessages(null);
                menuAnimationController.mFadeOutAnimator.cancel();
                menuAnimationController.mFadeOutAnimator.setFloatValues(1.0f, f);
                MenuAnimationController$$ExternalSyntheticLambda3 menuAnimationController$$ExternalSyntheticLambda3 = new MenuAnimationController$$ExternalSyntheticLambda3();
                menuAnimationController$$ExternalSyntheticLambda3.f$0 = menuAnimationController;
                menuAnimationController$$ExternalSyntheticLambda3.f$1 = f;
                VarHandle.storeStoreFence();
                handler.post(menuAnimationController$$ExternalSyntheticLambda3);
                break;
            case 1:
                menuView.mIsMoveToTucked = ((Boolean) obj).booleanValue();
                menuView.onPositionChanged(false);
                break;
            case 2:
                Position position = (Position) obj;
                MenuViewAppearance menuViewAppearance = menuView.mMenuViewAppearance;
                Position position2 = menuViewAppearance.mPercentagePosition;
                position2.getClass();
                float f2 = position.mPercentageX;
                float f3 = position.mPercentageY;
                position2.mPercentageX = f2;
                position2.mPercentageY = f3;
                menuViewAppearance.mRadii = MenuViewAppearance.createRadii(menuViewAppearance.getMenuRadius(menuViewAppearance.mTargetFeaturesSize), menuViewAppearance.isMenuOnLeftSide());
                menuView.onPositionChanged(false);
                menuView.mAdapter.mBadgeOnLeftSide = !menuView.mMenuViewAppearance.isMenuOnLeftSide();
                menuView.mAdapter.notifyDataSetChanged();
                break;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                menuView.mMenuAnimationController.fadeInNowIfEnabled();
                MenuViewAppearance menuViewAppearance2 = menuView.mMenuViewAppearance;
                menuViewAppearance2.mSizeType = iIntValue;
                menuViewAppearance2.mRadii = MenuViewAppearance.createRadii(menuViewAppearance2.getMenuRadius(menuViewAppearance2.mTargetFeaturesSize), menuViewAppearance2.isMenuOnLeftSide());
                AccessibilityTargetAdapter accessibilityTargetAdapter = menuView.mAdapter;
                MenuViewAppearance menuViewAppearance3 = menuView.mMenuViewAppearance;
                int i2 = menuViewAppearance3.mSizeType;
                accessibilityTargetAdapter.mItemPadding = i2 == 0 ? menuViewAppearance3.mSmallPadding : menuViewAppearance3.mLargePadding;
                accessibilityTargetAdapter.mIconWidthHeight = i2 == 0 ? menuViewAppearance3.mSmallIconSize : menuViewAppearance3.mLargeIconSize;
                accessibilityTargetAdapter.mBadgeWidthHeight = i2 == 0 ? menuViewAppearance3.mSmallBadgeSize : menuViewAppearance3.mLargeBadgeSize;
                accessibilityTargetAdapter.notifyDataSetChanged();
                menuView.onSizeChanged();
                menuView.onEdgeChanged();
                menuView.onPositionChanged(false);
                menuView.mMenuAnimationController.fadeOutIfEnabled();
                break;
            case 4:
                List list = (List) obj;
                menuView.mMenuAnimationController.fadeInNowIfEnabled();
                List listUnmodifiableList = Collections.unmodifiableList(menuView.mTargetFeatures.stream().toList());
                menuView.mTargetFeatures.clear();
                menuView.mTargetFeatures.addAll(list);
                MenuViewAppearance menuViewAppearance4 = menuView.mMenuViewAppearance;
                menuViewAppearance4.mTargetFeaturesSize = list.size();
                menuViewAppearance4.mRadii = MenuViewAppearance.createRadii(menuViewAppearance4.getMenuRadius(r5), menuViewAppearance4.isMenuOnLeftSide());
                RecyclerView recyclerView = menuView.mTargetFeaturesView;
                MenuViewAppearance menuViewAppearance5 = menuView.mMenuViewAppearance;
                recyclerView.setOverScrollMode(menuViewAppearance5.calculateActualMenuHeight() > menuViewAppearance5.getWindowAvailableBounds().height() ? 0 : 2);
                MenuTargetsCallback menuTargetsCallback = new MenuTargetsCallback();
                ArrayList arrayList = new ArrayList();
                menuTargetsCallback.mOldTargets = arrayList;
                ArrayList arrayList2 = new ArrayList();
                menuTargetsCallback.mNewTargets = arrayList2;
                arrayList.addAll(listUnmodifiableList);
                arrayList2.addAll(list);
                VarHandle.storeStoreFence();
                DiffUtil.calculateDiff(menuTargetsCallback).dispatchUpdatesTo(new AdapterListUpdateCallback(menuView.mAdapter));
                menuView.onSizeChanged();
                menuView.onEdgeChanged();
                menuView.onPositionChanged(false);
                if (listUnmodifiableList.size() != list.size()) {
                    z = false;
                } else {
                    for (int i3 = 0; i3 < listUnmodifiableList.size(); i3++) {
                        if (((AccessibilityTarget) listUnmodifiableList.get(i3)).getUid() != ((AccessibilityTarget) list.get(i3)).getUid()) {
                            z = false;
                        }
                    }
                    z = true;
                }
                MenuViewLayer$$ExternalSyntheticLambda8 menuViewLayer$$ExternalSyntheticLambda8 = menuView.mFeaturesChangeListener;
                if (menuViewLayer$$ExternalSyntheticLambda8 != null && !z) {
                    MenuViewLayer menuViewLayer = menuViewLayer$$ExternalSyntheticLambda8.f$0;
                    if (list.size() >= 1) {
                        if (menuViewLayer.mMessageView.getVisibility() == 0) {
                            menuViewLayer.undo();
                        }
                        TextView textView = (TextView) menuViewLayer.mMessageView.getChildAt(0);
                        Preconditions.checkArgument(list.size() > 0, "The list should at least have one feature.");
                        int size = list.size();
                        Resources resources = menuViewLayer.getResources();
                        textView.setText(size == 1 ? resources.getString(R.string.accessibility_floating_button_undo_message_label_text, ((AccessibilityTarget) list.get(0)).getLabel()) : PluralMessageFormaterKt.icuMessageFormat(resources, R.string.accessibility_floating_button_undo_message_number_text, size));
                    }
                }
                menuView.mMenuAnimationController.fadeOutIfEnabled();
                break;
            case 5:
                ((Integer) obj).getClass();
                MenuView.m931$r8$lambda$GUIj9OveGEj5Em8JIyeQGgytE(menuView);
                break;
            default:
                ((Integer) obj).getClass();
                MenuView.$r8$lambda$I0zxf9TDdcGmEJvEDSfzXX0AjDA(menuView);
                break;
        }
    }
}
