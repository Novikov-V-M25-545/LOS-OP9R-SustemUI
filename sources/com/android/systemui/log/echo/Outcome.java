package com.android.systemui.log.echo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface Outcome {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Failure implements Outcome {
        public final String message;

        public Failure(String str) {
            this.message = str;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Success implements Outcome {
        public final ParsedOverride value;

        public Success(ParsedOverride parsedOverride) {
            this.value = parsedOverride;
        }
    }
}
