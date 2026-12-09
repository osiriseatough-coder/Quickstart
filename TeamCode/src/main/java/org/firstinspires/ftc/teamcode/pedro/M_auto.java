import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "AutoBlue", group = "Autonomous")
    public class M_auto extends OpMode{

        public enum AutoState {
            MOVE_OFF_START,
            STRAFE_TO_PARK,
            PARKED
        }

        private static final String FL_NAME = "FL_NAME";
        private static final String FR_NAME = "FR_NAME";
        private static final String BL_NAME = "BL_NAME";
        private static final String BR_NAME = "BR_NAME";