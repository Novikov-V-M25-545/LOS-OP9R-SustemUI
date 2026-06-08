package com.android.wm.shell.compatui.letterbox.state;

import com.android.wm.shell.repository.MemoryRepositoryImpl;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxTaskInfoRepository {
    public final /* synthetic */ MemoryRepositoryImpl $$delegate_0;

    public LetterboxTaskInfoRepository() {
        MemoryRepositoryImpl memoryRepositoryImpl = new MemoryRepositoryImpl();
        memoryRepositoryImpl.memoryStore = new LinkedHashMap();
        this.$$delegate_0 = memoryRepositoryImpl;
    }

    public final LetterboxTaskInfoState find(int i) {
        return (LetterboxTaskInfoState) this.$$delegate_0.memoryStore.get(Integer.valueOf(i));
    }
}
