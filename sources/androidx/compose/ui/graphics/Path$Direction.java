package androidx.compose.ui.graphics;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Path$Direction {
    public static final /* synthetic */ Path$Direction[] $VALUES;
    public static final Path$Direction CounterClockwise = null;

    static {
        Path$Direction[] path$DirectionArr = {new Path$Direction("CounterClockwise", 0), new Path$Direction("Clockwise", 1)};
        $VALUES = path$DirectionArr;
        EnumEntriesKt.enumEntries(path$DirectionArr);
    }

    public static Path$Direction valueOf(String str) {
        return (Path$Direction) Enum.valueOf(Path$Direction.class, str);
    }

    public static Path$Direction[] values() {
        return (Path$Direction[]) $VALUES.clone();
    }
}
