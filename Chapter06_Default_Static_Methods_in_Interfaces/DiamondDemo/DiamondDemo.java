interface Camera {
    default String feature() { return "Takes photos"; }
}

interface Phone {
    default String feature() { return "Makes calls"; }
}

class SmartPhone implements Camera, Phone {
    // Must override: both interfaces define feature()
    @Override
    public String feature() {
        return Camera.super.feature() + " & "
             + Phone.super.feature();
    }
}

public class DiamondDemo {
    public static void main(String[] args) {
        System.out.println(new SmartPhone().feature());
    }
}
