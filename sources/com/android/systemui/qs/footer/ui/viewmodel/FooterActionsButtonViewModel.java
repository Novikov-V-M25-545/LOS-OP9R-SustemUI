package com.android.systemui.qs.footer.ui.viewmodel;

import android.content.Context;
import com.android.settingslib.Utils;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface FooterActionsButtonViewModel {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PowerActionViewModel implements FooterActionsButtonViewModel {
        public final Context context;
        public final Icon.Resource icon = new Icon.Resource(R.drawable.ic_qs_footer_power, new ContentDescription.Resource(R.string.accessibility_quick_settings_power_menu));
        public final FunctionReferenceImpl onClick;

        /* JADX WARN: Multi-variable type inference failed */
        public PowerActionViewModel(Context context, Function1 function1) {
            this.context = context;
            this.onClick = (FunctionReferenceImpl) function1;
            Utils.getColorAttrDefaultColor(R.attr.onShadeActive, 0, context);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PowerActionViewModel)) {
                return false;
            }
            PowerActionViewModel powerActionViewModel = (PowerActionViewModel) obj;
            return this.context.equals(powerActionViewModel.context) && this.onClick.equals(powerActionViewModel.onClick);
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public final Icon getIcon() {
            return this.icon;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.FunctionReferenceImpl] */
        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public final Function1 getOnClick() {
            return this.onClick;
        }

        public final int hashCode() {
            return this.onClick.hashCode() + (this.context.hashCode() * 31);
        }

        public final String toString() {
            return "PowerActionViewModel(context=" + this.context + ", onClick=" + this.onClick + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsActionViewModel implements FooterActionsButtonViewModel {
        public final Context context;
        public final Icon.Resource icon = new Icon.Resource(R.drawable.ic_qs_footer_settings, new ContentDescription.Resource(R.string.accessibility_quick_settings_settings));
        public final FunctionReferenceImpl onClick;

        /* JADX WARN: Multi-variable type inference failed */
        public SettingsActionViewModel(Context context, Function1 function1) {
            this.context = context;
            this.onClick = (FunctionReferenceImpl) function1;
            Utils.getColorAttrDefaultColor(R.attr.onShadeInactiveVariant, 0, context);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SettingsActionViewModel)) {
                return false;
            }
            SettingsActionViewModel settingsActionViewModel = (SettingsActionViewModel) obj;
            return Intrinsics.areEqual(this.context, settingsActionViewModel.context) && this.onClick.equals(settingsActionViewModel.onClick);
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public final Icon getIcon() {
            return this.icon;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.FunctionReferenceImpl] */
        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public final Function1 getOnClick() {
            return this.onClick;
        }

        public final int hashCode() {
            return this.onClick.hashCode() + (this.context.hashCode() * 31);
        }

        public final String toString() {
            return "SettingsActionViewModel(context=" + this.context + ", onClick=" + this.onClick + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserSwitcherViewModel implements FooterActionsButtonViewModel {
        public Icon.Loaded icon;
        public FunctionReferenceImpl onClick;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UserSwitcherViewModel)) {
                return false;
            }
            UserSwitcherViewModel userSwitcherViewModel = (UserSwitcherViewModel) obj;
            return this.icon.equals(userSwitcherViewModel.icon) && this.onClick.equals(userSwitcherViewModel.onClick);
        }

        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public final Icon getIcon() {
            return this.icon;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.FunctionReferenceImpl] */
        @Override // com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel
        public final Function1 getOnClick() {
            return this.onClick;
        }

        public final int hashCode() {
            return this.onClick.hashCode() + (this.icon.hashCode() * 31);
        }

        public final String toString() {
            return "UserSwitcherViewModel(icon=" + this.icon + ", onClick=" + this.onClick + ")";
        }
    }

    Icon getIcon();

    Function1 getOnClick();
}
