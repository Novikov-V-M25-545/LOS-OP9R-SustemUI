package com.android.systemui.controls.management;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.controls.ControlInterface;
import com.android.systemui.controls.ui.CanUseIconPredicate;
import com.android.systemui.controls.ui.RenderInfo;
import com.android.systemui.utils.SafeIconLoader;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlHolder extends Holder {
    public ControlHolderAccessibilityDelegate accessibilityDelegate;
    public CanUseIconPredicate canUseIconPredicate;
    public CheckBox favorite;
    public ControlAdapter$$ExternalSyntheticLambda0 favoriteCallback;
    public String favoriteStateDescription;
    public ImageView icon;
    public FavoritesModel$moveHelper$1 moveHelper;
    public String notFavoriteStateDescription;
    public TextView removed;
    public SafeIconLoader safeIconLoader;
    public TextView subtitle;
    public TextView title;

    /* JADX INFO: renamed from: com.android.systemui.controls.management.ControlHolder$bindData$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ElementWrapper $wrapper;
        public /* synthetic */ ControlHolder this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.this$0.updateFavorite(!r2.favorite.isChecked());
            this.this$0.favoriteCallback.invoke(((ControlInterface) this.$wrapper).getControlId(), Boolean.valueOf(this.this$0.favorite.isChecked()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.controls.management.Holder
    public final void bindData(ElementWrapper elementWrapper) {
        ControlInterface controlInterface = (ControlInterface) elementWrapper;
        ComponentName component = controlInterface.getComponent();
        int deviceType = controlInterface.getDeviceType();
        RenderInfo.Companion companion = RenderInfo.Companion;
        RenderInfo renderInfoLookup = RenderInfo.Companion.lookup(this.itemView.getContext(), component, deviceType, 0);
        this.title.setText(controlInterface.getTitle());
        this.subtitle.setText(controlInterface.getSubtitle());
        updateFavorite(controlInterface.getFavorite());
        this.removed.setText(controlInterface.getRemoved() ? this.itemView.getContext().getText(R.string.controls_removed) : "");
        View view = this.itemView;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$wrapper = elementWrapper;
        VarHandle.storeStoreFence();
        view.setOnClickListener(anonymousClass1);
        Context context = this.itemView.getContext();
        ColorStateList colorStateList = context.getResources().getColorStateList(renderInfoLookup.foreground, context.getTheme());
        this.icon.setImageTintList(null);
        Icon customIcon = controlInterface.getCustomIcon();
        if (customIcon != null) {
            Icon icon = ((Boolean) this.canUseIconPredicate.invoke(customIcon)).booleanValue() ? customIcon : null;
            if (icon != null) {
                SafeIconLoader safeIconLoader = this.safeIconLoader;
                Drawable drawableLoadDrawableCheckingUriGrant = icon.loadDrawableCheckingUriGrant(safeIconLoader.serviceContext, safeIconLoader.iUriGrantsManager, safeIconLoader.serviceUid, safeIconLoader.packageName);
                this.icon.setImageDrawable(drawableLoadDrawableCheckingUriGrant);
                if (drawableLoadDrawableCheckingUriGrant != null) {
                    return;
                }
            }
        }
        this.icon.setImageDrawable(renderInfoLookup.icon);
        if (controlInterface.getDeviceType() != 52) {
            this.icon.setImageTintList(colorStateList);
        }
    }

    public final CharSequence stateDescription(boolean z) {
        if (!z) {
            return this.notFavoriteStateDescription;
        }
        if (this.moveHelper == null) {
            return this.favoriteStateDescription;
        }
        return this.itemView.getContext().getString(R.string.accessibility_control_favorite_position, Integer.valueOf(getLayoutPosition() + 1));
    }

    @Override // com.android.systemui.controls.management.Holder
    public final void updateFavorite(boolean z) {
        this.favorite.setChecked(z);
        this.accessibilityDelegate.isFavorite = z;
        this.itemView.setStateDescription(stateDescription(z));
    }
}
