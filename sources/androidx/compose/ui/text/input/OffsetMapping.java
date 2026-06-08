package androidx.compose.ui.text.input;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface OffsetMapping {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = null;
        public static final OffsetMapping$Companion$Identity$1 Identity = new OffsetMapping$Companion$Identity$1();
    }

    int originalToTransformed(int i);

    int transformedToOriginal(int i);
}
