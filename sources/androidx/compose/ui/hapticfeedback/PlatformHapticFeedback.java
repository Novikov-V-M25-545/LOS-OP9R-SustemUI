package androidx.compose.ui.hapticfeedback;

import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PlatformHapticFeedback implements HapticFeedback {
    public AndroidComposeView view;

    @Override // androidx.compose.ui.hapticfeedback.HapticFeedback
    /* JADX INFO: renamed from: performHapticFeedback-CdsT49E */
    public final void mo520performHapticFeedbackCdsT49E(int i) {
        AndroidComposeView androidComposeView = this.view;
        if (i == 16) {
            androidComposeView.performHapticFeedback(16);
            return;
        }
        if (i == 6) {
            androidComposeView.performHapticFeedback(6);
            return;
        }
        if (i == 13) {
            androidComposeView.performHapticFeedback(13);
            return;
        }
        if (i == 23) {
            androidComposeView.performHapticFeedback(23);
            return;
        }
        if (i == 3) {
            androidComposeView.performHapticFeedback(3);
            return;
        }
        if (i == 0) {
            androidComposeView.performHapticFeedback(0);
            return;
        }
        if (i == 17) {
            androidComposeView.performHapticFeedback(17);
            return;
        }
        if (i == 27) {
            androidComposeView.performHapticFeedback(27);
            return;
        }
        if (i == 26) {
            androidComposeView.performHapticFeedback(26);
            return;
        }
        if (i == 9) {
            androidComposeView.performHapticFeedback(9);
            return;
        }
        if (i == 22) {
            androidComposeView.performHapticFeedback(22);
        } else if (i == 21) {
            androidComposeView.performHapticFeedback(21);
        } else if (i == 1) {
            androidComposeView.performHapticFeedback(1);
        }
    }
}
