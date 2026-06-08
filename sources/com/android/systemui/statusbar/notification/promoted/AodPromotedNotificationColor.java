package com.android.systemui.statusbar.notification.promoted;

import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.SolidColor;
import com.android.systemui.plugins.DarkIconDispatcher;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class AodPromotedNotificationColor {
    public static final /* synthetic */ AodPromotedNotificationColor[] $VALUES;
    public static final AodPromotedNotificationColor Background;
    public static final AodPromotedNotificationColor PrimaryText;
    public static final AodPromotedNotificationColor SecondaryText;
    private final SolidColor brush;
    private final int colorInt;

    static {
        AodPromotedNotificationColor aodPromotedNotificationColor = new AodPromotedNotificationColor("Background", 0, DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT);
        Background = aodPromotedNotificationColor;
        AodPromotedNotificationColor aodPromotedNotificationColor2 = new AodPromotedNotificationColor("PrimaryText", 1, -1);
        PrimaryText = aodPromotedNotificationColor2;
        AodPromotedNotificationColor aodPromotedNotificationColor3 = new AodPromotedNotificationColor("SecondaryText", 2, -1);
        SecondaryText = aodPromotedNotificationColor3;
        AodPromotedNotificationColor[] aodPromotedNotificationColorArr = {aodPromotedNotificationColor, aodPromotedNotificationColor2, aodPromotedNotificationColor3};
        $VALUES = aodPromotedNotificationColorArr;
        EnumEntriesKt.enumEntries(aodPromotedNotificationColorArr);
    }

    public AodPromotedNotificationColor(String str, int i, int i2) {
        this.colorInt = i2;
        this.brush = new SolidColor(ColorKt.Color(i2));
    }

    public static AodPromotedNotificationColor valueOf(String str) {
        return (AodPromotedNotificationColor) Enum.valueOf(AodPromotedNotificationColor.class, str);
    }

    public static AodPromotedNotificationColor[] values() {
        return (AodPromotedNotificationColor[]) $VALUES.clone();
    }

    public final SolidColor getBrush() {
        return this.brush;
    }

    public final int getColorInt() {
        return this.colorInt;
    }
}
