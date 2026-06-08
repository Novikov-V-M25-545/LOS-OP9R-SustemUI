package androidx.compose.ui.text.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class EditingBufferKt {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m694updateRangeAfterDeletepWDy79M(long j, long j2) {
        int iM677getLengthimpl;
        int iM679getMinimpl = TextRange.m679getMinimpl(j);
        int iM678getMaximpl = TextRange.m678getMaximpl(j);
        if ((TextRange.m679getMinimpl(j2) < TextRange.m678getMaximpl(j)) && (TextRange.m679getMinimpl(j) < TextRange.m678getMaximpl(j2))) {
            if (TextRange.m673contains5zctL8(j2, j)) {
                iM679getMinimpl = TextRange.m679getMinimpl(j2);
                iM678getMaximpl = iM679getMinimpl;
            } else {
                if (TextRange.m673contains5zctL8(j, j2)) {
                    iM677getLengthimpl = TextRange.m677getLengthimpl(j2);
                } else {
                    int iM679getMinimpl2 = TextRange.m679getMinimpl(j2);
                    if (iM679getMinimpl >= TextRange.m678getMaximpl(j2) || iM679getMinimpl2 > iM679getMinimpl) {
                        iM678getMaximpl = TextRange.m679getMinimpl(j2);
                    } else {
                        iM679getMinimpl = TextRange.m679getMinimpl(j2);
                        iM677getLengthimpl = TextRange.m677getLengthimpl(j2);
                    }
                }
                iM678getMaximpl -= iM677getLengthimpl;
            }
        } else if (iM678getMaximpl > TextRange.m679getMinimpl(j2)) {
            iM679getMinimpl -= TextRange.m677getLengthimpl(j2);
            iM677getLengthimpl = TextRange.m677getLengthimpl(j2);
            iM678getMaximpl -= iM677getLengthimpl;
        }
        return TextRangeKt.TextRange(iM679getMinimpl, iM678getMaximpl);
    }
}
