package androidx.window.layout;

import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface WindowMetricsCalculator {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final WindowMetricsCalculator$Companion$$ExternalSyntheticLambda0 decorator = null;
        public static final WindowMetricsCalculatorCompat windowMetricsCalculatorCompat;

        static {
            WindowMetricsCalculatorCompat windowMetricsCalculatorCompat2 = new WindowMetricsCalculatorCompat();
            CollectionsKt__CollectionsKt.arrayListOf(1, 2, 4, 8, 16, 32, 64, 128);
            windowMetricsCalculatorCompat = windowMetricsCalculatorCompat2;
        }
    }
}
