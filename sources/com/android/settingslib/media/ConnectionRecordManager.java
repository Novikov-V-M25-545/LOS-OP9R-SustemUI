package com.android.settingslib.media;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectionRecordManager {
    public static ConnectionRecordManager sInstance;
    public static final Object sInstanceSync = new Object();
    public String mLastSelectedDevice;

    public static ConnectionRecordManager getInstance() {
        synchronized (sInstanceSync) {
            try {
                if (sInstance == null) {
                    sInstance = new ConnectionRecordManager();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sInstance;
    }
}
