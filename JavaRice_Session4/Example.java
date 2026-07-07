public class Example {
    public int publicVar;
    private int privateVar;
    protected int protectedVar;

    public Example() {
        this.publicVar = 0;
        this.privateVar = 0;
        this.protectedVar = 0;
    }

    public Example(int publicVar, int privateVar, int protectedVar) {
        this.publicVar = publicVar;
        this.privateVar = privateVar;
        this.protectedVar = protectedVar;
    }

    public int getPublicVar() {
        return publicVar;
    }

    public void setPublicVar(int publicVar) {
        this.publicVar = publicVar;
    }

    public int getPrivateVar() {
        return privateVar;
    }

    public void setPrivateVar(int privateVar) {
        this.privateVar = privateVar;
    }

    public int getProtectedVar() {
        return protectedVar;
    }

    public void setProtectedVar(int protectedVar) {
        this.protectedVar = protectedVar;
    }
}