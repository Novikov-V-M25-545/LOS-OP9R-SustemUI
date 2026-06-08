package androidx.compose.ui.platform;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidClipboard {
    public AndroidClipboardManager androidClipboardManager;

    public final void setClipEntry(ClipEntry clipEntry) {
        AndroidClipboardManager androidClipboardManager = this.androidClipboardManager;
        if (clipEntry == null) {
            androidClipboardManager.clipboardManager.clearPrimaryClip();
        } else {
            androidClipboardManager.clipboardManager.setPrimaryClip(clipEntry.clipData);
        }
    }
}
