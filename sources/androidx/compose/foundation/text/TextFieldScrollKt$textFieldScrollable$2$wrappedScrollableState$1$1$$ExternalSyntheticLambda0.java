package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldScrollerPosition f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        TextFieldScrollerPosition textFieldScrollerPosition = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(textFieldScrollerPosition.offset$delegate.getFloatValue() < textFieldScrollerPosition.maximum$delegate.getFloatValue());
            default:
                return Boolean.valueOf(textFieldScrollerPosition.offset$delegate.getFloatValue() > 0.0f);
        }
    }
}
