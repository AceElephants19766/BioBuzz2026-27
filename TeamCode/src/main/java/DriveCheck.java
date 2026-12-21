public class DriveCheck {
    public static void main(String[] args) {

        double beginHeading = 0;
        double zeroAngle = 0;

        double currentRRAngle = 180;

        double x = -1, y = 0, z = 0;

        fieldOrientedDrive(x, y, z, Math.toRadians(currentRRAngle), Math.toRadians(beginHeading - zeroAngle));


    }

    public static void arcadeDrive(double x, double y, double zSpin) {
        System.out.println("x = " + x + ", y = " + y + ", zSpin = " + zSpin);
        double denominator = Math.max(Math.abs(x) + Math.abs(y) + Math.abs(zSpin), 1);
        System.out.println("leftFront: " + (-y - x + zSpin) / denominator);
        System.out.println("rightFront: " + (-y + x - zSpin) / denominator);
        System.out.println("rightBack: " + (-y - x - zSpin) / denominator);
        System.out.println("leftBack: " + (-y + x + zSpin) / denominator);
    }

    public static void fieldOrientedDrive(double xJ, double yJ, double zSpinJ, double rrAngle, double offset) {
        double x = -xJ;
        double y = -yJ;
        double zSpin = zSpinJ;
        double headingInRadians = -(rrAngle - offset);

        System.out.println("rotateAngle = " + Math.toDegrees(headingInRadians));

        arcadeDrive(
                Math.cos(headingInRadians) * x - Math.sin(headingInRadians) * y,
                Math.sin(headingInRadians) * x + Math.cos(headingInRadians) * y,
                zSpin
        );

    }
}