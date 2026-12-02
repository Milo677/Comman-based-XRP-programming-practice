// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;
import org.wpilib.driverstation.Gamepad;
import org.wpilib.command2.button.CommandXboxController;
import org.wpilib.xrp.XRPServo;

import first.robot.commands.ExampleCommand;
import first.robot.subsystems.XRPDrivetrain;


/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...
  private final XRPDrivetrain xrpDrivetrain = new XRPDrivetrain();

  private final ExampleCommand autoCommand = new ExampleCommand(xrpDrivetrain);

  private final CommandXboxController m_Controller = new CommandXboxController(0);

  private final XRPServo m_Servo = new XRPServo(4);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
      System.out.println("Reached constructor!");
    // Configure the button bindings
    configureButtonBindings();
  }



  /**
   * Use this method to define your button->command mappings. Buttons can be created by
   * instantiating a {@link org.wpilib.driverstation.GenericHID} or one of its subclasses ({@link
   * org.wpilib.driverstation.Joystick} or {@link Gamepad}), and then passing it to a {@link
   * org.wpilib.command2.button.JoystickButton}.
   */
  private void configureButtonBindings() {
    
      xrpDrivetrain.setDefaultCommand(
        Commands.run(
            () -> xrpDrivetrain.arcadeDrive(
                -m_Controller.getLeftY(), 
                -m_Controller.getRightX()),
            xrpDrivetrain));
        System.out.println("AOSIjdia");
        m_Controller.a().onTrue(Commands.runOnce(() -> m_Servo.setPosition(1.0)));
        m_Controller.b().onTrue(Commands.runOnce(() -> m_Servo.setPosition(0)));
      // m_Controller.faceUp().onTrue(Commands.runOnce(() -> m_Servo.setPosition(1)));
  }
  //Timer m_Timer = new Timer();
  //public Command myNewTimer() {
    //return Commands.sequence(
      //Commands.run() -> m_Timer.start());
  //}
  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
public Command getAutonomousCommand() {
    return Commands.sequence(
      Commands.run(() -> xrpDrivetrain.arcadeDrive(0, 1), xrpDrivetrain).withTimeout(5.0),
      Commands.run(() -> xrpDrivetrain.arcadeDrive(1, 0.0), xrpDrivetrain).withTimeout(5.0)
    );
  }
}
