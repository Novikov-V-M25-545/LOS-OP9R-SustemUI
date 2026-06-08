package com.android.systemui.controls.management;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlHolderAccessibilityDelegate extends AccessibilityDelegateCompat {
    public boolean isFavorite;
    public FavoritesModel$moveHelper$1 moveHelper;
    public Function0 positionRetriever;
    public Function1 stateRetriever;

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        int iIntValue;
        int iIntValue2;
        FavoritesModel$moveHelper$1 favoritesModel$moveHelper$1 = this.moveHelper;
        Function0 function0 = this.positionRetriever;
        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.mInfo);
        accessibilityNodeInfoCompat.mInfo.setContextClickable(false);
        String string = this.isFavorite ? view.getContext().getString(R.string.accessibility_control_change_unfavorite) : view.getContext().getString(R.string.accessibility_control_change_favorite);
        string.getClass();
        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, string));
        if (favoritesModel$moveHelper$1 != null && (iIntValue2 = ((Number) ((ControlHolder$accessibilityDelegate$2) function0).invoke()).intValue()) > 0 && iIntValue2 < favoritesModel$moveHelper$1.this$0.dividerPosition) {
            accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibility_action_controls_move_before, view.getContext().getString(R.string.accessibility_control_move, Integer.valueOf(((Number) ((ControlHolder$accessibilityDelegate$2) function0).invoke()).intValue()))));
            accessibilityNodeInfoCompat.mInfo.setContextClickable(true);
        }
        if (favoritesModel$moveHelper$1 != null && (iIntValue = ((Number) ((ControlHolder$accessibilityDelegate$2) function0).invoke()).intValue()) >= 0 && iIntValue < favoritesModel$moveHelper$1.this$0.dividerPosition - 1) {
            accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(R.id.accessibility_action_controls_move_after, view.getContext().getString(R.string.accessibility_control_move, Integer.valueOf(((Number) ((ControlHolder$accessibilityDelegate$2) function0).invoke()).intValue() + 2))));
            accessibilityNodeInfoCompat.mInfo.setContextClickable(true);
        }
        accessibilityNodeInfoCompat.setStateDescription((CharSequence) ((ControlHolder$accessibilityDelegate$1) this.stateRetriever).invoke(Boolean.valueOf(this.isFavorite)));
        accessibilityNodeInfoCompat.setCollectionItemInfo(null);
        accessibilityNodeInfoCompat.setClassName("android.widget.Switch");
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        Function0 function0 = this.positionRetriever;
        FavoritesModel$moveHelper$1 favoritesModel$moveHelper$1 = this.moveHelper;
        if (!super.performAccessibilityAction(view, i, bundle)) {
            if (i == R.id.accessibility_action_controls_move_before) {
                if (favoritesModel$moveHelper$1 != null) {
                    int iIntValue = ((Number) ((ControlHolder$accessibilityDelegate$2) function0).invoke()).intValue();
                    if (iIntValue > 0) {
                        FavoritesModel favoritesModel = favoritesModel$moveHelper$1.this$0;
                        if (iIntValue < favoritesModel.dividerPosition) {
                            favoritesModel.onMoveItemInternal(iIntValue, iIntValue - 1);
                            return true;
                        }
                    }
                    Log.w("FavoritesModel", "Cannot move position " + iIntValue + " before");
                    return true;
                }
            } else {
                if (i != R.id.accessibility_action_controls_move_after) {
                    return false;
                }
                if (favoritesModel$moveHelper$1 != null) {
                    int iIntValue2 = ((Number) ((ControlHolder$accessibilityDelegate$2) function0).invoke()).intValue();
                    if (iIntValue2 >= 0) {
                        FavoritesModel favoritesModel2 = favoritesModel$moveHelper$1.this$0;
                        if (iIntValue2 < favoritesModel2.dividerPosition - 1) {
                            favoritesModel2.onMoveItemInternal(iIntValue2, iIntValue2 + 1);
                            return true;
                        }
                    }
                    Log.w("FavoritesModel", "Cannot move position " + iIntValue2 + " after");
                }
            }
        }
        return true;
    }
}
