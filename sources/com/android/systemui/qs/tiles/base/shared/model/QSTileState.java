package com.android.systemui.qs.tiles.base.shared.model;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.widget.Switch;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Set;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileState {
    public ActivationState activationState;
    public CharSequence contentDescription;
    public String expandedAccessibilityClassName;
    public Icon icon;
    public CharSequence label;
    public CharSequence secondaryLabel;
    public SideViewIcon sideViewIcon;
    public CharSequence stateDescription;
    public Set supportedActions;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ActivationState {
        public static final /* synthetic */ ActivationState[] $VALUES;
        public static final ActivationState ACTIVE;
        public static final Companion Companion;
        public static final ActivationState INACTIVE;
        public static final ActivationState UNAVAILABLE;
        private final int legacyState;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Companion {
        }

        static {
            ActivationState activationState = new ActivationState("UNAVAILABLE", 0, 0);
            UNAVAILABLE = activationState;
            ActivationState activationState2 = new ActivationState("ACTIVE", 1, 2);
            ACTIVE = activationState2;
            ActivationState activationState3 = new ActivationState("INACTIVE", 2, 1);
            INACTIVE = activationState3;
            ActivationState[] activationStateArr = {activationState, activationState2, activationState3};
            $VALUES = activationStateArr;
            EnumEntriesKt.enumEntries(activationStateArr);
            Companion = new Companion();
        }

        public ActivationState(String str, int i, int i2) {
            this.legacyState = i2;
        }

        public static ActivationState valueOf(String str) {
            return (ActivationState) Enum.valueOf(ActivationState.class, str);
        }

        public static ActivationState[] values() {
            return (ActivationState[]) $VALUES.clone();
        }

        public final int getLegacyState() {
            return this.legacyState;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public ActivationState activationState;
        public CharSequence contentDescription;
        public ClassReference expandedAccessibilityClass;
        public Icon icon;
        public CharSequence label;
        public CharSequence secondaryLabel;
        public SideViewIcon sideViewIcon;
        public CharSequence stateDescription;
        public Set supportedActions;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EnabledState {
        public static final /* synthetic */ EnabledState[] $VALUES;
        public static final EnabledState DISABLED = null;
        public static final EnabledState ENABLED;

        static {
            EnabledState enabledState = new EnabledState("ENABLED", 0);
            ENABLED = enabledState;
            EnabledState[] enabledStateArr = {enabledState, new EnabledState("DISABLED", 1)};
            $VALUES = enabledStateArr;
            EnumEntriesKt.enumEntries(enabledStateArr);
        }

        public static EnabledState valueOf(String str) {
            return (EnabledState) Enum.valueOf(EnabledState.class, str);
        }

        public static EnabledState[] values() {
            return (EnabledState[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface SideViewIcon {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Chevron implements SideViewIcon {
            public static final Chevron INSTANCE = new Chevron();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof Chevron);
            }

            public final int hashCode() {
                return -923439722;
            }

            public final String toString() {
                return "Chevron";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class None implements SideViewIcon {
            public static final None INSTANCE = new None();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof None);
            }

            public final int hashCode() {
                return -1521842755;
            }

            public final String toString() {
                return "None";
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserAction {
        public static final /* synthetic */ UserAction[] $VALUES;
        public static final UserAction CLICK;
        public static final UserAction LONG_CLICK;
        public static final UserAction TOGGLE_CLICK;

        static {
            UserAction userAction = new UserAction("CLICK", 0);
            CLICK = userAction;
            UserAction userAction2 = new UserAction("TOGGLE_CLICK", 1);
            TOGGLE_CLICK = userAction2;
            UserAction userAction3 = new UserAction("LONG_CLICK", 2);
            LONG_CLICK = userAction3;
            UserAction[] userActionArr = {userAction, userAction2, userAction3};
            $VALUES = userActionArr;
            EnumEntriesKt.enumEntries(userActionArr);
        }

        public static UserAction valueOf(String str) {
            return (UserAction) Enum.valueOf(UserAction.class, str);
        }

        public static UserAction[] values() {
            return (UserAction[]) $VALUES.clone();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QSTileState)) {
            return false;
        }
        QSTileState qSTileState = (QSTileState) obj;
        if (!Intrinsics.areEqual(this.icon, qSTileState.icon) || !Intrinsics.areEqual(this.label, qSTileState.label) || this.activationState != qSTileState.activationState || !Intrinsics.areEqual(this.secondaryLabel, qSTileState.secondaryLabel) || !Intrinsics.areEqual(this.supportedActions, qSTileState.supportedActions) || !Intrinsics.areEqual(this.contentDescription, qSTileState.contentDescription) || !Intrinsics.areEqual(this.stateDescription, qSTileState.stateDescription) || !Intrinsics.areEqual(this.sideViewIcon, qSTileState.sideViewIcon)) {
            return false;
        }
        EnabledState enabledState = EnabledState.ENABLED;
        return Intrinsics.areEqual(this.expandedAccessibilityClassName, qSTileState.expandedAccessibilityClassName);
    }

    public final int hashCode() {
        Icon icon = this.icon;
        int iHashCode = (this.activationState.hashCode() + ((this.label.hashCode() + ((icon == null ? 0 : icon.hashCode()) * 31)) * 31)) * 31;
        CharSequence charSequence = this.secondaryLabel;
        int iHashCode2 = (this.supportedActions.hashCode() + ((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31)) * 31;
        CharSequence charSequence2 = this.contentDescription;
        int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.stateDescription;
        int iHashCode4 = (EnabledState.ENABLED.hashCode() + ((this.sideViewIcon.hashCode() + ((iHashCode3 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31)) * 31)) * 31;
        String str = this.expandedAccessibilityClassName;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        Icon icon = this.icon;
        CharSequence charSequence = this.label;
        ActivationState activationState = this.activationState;
        CharSequence charSequence2 = this.secondaryLabel;
        Set set = this.supportedActions;
        CharSequence charSequence3 = this.contentDescription;
        CharSequence charSequence4 = this.stateDescription;
        return "QSTileState(icon=" + icon + ", label=" + ((Object) charSequence) + ", activationState=" + activationState + ", secondaryLabel=" + ((Object) charSequence2) + ", supportedActions=" + set + ", contentDescription=" + ((Object) charSequence3) + ", stateDescription=" + ((Object) charSequence4) + ", sideViewIcon=" + this.sideViewIcon + ", enabledState=" + EnabledState.ENABLED + ", expandedAccessibilityClassName=" + this.expandedAccessibilityClassName + ")";
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static QSTileState build(Resources resources, Resources.Theme theme, QSTileUIConfig qSTileUIConfig, Function1 function1) {
            Drawable drawable = resources.getDrawable(qSTileUIConfig.getIconRes(), theme);
            drawable.getClass();
            return build(new Icon.Loaded(drawable, (ContentDescription) null, Integer.valueOf(qSTileUIConfig.getIconRes()), 8), resources.getString(qSTileUIConfig.getLabelRes()), function1);
        }

        public static QSTileState build(Icon icon, CharSequence charSequence, Function1 function1) {
            Builder builder = new Builder();
            builder.icon = icon;
            builder.label = charSequence;
            builder.activationState = ActivationState.INACTIVE;
            builder.supportedActions = Collections.singleton(UserAction.CLICK);
            builder.sideViewIcon = SideViewIcon.None.INSTANCE;
            EnabledState enabledState = EnabledState.ENABLED;
            builder.expandedAccessibilityClass = Reflection.getOrCreateKotlinClass(Switch.class);
            function1.invoke(builder);
            Icon icon2 = builder.icon;
            CharSequence charSequence2 = builder.label;
            ActivationState activationState = builder.activationState;
            CharSequence charSequence3 = builder.secondaryLabel;
            Set set = builder.supportedActions;
            CharSequence charSequence4 = builder.contentDescription;
            CharSequence charSequence5 = builder.stateDescription;
            SideViewIcon sideViewIcon = builder.sideViewIcon;
            ClassReference classReference = builder.expandedAccessibilityClass;
            String qualifiedName = classReference != null ? classReference.getQualifiedName() : null;
            QSTileState qSTileState = new QSTileState();
            qSTileState.icon = icon2;
            qSTileState.label = charSequence2;
            qSTileState.activationState = activationState;
            qSTileState.secondaryLabel = charSequence3;
            qSTileState.supportedActions = set;
            qSTileState.contentDescription = charSequence4;
            qSTileState.stateDescription = charSequence5;
            qSTileState.sideViewIcon = sideViewIcon;
            qSTileState.expandedAccessibilityClassName = qualifiedName;
            VarHandle.storeStoreFence();
            return qSTileState;
        }
    }
}
