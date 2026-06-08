package androidx.compose.ui.input.key;

import java.lang.invoke.VarHandle;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Key {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long AltLeft;
    public static final long AltRight;
    public static final long Back;
    public static final long Backspace;
    public static final long CtrlLeft;
    public static final long CtrlRight;
    public static final long DirectionCenter;
    public static final long DirectionDown;
    public static final long DirectionLeft;
    public static final long DirectionRight;
    public static final long DirectionUp;
    public static final long Enter;
    public static final long Escape;
    public static final long Function;
    public static final long MetaLeft;
    public static final long MetaRight;
    public static final long MoveEnd;
    public static final long MoveHome;
    public static final long NavigateNext;
    public static final long NavigatePrevious;
    public static final long NumPadEnter;
    public static final long PageDown;
    public static final long PageUp;
    public static final long ShiftLeft;
    public static final long ShiftRight;
    public static final long Spacebar;
    public static final long Symbol;
    public static final long Tab;
    public long keyCode;

    static {
        Key_androidKt.Key(0);
        Key_androidKt.Key(1);
        Key_androidKt.Key(2);
        Key_androidKt.Key(3);
        Back = Key_androidKt.Key(4);
        Key_androidKt.Key(259);
        NavigatePrevious = Key_androidKt.Key(260);
        NavigateNext = Key_androidKt.Key(261);
        Key$$ExternalSyntheticOutline0.m(262, 263, 280, 281, 282);
        Key_androidKt.Key(283);
        Key_androidKt.Key(5);
        Key_androidKt.Key(6);
        DirectionUp = Key_androidKt.Key(19);
        DirectionDown = Key_androidKt.Key(20);
        DirectionLeft = Key_androidKt.Key(21);
        DirectionRight = Key_androidKt.Key(22);
        DirectionCenter = Key_androidKt.Key(23);
        Key$$ExternalSyntheticOutline0.m(268, 269, 270, 271, 24);
        Key$$ExternalSyntheticOutline0.m(25, 26, 27, 28, 7);
        Key$$ExternalSyntheticOutline0.m(8, 9, 10, 11, 12);
        Key$$ExternalSyntheticOutline0.m(13, 14, 15, 16, 81);
        Key$$ExternalSyntheticOutline0.m(69, 17, 70, 18, 29);
        Key$$ExternalSyntheticOutline0.m(30, 31, 32, 33, 34);
        Key$$ExternalSyntheticOutline0.m(35, 36, 37, 38, 39);
        Key$$ExternalSyntheticOutline0.m(40, 41, 42, 43, 44);
        Key$$ExternalSyntheticOutline0.m(45, 46, 47, 48, 49);
        Key$$ExternalSyntheticOutline0.m(50, 51, 52, 53, 54);
        Key_androidKt.Key(55);
        Key_androidKt.Key(56);
        AltLeft = Key_androidKt.Key(57);
        AltRight = Key_androidKt.Key(58);
        ShiftLeft = Key_androidKt.Key(59);
        ShiftRight = Key_androidKt.Key(60);
        Tab = Key_androidKt.Key(61);
        Spacebar = Key_androidKt.Key(62);
        Symbol = Key_androidKt.Key(63);
        Key_androidKt.Key(64);
        Key_androidKt.Key(65);
        Enter = Key_androidKt.Key(66);
        Backspace = Key_androidKt.Key(67);
        Key_androidKt.Key(112);
        Escape = Key_androidKt.Key(111);
        CtrlLeft = Key_androidKt.Key(113);
        CtrlRight = Key_androidKt.Key(114);
        Key_androidKt.Key(115);
        Key_androidKt.Key(116);
        MetaLeft = Key_androidKt.Key(117);
        MetaRight = Key_androidKt.Key(118);
        Function = Key_androidKt.Key(119);
        Key_androidKt.Key(120);
        Key_androidKt.Key(121);
        MoveHome = Key_androidKt.Key(122);
        MoveEnd = Key_androidKt.Key(123);
        Key$$ExternalSyntheticOutline0.m(124, 277, 278, 279, 68);
        Key$$ExternalSyntheticOutline0.m(71, 72, 76, 73, 74);
        Key$$ExternalSyntheticOutline0.m(75, 77, 78, 79, 80);
        Key_androidKt.Key(82);
        Key_androidKt.Key(83);
        Key_androidKt.Key(84);
        PageUp = Key_androidKt.Key(92);
        PageDown = Key_androidKt.Key(93);
        Key$$ExternalSyntheticOutline0.m(94, 95, 96, 97, 98);
        Key$$ExternalSyntheticOutline0.m(99, 100, 101, 102, 103);
        Key$$ExternalSyntheticOutline0.m(104, 105, 106, 107, 108);
        Key$$ExternalSyntheticOutline0.m(109, 110, 188, 189, 190);
        Key$$ExternalSyntheticOutline0.m(191, 192, 193, 194, 195);
        Key$$ExternalSyntheticOutline0.m(196, 197, 198, 199, 200);
        Key$$ExternalSyntheticOutline0.m(201, 202, 203, 125, 131);
        Key$$ExternalSyntheticOutline0.m(132, 133, 134, 135, 136);
        Key$$ExternalSyntheticOutline0.m(137, 138, 139, 140, 141);
        Key$$ExternalSyntheticOutline0.m(142, 143, 144, 145, 146);
        Key$$ExternalSyntheticOutline0.m(147, 148, 149, 150, 151);
        Key$$ExternalSyntheticOutline0.m(152, 153, 154, 155, 156);
        Key_androidKt.Key(157);
        Key_androidKt.Key(158);
        Key_androidKt.Key(159);
        NumPadEnter = Key_androidKt.Key(160);
        Key$$ExternalSyntheticOutline0.m(161, 162, 163, 126, 127);
        Key$$ExternalSyntheticOutline0.m(85, 86, 130, 87, 88);
        Key$$ExternalSyntheticOutline0.m(89, 90, 128, 222, 129);
        Key$$ExternalSyntheticOutline0.m(226, 272, 273, 274, 275);
        Key$$ExternalSyntheticOutline0.m(91, 164, 165, 166, 167);
        Key$$ExternalSyntheticOutline0.m(168, 169, 170, 171, 172);
        Key$$ExternalSyntheticOutline0.m(173, 174, 175, 176, 177);
        Key$$ExternalSyntheticOutline0.m(178, 179, 180, 181, 182);
        Key$$ExternalSyntheticOutline0.m(183, 184, 185, 186, 187);
        Key$$ExternalSyntheticOutline0.m(204, 205, 206, 207, 208);
        Key$$ExternalSyntheticOutline0.m(209, 210, 211, 212, 213);
        Key$$ExternalSyntheticOutline0.m(214, 215, 216, 217, 218);
        Key$$ExternalSyntheticOutline0.m(219, 220, 221, 223, 224);
        Key$$ExternalSyntheticOutline0.m(276, 225, 229, 230, 231);
        Key$$ExternalSyntheticOutline0.m(232, 233, 234, 235, 236);
        Key$$ExternalSyntheticOutline0.m(237, 238, 239, 240, 241);
        Key$$ExternalSyntheticOutline0.m(242, 243, 244, 245, 246);
        Key$$ExternalSyntheticOutline0.m(247, 248, 249, 250, 251);
        Key$$ExternalSyntheticOutline0.m(252, 253, 254, 255, LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT);
        Key$$ExternalSyntheticOutline0.m(257, 258, 264, 265, 266);
        Key$$ExternalSyntheticOutline0.m(267, 284, 285, 286, 287);
        Key_androidKt.Key(288);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Key m521boximpl(long j) {
        Key key = new Key();
        key.keyCode = j;
        VarHandle.storeStoreFence();
        return key;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m522equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Key) && this.keyCode == ((Key) obj).keyCode;
    }

    public final int hashCode() {
        return Long.hashCode(this.keyCode);
    }

    public final String toString() {
        return "Key code: " + this.keyCode;
    }
}
