package kotlin.jvm.internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class MutablePropertyReference0Impl extends MutablePropertyReference0 {
    public MutablePropertyReference0Impl(Class cls, String str) {
        super(CallableReference.NO_RECEIVER, cls, str, "<v#0>", 0);
    }

    public Object get() {
        getGetter();
        throw null;
    }

    public void set(Object obj) {
        getSetter();
        throw null;
    }
}
