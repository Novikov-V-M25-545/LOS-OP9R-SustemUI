package com.android.systemui.qs.panels.ui.viewmodel;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.Switch;
import androidx.compose.ui.state.ToggleableState;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.panels.ui.viewmodel.IconProvider;
import com.android.systemui.qs.tileimpl.SubtitleArrayMapping;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.function.Supplier;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TileUiStateKt {
    public static final IconProvider toIconProvider(QSTile.State state) {
        QSTile.Icon icon = state.icon;
        if (icon != null) {
            IconProvider.ConstantIcon constantIcon = new IconProvider.ConstantIcon();
            constantIcon.icon = icon;
            VarHandle.storeStoreFence();
            return constantIcon;
        }
        Supplier supplier = state.iconSupplier;
        if (supplier == null) {
            return IconProvider.Empty.INSTANCE;
        }
        IconProvider.IconSupplier iconSupplier = new IconProvider.IconSupplier();
        iconSupplier.supplier = supplier;
        VarHandle.storeStoreFence();
        return iconSupplier;
    }

    public static final TileUiState toUiState(QSTile.State state, Resources resources) {
        String str;
        String string;
        String string2;
        String string3;
        int i = (!Intrinsics.areEqual(state.expandedAccessibilityClassName, Switch.class.getName()) || state.handlesSecondaryClick) ? 0 : 2;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (i == 2 || state.state == 0 || state.handlesSecondaryClick) {
            HashMap map = SubtitleArrayMapping.subtitleIdsMap;
            str = resources.getStringArray(SubtitleArrayMapping.getSubtitleId(state.spec))[state.state];
        } else {
            str = "";
        }
        CharSequence secondaryLabel = state.getSecondaryLabel(state.state == 0 ? str : "");
        if (!TextUtils.isEmpty(str)) {
            sb.append((CharSequence) str);
        }
        if (state.disabledByPolicy && state.state != 0) {
            sb.append(", ");
            sb.append(resources.getStringArray(SubtitleArrayMapping.getSubtitleId(state.spec))[0]);
        }
        if (!TextUtils.isEmpty(state.stateDescription)) {
            CharSequence charSequence = state.stateDescription;
            charSequence.getClass();
            if (!StringsKt.contains(sb, charSequence, false)) {
                sb.append(", ");
                sb.append(state.stateDescription);
            }
        }
        ToggleableState toggleableState = (i == 2 || state.handlesSecondaryClick) ? state.state == 2 ? ToggleableState.On : ToggleableState.Off : null;
        CharSequence charSequence2 = state.label;
        if (charSequence2 == null || (string = charSequence2.toString()) == null) {
            string = "";
        }
        if (secondaryLabel == null || (string2 = secondaryLabel.toString()) == null) {
            string2 = "";
        }
        int i2 = state.disabledByPolicy ? 0 : state.state;
        boolean z = state.handlesLongClick;
        boolean z2 = state.handlesSecondaryClick;
        Drawable drawable = state.sideViewCustomDrawable;
        CharSequence charSequence3 = state.contentDescription;
        if (charSequence3 != null && (string3 = charSequence3.toString()) != null) {
            str2 = string3;
        }
        String string4 = sb.toString();
        String string5 = state.disabledByPolicy ? resources.getString(R.string.accessibility_tile_disabled_by_policy_action_description) : null;
        AccessibilityUiState accessibilityUiState = new AccessibilityUiState();
        accessibilityUiState.contentDescription = str2;
        accessibilityUiState.stateDescription = string4;
        accessibilityUiState.accessibilityRole = i;
        accessibilityUiState.toggleableState = toggleableState;
        accessibilityUiState.clickLabel = string5;
        VarHandle.storeStoreFence();
        TileUiState tileUiState = new TileUiState();
        tileUiState.label = string;
        tileUiState.secondaryLabel = string2;
        tileUiState.state = i2;
        tileUiState.handlesLongClick = z;
        tileUiState.handlesSecondaryClick = z2;
        tileUiState.sideDrawable = drawable;
        tileUiState.accessibilityUiState = accessibilityUiState;
        VarHandle.storeStoreFence();
        return tileUiState;
    }
}
