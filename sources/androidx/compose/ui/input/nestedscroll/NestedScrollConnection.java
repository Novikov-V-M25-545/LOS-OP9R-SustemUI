package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.unit.Velocity;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface NestedScrollConnection {
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    default Object mo80onPostFlingRZ2iAVY(long j, long j2, Continuation continuation) {
        return Velocity.m775boximpl(0L);
    }

    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    default long mo81onPostScrollDzOQY0M(int i, long j, long j2) {
        return 0L;
    }

    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    default Object mo289onPreFlingQWom1Mo(long j, Continuation continuation) {
        return Velocity.m775boximpl(0L);
    }

    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    default long mo171onPreScrollOzD1aCk(int i, long j) {
        return 0L;
    }
}
