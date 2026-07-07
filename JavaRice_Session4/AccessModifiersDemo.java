public class AccessModifiersDemo {
    public static void main(String[] args) {
        Example example = new Example();
        
        example.publicVar = 10;
        System.out.println("publicVar: " + example.publicVar);
        
        example.protectedVar = 30;
        System.out.println("protectedVar: " + example.protectedVar);
    
        example.setPrivateVar(20);
        int privateValue = example.getPrivateVar();
        System.out.println("privateVar: " + privateValue);
    }
}