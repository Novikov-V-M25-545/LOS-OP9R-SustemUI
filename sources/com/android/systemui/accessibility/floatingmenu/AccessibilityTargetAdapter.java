package com.android.systemui.accessibility.floatingmenu;

import android.content.ComponentName;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.internal.accessibility.dialog.AccessibilityTarget;
import com.android.systemui.accessibility.hearingaid.HearingDeviceStatusDrawableInfo;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityTargetAdapter extends RecyclerView.Adapter {
    static final int PAYLOAD_HEARING_STATUS_DRAWABLE = 1;
    public boolean mBadgeOnLeftSide;
    public int mBadgeWidthHeight;
    public int mHearingDeviceStatus;
    public int mIconWidthHeight;
    public int mItemPadding;
    public List mTargets;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TopViewHolder extends ViewHolder {
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ TopViewHolder(View view, int i) {
            super(view);
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.accessibility.floatingmenu.AccessibilityTargetAdapter.ViewHolder
        public final void updateItemPadding(int i, int i2) {
            switch (this.$r8$classId) {
                case 0:
                    this.itemView.setPaddingRelative(i, i, i, i2 <= 1 ? i : 0);
                    break;
                default:
                    this.itemView.setPaddingRelative(i, i, i, i);
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class ViewHolder extends RecyclerView.ViewHolder {
        public final View mIconView;
        public final View mLeftBadgeView;
        public final View mRightBadgeView;

        public ViewHolder(View view) {
            super(view);
            this.mIconView = view.findViewById(R.id.icon_view);
            this.mRightBadgeView = view.findViewById(R.id.right_badge_view);
            this.mLeftBadgeView = view.findViewById(R.id.left_badge_view);
        }

        public void updateItemPadding(int i, int i2) {
            this.itemView.setPaddingRelative(i, i, i, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.mTargets.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == this.mTargets.size() - 1) {
            return 2;
        }
        return i == 0 ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
        int i2 = 0;
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.accessibility_floating_menu_item, viewGroup, false);
        return i == 0 ? new TopViewHolder(viewInflate, i2) : i == 2 ? new TopViewHolder(viewInflate, 1) : new ViewHolder(viewInflate);
    }

    public final void updateHearingDeviceStatusDrawable(ViewHolder viewHolder, int i) {
        Context context = viewHolder.itemView.getContext();
        HearingDeviceStatusDrawableInfo.StatusDrawableInfo statusDrawableInfo = HearingDeviceStatusDrawableInfo.DRAWABLE_DEFAULT_INFO;
        if (i != -1) {
            if (i == 0) {
                statusDrawableInfo = HearingDeviceStatusDrawableInfo.DRAWABLE_DISCONNECTED_INFO;
            } else if (i == 1) {
                statusDrawableInfo = HearingDeviceStatusDrawableInfo.DRAWABLE_CONNECTED_INFO;
            } else if (i != 2 && i == 3) {
                statusDrawableInfo = HearingDeviceStatusDrawableInfo.DRAWABLE_ACTIVE_INFO;
            }
        }
        int i2 = statusDrawableInfo.baseDrawableId;
        int i3 = statusDrawableInfo.stateDescriptionId;
        int i4 = statusDrawableInfo.indicatorDrawableId;
        viewHolder.mIconView.setBackground(context.getDrawable(i2));
        viewHolder.mRightBadgeView.setBackground(i4 != 0 ? context.getDrawable(i4) : null);
        viewHolder.mLeftBadgeView.setBackground(i4 != 0 ? context.getDrawable(i4) : null);
        viewHolder.itemView.setStateDescription(i3 != 0 ? context.getString(i3) : null);
        int i5 = this.mBadgeWidthHeight;
        ViewGroup.LayoutParams layoutParams = viewHolder.mRightBadgeView.getLayoutParams();
        if (layoutParams.width != i5) {
            layoutParams.width = i5;
            layoutParams.height = i5;
            ViewGroup.LayoutParams layoutParams2 = viewHolder.mLeftBadgeView.getLayoutParams();
            if (layoutParams2.width != i5) {
                layoutParams2.width = i5;
                layoutParams2.height = i5;
                viewHolder.mRightBadgeView.setLayoutParams(layoutParams);
                viewHolder.mLeftBadgeView.setLayoutParams(layoutParams2);
            }
        }
        if (this.mBadgeOnLeftSide) {
            viewHolder.mRightBadgeView.setVisibility(4);
            viewHolder.mLeftBadgeView.setVisibility(0);
        } else {
            viewHolder.mRightBadgeView.setVisibility(0);
            viewHolder.mLeftBadgeView.setVisibility(4);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        if (list.isEmpty()) {
            onBindViewHolder(viewHolder2, i);
            return;
        }
        AccessibilityTargetAdapter$$ExternalSyntheticLambda1 accessibilityTargetAdapter$$ExternalSyntheticLambda1 = new AccessibilityTargetAdapter$$ExternalSyntheticLambda1();
        accessibilityTargetAdapter$$ExternalSyntheticLambda1.f$0 = this;
        accessibilityTargetAdapter$$ExternalSyntheticLambda1.f$1 = viewHolder2;
        VarHandle.storeStoreFence();
        list.forEach(accessibilityTargetAdapter$$ExternalSyntheticLambda1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(ViewHolder viewHolder, int i) {
        AccessibilityTarget accessibilityTarget = (AccessibilityTarget) ((ArrayList) this.mTargets).get(i);
        viewHolder.mIconView.setBackground(accessibilityTarget.getIcon());
        viewHolder.mRightBadgeView.setBackground(null);
        viewHolder.mLeftBadgeView.setBackground(null);
        int i2 = this.mIconWidthHeight;
        ViewGroup.LayoutParams layoutParams = viewHolder.mIconView.getLayoutParams();
        if (layoutParams.width != i2) {
            layoutParams.width = i2;
            layoutParams.height = i2;
            viewHolder.mIconView.setLayoutParams(layoutParams);
        }
        viewHolder.updateItemPadding(this.mItemPadding, ((ArrayList) this.mTargets).size());
        View view = viewHolder.itemView;
        AccessibilityTargetAdapter$$ExternalSyntheticLambda0 accessibilityTargetAdapter$$ExternalSyntheticLambda0 = new AccessibilityTargetAdapter$$ExternalSyntheticLambda0();
        accessibilityTargetAdapter$$ExternalSyntheticLambda0.f$0 = accessibilityTarget;
        VarHandle.storeStoreFence();
        view.setOnClickListener(accessibilityTargetAdapter$$ExternalSyntheticLambda0);
        viewHolder.itemView.setStateDescription(accessibilityTarget.getStateDescription());
        viewHolder.itemView.setContentDescription(accessibilityTarget.getLabel());
        ViewCompat.replaceAccessibilityAction(viewHolder.itemView, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, accessibilityTarget.getFragmentType() == 2 ? viewHolder.itemView.getResources().getString(R.string.accessibility_floating_button_action_double_tap_to_toggle) : null, null);
        if (AccessibilityShortcutController.ACCESSIBILITY_HEARING_AIDS_COMPONENT_NAME.equals(ComponentName.unflattenFromString(accessibilityTarget.getId()))) {
            updateHearingDeviceStatusDrawable(viewHolder, this.mHearingDeviceStatus);
        }
    }
}
