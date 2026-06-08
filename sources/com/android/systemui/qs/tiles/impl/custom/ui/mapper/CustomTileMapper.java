package com.android.systemui.qs.tiles.impl.custom.ui.mapper;

import android.app.IUriGrantsManager;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.custom.domain.model.CustomTileDataModel;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTileMapper implements QSTileDataToStateMapper {
    public Context context;
    public IUriGrantsManager uriGrantsManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IconResult {
        public final boolean failedToLoad;
        public final Icon icon;

        public IconResult(Icon.Loaded loaded, boolean z) {
            this.icon = loaded;
            this.failedToLoad = z;
        }
    }

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        Context contextCreateContextAsUser;
        IconResult iconResult;
        Drawable drawableLoadDrawableCheckingUriGrant;
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        CustomTileDataModel customTileDataModel = (CustomTileDataModel) obj;
        boolean z = false;
        Icon.Loaded loaded = null;
        try {
            contextCreateContextAsUser = this.context.createContextAsUser(new UserHandle(customTileDataModel.user.getIdentifier()), 0);
        } catch (IllegalStateException unused) {
            contextCreateContextAsUser = null;
        }
        if (contextCreateContextAsUser != null) {
            android.graphics.drawable.Icon icon = customTileDataModel.tile.getIcon();
            String packageName = customTileDataModel.componentName.getPackageName();
            android.graphics.drawable.Icon icon2 = customTileDataModel.defaultTileIcon;
            if (icon != null) {
                try {
                    drawableLoadDrawableCheckingUriGrant = icon.loadDrawableCheckingUriGrant(contextCreateContextAsUser, this.uriGrantsManager, 0, packageName);
                } catch (Exception unused2) {
                    drawableLoadDrawableCheckingUriGrant = null;
                    z = true;
                }
            } else {
                drawableLoadDrawableCheckingUriGrant = null;
            }
            if (drawableLoadDrawableCheckingUriGrant == null) {
                drawableLoadDrawableCheckingUriGrant = icon2 != null ? icon2.loadDrawable(contextCreateContextAsUser) : null;
            }
            if (drawableLoadDrawableCheckingUriGrant != null && (constantState = drawableLoadDrawableCheckingUriGrant.getConstantState()) != null && (drawableNewDrawable = constantState.newDrawable()) != null) {
                loaded = new Icon.Loaded(drawableNewDrawable, (ContentDescription) null, (Integer) null, 12);
            }
            iconResult = new IconResult(loaded, z);
        } else {
            iconResult = new IconResult(null, true);
        }
        CharSequence label = customTileDataModel.tile.getLabel();
        CustomTileMapper$$ExternalSyntheticLambda0 customTileMapper$$ExternalSyntheticLambda0 = new CustomTileMapper$$ExternalSyntheticLambda0();
        customTileMapper$$ExternalSyntheticLambda0.f$0 = customTileDataModel;
        customTileMapper$$ExternalSyntheticLambda0.f$1 = iconResult;
        VarHandle.storeStoreFence();
        return QSTileState.Companion.build(iconResult.icon, label, customTileMapper$$ExternalSyntheticLambda0);
    }
}
