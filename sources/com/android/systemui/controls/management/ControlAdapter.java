package com.android.systemui.controls.management;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.controls.ControlInterface;
import com.android.systemui.controls.ui.CanUseIconPredicate;
import com.android.systemui.utils.SafeIconLoader;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlAdapter extends RecyclerView.Adapter {
    public final int currentUserId;
    public final float elevation;
    public ControlsModel model;
    public final SafeIconLoader safeIconLoader;

    public ControlAdapter(float f, int i, SafeIconLoader safeIconLoader) {
        this.elevation = f;
        this.currentUserId = i;
        this.safeIconLoader = safeIconLoader;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List elements;
        ControlsModel controlsModel = this.model;
        if (controlsModel == null || (elements = controlsModel.getElements()) == null) {
            return 0;
        }
        return elements.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        ControlsModel controlsModel = this.model;
        if (controlsModel == null) {
            throw new IllegalStateException("Getting item type for null model");
        }
        ElementWrapper elementWrapper = (ElementWrapper) controlsModel.getElements().get(i);
        if (elementWrapper instanceof ZoneNameWrapper) {
            return 0;
        }
        if ((elementWrapper instanceof ControlStatusWrapper) || (elementWrapper instanceof ControlInfoWrapper)) {
            return 1;
        }
        if (elementWrapper instanceof DividerWrapper) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Holder holder = (Holder) viewHolder;
        ControlsModel controlsModel = this.model;
        if (controlsModel != null) {
            holder.bindData((ElementWrapper) controlsModel.getElements().get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.controls_zone_header, viewGroup, false);
            ZoneHolder zoneHolder = new ZoneHolder(viewInflate);
            zoneHolder.zone = (TextView) viewInflate;
            VarHandle.storeStoreFence();
            return zoneHolder;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Wrong viewType: "));
            }
            View viewInflate2 = layoutInflaterFrom.inflate(R.layout.controls_horizontal_divider_with_empty, viewGroup, false);
            DividerHolder dividerHolder = new DividerHolder(viewInflate2);
            dividerHolder.frame = viewInflate2.requireViewById(R.id.frame);
            dividerHolder.divider = viewInflate2.requireViewById(R.id.divider);
            VarHandle.storeStoreFence();
            return dividerHolder;
        }
        View viewInflate3 = layoutInflaterFrom.inflate(R.layout.controls_base_item, viewGroup, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewInflate3.getLayoutParams();
        marginLayoutParams.width = -1;
        marginLayoutParams.topMargin = 0;
        marginLayoutParams.bottomMargin = 0;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        viewInflate3.setElevation(this.elevation);
        viewInflate3.setBackground(viewGroup.getContext().getDrawable(R.drawable.control_background_ripple));
        ControlsModel controlsModel = this.model;
        FavoritesModel$moveHelper$1 moveHelper = controlsModel != null ? controlsModel.getMoveHelper() : null;
        ControlAdapter$$ExternalSyntheticLambda0 controlAdapter$$ExternalSyntheticLambda0 = new ControlAdapter$$ExternalSyntheticLambda0();
        controlAdapter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ControlHolder controlHolder = new ControlHolder(viewInflate3);
        controlHolder.moveHelper = moveHelper;
        controlHolder.safeIconLoader = this.safeIconLoader;
        controlHolder.favoriteCallback = controlAdapter$$ExternalSyntheticLambda0;
        controlHolder.favoriteStateDescription = viewInflate3.getContext().getString(R.string.accessibility_control_favorite);
        controlHolder.notFavoriteStateDescription = viewInflate3.getContext().getString(R.string.accessibility_control_not_favorite);
        controlHolder.icon = (ImageView) viewInflate3.requireViewById(R.id.icon);
        controlHolder.title = (TextView) viewInflate3.requireViewById(R.id.title);
        controlHolder.subtitle = (TextView) viewInflate3.requireViewById(R.id.subtitle);
        controlHolder.removed = (TextView) viewInflate3.requireViewById(R.id.status);
        CheckBox checkBox = (CheckBox) viewInflate3.requireViewById(R.id.favorite);
        checkBox.setVisibility(0);
        controlHolder.favorite = checkBox;
        controlHolder.canUseIconPredicate = new CanUseIconPredicate(this.currentUserId);
        ControlHolder$accessibilityDelegate$1 controlHolder$accessibilityDelegate$1 = new ControlHolder$accessibilityDelegate$1(1, controlHolder, ControlHolder.class, "stateDescription", "stateDescription(Z)Ljava/lang/CharSequence;", 0);
        ControlHolder$accessibilityDelegate$2 controlHolder$accessibilityDelegate$2 = new ControlHolder$accessibilityDelegate$2(0, controlHolder, ControlHolder.class, "getLayoutPosition", "getLayoutPosition()I", 0);
        ControlHolderAccessibilityDelegate controlHolderAccessibilityDelegate = new ControlHolderAccessibilityDelegate();
        controlHolderAccessibilityDelegate.stateRetriever = controlHolder$accessibilityDelegate$1;
        controlHolderAccessibilityDelegate.positionRetriever = controlHolder$accessibilityDelegate$2;
        controlHolderAccessibilityDelegate.moveHelper = moveHelper;
        VarHandle.storeStoreFence();
        controlHolder.accessibilityDelegate = controlHolderAccessibilityDelegate;
        ViewCompat.setAccessibilityDelegate(viewInflate3, controlHolderAccessibilityDelegate);
        VarHandle.storeStoreFence();
        return controlHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        Holder holder = (Holder) viewHolder;
        if (list.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        ControlsModel controlsModel = this.model;
        if (controlsModel != null) {
            Object obj = (ElementWrapper) controlsModel.getElements().get(i);
            if (obj instanceof ControlInterface) {
                holder.updateFavorite(((ControlInterface) obj).getFavorite());
            }
        }
    }
}
