package androidx.compose.ui.layout;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface WindowInsetsRulers {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final WindowInsetsRulersImpl CaptionBar;
        public static final WindowInsetsRulersImpl DisplayCutout;
        public static final WindowInsetsRulersImpl Ime;
        public static final WindowInsetsRulersImpl MandatorySystemGestures;
        public static final WindowInsetsRulersImpl NavigationBars;
        public static final WindowInsetsRulersImpl StatusBars;
        public static final WindowInsetsRulersImpl SystemGestures;
        public static final WindowInsetsRulersImpl TappableElement;
        public static final WindowInsetsRulersImpl Waterfall;

        static {
            WindowInsetsRulersImpl windowInsetsRulersImpl = new WindowInsetsRulersImpl("caption bar");
            CaptionBar = windowInsetsRulersImpl;
            WindowInsetsRulersImpl windowInsetsRulersImpl2 = new WindowInsetsRulersImpl("display cutout");
            DisplayCutout = windowInsetsRulersImpl2;
            WindowInsetsRulersImpl windowInsetsRulersImpl3 = new WindowInsetsRulersImpl("ime");
            Ime = windowInsetsRulersImpl3;
            WindowInsetsRulersImpl windowInsetsRulersImpl4 = new WindowInsetsRulersImpl("mandatory system gestures");
            MandatorySystemGestures = windowInsetsRulersImpl4;
            WindowInsetsRulersImpl windowInsetsRulersImpl5 = new WindowInsetsRulersImpl("navigation bars");
            NavigationBars = windowInsetsRulersImpl5;
            WindowInsetsRulersImpl windowInsetsRulersImpl6 = new WindowInsetsRulersImpl("status bars");
            StatusBars = windowInsetsRulersImpl6;
            WindowInsetsRulers[] windowInsetsRulersArr = {windowInsetsRulersImpl6, windowInsetsRulersImpl5, windowInsetsRulersImpl};
            ArrayList arrayList = new ArrayList(3);
            for (int i = 0; i < 3; i++) {
                arrayList.add(((WindowInsetsRulersImpl) windowInsetsRulersArr[i]).current);
            }
            RectRulers[] rectRulersArr = (RectRulers[]) arrayList.toArray(new RectRulers[0]);
            RectRulersKt.innermostOf((RectRulers[]) Arrays.copyOf(rectRulersArr, rectRulersArr.length));
            ArrayList arrayList2 = new ArrayList(3);
            for (int i2 = 0; i2 < 3; i2++) {
                arrayList2.add(((WindowInsetsRulersImpl) windowInsetsRulersArr[i2]).maximum);
            }
            RectRulers[] rectRulersArr2 = (RectRulers[]) arrayList2.toArray(new RectRulers[0]);
            RectRulersKt.innermostOf((RectRulers[]) Arrays.copyOf(rectRulersArr2, rectRulersArr2.length));
            WindowInsetsRulersImpl windowInsetsRulersImpl7 = new WindowInsetsRulersImpl("system gestures");
            SystemGestures = windowInsetsRulersImpl7;
            WindowInsetsRulersImpl windowInsetsRulersImpl8 = new WindowInsetsRulersImpl("tappable element");
            TappableElement = windowInsetsRulersImpl8;
            WindowInsetsRulersImpl windowInsetsRulersImpl9 = new WindowInsetsRulersImpl("waterfall");
            Waterfall = windowInsetsRulersImpl9;
            WindowInsetsRulers[] windowInsetsRulersArr2 = {windowInsetsRulersImpl6, windowInsetsRulersImpl5, windowInsetsRulersImpl, windowInsetsRulersImpl2, windowInsetsRulersImpl3, windowInsetsRulersImpl8};
            ArrayList arrayList3 = new ArrayList(6);
            for (int i3 = 0; i3 < 6; i3++) {
                arrayList3.add(((WindowInsetsRulersImpl) windowInsetsRulersArr2[i3]).current);
            }
            RectRulers[] rectRulersArr3 = (RectRulers[]) arrayList3.toArray(new RectRulers[0]);
            RectRulersKt.innermostOf((RectRulers[]) Arrays.copyOf(rectRulersArr3, rectRulersArr3.length));
            ArrayList arrayList4 = new ArrayList(6);
            for (int i4 = 0; i4 < 6; i4++) {
                arrayList4.add(((WindowInsetsRulersImpl) windowInsetsRulersArr2[i4]).maximum);
            }
            RectRulers[] rectRulersArr4 = (RectRulers[]) arrayList4.toArray(new RectRulers[0]);
            RectRulersKt.innermostOf((RectRulers[]) Arrays.copyOf(rectRulersArr4, rectRulersArr4.length));
            WindowInsetsRulers[] windowInsetsRulersArr3 = {windowInsetsRulersImpl4, windowInsetsRulersImpl7, windowInsetsRulersImpl8, windowInsetsRulersImpl9};
            ArrayList arrayList5 = new ArrayList(4);
            for (int i5 = 0; i5 < 4; i5++) {
                arrayList5.add(((WindowInsetsRulersImpl) windowInsetsRulersArr3[i5]).current);
            }
            RectRulers[] rectRulersArr5 = (RectRulers[]) arrayList5.toArray(new RectRulers[0]);
            RectRulersKt.innermostOf((RectRulers[]) Arrays.copyOf(rectRulersArr5, rectRulersArr5.length));
            ArrayList arrayList6 = new ArrayList(4);
            for (int i6 = 0; i6 < 4; i6++) {
                arrayList6.add(((WindowInsetsRulersImpl) windowInsetsRulersArr3[i6]).maximum);
            }
            RectRulers[] rectRulersArr6 = (RectRulers[]) arrayList6.toArray(new RectRulers[0]);
            RectRulersKt.innermostOf((RectRulers[]) Arrays.copyOf(rectRulersArr6, rectRulersArr6.length));
            WindowInsetsRulers[] windowInsetsRulersArr4 = {windowInsetsRulersImpl6, windowInsetsRulersImpl5, windowInsetsRulersImpl, windowInsetsRulersImpl3, windowInsetsRulersImpl7, windowInsetsRulersImpl4, windowInsetsRulersImpl8, windowInsetsRulersImpl2, windowInsetsRulersImpl9};
            ArrayList arrayList7 = new ArrayList(9);
            for (int i7 = 0; i7 < 9; i7++) {
                arrayList7.add(((WindowInsetsRulersImpl) windowInsetsRulersArr4[i7]).current);
            }
            RectRulers[] rectRulersArr7 = (RectRulers[]) arrayList7.toArray(new RectRulers[0]);
            RectRulersKt.innermostOf((RectRulers[]) Arrays.copyOf(rectRulersArr7, rectRulersArr7.length));
            ArrayList arrayList8 = new ArrayList(9);
            for (int i8 = 0; i8 < 9; i8++) {
                arrayList8.add(((WindowInsetsRulersImpl) windowInsetsRulersArr4[i8]).maximum);
            }
            RectRulers[] rectRulersArr8 = (RectRulers[]) arrayList8.toArray(new RectRulers[0]);
            RectRulersKt.innermostOf((RectRulers[]) Arrays.copyOf(rectRulersArr8, rectRulersArr8.length));
        }
    }
}
