package com.android.systemui.qs.panels.ui.compose.selection;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSDragAnchor {
    public static final /* synthetic */ QSDragAnchor[] $VALUES;
    public static final QSDragAnchor Icon;
    public static final QSDragAnchor Large;

    static {
        QSDragAnchor qSDragAnchor = new QSDragAnchor("Icon", 0);
        Icon = qSDragAnchor;
        QSDragAnchor qSDragAnchor2 = new QSDragAnchor("Large", 1);
        Large = qSDragAnchor2;
        QSDragAnchor[] qSDragAnchorArr = {qSDragAnchor, qSDragAnchor2};
        $VALUES = qSDragAnchorArr;
        EnumEntriesKt.enumEntries(qSDragAnchorArr);
    }

    public static QSDragAnchor valueOf(String str) {
        return (QSDragAnchor) Enum.valueOf(QSDragAnchor.class, str);
    }

    public static QSDragAnchor[] values() {
        return (QSDragAnchor[]) $VALUES.clone();
    }
}
